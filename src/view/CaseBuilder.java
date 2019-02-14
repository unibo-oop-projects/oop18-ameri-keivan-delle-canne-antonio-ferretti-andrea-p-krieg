package view;

import view.objects.ViewObject;
import view.objects.ViewObject.Id;

public interface CaseBuilder {
	
	/**
	 * builds the case
	 */
	Case build();
	
	/**
	 * can only be called once
	 */
	void setTopLayer(ViewObject.Id id);
	
	/**
	 * can only be called once
	 */
	void setBorder(ViewObject.Id id);
	
}
