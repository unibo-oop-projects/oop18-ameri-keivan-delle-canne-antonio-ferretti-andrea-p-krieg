package controller;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfoList;
import io.github.classgraph.ScanResult;
import model.objects.GameObject;
import model.objects.structures.Structure;
import model.objects.terrains.Terrain;
import model.objects.unit.Unit;
import model.selection.Selection;

/**
 * This class is package protected.
 * 
 * The images to be drawn in the view are retrieved from model object ID's in
 * the following way: the model objects are identified by an ID with the
 * following form: (Terrain/Pg),(specific Pg/Terrain class name); the selection
 * type is identified by its enum name and by the enum toString; resources to
 * draw are contained in the sprites folder which contains: -a pg folder; -a
 * terrain folder; -a selection folder. In each of them there are images named
 * after the class they represent whit the following form: ClassName ->
 * class_name
 */
final class ModelToViewConverter {

    // info about the directory containing the sprites and the sprites file
    // extension
    private static final String SPRITES_PATH = "sprites" + System.getProperty("file.separator");
    private static final String SPRITES_EXTENSION = ".png";
    private static final String MENU_PATH = "menu" + System.getProperty("file.separator");
    private static final String MAIN_MENU_PATH = MENU_PATH + "main" + System.getProperty("file.separator");
    private static final String SELECTION_PATH = "selection" + System.getProperty("file.separator");
    private static final int GAME_OBJECT_INTERFACE_POSITION = 0;

    private ModelToViewConverter() {
    }

    static String modelMainMenuToViewId(final String name, final String extension) {
        final StringBuilder result = new StringBuilder(MAIN_MENU_PATH);
        result.append(getSpacedFromCamelCase(name));
        result.append(extension);
        return result.toString();
    }

    // AMERI: resa estendibile e funzionante per ogni game object. Problema con
    // classi come Unit che estendono e non implementano interfaccie direttamente
    static String modelObjectToViewId(final GameObject from) {
        final StringBuilder result = new StringBuilder(SPRITES_PATH);
        if (from.getOwner().isPresent()) {
            result.append(getSpacedFromCamelCase(from.getOwner().get().getRace().getClass().getSimpleName()));
        } else if (from instanceof Terrain) {
            result.append("terrain");
        } else {
            result.append("neutral");
        }
        result.append(System.getProperty("file.separator"));

        if (from instanceof Unit) {
            result.append(getSpacedFromCamelCase(Unit.class.getSimpleName()));
            result.append(System.getProperty("file.separator"));
        } else if (from instanceof Structure) {
            result.append(getSpacedFromCamelCase(Structure.class.getSimpleName()));
            result.append(System.getProperty("file.separator"));
        }

//        else {
//            result.append(getSpacedFromCamelCase(
//                    from.getClass().getInterfaces()[GAME_OBJECT_INTERFACE_POSITION].getSimpleName()));
//        }
        result.append(getSpacedFromCamelCase(from.getClass().getSimpleName()));
        result.append(SPRITES_EXTENSION);

        return result.toString();
    }

    static String modelSelectionToViewId(final Selection from) {
        final StringBuilder result = new StringBuilder(SPRITES_PATH);
        result.append(SELECTION_PATH);
        result.append(from.getId());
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
