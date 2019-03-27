package model.player;

import java.util.List;
import java.util.Map;

import model.objects.unit.Unit;
import model.resources.Resource;

/**
 * skill tree iniziale. da aggiungere poi: - boost risorse. - potenziamento
 * difesa.
 */
public interface SkillTree {

    List<SkillTreeAttribute> getAttributes();
    
//    /**
//     * se posso aumentare il livello delle possibili unità, allora il bottone
//     * diventerà abilitato.
//     * 
//     * @param gold oro per l'upergrade
//     * @param wood legna per l'upergrade
//     * @return se si può
//     */
//    boolean canIncreaseUnitLevel(Map<Resource, Integer> boostMap);
//
//    /**
//     * aumento il livello delle unità. devorò scalare poi l'oro e la legna al
//     * giocatore.
//     */
//    void increaseUnitLevel();
//
//    /**
//     * 
//     * @return le unità creabili in base al livello dello skill tree.
//     */
//    List<Unit> getPossibleUnit();
//
//    boolean canIncreaseCapitalPopBoost(Map<Resource, Integer> boostMap);
//
//    //va sommato alla popolazione della capitale.
//    void increaseCapitalPopulation();
//
//    double getCapitalPopBoost();
//    
////    boolean canIncreaseCapitalDefBoost(Map<Resource, Integer> boostMap);
////
////    //va moltiplicato ai danni subiti dell'unità che si trova sopra alla capitale
////    void increaseCapitalDefense();
////
////    double getCapitalPopDefense();
}
