package app.infrastructure.configurations.web_validation_system;

import java.util.LinkedHashMap;

import app.persistence.entities.web_validation_system.ValidationRule;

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
