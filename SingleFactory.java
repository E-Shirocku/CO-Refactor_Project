public class SingleFactory {

    private static final SingleFactory INSTANCE = new SingleFactory();

    private SingleFactory(){    }

    public static SingleFactory getInstance(){
        return INSTANCE;
    }
}