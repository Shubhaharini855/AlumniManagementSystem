package package1.com;

public class Alumni {
    private int id;
    private String name;
    private String email;
    private String batch;

    public Alumni(int id, String name, String email, String batch) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.batch = batch;
    }

    // Getters and setters (only getters shown for brevity)
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getBatch() { return batch; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Email: " + email + ", Batch: " + batch;
    }
}

