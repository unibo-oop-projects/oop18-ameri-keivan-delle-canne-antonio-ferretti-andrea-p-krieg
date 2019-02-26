package view.map;

public interface VariableCasePartBuilder {

    VariableCasePartBuilder setBottom(String id);

    VariableCasePartBuilder setTop(String id);

    VariableCasePartBuilder setBorder(String id);
    
    VariableCasePart build();
}
