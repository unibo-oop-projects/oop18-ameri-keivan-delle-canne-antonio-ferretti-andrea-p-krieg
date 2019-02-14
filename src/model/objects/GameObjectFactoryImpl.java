package model.objects;

public class GameObjectFactoryImpl implements GameObjectFactory {

	@Override
	public Pg generatePg(GameObject.Id id) {
		//there will be a switch or something like that that generates a different pg in function of the id
		return new BasicPg();
	}

	@Override
	public Terrain generateTerrain(GameObject.Id id) {
		//there will be a switch or something like that that generates a different terrain in function of the id
		return new BasicTerrain();
	}

}
