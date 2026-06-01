package Singleton;

public class singleton {
    private singleton()
    {}
    private static class healper
    {
        private static final singleton Instance = new singleton();
    }
    public static singleton getInstance()
    {
        return healper.Instance;
    }
}
