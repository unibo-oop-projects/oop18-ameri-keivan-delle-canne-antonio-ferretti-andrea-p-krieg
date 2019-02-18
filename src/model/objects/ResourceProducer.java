package model.objects;

import model.Resource;

public interface ResourceProducer extends Structure {
    /**
     * @return the quantity produced
     */
    int getQuantity();

    /**
     * @return the resource produced
     */
    Resource getResource();

}
