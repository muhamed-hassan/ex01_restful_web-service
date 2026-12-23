package app.infrastructure.configurations.web_validators;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import app.domain.web_validators.ValidatorService;
import app.persistence.entities.web_validators.ValidationRule;
import app.persistence.entities.web_validators.Validator;

@Configuration
public class ValidatorsLoader {
	
	@Autowired
	private ValidatorService validatorService;
	
	@Bean
	public ValidatorsSettings validatorsSettings() {
		
		ArrayList<Validator> validators = validatorService.getAllValidators();		
		ArrayList<ValidationRule> validationRules = validatorService.getAllValidationRules();
		
		LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> transformedValidators = 
				new LinkedHashMap<String, LinkedHashMap<String, ValidationRule>>();
		
		for (int cursorOverValidators = 0; cursorOverValidators < validators.size(); cursorOverValidators++) {
			
			String validatorName = validators.get(cursorOverValidators).getName();
			LinkedHashMap<String, ValidationRule> collectedValidationRulesPerValidator = 
					new LinkedHashMap<String, ValidationRule>();
			
			for (int cursorOverValidationRules = 0; cursorOverValidationRules < validationRules.size(); cursorOverValidationRules++) {
				
				String fieldName = validationRules.get(cursorOverValidationRules).getFieldName();
				ValidationRule validationRule = validationRules.get(cursorOverValidationRules);
				collectedValidationRulesPerValidator.put(fieldName, validationRule);
			}
			
			transformedValidators.put(validatorName, collectedValidationRulesPerValidator);
		}
		
		ValidatorsSettings validatorsSettings = new ValidatorsSettings();
		validatorsSettings.setValidationRulesOfValidators(transformedValidators);		
		return validatorsSettings;
	}

}
