package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.IssuedBankCard;
import app.web.controllers.models.customer.IssuedBankCardCreateModel;
import app.web.controllers.models.customer.IssuedBankCardReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class IssuedBankCardTransformer extends WebTransformer<IssuedBankCard, IssuedBankCardReadModel> {

	public IssuedBankCard toEntity(IssuedBankCardCreateModel issuedBankCardCreateModel) {
		
		IssuedBankCard issuedBankCard = super.toEntity(issuedBankCardCreateModel);
		issuedBankCard.setDateOfIssuance(toDate(issuedBankCardCreateModel.getDateOfIssuance()));		
		return issuedBankCard;
	}
	
}
