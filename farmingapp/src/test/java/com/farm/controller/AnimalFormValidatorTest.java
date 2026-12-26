package com.farm.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.SubComponentVO;
import com.farm.util.AnimalFormValidator;

class AnimalFormValidatorTest {

	private final AnimalFormValidator validator = new AnimalFormValidator();

	@Test
	void validatesConfiguredTextLengthAndPattern() {
		ComponentVO field = ComponentVO.builder().compId("animalId").compType("text").minlength("3").maxlength("15")
				.regex("[A-Za-z0-9]+").build();

		assertEquals(Set.of("animalId"), validator.validate(field, "ab"));
		assertEquals(Set.of("animalId"), validator.validate(field, "tag-01"));
		assertTrue(validator.validate(field, "TAG01").isEmpty());
	}

	@Test
	void validatesRequiredAndDropdownOptionsFromSubComponents() {
		ComponentVO field = ComponentVO.builder().compId("gender").compType("dropdown").required(true)
				.subComponentVOs(List.of(SubComponentVO.builder().subCompId("Female").build(),
						SubComponentVO.builder().subCompId("Male").build()))
				.build();

		assertEquals(Set.of("gender"), validator.validate(field, ""));
		assertEquals(Set.of("gender"), validator.validate(field, "Other"));
		assertTrue(validator.validate(field, "Female").isEmpty());
	}

	@Test
	void rejectsInvalidAndFutureBirthDates() {
		ComponentVO field = ComponentVO.builder().compId("dateOfBirth").compType("date").build();

		assertEquals(Set.of("dateOfBirth"), validator.validate(field, "not-a-date"));
		assertEquals(Set.of("dateOfBirth"), validator.validate(field, LocalDate.now().plusDays(1).toString()));
		assertTrue(validator.validate(field, LocalDate.now().toString()).isEmpty());
	}
}
