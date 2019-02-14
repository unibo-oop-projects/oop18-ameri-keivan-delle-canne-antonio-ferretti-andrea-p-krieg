package model;

import java.util.Optional;

import model.objects.Pg;
import model.objects.Terrain;

public interface Cell {
	
	/**
	 * 
	 * @return the terrain on the cell
	 */
	public Terrain getTerrain();
	
	/**
	 * 
	 * @return the pg on the cell if present
	 */
	public Optional<Pg> getPg();
	
	/**
	 * 
	 * @param pg the pg to set in the cell
	 * @throws IllegalStateException if there already is a Pg present
	 */
	public void setPg(Pg pg);
	
	/**
	 * @throws IllegalStateException if no Pg is present
	 */
	public void removePg();
	
	
	
}
