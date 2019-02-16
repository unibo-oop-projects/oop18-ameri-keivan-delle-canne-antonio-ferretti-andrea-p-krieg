package view;

import java.util.Optional;


/**
 * modificare attuale implementazione usando stack, meglio pattern decorator o
 * builder.
 */
public interface Case {

    /**
     * 
     * @return the path of the top layer's texture
     */
    Optional<String> getTopLayer();

    /**
     * 
     * @return the path of the bottom layer's texture
     */
    String getBottomLayer();

    /**
     * 
     * @return the path of the border texture, it changes depending on the selection
     */
    Optional<String> getBorder();
}
