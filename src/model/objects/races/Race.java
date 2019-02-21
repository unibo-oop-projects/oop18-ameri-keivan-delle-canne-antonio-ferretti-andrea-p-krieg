package model.objects.races;

import model.objects.unit.Unit;

/**
 * interfaccia delle razze. ogni razza ha un nome e può:
 * - creare le proprie particolari unità
 * - ha dei propri boost delle risorse in base a quanto è potenziato lo skill tree ( VERRA' IMPLEMENTATO QUANDO AVREMO LE RISORSE )
 * 
 * 
 * @author ameri
 *
 */

public interface Race {

	/**
	 * get the race's name.
	 * 
	 * @return race's name.
	 */
	String getRaceName();
	
	/** VEDI SE SERVE !!! comunque la tribù vuole nel costruttore un proprietario per
		poi creare unità. non so se serve tornare il proprietario.
	 * ritorna il giocatore che ha scelto questa tribù.
	 * 
	 * @return il giocatore;
	 */
	//Player getPlayer();
	
	/**
	 * crea un unità di un dato livello. bisogna tenere conto che i livelli si sbloccano dallo skill tree.
	 * 
	 * @param level con livello si intende il livello di sblocco nello skill tree. ogni razza ha unità con caratteristiche uniche
	 * 
	 * @return ritorna l'unità
	 */
	Unit createUnit(int level);	
	
}
