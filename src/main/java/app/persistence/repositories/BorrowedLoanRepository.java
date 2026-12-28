package app.persistence.repositories;

import java.util.ArrayList;

import javax.persistence.Tuple;

import org.springframework.stereotype.Repository;

import app.persistence.entities.BorrowedLoan;
import lib.persistence.repositories.BaseRepository;

@Repository
public class BorrowedLoanRepository extends BaseRepository<BorrowedLoan> {

	public ArrayList<Tuple> findTheLast5BorrowedLoansThatBelongsToCustomerOf(int customerId) {
		
		String idParam = "idParam";
		
		String dataQuery = "SELECT   borrowedLoan.id, borrowedLoan.amount, borrowedLoan.borrowingDate, borrowedLoan.loan.type " +
				           "FROM     BorrowedLoan borrowedLoan " +
				           "WHERE    borrowedLoan.borrower.id = :" + idParam + " " +
				           "ORDER BY borrowedLoan.id ASC";
		
		ArrayList<Tuple> rawData = (ArrayList<Tuple>) entityManager.createQuery(dataQuery, Tuple.class)
																	.setParameter(idParam, customerId)
																	.setMaxResults(5)
																	.getResultList();		
		return rawData;
	}

}
