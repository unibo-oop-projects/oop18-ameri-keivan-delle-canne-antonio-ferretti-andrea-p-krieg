package model.resources;

/**
 * Every Resource that consists of a name.
 */
public class AbstractResource implements Resource {

    private final String name;

    /**
     * @param name the name of the Resource
     */
    public AbstractResource(final String name) {
        this.name = name;
    }

    /**{@inheritDoc}**/@Override
    public String getName() {
        return this.name;
    }

    /**{@inheritDoc}**/@Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    /**{@inheritDoc}**/@Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        AbstractResource other = (AbstractResource) obj;
        if (name == null) {
            if (other.name != null) {
                return false;
            }
        } else if (!name.equals(other.name)) {
            return false;
        }
        return true;
    }

}
