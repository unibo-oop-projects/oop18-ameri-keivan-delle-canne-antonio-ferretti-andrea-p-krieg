package view.objects;

//TODO do something generic to group the common parts of sprite and pg, factory and id ecc
public interface FXObjectFactory {
	FXObject objectFromId(ViewObject.Id id);
}
