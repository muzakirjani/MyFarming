package com.farm.api.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.farm.common.constants.URLContants;
import com.farm.mapper.service.AnimalMtbService;
import com.farm.mapper.service.ComponentMtbService;
import com.farm.mapper.service.DetailMenuMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.AnimalVO;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.DetailMenuVO;
import com.farm.mapper.vo.PackageVO;
import com.farm.mapper.vo.SubComponentVO;
import com.farm.mapper.vo.SubMenuVO;
import com.farm.util.AnimalFormValidator;
import com.farm.util.AnimalTenantContext;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "11. AnimalApiController", description = "Animal Configuration APIs")
public class AnimalApiController extends BaseController {

	@Value("${farm.secret.key}")
	private String secretKey;

	private final AnimalMtbService service;
	private final PackageMtbService packageService;
	private final SubMenuMtbService subMenuService;
	private final DetailMenuMtbService detailMenuService;
	private final ComponentMtbService componentService;
	private final SubComponentMtbService subComponentService;
	private final AnimalFormValidator formValidator = new AnimalFormValidator();

	public AnimalApiController(AnimalMtbService service, PackageMtbService packageService,
			SubMenuMtbService subMenuService, DetailMenuMtbService detailMenuService,
			ComponentMtbService componentService, SubComponentMtbService subComponentService) {
		this.service = service;
		this.packageService = packageService;
		this.subMenuService = subMenuService;
		this.detailMenuService = detailMenuService;
		this.componentService = componentService;
		this.subComponentService = subComponentService;
	}

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@GetMapping(ANIMALS)
	@Operation(summary = "Retrieve animals for the selected merchant and package")
	public List<AnimalVO> findAll(HttpServletRequest request) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		return service.findAllByMerchantUidAndPackageUid(tenant.merchantUid(), tenant.packageUid());
	}

	@GetMapping(ANIMALS + UID)
	@Operation(summary = "Retrieve an animal for the selected merchant and package")
	public AnimalVO findByUid(HttpServletRequest request, @PathVariable("uid") String uid) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		return requireAnimal(service.findByAnimalUid(tenant.merchantUid(), tenant.packageUid(), uid));
	}

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS + ID)
	@Operation(summary = "Retrieve an animal by merchant, package, and animal ID")
	public AnimalVO findByAnimalId(HttpServletRequest request, @PathVariable("merchant-uid") String merchantUid,
			@PathVariable("package-uid") String packageUid, @PathVariable("id") String animalId) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		tenant.requireMatches(merchantUid, packageUid);
		return requireAnimal(service.findByAnimalId(tenant.merchantUid(), tenant.packageUid(), animalId));
	}

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS + UID)
	@Operation(summary = "Retrieve an animal by merchant, package, and animal UID")
	public AnimalVO findByAnimalUid(HttpServletRequest request, @PathVariable("merchant-uid") String merchantUid,
			@PathVariable("package-uid") String packageUid, @PathVariable("uid") String animalUid) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		tenant.requireMatches(merchantUid, packageUid);
		return requireAnimal(service.findByAnimalUid(tenant.merchantUid(), tenant.packageUid(), animalUid));
	}

	@PostMapping(ANIMALS)
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Add an animal for the selected merchant and package")
	public AnimalVO addAnimal(HttpServletRequest request, @RequestBody AnimalVO animal) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		if (animal == null || animal.getAnimalId() == null || animal.getAnimalId().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Animal ID is required.");
		}
		if (service.findByAnimalId(tenant.merchantUid(), tenant.packageUid(), animal.getAnimalId()) != null) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Animal ID already exists in this package.");
		}
		animal.setMerchantUid(tenant.merchantUid());
		animal.setPackageUid(tenant.packageUid());
		validateConfiguredForm(tenant.packageUid(), animal);
		AnimalVO saved = service.save(animal);
		if (saved.getAnimalUid() == null) {
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Animal could not be saved.");
		}
		return saved;
	}

	@PutMapping(ANIMALS + UID)
	@Operation(summary = "Update an animal in the selected merchant and package")
	public AnimalVO updateAnimal(HttpServletRequest request, @PathVariable("uid") String animalUid,
			@RequestBody AnimalVO animal) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		if (animal == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Animal data is required.");
		}
		validateConfiguredForm(tenant.packageUid(), animal);
		if (animal.getAnimalId() != null) {
			AnimalVO existing = service.findByAnimalId(tenant.merchantUid(), tenant.packageUid(), animal.getAnimalId());
			if (existing != null && !animalUid.equals(existing.getAnimalUid())) {
				throw new ResponseStatusException(HttpStatus.CONFLICT, "Animal ID already exists in this package.");
			}
		}
		AnimalVO updated = service.updateByAnimalUid(tenant.merchantUid(), tenant.packageUid(), animalUid, animal);
		return requireAnimal(updated);
	}

	@DeleteMapping(ANIMALS + UID)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Soft-delete an animal in the selected merchant and package")
	public void deleteByUid(HttpServletRequest request, @PathVariable("uid") String animalUid) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		if (!service.softDeleteByAnimalUid(tenant.merchantUid(), tenant.packageUid(), animalUid)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal not found.");
		}
	}

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS)
	@Operation(summary = "Retrieve animals by merchant and package")
	public List<AnimalVO> findAllByMerchantUidAndPackageUid(HttpServletRequest request,
			@PathVariable("merchant-uid") String merchantUid, @PathVariable("package-uid") String packageUid) {
		AnimalTenantContext tenant = AnimalTenantContext.require(request, secretKey);
		tenant.requireMatches(merchantUid, packageUid);
		return service.findAllByMerchantUidAndPackageUid(tenant.merchantUid(), tenant.packageUid());
	}

	private AnimalVO requireAnimal(AnimalVO animal) {
		if (animal == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal not found.");
		}
		return animal;
	}

	private void validateConfiguredForm(String packageUid, AnimalVO animal) {
		PackageVO selectedPackage = packageService.findByUId(packageUid);
		SubMenuVO addNewMenu = subMenuService.findBySubMenuId("ANIMAL_ADDNEW");
		if (selectedPackage == null || addNewMenu == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal form configuration not found.");
		}

		DetailMenuVO form = detailMenuService.findAllBySubMenuUid(addNewMenu.getSubMenuUid()).stream()
				.filter(detailMenu -> "ANIMAL_ADDNEW_FORM".equals(detailMenu.getDetailMenuId()))
				.findFirst()
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
						"Animal form configuration not found."));
		List<ComponentVO> fields = componentService.findAllByDetailMenuUid(form.getDetailMenuUid());
		for (ComponentVO field : fields) {
			List<SubComponentVO> options = subComponentService
					.findAllByComponentUidAndPackageId(field.getCompUid(), selectedPackage.getPackageId());
			field.setSubComponentVOs(options == null ? new ArrayList<>() : options);
		}

		Map<String, String> values = animalFieldValues(animal);
		Set<String> errors = new TreeSet<>();
		for (ComponentVO field : fields) {
			errors.addAll(formValidator.validate(field, values.get(field.getCompId())));
		}
		if (!errors.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"Invalid configured form fields: " + String.join(", ", errors));
		}
	}

	private Map<String, String> animalFieldValues(AnimalVO animal) {
		Map<String, String> values = new LinkedHashMap<>();
		putValue(values, "animalId", animal.getAnimalId());
		putValue(values, "batchNo", animal.getBatchNo());
		putValue(values, "description", animal.getDescription());
		putValue(values, "breedType", animal.getBreedType());
		putValue(values, "gender", animal.getGender());
		putValue(values, "color", animal.getColor());
		putValue(values, "parentId", animal.getParentId());
		putValue(values, "bloodGroup", animal.getBloodGroup());
		putValue(values, "dateOfBirth", animal.getDateOfBirth());
		putValue(values, "dateOfExpiry", animal.getDateOfExpiry());
		putValue(values, "dateOfSale", animal.getDateOfSale());
		putValue(values, "salePrice", animal.getSalePrice());
		putValue(values, "lastWeight", animal.getLastWeight());
		putValue(values, "remarks", animal.getRemarks());
		return values;
	}

	private void putValue(Map<String, String> values, String key, Object value) {
		if (value != null) {
			values.put(key, value.toString());
		}
	}
}
