package view.map;

import java.util.Optional;

import javafx.scene.Parent;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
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

	/**{@inheritDoc}**/@Override
	public StackPane get() {
		if (this.built) {
			throw new IllegalStateException();
		}
		this.built = true;
		StackPane result = new StackPane();

		ImageViewPane background = new ImageViewPane(new ImageView(this.background));
		result.getChildren().add(background);

		if (this.bottomLayerPath.isPresent()) {
			ImageViewPane bottom = new ImageViewPane(new ImageView(imageFactory.getImageFromRelativePath(this.bottomLayerPath.get())));
			result.getChildren().add(bottom);
		}

		if (this.topLayerPath.isPresent()) {
			ImageViewPane top = new ImageViewPane(new ImageView(imageFactory.getImageFromRelativePath(this.topLayerPath.get())));
			result.getChildren().add(top);
		}

		if (this.borderPath.isPresent()) {
			ImageViewPane border = new ImageViewPane(new ImageView(imageFactory.getImageFromRelativePath(this.borderPath.get())));
			result.getChildren().add(border);
		}
		result.getChildren().forEach(c -> {
			((Region) c).prefHeightProperty().bind(result.heightProperty());
			((Region) c).prefWidthProperty().bind(result.widthProperty());
		});
		return result;
	}

	/**{@inheritDoc}**/@Override
	public CaseBuilder setTopLayer(final String topLayerPath) {
		this.topLayerPath = Optional.of(topLayerPath);
		return this;
	}

	/**{@inheritDoc}**/@Override
	public CaseBuilder setBorder(final String border) {
		this.borderPath = Optional.of(border);
		return this;
	}

	/**{@inheritDoc}**/@Override
	public CaseBuilder setBottomLayer(final String bottom) {
		this.bottomLayerPath = Optional.of(bottom);
		return this;
	}

}
