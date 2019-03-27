package model.player;

import java.util.Map;
import java.util.Optional;

import model.resources.Resource;

/**
 * interfaccia dei vari attributi incrementabili dello skilltree.
 *
 */
public interface SkillTreeAttribute {

    String getAttributeName();
    
    int getValue(); //double per le risorse

    void upgrade();

    Optional<Map<Resource, Integer>> getCost();
    
    //POSSO FARE UNA CLASSE Costo CON METODI getCost E costToString VISTO CHE NON LO USO SOLO QUI
    String getCostToString();
}
