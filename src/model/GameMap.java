package model;

import java.util.Optional;

import model.objects.GameObject;
import model.objects.Pg;
import model.objects.Terrain;
import util.Coordinates;
import view.Selection;

//TODO add remaining methods, implementation with graph, elements have to be accessible from cords
//in mappa c'è mappa con cords, grafo calcolato quando movimento, si aggiungono al grafo solo caselle valide per movimento(inteso come è adesso(in range del movimento), nodi raggiungibili sono movimento effettivo

public interface GameMap {
    
    Optional<Pg> getPg();

    Terrain getTerrain(Coordinates cords);

    public int getMapSize();
}
