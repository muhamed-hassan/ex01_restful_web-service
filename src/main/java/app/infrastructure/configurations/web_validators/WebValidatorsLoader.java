package app.infrastructure.configurations.web_validators;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import app.domain.web_validators.WebValidatorService;
import app.persistence.entities.web_validators.ValidationRule;
import app.persistence.entities.web_validators.Validator;

@Configuration
public class WebValidatorsLoader {
	
	@Autowired
	private WebValidatorService webValidatorService;
	
	@Bean
	public WebValidatorsSettings webValidatorsSettings() {
		
		ArrayList<Validator> loadedValidators = webValidatorService.getAllValidators();		
		ArrayList<ValidationRule> loadedValidationRules = webValidatorService.getAllValidationRules();
		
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
