package com.farm.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.farm.mapper.vo.ComponentVO;

class ComponentUtilTest {

	@Test
	void rendersConfiguredFormValuesAsEscapedRequiredInputs() {
		ComponentVO field = ComponentVO.builder().compId("name").compName("Animal name").compType("text")
				.value("\"<script>alert(1)</script>").required(true).maxlength("60").build();

		String html = ComponentUtil.getComponent(field);

		assertTrue(html.contains("required"));
		assertTrue(html.contains("maxlength=\"60\""));
		assertTrue(html.contains("&quot;&lt;script&gt;alert(1)&lt;/script&gt;"));
		assertTrue(!html.contains("<script>"));
	}
}
