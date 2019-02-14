package controller;

import model.objects.GameObject;
import view.Selection;
import view.objects.ViewObject;

//package protected
interface ModelToViewConverter {
	public static ViewObject.Id modelIdToViewId(GameObject.Id from) {
		return new ViewObject.Id(from.get());
	}
	public static ViewObject.Id modelSelectionToViewId(Selection from) {
		return new ViewObject.Id(from.toString().toLowerCase() + "_selection");
	}
}
