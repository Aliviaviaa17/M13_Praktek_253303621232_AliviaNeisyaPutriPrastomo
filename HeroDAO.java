import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {

    // ==========================
    // INSERT DATA HERO
    // ==========================
    public void simpanPahlawan(Hero h) {

        String sql = "INSERT INTO hero(nama, level) VALUES(?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, h.getNama());
            pst.setInt(2, h.getLevel());

            pst.executeUpdate();

            System.out.println("Hero berhasil disimpan!");

        } catch (SQLException e) {

            System.out.println("Gagal menyimpan data : " + e.getMessage());

        }

    }

    // ==========================
    // MENAMPILKAN SEMUA DATA HERO
    // ==========================
    public List<Hero> ambilSemuaHero() {

        List<Hero> daftarHero = new ArrayList<>();

        String sql = "SELECT * FROM hero";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Hero hero = new Hero();

                hero.setId(rs.getInt("id"));
                hero.setNama(rs.getString("nama"));
                hero.setLevel(rs.getInt("level"));

                daftarHero.add(hero);

            }

        } catch (SQLException e) {

            System.out.println("Gagal mengambil data : " + e.getMessage());

        }

        return daftarHero;

    }

    // ==========================
    // HAPUS HERO BERDASARKAN ID
    // ==========================
    public void hapusHero(int id) {

        String sql = "DELETE FROM hero WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);

            int hasil = pst.executeUpdate();

            if (hasil > 0) {

                System.out.println("Hero berhasil dihapus!");

            } else {

                System.out.println("Hero tidak ditemukan!");

            }

        } catch (SQLException e) {

            System.out.println("Gagal menghapus data : " + e.getMessage());

        }

    }

}