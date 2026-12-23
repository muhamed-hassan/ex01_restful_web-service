package app.infrastructure.configurations.web_validators;

import java.util.LinkedHashMap;

import app.persistence.entities.web_validators.ValidationRule;

public class WebValidatorsSettings {
	
	private LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> validationRulesOfValidators;

	public LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> getValidationRulesOfValidators() {
		return validationRulesOfValidators;
	}

	public void setValidationRulesOfValidators(
			LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> validationRulesOfValidators) {
		this.validationRulesOfValidators = validationRulesOfValidators;
	}
	
}
