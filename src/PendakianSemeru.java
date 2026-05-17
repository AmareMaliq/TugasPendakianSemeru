public class PendakianSemeru {
    private static final char[][] PETA = {
        {'P', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'O', 'O', 'O'},
        {'O', 'X', 'O', 'O', 'O', 'X', 'X', '3', 'X', 'O', 'X', 'O'},
        {'O', 'X', 'X', 'X', 'O', '4', 'O', 'O', 'O', 'O', 'X', 'O'},
        {'O', 'C', 'O', 'O', 'O', 'X', 'O', 'X', 'X', 'X', 'X', 'O'},
        {'O', 'O', 'X', 'O', 'O', 'X', '2', 'X', 'X', 'X', 'X', 'O'},
        {'5', 'O', 'X', 'K', 'O', 'X', 'O', 'O', 'O', 'O', 'O', '1'}
    };

    public static void main(String[] args) {
        System.out.println("--- KASUS 1 ---");
        cekPendakian(12, "LLLLLUUULrLDDLDrUULLLUUU");

        System.out.println("\n--- KASUS 2 ---");
        cekPendakian(100, "LLLLLUUULLDDDrLUULLLUUU");

        System.out.println("\n--- KASUS 3 ---");
        cekPendakian(15, "LLLLUUUUr");

        System.out.println("\n--- KASUS 4 ---");
        cekPendakian(10, "LLLLLUUULLDDLDUULLLUUU");
    }

    public static void cekPendakian(int tenaga, String jalur) {
        int baris = 5;
        int kolom = 11;
        
        boolean masukJurang = false;
        boolean salahIstirahat = false;

        for (int i = 0; i < jalur.length(); i++) {
            char gerak = jalur.charAt(i);

            if (gerak == 'r') {
                if (PETA[baris][kolom] != 'O' && PETA[baris][kolom] != 'X') {
                    tenaga += 10; // Menambah tenaga 10
                } else {
                    salahIstirahat = true; 
                    break;
                }
            } 
            else {
                if (gerak == 'L') {
                    kolom--; 
                } else if (gerak == 'R') {
                    kolom++; 
                } else if (gerak == 'U') {
                    baris--; 
                } else if (gerak == 'D') {
                    baris++; 
                } 
                
                tenaga--; 
            }

            if (baris < 0 || baris >= 6 || kolom < 0 || kolom >= 12) {
                masukJurang = true;
                break;
            }

            if (PETA[baris][kolom] == 'X') {
                masukJurang = true;
                break;
            }
        }

        if (masukJurang) {
            System.out.println("Output: \"Jalur anda salah, anda masuk ke jurang/blank\"");
        } else if (salahIstirahat) {
            System.out.println("Output: \"Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia\"");
        } else if (baris == 0 && kolom == 0) { 
            if (tenaga < 0) {
                System.out.println("Output: \"Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu\"");
            } else {
                System.out.println("Output: \"Selamat Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga + "\"");
            }
        } else {
            System.out.println("Output: \"Jalur anda belum mencapai Puncak Mahameru.\"");
        }
    }
}