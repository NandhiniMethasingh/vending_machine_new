package com.vending.utils;

import com.vending.dto.CodeListDto;
import com.vending.service.CodeListService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CodeListUtil implements ApplicationContextAware {

	private static CodeListService codeListService;

	@Override
	public void setApplicationContext(ApplicationContext context) {
		codeListService = context.getBean(CodeListService.class);
	}

	// ---------- GENERIC METHODS ----------

	public static List<CodeListDto> getList(String group) {
		return codeListService.getActiveByGroup(group);
	}

	public static Integer getValue(String group, String label) {
		return codeListService.getValueByLabel(group, label);
	}

	public static String getLabel(String group, Integer value) {
		return codeListService.getLabelByValue(group, value);
	}
}
