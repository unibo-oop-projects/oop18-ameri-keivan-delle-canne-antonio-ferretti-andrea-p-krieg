package model.objects;

public class BasicTerrain implements Terrain {
	
	private static final GameObject.Id id = new Id("empty_case");
	
	public BasicTerrain() {
	}

	@Override
	public Id getId() {
		return id;
	}

}
