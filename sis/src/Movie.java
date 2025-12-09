public class Movie<T> {
    private int id;
    private T name;
    private String producer;

    public Movie(int id, T name, String producer) {
        this.id = id;
        this.name = name;
        this.producer = producer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public T getName() {
        return name;
    }

    public String getProducer() {
        return producer;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] Movie: " + name + " | Producer: " + producer;
    }
}