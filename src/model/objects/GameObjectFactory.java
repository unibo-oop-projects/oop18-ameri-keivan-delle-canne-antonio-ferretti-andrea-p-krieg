package model.objects;

import javax.annotation.processing.SupportedOptions;

/**
 *used for testing, won't exist in the future
 */
public interface GameObjectFactory {

	Pg generatePg();

	Terrain generateTerrain();
}
