package view.map;

import java.util.Optional;

import javafx.scene.Parent;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import view.objects.ImageFactory;

/**
 * package protected.
 */
class CaseBuilderImpl implements CaseBuilder {
    private static final int BACKGROUND_SIZE = 50; // to change if resizable
    private static final int BOTTOM_SIZE = 45; // to change if resizable
    private static final int TOP_SIZE = 40; // to change if resizable
    private static final int BORDER_SIZE = 50; // to change if resizable
    // add scaling

    private final Image background;
    private Optional<String> topLayerPath;
    private Optional<String> bottomLayerPath;
    private Optional<String> borderPath;
    private boolean built;
    private final ImageFactory imageFactory;

    public CaseBuilderImpl(Image backgroung, ImageFactory imageFactory) {
        this.bottomLayerPath = Optional.empty();
        this.topLayerPath = Optional.empty();
        this.borderPath = Optional.empty();
        this.background = backgroung;
        this.imageFactory = imageFactory;
    }

    @Override
    public Parent get() {
        if (this.built) {
            throw new IllegalStateException();
        }
        this.built = true;
        StackPane result = new StackPane();

        ImageView background = new ImageView(this.background);
        setTopElementDimensions(background);
        result.getChildren().add(background);

        if (this.bottomLayerPath.isPresent()) {
            ImageView bottom = new ImageView(imageFactory.getImageFromRelativePath(this.bottomLayerPath.get()));
            setBottomElementDimensions(bottom);
            result.getChildren().add(bottom);
        }

        if (this.topLayerPath.isPresent()) {
            ImageView top = new ImageView(imageFactory.getImageFromRelativePath(this.topLayerPath.get()));
            setTopElementDimensions(top);
            result.getChildren().add(top);
        }

        if (this.borderPath.isPresent()) {
            ImageView border = new ImageView(imageFactory.getImageFromRelativePath(this.borderPath.get()));
            setTopElementDimensions(border);
            result.getChildren().add(border);
        }
        return result;
    }

    // ------no in the future
    private void setBorderElementDimensions(final ImageView image) {
        image.setFitHeight(BORDER_SIZE);
        image.setFitWidth(BORDER_SIZE);
    }

    private void setTopElementDimensions(final ImageView image) {
        image.setFitHeight(TOP_SIZE);
        image.setFitWidth(TOP_SIZE);
    }

    private void setBottomElementDimensions(final ImageView image) {
        image.setFitHeight(BOTTOM_SIZE);
        image.setFitWidth(BOTTOM_SIZE);
    }

    private void setBackgroungElementDimensions(final ImageView image) {
        image.setFitHeight(BACKGROUND_SIZE);
        image.setFitWidth(BACKGROUND_SIZE);
    }
    // ----------

    @Override
    public CaseBuilder setTopLayer(final String topLayerPath) {
        this.topLayerPath = Optional.of(topLayerPath);
        return this;
    }

    @Override
    public CaseBuilder setBorder(final String border) {
        this.borderPath = Optional.of(border);
        return this;
    }

    @Override
    public CaseBuilder setBottomLayer(final String bottom) {
        this.bottomLayerPath = Optional.of(bottom);
        return this;
    }

}
