package br.com.felipe.FMToy.controllers.utils;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class URL {

	public static String decodeParam(String s) {
		return URLDecoder.decode(s, StandardCharsets.UTF_8);
	}

	public static List<Long> decodeLongList(String s) {
		String[] vet = s.split(",");
		List<Long> list = new ArrayList<>();

		for (int i = 0; i < vet.length; i++) {
			String value = vet[i].trim();
			if (!value.isEmpty()) {
				try {
					list.add(Long.parseLong(value));
				} catch (NumberFormatException e) {
					// Ignora valores não numéricos
				}
			}
		}
		return list;
	}
}
