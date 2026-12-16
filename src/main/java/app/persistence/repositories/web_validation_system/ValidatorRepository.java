package app.persistence.repositories.web_validation_system;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import app.persistence.entities.web_validation_system.Validator;
import lib.persistence.repositories.BaseRepository;

@Repository
public class ValidatorRepository extends BaseRepository<Validator> {

	@Value("${spring.application.name}")
    private String appName;
	
	public ArrayList<Validator> findAll() {
		
		String dataQuery = "SELECT    validator " +
		           			"FROM     Validator validator " +
	           				"WHERE    validator.webService.name = :appNameParam " + 
           					"ORDER BY validator.id ASC";

		ArrayList<Validator> entities = (ArrayList<Validator>) entityManager.createQuery(dataQuery, Validator.class)
																			.setParameter("appNameParam", appName)
																			.getResultList();				
		return entities;
	}
	
}
