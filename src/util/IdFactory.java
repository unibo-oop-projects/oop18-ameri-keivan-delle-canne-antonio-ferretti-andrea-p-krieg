package util;

public interface IdFactory<X> {
	public Id<X> idFromString(String id);
}
