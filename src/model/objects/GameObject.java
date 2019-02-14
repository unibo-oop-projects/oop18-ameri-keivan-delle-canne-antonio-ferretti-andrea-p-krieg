package model.objects;

import java.security.GeneralSecurityException;

import util.GenericId;

/**
 *interfaccia funzionale, usato per interfacciarsi con controller, tramite l'id vengono identificati i vari oggetti del gioco
 *può contenerre altre info utili per itnerfacciarsi in futuro
 */
public interface GameObject {
	public class Id extends GenericId<String>{
		
		public Id(String id) {
			super(id);
		}
	}
	
	public GameObject.Id getId();
	
}
