package com.farm.mapper.service.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;

import com.farm.factory.entity.AnimalMtb;
import com.farm.factory.manage.dao.AnimalMtbDao;

class AnimalMtbServiceTenantTest {

	@Mock
	private AnimalMtbDao animalDao;

	private AnimalMtbServiceImpl service;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		service = new AnimalMtbServiceImpl();
		ReflectionTestUtils.setField(service, "animalMtbDao", animalDao);
	}

	@Test
	void softDeleteOnlyLooksUpAndUpdatesAnimalWithinTheSelectedTenant() {
		AnimalMtb animal = AnimalMtb.builder().animalUid("animal-1").status(true).build();
		when(animalDao.findByAnimalUid("merchant-1", "package-1", "animal-1")).thenReturn(animal);

		boolean deleted = service.softDeleteByAnimalUid("merchant-1", "package-1", "animal-1");

		assertFalse(animal.getStatus());
		org.junit.jupiter.api.Assertions.assertTrue(deleted);
		verify(animalDao).findByAnimalUid("merchant-1", "package-1", "animal-1");
		verify(animalDao).save(animal);
		verify(animalDao, never()).findByUid("animal-1");
	}

	@Test
	void doesNotUpdateWhenAnimalDoesNotBelongToTheSelectedTenant() {
		when(animalDao.findByAnimalUid("merchant-1", "package-1", "animal-2")).thenReturn(null);

		assertNull(service.updateByAnimalUid("merchant-1", "package-1", "animal-2",
				com.farm.mapper.vo.AnimalVO.builder().batchNo("updated").build()));

		verify(animalDao).findByAnimalUid("merchant-1", "package-1", "animal-2");
		verify(animalDao, never()).save(org.mockito.ArgumentMatchers.any());
	}
}
