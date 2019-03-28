package util;

public class CoordinatesImpl implements Coordinates {
	

	private final int x;
	private final int y;
	
	public CoordinatesImpl(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	/**{@inheritDoc}**/@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + x;
		result = prime * result + y;
		return result;
	}

	/**{@inheritDoc}**/@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CoordinatesImpl other = (CoordinatesImpl) obj;
		if (x != other.x)
			return false;
		if (y != other.y)
			return false;
		return true;
	}

	/**{@inheritDoc}**/@Override
	public String toString() {
		return "CoordinatesImpl [x=" + x + ", y=" + y + "]";
	}
	
}
