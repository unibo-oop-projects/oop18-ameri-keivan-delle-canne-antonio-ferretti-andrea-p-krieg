package sidemenu.bottom;

import java.util.Optional;

import model.objects.GameObject;

public interface BottomSideMenuView {

    void setMenuControler(BottomSideMenuController controller);
    
    void updateBottomSideMenu(final Optional<GameObject> gameObject);
}
