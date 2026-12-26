package com.farm.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import com.farm.mapper.vo.ComponentVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class AnimalFormValidator {

	private static final Set<String> FORM_FIELD_TYPES = Set.of("text", "textarea", "date", "dropdown");

	public Set<String> validate(ComponentVO componentVO, String value) {
		Set<String> errors = new HashSet<>();
		String fieldType = componentVO.getCompType();
		if (fieldType == null || !FORM_FIELD_TYPES.contains(fieldType.toLowerCase())) {
			return errors;
		}

		String fieldId = componentVO.getCompId();
		String fieldValue = value == null ? "" : value.trim();
		if (Boolean.TRUE.equals(componentVO.getRequired()) && fieldValue.isEmpty()) {
			errors.add(fieldId);
			return errors;
		}
		if (fieldValue.isEmpty()) {
			return errors;
		}

		if ("date".equalsIgnoreCase(fieldType)) {
			try {
				LocalDate date = LocalDate.parse(fieldValue);
				if ("dateOfBirth".equals(fieldId) && date.isAfter(LocalDate.now())) {
					errors.add(fieldId);
				}
			} catch (DateTimeParseException exception) {
				errors.add(fieldId);
			}
		}

		try {
			if (!isBlank(componentVO.getMinlength())
					&& fieldValue.length() < Integer.parseInt(componentVO.getMinlength())) {
				errors.add(fieldId);
			}
			if (!isBlank(componentVO.getMaxlength())
					&& fieldValue.length() > Integer.parseInt(componentVO.getMaxlength())) {
				errors.add(fieldId);
			}
			if (!isBlank(componentVO.getRegex()) && !Pattern.matches(componentVO.getRegex(), fieldValue)) {
				errors.add(fieldId);
			}
		} catch (NumberFormatException | PatternSyntaxException exception) {
			log.error("Invalid validation configuration for field {}", fieldId, exception);
			errors.add(fieldId);
		}

		if ("dropdown".equalsIgnoreCase(fieldType)
				&& (componentVO.getSubComponentVOs() == null || componentVO.getSubComponentVOs().stream()
						.noneMatch(option -> fieldValue.equals(option.getSubCompId())))) {
			errors.add(fieldId);
		}
		return errors;
	}

	private boolean isBlank(String value) {
		return value == null || value.isBlank();
	}
}
