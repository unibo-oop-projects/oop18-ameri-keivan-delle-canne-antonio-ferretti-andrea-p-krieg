package view.map;

import java.util.Optional;

public class VariableCasePartBuilderImpl implements VariableCasePartBuilder {

    private Optional<String> bottom = Optional.empty();
    private Optional<String> top = Optional.empty();
    private Optional<String> border = Optional.empty();

    /**{@inheritDoc}**/@Override
    public VariableCasePartBuilder setBottom(String id) {
        this.bottom = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public VariableCasePartBuilder setTop(String id) {
        this.top = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public VariableCasePartBuilder setBorder(String id) {
        this.border = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public VariableCasePart build() {
        return new VariableCasePart() {

            /**{@inheritDoc}**/@Override
            public Optional<String> getTop() {
                return top;
            }

            /**{@inheritDoc}**/@Override
            public Optional<String> getBottom() {
                return bottom;
            }

            /**{@inheritDoc}**/@Override
            public Optional<String> getBorder() {
                return border;
            }
        };
    }

}
