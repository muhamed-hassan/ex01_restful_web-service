package app.infrastructure.configurations.web_validation_system;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import app.persistence.entities.web_validation_system.ValidationRule;
import app.persistence.entities.web_validation_system.Validator;
import app.persistence.repositories.web_validation_system.ValidationRuleRepository;
import app.persistence.repositories.web_validation_system.ValidatorRepository;

@Configuration
public class WebValidatorsLoader {
	
	@Autowired
	private ValidatorRepository validatorRepository;
	
	@Autowired
	private ValidationRuleRepository validationRuleRepository;
	
	@Bean
	public WebValidatorsSettings webValidatorsSettings() {
		
		ArrayList<Validator> loadedValidators = validatorRepository.findAll();		
		ArrayList<ValidationRule> loadedValidationRules = validationRuleRepository.findAll();
		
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
