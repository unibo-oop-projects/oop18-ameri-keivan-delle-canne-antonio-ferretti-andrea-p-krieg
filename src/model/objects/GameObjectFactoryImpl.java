package model.objects;

/**
 *used for testing, won't exist in the future
 */
public class GameObjectFactoryImpl implements GameObjectFactory {

	@Override
	public Pg generatePg() {
		//there will be a switch or something like that that generates a different pg in function of the id
		return new BasicPg();
	}

	@Override
	public Terrain generateTerrain() {
		//there will be a switch or something like that that generates a different terrain in function of the id
		return new BasicTerrain();
	}

}
