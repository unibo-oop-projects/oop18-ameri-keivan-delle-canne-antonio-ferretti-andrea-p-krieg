package model.objects.structures;

import model.Cost;

/**
 * Capital interface. Differenze dalla capitale rispetto alla città: - la
 * capitale non può cambiare proprietario ( Da Gestire questo fatto ) - le unità
 * che si trovano nella stessa casella della capitale, se attaccate subiranno
 * meno danni. - se un gicoatore perde la propria capitale, in automatico ha
 * perso la partita.
 * 
 * VERIFCA SE VA BENE CHE SIA QUI CHE IN CAPITAL IMPL ESTENDO CITY E CITYIMPL
 */
public interface Capital extends City {

    /**
     * 
     * @return boost the percentage reduction of the damage;
     */
    double getEnemyAttackReduction();

    Cost getUnlockCost();

    String getUnlockCostToString();

}
