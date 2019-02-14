package view;

import java.util.Optional;

import view.objects.ViewObject;

/**
 *modificare attuale implementazione usando stack, meglio pattern decorator o builder 
 */
public interface Case {

	/**
	 * 
	 * @return the path of the top layer's texture
	 */
	Optional<ViewObject.Id> getTopLayer();
	
	/**
	 * 
	 * @return the path of the bottom layer's texture
	 */
	ViewObject.Id getBottomLayer();

	/**
	 * 
	 * @return the border texture, it changes depending on the selection
	 */
	Optional<ViewObject.Id> getBorder();
}
