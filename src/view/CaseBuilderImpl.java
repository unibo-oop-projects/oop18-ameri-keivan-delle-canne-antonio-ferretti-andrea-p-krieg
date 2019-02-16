package view;

import java.util.Optional;


public class CaseBuilderImpl implements CaseBuilder {

    private Optional<String> topLayerPath;
    private Optional<String> border;
    private final String bottomLayerPath;
    private boolean built;

    public CaseBuilderImpl(String bottomLayerPath) {
        this.bottomLayerPath = bottomLayerPath;
        this.topLayerPath = Optional.empty();
        this.border = Optional.empty();
    }

    @Override
    public Case build() {
        if (this.built) {
            throw new IllegalStateException();
        }
        this.built = true;
        return new Case() {

            @Override
            public Optional<String> getTopLayer() {
                return topLayerPath;
            }

            @Override
            public String getBottomLayer() {
                return bottomLayerPath;
            }

            @Override
            public Optional<String> getBorder() {
                return border;
            }
        };
    }

    @Override
    public void setTopLayer(String topLayerPath) {
        this.topLayerPath = Optional.of(topLayerPath);
    }

    @Override
    public void setBorder(String border) {
        this.border = Optional.of(border);
    }

}
