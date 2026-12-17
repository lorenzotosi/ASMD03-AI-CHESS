package model.user;

public class AiUser extends UserImpl{

    public AiUser(String name) {
        super(name);
    }

    @Override
    public boolean isAi() {
        return true;
    }

}
