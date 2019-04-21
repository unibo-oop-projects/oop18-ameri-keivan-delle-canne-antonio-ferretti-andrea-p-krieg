package view.map;

import java.util.Optional;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import view.objects.ImageFactory;
//TODO abstract class builder
/**
 * package protected.
 */
class StackPaneCaseBuilder implements CaseBuilder<StackPane> {
    private final Image background;
    private Optional<String> topLayerPath;
    private Optional<String> bottomLayerPath;
    private Optional<String> borderPath;
    private boolean built;
    private final ImageFactory imageFactory;

    StackPaneCaseBuilder(final Image backgroung, final ImageFactory imageFactory) {
        this.bottomLayerPath = Optional.empty();
        this.topLayerPath = Optional.empty();
        this.borderPath = Optional.empty();
        this.background = backgroung;
        this.imageFactory = imageFactory;
    }

    /** {@inheritDoc} **/
    @Override
    public StackPane build() {
        if (this.built) {
            throw new IllegalStateException();
        }
        this.built = true;
        StackPane result = new StackPane();

        ImageViewPane background = new ImageViewPane(new ImageView(this.background));
        result.getChildren().add(background);

        if (this.bottomLayerPath.isPresent()) {
            ImageViewPane bottom = new ImageViewPane(
                    new ImageView(imageFactory.getImageFromRelativePath(this.bottomLayerPath.get())));
            result.getChildren().add(bottom);
        }

        if (this.topLayerPath.isPresent()) {
            ImageViewPane top = new ImageViewPane(
                    new ImageView(imageFactory.getImageFromRelativePath(this.topLayerPath.get())));
            result.getChildren().add(top);
        }

        if (this.borderPath.isPresent()) {
            ImageViewPane border = new ImageViewPane(
                    new ImageView(imageFactory.getImageFromRelativePath(this.borderPath.get())));
            result.getChildren().add(border);
        }
        result.getChildren().forEach(c -> {
            ((Region) c).prefHeightProperty().bind(result.heightProperty());
            ((Region) c).prefWidthProperty().bind(result.widthProperty());
        });
        return result;
    }

    /** {@inheritDoc} **/
    @Override
    public CaseBuilder<StackPane> setTop(final String topLayerPath) {
        this.topLayerPath = Optional.of(topLayerPath);
        return this;
    }

    /** {@inheritDoc} **/
    @Override
    public CaseBuilder<StackPane> setBorder(final String border) {
        this.borderPath = Optional.of(border);
        return this;
    }

    /** {@inheritDoc} **/
    @Override
    public CaseBuilder<StackPane> setBottom(final String bottom) {
        this.bottomLayerPath = Optional.of(bottom);
        return this;
    }


}
