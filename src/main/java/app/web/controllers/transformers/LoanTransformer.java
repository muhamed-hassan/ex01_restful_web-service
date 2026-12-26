package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.Loan;
import app.web.controllers.models.administrative.LoanReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class LoanTransformer extends WebTransformer<Loan, LoanReadModel> {

}
