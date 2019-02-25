package view.map;

import java.util.Optional;

public class VariableCasePartBuilderImpl implements VariableCasePartBuilder {

    private Optional<String> bottom = Optional.empty();
    private Optional<String> top = Optional.empty();
    private Optional<String> border = Optional.empty();

    @Override
    public VariableCasePartBuilder setBottom(String id) {
        this.bottom = Optional.of(id);
        return this;
    }

    @Override
    public VariableCasePartBuilder setTop(String id) {
        this.top = Optional.of(id);
        return this;
    }

    @Override
    public VariableCasePartBuilder setBorder(String id) {
        this.border = Optional.of(id);
        return this;
    }

    @Override
    public VariableCasePart build() {
        return new VariableCasePart() {

            @Override
            public Optional<String> getTop() {
                return top;
            }

            @Override
            public Optional<String> getBottom() {
                return bottom;
            }

            @Override
            public Optional<String> getBorder() {
                return border;
            }
        };
    }

}
