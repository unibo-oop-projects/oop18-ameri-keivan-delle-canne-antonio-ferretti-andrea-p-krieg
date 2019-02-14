package model.objects;

//TODO do something generic to group the common parts of sprite and pg, factory and id ecc
public interface GameObjectFactory {
	/**
	 * 
	 * @param id
	 * @return
	 * @throws IllegalArgumentException if the id isn't a Pg's id
	 */
	Pg generatePg(GameObject.Id id);
	
	/**
	 * 
	 * @param id
	 * @return
	 * @throws IllegalArgumentException if the id isn't a Terrain's id
	 */
	Terrain generateTerrain(GameObject.Id id);
}
