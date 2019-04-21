package view.map;

import java.util.Optional;

//TODO abstract class builder, generic, make all the builders extend it
/**
 * 
 * An implementation for the interface VariableCasePart.
 *
 */
public class VariableCasePartBuilder implements CaseBuilder<VariableCasePart> {

    private Optional<String> bottom = Optional.empty();
    private Optional<String> top = Optional.empty();
    private Optional<String> border = Optional.empty();
    private boolean built;

    /**{@inheritDoc}**/@Override
    public CaseBuilder<VariableCasePart> setBottom(final String id) {
        this.bottom = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public CaseBuilder<VariableCasePart> setTop(final String id) {
        this.top = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public CaseBuilder<VariableCasePart> setBorder(final String id) {
        this.border = Optional.of(id);
        return this;
    }

    /**{@inheritDoc}**/@Override
    public VariableCasePart build() {
        if (this.built) {
            throw new IllegalStateException();
        }
        this.built = true;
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
