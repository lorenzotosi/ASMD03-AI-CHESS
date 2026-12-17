package controller.user;

import javafx.scene.image.Image;
import model.user.AiUser;
import model.user.User;

public class AiUserControllerImpl extends UserControllerImpl{
    /**
     *
     * @param name name of the user
     * @param img  image chose by the user
     */
    public AiUserControllerImpl(String name, Image img) {
        super(name, img);
    }

    @Override
    public User getUser(){
        return new AiUser(super.getName());
    }

}
