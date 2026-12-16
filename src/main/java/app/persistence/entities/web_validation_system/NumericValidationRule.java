package app.persistence.entities.web_validation_system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Table(name = "numeric_validation_rule")
@Entity
@PrimaryKeyJoinColumn(name = "numeric_validation_rule_id")
public class NumericValidationRule extends ValidationRule {

	@Column(name = "validation_comparison_operator")
	private String validationComparisonOperator;
	
	@Column(name = "validation_threshold_value")
	private float validationThresholdValue;
	
	public enum ComparisonOperator {
		
		EQ("=="), NE("!="), GE(">="), LE("<="), GT(">"), LT("<");
		
		private String operator;
		
		private ComparisonOperator(String operator) {
			this.operator = operator;
		}
		
		public String getOperator() {
			return operator;
		}
		
	}

	public String getValidationComparisonOperator() {
		return validationComparisonOperator;
	}

	public void setValidationComparisonOperator(String validationComparisonOperator) {
		this.validationComparisonOperator = validationComparisonOperator;
	}

	public float getValidationThresholdValue() {
		return validationThresholdValue;
	}

	public void setValidationThresholdValue(float validationThresholdValue) {
		this.validationThresholdValue = validationThresholdValue;
	}
	
}
