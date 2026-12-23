package app.web.controllers.transformers;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;

import app.web.controllers.models.PageModel;
import lib.persistence.entities.Page;

/**
 * @param <E> stands for used entity type
 * @param <M> stands for used read-model type
 */
public abstract class WebTransformer<E, M> {
	
	@Autowired
	private SimpleDateFormat simpleDateFormat;
	
	public <CM> E toEntity(CM createModel) {
		
		E entity = null;
		try {
		
			entity = getClassOfUsedEntity().getDeclaredConstructor().newInstance();
			
		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| NoSuchMethodException | SecurityException e) {}
		
		return entity;
	}
	
	// assume both objects has no depth more than one simple field at most
	public M toModel(E entity) {
		
		M model = null;
		try {
			
			model = getClassOfUsedModel().getDeclaredConstructor().newInstance();

			Field[] fieldsOfEntityUnderTransformation = entity.getClass().getDeclaredFields();
			for (int cursor = 0; cursor < fieldsOfEntityUnderTransformation.length; cursor++) {

				Field sourceField = fieldsOfEntityUnderTransformation[cursor];
				sourceField.setAccessible(true); 
				Object sourceValue = sourceField.get(entity);
				
				Field destinationField = getClassOfUsedModel().getDeclaredField(sourceField.getName());
				destinationField.setAccessible(true);
				destinationField.set(model, sourceValue);
			}

		} catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
				| NoSuchMethodException | SecurityException | NoSuchFieldException e) {}
		
		return model;
	}
	
	/**
	 * - assume both objects has no depth more than one simple field at most.
	 * - works with small data amount like the used data in drop-down-menus. 
	 */
	public ArrayList<M> toModels(ArrayList<E> entities) {
		
		ArrayList<M> models = new ArrayList<M>();
		
		for (int cursor = 0; cursor < entities.size(); cursor++) {
			
			M currentModel = toModel(entities.get(cursor));
			
			models.add(currentModel);			
		}
		
		return models;
	}
		
	/**
	 * - assume both objects has no depth more than one simple field at most.
	 * - used to paginate over large data volumes. 
	 */
	public PageModel<M> toModels(Page<E> pageOfEntities) {
		
		ArrayList<E> entities = pageOfEntities.getData();
		ArrayList<M> models = new ArrayList<M>();
		
		for (int cursor = 0; cursor < entities.size(); cursor++) {
			
			M currentModel = toModel(entities.get(cursor));
			
			models.add(currentModel);			
		}
		
		PageModel<M> pageModel = new PageModel<M>();
		pageModel.setData(models);
		pageModel.setFirstPage(pageOfEntities.isFirstPage());
		pageModel.setLastPage(pageOfEntities.isLastPage());		
		return pageModel;
	}

	protected Date toDate(String textualValueOfDate) {
		
		Date date = null;
		try {
			
			date = simpleDateFormat.parse(textualValueOfDate);
			
		} catch (ParseException e) {}
		
		return date;
	}	
	
	protected String toTextualValue(Date date) {
	
		String textualValue = simpleDateFormat.format(date);
		return textualValue;
	}
	
	private Class<E> getClassOfUsedEntity() {
		
		return (Class<E>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
	}

	private Class<M> getClassOfUsedModel() {
		
		return (Class<M>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[1];
	}

}
