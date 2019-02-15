package controller;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.objects.GameObject;
import view.Selection;
import view.objects.ViewObject;

/**
 * this class is package protected.
 * 
 *the images tobe drawn in the view are retrieved from model object id's in the following way:
 *the model object are identified by and id with the following form: (Terrain/Pg),(specific Pg/Terrain class name);
 *the selection type is idientified by its enum name and by the enum toString;
 *resources to draw are contained in the sprites folder wich contains:
 *-a pg folder
 *-a terrain folder
 *-a selection folder
 *in each of them there are images nambed after the class they represent whit the following form: ClassName -> class_name
 */
final class ModelToViewConverter {

    private ModelToViewConverter() {
    }

    static ViewObject.Id modelIdToViewId(final GameObject.Id from) {
        String result = getSpacedFromCamelCase(from.get().replace(",", System.getProperty("file.separator")));
        return new ViewObject.Id(result);
    }

    static ViewObject.Id modelSelectionToViewId(final Selection from) {
        return new ViewObject.Id(from.getClass().getSimpleName().toLowerCase() + System.getProperty("file.separator") + from.toString().toLowerCase() + "_selection");
    }
    
    //static String modelObjectToDescription(GameObject);

    /**
     * @param camelCase CamelCase
     * @return camel_case
     */
    static String getSpacedFromCamelCase(final String camelCase) {
        String[] str = camelCase.split("(?<=\\p{Lower}\\p{Upper})");
        str[1] = str[0].charAt((str[0].length() - 1)) + str[1];
        str[0] = str[0].substring(0, str[0].length() - 1);
        return Stream.of(str).collect(Collectors.joining("_")).toLowerCase();
    }
}
