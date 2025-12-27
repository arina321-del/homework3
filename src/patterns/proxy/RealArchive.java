package patterns.proxy;

public class RealArchive implements Archive {
    @Override
    public void open() {
        System.out.println("Архив открыт");
    }

}
