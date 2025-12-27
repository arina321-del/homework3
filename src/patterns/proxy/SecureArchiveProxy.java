package patterns.proxy;

public class SecureArchiveProxy implements Archive {
    private RealArchive archive;
    private String role;

    public SecureArchiveProxy(String role) {
        this.role = role;
    }

    @Override
    public void open() {
        if ("ADMIN".equals(role)) {
            if (archive == null) {
                archive = new RealArchive();
            }
            archive.open();
        } else {
            System.out.println("Доступ запрещён");
        }
    }
}
