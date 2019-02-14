package view.objects;

import javafx.scene.image.Image;
import util.GenericId;

/**
 *interfaccia funzionale, usato per interfacciarsi con controller, tramite l'id vengono identificati gli oggetti da disegnare 
 *può contenerre altre info utili per itnerfacciarsi in futuro es aspect ration, in case cose disegnate con aspect ratio diversi
 *Se no utilizzi, togliere e mettere solo ID
 */
public interface ViewObject {
	public static class Id extends GenericId<String>{
		
		public Id(String id) {
			super(id);
		}
	}
			
	public ViewObject.Id getId();
	
}
