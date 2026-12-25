package com.farm.factory.repo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.farm.common.CommonUtil;
import com.farm.common.constants.CommonContants;
import com.farm.factory.entity.AnimalMtb;

import jakarta.persistence.criteria.Predicate;

public class AnimalMtbSpecification implements CommonContants {

	public static Specification<AnimalMtb> searchByCriteria(LinkedHashMap<String, String> compMap, String ignoreFields) {
		return (root, query, criteriaBuilder) -> {
			List<Predicate> predicates = new ArrayList<>();

			compMap.forEach((k, v) -> {

				if (ignoreFields.contains(COMMA + k + COMMA)) {

				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("age")) {

					String[] arr = v.split(HYPHEN);

					if (arr[0].equals(LESS_THAN)) {
						predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("dateOfBirth"),
								LocalDate.from(LocalDate.now()).minusMonths(Integer.parseInt(arr[1]))));
					} else if (arr[1].equals(GRATER_THAN)) {
						predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("dateOfBirth"),
								LocalDate.from(LocalDate.now()).minusMonths(Integer.parseInt(arr[0]))));
					} else {
						predicates.add(criteriaBuilder.between(root.get("dateOfBirth"),
								LocalDate.from(LocalDate.now()).minusMonths(Integer.parseInt(arr[1])),
								LocalDate.from(LocalDate.now()).minusMonths(Integer.parseInt(arr[0]))));
					}
				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("date")) {

					if (compMap.get("filterBy").equals("date")) {
						predicates.add(criteriaBuilder.equal(root.get(compMap.get("dateOf")),
								CommonUtil.getStringToDate(v, CommonContants.DATE_FORMAT_YYYY_MM_DD)));
					}
				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("fromDate")) {

					if (compMap.get("filterBy").equals("date")) {
						predicates.add(criteriaBuilder.equal(root.get(compMap.get("dateOf")),
								CommonUtil.getStringToDate(v, CommonContants.DATE_FORMAT_YYYY_MM_DD)));
					} else if (compMap.get("filterBy").equals("range")) {
						predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get(compMap.get("dateOf")),
								CommonUtil.getStringToDate(v, CommonContants.DATE_FORMAT_YYYY_MM_DD)));
					}
				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("toDate")) {

					if (compMap.get("filterBy").equals("range")) {
						predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get(compMap.get("dateOf")),
								CommonUtil.getStringToDate(v, CommonContants.DATE_FORMAT_YYYY_MM_DD)));
					}
				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("merchantUid")) {
					System.out.println("key11: " + root.get("merchantMtb").get(k) + " value11: " + v);
					predicates.add(criteriaBuilder.equal(root.get("merchantMtb").get(k), v));

				} else if (!CommonUtil.isEmptyOrNull(v) && k.equals("packageUid")) {
					System.out.println("key11: " + root.get("packageMtb").get(k) + " value11: " + v);
					predicates.add(criteriaBuilder.equal(root.get("packageMtb").get(k), v));

				} else if (!CommonUtil.isEmptyOrNull(v)) {
					predicates.add(criteriaBuilder.equal(root.get(k), v));
					System.out.println("key: " + root.get(k) + " value: " + v);
				}
			});

			return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
		};
	}
}
