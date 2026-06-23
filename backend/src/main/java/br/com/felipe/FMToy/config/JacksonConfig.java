package br.com.felipe.FMToy.config;

import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.SerializationFeature;

import br.com.felipe.FMToy.entities.PagamentoComBoleto;
import br.com.felipe.FMToy.entities.PagamentoComCartao;

@Configuration
public class JacksonConfig {

	@Bean
	Jackson2ObjectMapperBuilderCustomizer jacksonCustomizer() {
		return builder -> builder
				.featuresToDisable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
				.postConfigurer(objectMapper -> {
					objectMapper.registerSubtypes(PagamentoComCartao.class);
					objectMapper.registerSubtypes(PagamentoComBoleto.class);
				});
	}
}
