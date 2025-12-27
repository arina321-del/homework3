package patterns.builder;

public class Exhibition {
    private String hall;
    private boolean audioGuide;
    private boolean kidsZone;

    private Exhibition(Builder builder) {
        this.hall = builder.hall;
        this.audioGuide = builder.audioGuide;
        this.kidsZone = builder.kidsZone;
    }

    @Override
    public String toString() {
        return "Exhibition{" +
                "hall='" + hall + '\'' +
                ", audioGuide=" + audioGuide +
                ", kidsZone=" + kidsZone +
                '}';
    }

    public static class Builder {
        private String hall;
        private boolean audioGuide;
        private boolean kidsZone;

        public Builder hall(String hall) {
            this.hall = hall;
            return this;
        }

        public Builder audioGuide() {
            this.audioGuide = true;
            return this;
        }

        public Builder kidsZone() {
            this.kidsZone = true;
            return this;
        }

        public Exhibition build() {
            return new Exhibition(this);
        }
    }
}
