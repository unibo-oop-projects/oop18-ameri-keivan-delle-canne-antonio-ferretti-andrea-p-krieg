package model.player;

/**
 * skill tree iniziale.
 * da aggiungere poi:
 * - boost risorse.
 * - potenziamento difesa.
 */
public interface SkillTree {

    /**
     * se posso aumentare il livello delle possibili unità, allora il bottone diventerà abilitato.
     * @param gold oro per l'upergrade
     * @param wood legna per l'upergrade
     * @return se si può
     */
    boolean canIncreaseUnitLevel(int gold, int wood);

    /**
     * aumento il livello delle unità. devorò scalare poi l'oro e la legna al giocatore.
     */
    void increaseUnitLevel();
}
