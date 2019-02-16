package model.objects;

import java.util.Optional;

public class BasicTerrain extends AbstractTerrain {
		
	public BasicTerrain() {
	}

    @Override
    public Optional<Integer> getResourceQuantity() {
        return Optional.empty();
    }
}
