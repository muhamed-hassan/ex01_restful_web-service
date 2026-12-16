package app.domain.web_validation_system;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.entities.web_validation_system.ValidationRule;
import app.persistence.entities.web_validation_system.Validator;
import app.persistence.repositories.web_validation_system.ValidationRuleRepository;
import app.persistence.repositories.web_validation_system.ValidatorRepository;

@Service
public class ValidatorService {
	
	@Autowired
	private ValidatorRepository validatorRepository;
	
	@Autowired
	private ValidationRuleRepository validationRuleRepository;
	
	public ArrayList<Validator> getAllValidators() {
		
		ArrayList<Validator> validators = validatorRepository.findAll();
		return validators;
	}
	
	public ArrayList<ValidationRule> getAllValidationRules() {
		
		ArrayList<ValidationRule> validationRules = validationRuleRepository.findAll();
		return validationRules;
	}

}
