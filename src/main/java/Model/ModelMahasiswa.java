import jakarta.persistence.*;
@Entity
@Table(name = "tbl_mahasiswa")
public class ModelMahasiswa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "npm", nullable = false, length = 20)
    private String npm;
    @Column(name = "nama", nullable = false, length = 100)
    private String nama;
    @Column(name = "kelas", nullable = false, length = 20)
    private String kelas;
    public ModelMahasiswa() {
    }
​
    public ModelMahasiswa(String npm, String nama, String kelas) {
        this.npm = npm;
        this.nama = nama;
        this.kelas = kelas;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }