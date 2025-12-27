package patterns.builder;

public class Builder {
    public static void main(String[] args) {
        Exhibition exhibition = new Exhibition.Builder()
                .hall("История науки")
                .audioGuide()
                .kidsZone()
                .build();

        System.out.println(exhibition);
    }
}
