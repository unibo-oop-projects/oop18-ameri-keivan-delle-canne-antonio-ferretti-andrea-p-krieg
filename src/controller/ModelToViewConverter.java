package controller;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import javafx.util.Pair;
import model.objects.GameObject;
import model.objects.Unit;
import model.objects.Terrain;
import view.Selection;

/**
 * this class is package protected.
 * 
 * the images tobe drawn in the view are retrieved from model object id's in the
 * following way: the model object are identified by and id with the following
 * form: (Terrain/Pg),(specific Pg/Terrain class name); the selection type is
 * idientified by its enum name and by the enum toString; resources to draw are
 * contained in the sprites folder wich contains: -a pg folder -a terrain folder
 * -a selection folder in each of them there are images nambed after the class
 * they represent whit the following form: ClassName -> class_name
 */
final class ModelToViewConverter {

    // info about the directory containing the sprites and the sprites file
    // extension
    private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
    private static final String SPRITES_EXTENSION = ".png";

    private ModelToViewConverter() {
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
