import java.util.ArrayList;

public class InputDataMhs {

    private final ArrayList<Mahasiswa> listmahasiswa;

    public InputDataMhs() {
        listmahasiswa = new ArrayList<>();
    }

    // nilai akhir dihitung otomatis dari 5 komponen nilai
    public void insertData(String NIM, String Nama, String Alamat, String MataKuliah, float nilai1, float nilai2, float nilai3, float nilai4, float nilai5, float akhir) {
        // rumus nilai akhir
        float nilaiAkhir = (nilai1 * 0.10f) + (nilai2 * 0.15f) + 
        (nilai3 * 0.25f) + (nilai4 * 0.15f) + (nilai5 * 0.35f);

        Mahasiswa mhs = new Mahasiswa(NIM, Nama, Alamat, MataKuliah,
        nilai1, nilai2, nilai3, nilai4, nilai5, nilaiAkhir);
        listmahasiswa.add(mhs);
    }

    public ArrayList<Mahasiswa> getALL() {
        return listmahasiswa;
    }

    public void deleteData(int index) {
        if (index >= 0 && index < listmahasiswa.size()) {
            listmahasiswa.remove(index);
        }
    }
}
