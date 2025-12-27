package patterns.proxy;

public class Proxy {
    public static void main(String[] args) {
        Archive userArchive = new SecureArchiveProxy("USER");
        userArchive.open();

        Archive adminArchive = new SecureArchiveProxy("ADMIN");
        adminArchive.open();
    }
}
