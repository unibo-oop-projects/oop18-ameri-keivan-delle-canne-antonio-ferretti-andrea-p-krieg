package util;

public class GenericId<X> implements Id<X>{
	
	private final X id;
	
	public GenericId(X id) {
		this.id = id;
	}

	@Override
	public X get() {
		return this.id;
	}

}
