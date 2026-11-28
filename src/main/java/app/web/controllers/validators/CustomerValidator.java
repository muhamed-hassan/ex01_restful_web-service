package app.web.controllers.validators;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.infrastructure.configurations.WebValidatorsSettings;
import app.persistence.entities.NumericValidationRule;
import app.persistence.entities.NumericValidationRule.ComparisonOperator;
import app.persistence.entities.TextualValidationRule;
import app.persistence.entities.ValidationRule;
import app.web.controllers.error_handler.WebValidationException;
import app.web.controllers.models.CustomerCreateModel;
import app.web.controllers.models.CustomerUpdateModel;
import app.web.controllers.models.NewBankCardCreateModel;
import app.web.controllers.models.NewLoanCreateModel;
import app.web.controllers.models.NewTransactionCreateModel;

@Component
public class CustomerValidator {
	
	@Autowired
	private WebValidatorsSettings webValidatorsSettings;
	
	private LinkedHashMap<String, ValidationRule> validationRules;
	
	@PostConstruct
	public void initValidationRules() {
		
		LinkedHashMap<String, LinkedHashMap<String, ValidationRule>> validationRulesOfValidators = 
				webValidatorsSettings.getValidationRulesOfValidators();
		
		validationRules = validationRulesOfValidators.get(this.getClass().getSimpleName());
	}
	
	public void validateCustomerCreateModel(CustomerCreateModel customerCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(customerCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateNewBankCardCreateModel(NewBankCardCreateModel newBankCardCreateModel) {

		LinkedHashMap<String, String> errors = initializeModelValidation(newBankCardCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateNewLoanCreateModel(NewLoanCreateModel newLoanCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(newLoanCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateNewTransactionCreateModel(NewTransactionCreateModel newTransactionCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(newTransactionCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateCustomerUpdateModel(CustomerUpdateModel customerUpdateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(customerUpdateModel);
		
		finalizeValidation(errors);
	}
	
	/* *************************************************************************************************** */
	
	private boolean doesItHasAnEmptyValue(String textualValue) {
		
		return textualValue == null || textualValue.isEmpty();
	}
	
	private String getErrMsgIfAny(String textualValue, String requiredMessage, String validationRegex, String validationMessage) {
		
		String errorMessage = null;
		if (doesItHasAnEmptyValue(textualValue)) {			
			errorMessage = requiredMessage;			
		} else {			
			textualValue = textualValue.trim();
			if (!textualValue.matches(validationRegex)) {
				errorMessage = validationMessage;
			}			
		}
		
		return errorMessage;
	}
	
	private boolean isNumericValueValid(float fieldValue, String validationComparisonOperator, float validationThresholdValue) {
		
		boolean validationResult = false;
		
		if (ComparisonOperator.EQ.getOperator().equals(validationComparisonOperator)) {
		
			validationResult = fieldValue == validationThresholdValue;
			
		} else if (ComparisonOperator.NE.getOperator().equals(validationComparisonOperator)) {
			
			validationResult = fieldValue != validationThresholdValue;
			
		} else if (ComparisonOperator.GE.getOperator().equals(validationComparisonOperator)) {
			
			validationResult = fieldValue >= validationThresholdValue;
			
		} else if (ComparisonOperator.LE.getOperator().equals(validationComparisonOperator)) {
			
			validationResult = fieldValue <= validationThresholdValue;
			
		} else if (ComparisonOperator.GT.getOperator().equals(validationComparisonOperator)) {
			
			validationResult = fieldValue > validationThresholdValue;
			
		} else if (ComparisonOperator.LT.getOperator().equals(validationComparisonOperator)) {
			
			validationResult = fieldValue < validationThresholdValue;
			
		}
					
		return validationResult;
	}
	
	private <M> LinkedHashMap<String, String> initializeModelValidation(M model) {
		
		LinkedHashMap<String, String> errors = new LinkedHashMap<String, String>(0);
		
		try {

			Method[] functionsOfTheModel = model.getClass().getMethods();
			for (int cursor = 0; cursor < functionsOfTheModel.length; cursor++) {

				Method function = functionsOfTheModel[cursor];
				String functionName = function.getName();
				if (functionName.startsWith("get") && function.getDeclaringClass() != Object.class) {

					String fieldName = functionName.substring(3);
					fieldName = Character.toLowerCase(fieldName.charAt(0)) + fieldName.substring(1);
					Object retrievedValue = functionsOfTheModel[cursor].invoke(model);
					
					ValidationRule validationRule = validationRules.get(fieldName);
					
					if (validationRule instanceof TextualValidationRule) {
						
						TextualValidationRule textualValidationRule = (TextualValidationRule) validationRule;
						String errMsg = getErrMsgIfAny((String) retrievedValue, textualValidationRule.getRequiredMessage(),
								 						textualValidationRule.getValidationRegexPattern(), textualValidationRule.getValidationMessage()); 
						if (errMsg != null) {
							errors.put(fieldName, errMsg);
						}
						
					} else if (validationRule instanceof NumericValidationRule) {
						
						NumericValidationRule numericValidationRule = (NumericValidationRule) validationRule;
						
						boolean validationResult = isNumericValueValid((float) retrievedValue, numericValidationRule.getValidationComparisonOperator(), 
																		numericValidationRule.getValidationThresholdValue());
						if (validationResult) {
							errors.put(fieldName, numericValidationRule.getValidationMessage());
						}
						
					}
				}
			}

		} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException e) {}
		
		return errors;
	}
	
	private void finalizeValidation(LinkedHashMap<String, String> errors) {
		
		if (!errors.isEmpty()) {			
			WebValidationException webValidationException = new WebValidationException();
			webValidationException.setErrors(errors);
			throw webValidationException;
		}
	}
	
}
