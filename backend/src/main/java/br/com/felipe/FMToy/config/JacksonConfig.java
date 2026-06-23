package br.com.felipe.FMToy.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import br.com.felipe.FMToy.entities.PagamentoComBoleto;
import br.com.felipe.FMToy.entities.PagamentoComCartao;

@Configuration
public class JacksonConfig {

	@Autowired
	void configureObjectMapper(ObjectMapper objectMapper) {
		objectMapper.registerSubtypes(PagamentoComCartao.class, PagamentoComBoleto.class);
		objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
	}
}
