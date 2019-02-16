package view.objects;

/**
 * an FXObjectFactory with a cash, usefull when having to retrieve the same file
 * from memory lots of times, here once a file is loaded it's cached until
 * clearCash() isn't called.
 */
public interface ImageFactoryWithCash extends ImageFactory {
    /**
     * clears the cash of the factory.
     */
    void clearCash();
}
