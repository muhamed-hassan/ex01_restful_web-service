package app.domain.web_validators;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.persistence.entities.web_validators.ValidationRule;
import app.persistence.entities.web_validators.Validator;
import app.persistence.repositories.web_validators.ValidationRuleRepository;
import app.persistence.repositories.web_validators.ValidatorRepository;

@Service
public class WebValidatorService {
	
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
