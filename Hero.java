public class Hero {

    // Atribut
    private int id;
    private String nama;
    private int level;

    // Constructor kosong
    public Hero() {

    }

    // Constructor
    public Hero(String nama, int level) {
        this.nama = nama;
        this.level = level;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getLevel() {
        return level;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLevel(int level) {
        this.level = level;
    }

}