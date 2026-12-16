package app.infrastructure.configurations.web_validation_system;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import app.domain.web_validation_system.ValidatorService;
import app.persistence.entities.web_validation_system.ValidationRule;
import app.persistence.entities.web_validation_system.Validator;

@Configuration
public class WebValidatorsLoader {
	
	@Autowired
	private ValidatorService validatorService;
	
	@Bean
	public WebValidatorsSettings webValidatorsSettings() {
		
		ArrayList<Validator> loadedValidators = validatorService.getAllValidators();		
		ArrayList<ValidationRule> loadedValidationRules = validatorService.getAllValidationRules();
		
		LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> transformedValidators = 
				new LinkedHashMap<String, LinkedHashMap<String, ValidationRule>>();
		
		for (int cursorOverValidators = 0; cursorOverValidators < loadedValidators.size(); cursorOverValidators++) {
			
			String validatorName = loadedValidators.get(cursorOverValidators).getName();
			LinkedHashMap<String, ValidationRule> validationRules = new LinkedHashMap<String, ValidationRule>();
			
			for (int cursorOverValidationRules = 0; cursorOverValidationRules < loadedValidationRules.size(); cursorOverValidationRules++) {
				
				String fieldName = loadedValidationRules.get(cursorOverValidationRules).getFieldName();
				ValidationRule validationRule = loadedValidationRules.get(cursorOverValidationRules);
				validationRules.put(fieldName, validationRule);
			}
			
			transformedValidators.put(validatorName, validationRules);
		}
		
		WebValidatorsSettings webValidatorsSettings = new WebValidatorsSettings();
		webValidatorsSettings.setValidationRulesOfValidators(transformedValidators);		
		return webValidatorsSettings;
	}

}
