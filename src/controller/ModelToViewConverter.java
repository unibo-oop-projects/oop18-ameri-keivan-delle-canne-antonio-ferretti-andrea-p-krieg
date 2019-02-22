package controller;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.Selection;
import model.objects.GameObject;
import model.objects.unit.Unit;
import model.objects.Terrain;

/**
 * This class is package protected.
 * 
 * The images to be drawn in the view are retrieved from model object ID's in the
 * following way: the model objects are identified by an ID with the following
 * form: (Terrain/Pg),(specific Pg/Terrain class name); the selection type is
 * identified by its enum name and by the enum toString; resources to draw are
 * contained in the sprites folder which contains: 
 *  -a pg folder;
 *  -a terrain folder;
 *  -a selection folder. 
 * In each of them there are images named after the class
 * they represent whit the following form: ClassName -> class_name
 */
final class ModelToViewConverter {

    // info about the directory containing the sprites and the sprites file
    // extension
    private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
    private static final String SPRITES_EXTENSION = ".png";
    private static final String MENU_PATH = "menu";

    private ModelToViewConverter() {
    }
    
    static String modelMenuToViewId(final String name) {
        StringBuilder result = new StringBuilder(MENU_PATH);
        result.append(name.toLowerCase());
        result.append(SPRITES_EXTENSION);
        return result.toString();
    }

    static String modelObjectToViewId(final GameObject from) {
        StringBuilder result = new StringBuilder(SPRITES_PATH);
        if (from.getOwner().isPresent()) {
            result.append(getSpacedFromCamelCase(from.getOwner().get().getTribe().getClass().getSimpleName()));
            result.append(System.getProperty("file.separator"));
        }
        if (from instanceof Terrain) {
            result.append(getSpacedFromCamelCase(Terrain.class.getSimpleName()));
        } else {
            result.append(getSpacedFromCamelCase(Unit.class.getSimpleName()));
        }
        result.append(System.getProperty("file.separator"));
        result.append(getSpacedFromCamelCase(from.getClass().getSimpleName()));
        result.append(SPRITES_EXTENSION);
        return result.toString();
    }

    static String modelSelectionToViewId(final Selection from) {
        StringBuilder result = new StringBuilder(SPRITES_PATH);
        result.append(from.getClass().getSimpleName().toLowerCase());
        result.append(System.getProperty("file.separator"));
        result.append(from.toString().toLowerCase());
        result.append("_selection");
        result.append(SPRITES_EXTENSION);
        return result.toString();
    }

    // static String modelObjectToDescription(GameObject);

    /**
     * @param camelCase CamelCase
     * @return camel_case
     */
    static String getSpacedFromCamelCase(final String camelCase) {
        return Stream.of(camelCase.split("(?=\\p{Upper})")).collect(Collectors.joining("_")).toLowerCase();
    }
}
