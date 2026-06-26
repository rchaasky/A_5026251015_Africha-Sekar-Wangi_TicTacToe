# Simple Tic-Tac-Toe Game with Java Swing, Login, and Statistics

## Student Information
Name: Africha Sekar Wangi<br>
Student ID: 5026251016<br>
Class: A

## Project Description
This project is a simple Tic-Tac-Toe game built using Java Swing.
The application includes login, game statistics, and Top 5 scorer
feature.

## Features
- Login using database
- Play Tic-Tac-Toe using Swing GUI
- Record wins, losses, draws, and score
- Display personal statistics
- Display Top 5 scorers using JTable

## Database
Database used: PostgreSQL

## How to Run
1. **Create the Database**<br>
   Pertama, buat database baru di PostgreSQL dengan nama `game_project`.
```sql
CREATE DATABASE game_project;
```
2. **Import `schema.sql`**<br>
   Jika databasenya sudah dibuat, import file `schema.sql` ke database `game_project`. File ini berisi tabel `players` beserta data awal yang dipakai pada project.
3. **Open the Project**<br>
   Buka project ini menggunakan Visual Studio Code.
4. **Download PostgreSQL JDBC Driver**<br>
   Download PostgreSQL JDBC Driver melalui link berikut.
https://jdbc.postgresql.org/download/
Setelah selesai didownload, tambahkan file `.jar` ke dalam project supaya Java bisa terhubung ke database PostgreSQL.
5. **Configure `DatabaseManager.java`**<br>
   Buka file `DatabaseManager.java`, lalu ubah konfigurasi databasenya sesuai PostgreSQL yang digunakan.
```java
private static final String URL = "jdbc:postgresql://localhost:5433/game_project";
private static final String USER = "postgres";
private static final String PASSWORD = "password";
```
6. **Run `Main.java`**<br>
Jalankan file `Main.java` melalui Visual Studio Code.
Jika koneksi database berhasil, Login Window akan muncul. Selanjutnya login menggunakan salah satu akun yang terdapat pada tabel `players` untuk mulai memainkan game.

## Class Explanation
Main:
### Main.java

Class `Main` merupakan class yang pertama kali dijalankan ketika program dibuka. Pada class ini, program akan langsung menampilkan `LoginFrame` sebagai halaman pertama yang muncul.

Method `main()` menggunakan `SwingUtilities.invokeLater()` agar GUI Swing dapat dijalankan dengan baik. Setelah itu, objek `LoginFrame` dibuat dan ditampilkan pada layar menggunakan `setVisible(true)`.
 
```java
LoginFrame loginFrame = new LoginFrame();
loginFrame.setVisible(true);
```

Kode tersebut berfungsi untuk membuka halaman login sehingga pemain dapat memasukkan username dan password sebelum masuk ke main menu.

DatabaseManager:
### DatabaseManager.java

Class `DatabaseManager` digunakan untuk menghubungkan aplikasi Java dengan database PostgreSQL menggunakan JDBC.

#### TODO: Change these values based on your database configuration
Pada class ini terdapat TODO untuk mengisi konfigurasi database sesuai dengan database yang digunakan. Saya mengubah URL, username, dan password agar sesuai dengan PostgreSQL yang digunakan pada project ini.

```java
private static final String URL = "jdbc:postgresql://localhost:5433/game_project";
private static final String USER = "postgres";
private static final String PASSWORD = "********";
```

URL tersebut digunakan untuk menentukan lokasi database yang akan diakses, sedangkan USER dan PASSWORD digunakan untuk proses autentikasi ke database PostgreSQL.

Method `getConnection()` berfungsi untuk membuat dan mengembalikan koneksi ke database.

```java
public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASSWORD);
}
```

Method ini nantinya digunakan oleh class lain seperti `PlayerService` untuk melakukan proses login, update statistik pemain, dan mengambil data Top 5 Scorers dari database.

Player:
### Player.java

Class `Player` digunakan untuk menyimpan data pemain yang diambil dari database. Data yang disimpan meliputi `id`, `username`, `wins`, `losses`, `draws`, dan `score`.

Pada constructor, semua data pemain yang diperoleh dari database akan dimasukkan ke dalam objek `Player`.

```java
public Player(int id, String username, int wins, int losses, int draws, int score)
```

Melalui class ini, data pemain dapat dikirim dan digunakan oleh class lain seperti `PlayerService`, `MainMenuFrame`, `StatisticsFrame`, dan `GameFrame` tanpa perlu mengambil data dari database berulang kali.

Class ini juga memiliki beberapa method getter seperti `getUsername()`, `getWins()`, `getLosses()`, `getDraws()`, dan `getScore()` yang digunakan untuk mengambil data pemain ketika diperlukan oleh program.

PlayerService:
### PlayerService.java

Class `PlayerService` digunakan untuk menangani semua proses yang berhubungan dengan database. Pada class ini terdapat method untuk login, mengupdate statistik pemain, dan mengambil data Top 5 pemain.

---

#### Method login()

Method `login()` digunakan untuk mengecek apakah username dan password yang dimasukkan oleh pemain sesuai dengan data yang ada di database.

```java
public Player login(String username, String password)
```

Pada method ini saya menggunakan query:

```java
SELECT * FROM players WHERE username = ? AND password = ?
```

Kemudian username dan password dari form login dimasukkan ke query menggunakan `PreparedStatement`.

Jika data ditemukan, program akan mengambil data pemain seperti `id`, `username`, `wins`, `losses`, `draws`, dan `score`, lalu membuat objek `Player` dan mengembalikannya ke program.

Jika username atau password tidak ditemukan, method akan mengembalikan nilai `null` sehingga login dianggap gagal.

---

#### Method updateStatistics()

Method `updateStatistics()` digunakan untuk memperbarui statistik pemain setelah permainan selesai.

```java
public void updateStatistics(Player player, String result)
```

Method ini menerima dua parameter yaitu objek `Player` dan hasil permainan (`WIN`, `LOSE`, atau `DRAW`).

Jika pemain menang:

```java
additionalScore = 10;
```

Jumlah kemenangan (`wins`) akan bertambah 1 dan score bertambah 10 poin.

Jika pemain kalah:

```java
additionalScore = 0;
```

Jumlah kekalahan (`losses`) akan bertambah 1 dan score tidak bertambah.

Jika pemain seri:

```java
additionalScore = 3;
```

Jumlah seri (`draws`) akan bertambah 1 dan score bertambah 3 poin.

Setelah menentukan hasil permainan, method akan menjalankan query UPDATE untuk menyimpan perubahan statistik ke database.

---

#### Method getTopFiveScorers()

Method `getTopFiveScorers()` digunakan untuk mengambil 5 pemain dengan score tertinggi dari database.

```java
public ArrayList<Player> getTopFiveScorers()
```

Pada method ini saya menggunakan query:

```java
SELECT * FROM players
ORDER BY score DESC, wins DESC
LIMIT 5
```

Data diurutkan berdasarkan score tertinggi terlebih dahulu. Jika ada pemain yang memiliki score yang sama, maka pemain dengan jumlah kemenangan lebih banyak akan berada di peringkat yang lebih tinggi.

Setiap data yang diambil dari database akan dibuat menjadi objek `Player` kemudian dimasukkan ke dalam `ArrayList<Player>`.

ArrayList tersebut kemudian dikembalikan dan digunakan pada `TopScorersFrame` untuk ditampilkan pada tabel Top 5 Scorers.

GameLogic:
### GameLogic.java

Class `GameLogic` digunakan untuk mengatur seluruh logika permainan Tic-Tac-Toe. Class ini bertanggung jawab untuk menyimpan kondisi papan permainan, memproses langkah pemain, mengecek kemenangan, mengecek hasil seri, dan menghasilkan langkah komputer.

#### Constructor GameLogic()

Constructor digunakan untuk membuat papan permainan baru saat objek `GameLogic` dibuat.

```java
public GameLogic() {
    board = new char[9];
    resetBoard();
}
```

Array `board` berukuran 9 digunakan untuk merepresentasikan 9 kotak pada papan Tic-Tac-Toe. Setelah array dibuat, method `resetBoard()` dipanggil untuk mengosongkan seluruh kotak.

---

#### Method resetBoard()

Method ini digunakan untuk mengosongkan papan permainan.

```java
public void resetBoard()
```

Seluruh isi array diisi dengan karakter spasi (`' '`) yang menandakan bahwa kotak tersebut masih kosong dan belum digunakan oleh pemain maupun komputer.

---

#### Method makeMove()

Method ini digunakan untuk memasukkan simbol pemain atau komputer ke papan permainan.

```java
public boolean makeMove(int index, char symbol)
```

Parameter:

* `index` → posisi kotak yang dipilih (0–8)
* `symbol` → simbol yang akan dimasukkan (`X` atau `O`)

Method akan melakukan dua pengecekan:

1. Memastikan index masih berada dalam rentang 0–8.
2. Memastikan kotak yang dipilih masih kosong.

Jika salah satu pengecekan gagal, method akan mengembalikan nilai `false`.

Jika valid, simbol akan disimpan ke array board dan method mengembalikan nilai `true`.

---

#### Method checkWinner()

Method ini digunakan untuk mengecek apakah terdapat tiga simbol yang membentuk satu garis.

```java
public boolean checkWinner(char symbol)
```

Method ini menggunakan array `patterns` yang berisi seluruh kemungkinan kemenangan dalam permainan Tic-Tac-Toe.

```java
int[][] patterns = {
    {0,1,2},
    {3,4,5},
    {6,7,8},
    {0,3,6},
    {1,4,7},
    {2,5,8},
    {0,4,8},
    {2,4,6}
};
```

Program akan memeriksa satu per satu pola kemenangan tersebut.

Jika ditemukan tiga posisi yang berisi simbol yang sama, maka method akan mengembalikan nilai `true` yang berarti pemain tersebut menang.

Jika tidak ada pola kemenangan yang ditemukan, method mengembalikan nilai `false`.

---

#### Method isDraw()

Method ini digunakan untuk mengecek apakah permainan berakhir seri.

```java
public boolean isDraw()
```

Program akan memeriksa seluruh isi array board.

Jika masih ada kotak kosong (`' '`), maka permainan belum seri dan method mengembalikan nilai `false`.

Jika seluruh kotak sudah terisi dan tidak ada pemenang, maka method mengembalikan nilai `true`.

---
#### TODO: Select an empty cell for computer move.
#### Method computerMove()

Method ini digunakan untuk menentukan langkah komputer.

```java
public int computerMove()
```

Pengerjaan TODO tersebut menggunakan class `Random` untuk memilih salah satu kotak kosong secara acak.

```java
Random random = new Random();
```

Program akan terus menghasilkan angka acak dari 0 sampai 8 sampai menemukan posisi yang masih kosong.

```java
do {
    index = random.nextInt(9);
} while (board[index] != ' ');
```

Setelah mendapatkan posisi kosong, komputer akan menempatkan simbol `O` pada posisi tersebut.

```java
board[index] = 'O';
```

Kemudian index posisi yang dipilih dikembalikan agar GUI dapat menampilkan simbol `O` pada tombol yang sesuai.

---

#### Method getBoard()

Method ini digunakan untuk mengambil data papan permainan saat ini.

```java
public char[] getBoard()
```

Method hanya mengembalikan array `board` sehingga class lain dapat melihat kondisi papan permainan yang sedang berlangsung.

LoginFrame:
### LoginFrame.java

Class `LoginFrame` digunakan untuk menampilkan halaman login yang pertama kali muncul saat kode dijalankan. Pada class ini pemain harus memasukkan username dan password sebelum dapat masuk ke main menu permainan.

Terdapat sedikit perubahan pada tampilan GUI agar terlihat lebih rapi dan menarik.

Perubahan yang  dilakukan pada GUI antara lain:

* Menambahkan judul permainan `[X] TIC TAC TOE [O]`.
* Mengatur posisi komponen agar berada di tengah.
* Mengatur ukuran textbox username dan password.
* Menambahkan jarak antar komponen menggunakan `Box.createVerticalStrut()`.

---

#### Tampilan Login

Judul permainan dibuat menggunakan `JLabel`.

```java
JLabel lblTitle = new JLabel("[X] TIC TAC TOE [O]", SwingConstants.CENTER);
```

Kemudian ukuran dan ketebalan font diatur menggunakan:

```java
lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
```

Username dan password menggunakan komponen:

```java
JTextField txtUsername
JPasswordField txtPassword
```

Sedangkan tombol login menggunakan:

```java
JButton btnLogin
```

---

#### TODO: Get username from txtUsername

TODO pertama adalah mengambil username yang dimasukkan oleh pemain.

```java
String username = txtUsername.getText();
```

Method `getText()` digunakan untuk mengambil isi dari textbox username.

---

#### TODO: Get password from txtPassword

TODO kedua adalah mengambil password dari komponen password field.

```java
String password = new String(txtPassword.getPassword());
```

Karena `getPassword()` menghasilkan array karakter (`char[]`), maka perlu diubah terlebih dahulu menjadi `String`.

---

#### TODO: Call playerService.login(username, password)

TODO berikutnya adalah memanggil method login yang terdapat pada class `PlayerService`.

```java
Player player = playerService.login(username, password);
```

Method ini akan mengecek apakah username dan password yang dimasukkan sesuai dengan data yang ada di database.

Jika cocok maka method akan mengembalikan objek `Player`.

Jika tidak cocok maka method akan mengembalikan `null`.

---

#### TODO: If login succeeds, open MainMenuFrame

Jika objek `Player` tidak bernilai `null`, maka login berhasil.

```java
if (player != null)
```

Program akan menampilkan pesan:

```java
JOptionPane.showMessageDialog(null,"Login successful!");
```

Kemudian membuat dan menampilkan halaman menu utama.

```java
MainMenuFrame menuFrame = new MainMenuFrame(player);
menuFrame.setVisible(true);
```

Setelah menu utama terbuka, halaman login ditutup menggunakan:

```java
dispose();
```

---

#### TODO: If login fails, show JOptionPane error message

Jika username atau password salah maka objek `Player` akan bernilai `null`.

Program akan menampilkan pesan error menggunakan:

```java
JOptionPane.showMessageDialog(
    null,
    "Login failed! Wrong username or password."
);
```

Pesan ini memberi tahu pemain bahwa login gagal karena data yang dimasukkan tidak sesuai dengan data yang ada di database.

MainMenuFrame:
### MainMenuFrame.java

Class `MainMenuFrame` digunakan untuk menampilkan menu utama setelah pemain berhasil login. Dari halaman ini pemain dapat memilih untuk memulai permainan, melihat statistik pribadi, melihat Top 5 Scorers, atau keluar dari aplikasi.

Pada class ini saya juga melakukan sedikit perubahan pada tampilan GUI agar terlihat lebih menarik dibanding tampilan default yang diberikan.

Perubahan yang saya lakukan antara lain:

* Menambahkan judul permainan `[X] TIC TAC TOE [O]`.
* Menambahkan ucapan selamat datang yang menampilkan username pemain.
* Memperbesar ukuran window.
* Menyeragamkan ukuran seluruh tombol menu.
* Mengatur posisi seluruh komponen agar berada di tengah.

---

#### Menampilkan Username Pemain

Saat objek `MainMenuFrame` dibuat, data pemain yang berhasil login disimpan ke dalam variabel:

```java
this.currentPlayer = player;
```

Data ini nantinya digunakan saat membuka game maupun menampilkan statistik pemain.

Username pemain ditampilkan menggunakan:

```java
JLabel lblWelcome = new JLabel(
    "Welcome, " + player.getUsername(),
    SwingConstants.CENTER
);
```

Sehingga setiap pemain akan melihat nama akun mereka sendiri setelah login.

---

#### Membuat Tombol Menu

Pada menu utama terdapat empat tombol utama yaitu:

```java
btnStartGame
btnStatistics
btnTopScorers
btnExit
```

Masing-masing tombol memiliki fungsi yang berbeda.

* Start Game → membuka permainan Tic Tac Toe.
* Statistics → menampilkan statistik pemain yang sedang login.
* Top Scorers → menampilkan 5 pemain dengan score tertinggi.
* Exit → menutup aplikasi.

---

#### Mengatur Tampilan Menu

Agar tampilan lebih rapi, saya menggunakan:

```java
Dimension buttonSize = new Dimension(180, 35);
```

Kemudian ukuran tersebut diterapkan ke seluruh tombol sehingga tampilannya menjadi seragam.

```java
btnStartGame.setPreferredSize(buttonSize);
btnStatistics.setPreferredSize(buttonSize);
btnTopScorers.setPreferredSize(buttonSize);
btnExit.setPreferredSize(buttonSize);
```

Untuk susunan komponen saya menggunakan:

```java
GridLayout(6, 1, 10, 10)
```

yang berarti terdapat 6 baris dan 1 kolom dengan jarak antar komponen sebesar 10 pixel.

---

#### Tombol Start Game

Saat tombol Start Game ditekan, program akan membuka halaman permainan.

```java
btnStartGame.addActionListener(e -> {
    GameFrame gameFrame = new GameFrame(currentPlayer);
    gameFrame.setVisible(true);
    this.dispose();
});
```

Objek `currentPlayer` dikirim ke `GameFrame` agar data pemain tetap dapat digunakan selama permainan berlangsung.

Setelah halaman game terbuka, menu utama akan ditutup menggunakan `dispose()`.

---

#### Tombol Statistics

Saat tombol Statistics ditekan, program akan membuka halaman statistik pemain.

```java
btnStatistics.addActionListener(e -> {
    StatisticsFrame statisticsFrame =
        new StatisticsFrame(currentPlayer);

    statisticsFrame.setVisible(true);
});
```

Data pemain yang sedang login dikirim ke `StatisticsFrame` sehingga statistik yang ditampilkan sesuai dengan akun yang digunakan.

---

#### Tombol Top Scorers

Saat tombol Top Scorers ditekan, program akan membuka halaman Top 5 Scorers.

```java
btnTopScorers.addActionListener(e -> {
    TopScorersFrame topFrame =
        new TopScorersFrame();

    topFrame.setVisible(true);
});
```

Halaman ini akan menampilkan lima pemain dengan score tertinggi yang diambil dari database.

---

#### Tombol Exit

Saat tombol Exit ditekan, aplikasi akan langsung ditutup.

```java
btnExit.addActionListener(e -> {
    System.exit(0);
});
```

Method `System.exit(0)` digunakan untuk menghentikan seluruh proses program yang sedang berjalan.

GameFrame:
### GameFrame.java

Class `GameFrame` digunakan untuk menampilkan game window Tic-Tac-Toe. Pada class ini pemain dapat bermain melawan komputer menggunakan simbol `X`, sedangkan komputer menggunakan simbol `O`.

Sebagian besar TODO terdapat pada method `handlePlayerMove()`, karena method ini mengatur seluruh jalannya permainan mulai dari langkah pemain, langkah komputer, hingga penentuan hasil akhir permainan.

---

#### Tampilan Permainan

Papan permainan dibuat menggunakan array tombol berukuran 9.

```java
buttons = new JButton[9];
```

Kesembilan tombol tersebut kemudian ditampilkan dalam bentuk grid 3x3 menggunakan:

```java
JPanel boardPanel = new JPanel(new GridLayout(3, 3));
```

Sehingga papan permainan terlihat seperti papan Tic-Tac-Toe pada umumnya.

---

#### Event Tombol Papan Permainan

Setiap tombol diberikan ActionListener agar dapat menerima klik dari pemain.

```java
for (int i = 0; i < buttons.length; i++) {
    buttons[i] = new JButton("");
    final int index = i;

    buttons[i].addActionListener(
        e -> handlePlayerMove(index)
    );

    boardPanel.add(buttons[i]);
}
```

Ketika salah satu tombol ditekan, method `handlePlayerMove()` akan dijalankan dengan mengirim posisi tombol yang dipilih.

---

#### Method handlePlayerMove()

Method ini merupakan bagian utama yang mengatur jalannya permainan.

```java
private void handlePlayerMove(int index)
```

---

#### TODO: Make player move using gameLogic.makeMove(index, 'X')

TODO pertama adalah menempatkan simbol pemain ke papan permainan.

```java
if (!gameLogic.makeMove(index, 'X')) {
    return;
}
```

Method `makeMove()` akan mengecek apakah kotak yang dipilih masih kosong.

Jika kotak sudah terisi, method akan mengembalikan `false` dan program langsung berhenti sehingga pemain tidak bisa menimpa simbol yang sudah ada.

---

#### TODO: Update button text to X

Jika langkah pemain valid, tampilan tombol akan diperbarui menjadi simbol X.

```java
buttons[index].setText("X");
```

Dengan begitu pemain dapat melihat posisi yang telah dipilih.

---

#### TODO: Check whether player wins

Setelah pemain melakukan langkah, program akan mengecek apakah pemain menang.

```java
if (gameLogic.checkWinner('X')) {
    finishGame("WIN");
    return;
}
```

Jika ditemukan tiga simbol X yang membentuk satu garis, permainan akan langsung selesai dengan hasil WIN.

---

#### TODO: Check draw

Jika pemain belum menang, program akan mengecek apakah permainan berakhir seri.

```java
if (gameLogic.isDraw()) {
    finishGame("DRAW");
    return;
}
```

Kondisi draw terjadi ketika seluruh kotak sudah terisi tetapi tidak ada pemenang.

---

#### TODO: Generate computer move

Jika permainan masih berlanjut, komputer akan melakukan langkah secara otomatis.

```java
int computerIndex = gameLogic.computerMove();
```

Method `computerMove()` akan memilih salah satu kotak kosong secara acak dan mengembalikan posisi yang dipilih.

---

#### TODO: Update computer button text to O

Setelah komputer memilih posisi, tampilan tombol diperbarui menjadi simbol O.

```java
buttons[computerIndex].setText("O");
```

Dengan demikian pemain dapat melihat langkah yang dilakukan komputer.

---

#### TODO: Check whether computer wins

Setelah komputer bergerak, program kembali melakukan pengecekan kemenangan.

```java
if (gameLogic.checkWinner('O')) {
    finishGame("LOSE");
    return;
}
```

Jika komputer berhasil membentuk tiga simbol O dalam satu garis, permainan selesai dengan hasil LOSE.

---

#### TODO: Update database statistics after game ends

TODO terakhir dari dosen adalah memperbarui statistik setelah permainan selesai.

Pada program, pembaruan statistik dilakukan melalui method `finishGame()`.

```java
if (gameLogic.isDraw()) {
    finishGame("DRAW");
}
```

Saat method `finishGame()` dipanggil, statistik pemain akan langsung diperbarui ke database sesuai hasil permainan.

---

#### Method finishGame()

Method ini digunakan untuk mengakhiri permainan dan mengembalikan pemain ke menu utama.

```java
private void finishGame(String result)
```

Pertama program akan memperbarui statistik pemain ke database.

```java
playerService.updateStatistics(
    currentPlayer,
    result
);
```

Setelah itu hasil permainan ditampilkan menggunakan dialog box.

```java
JOptionPane.showMessageDialog(
    this,
    "Game result: " + result
);
```

Kemudian program membuka kembali halaman menu utama.

```java
MainMenuFrame menuFrame =
    new MainMenuFrame(currentPlayer);

menuFrame.setVisible(true);
```

Kemudian, halaman permainan ditutup menggunakan:

```java
this.dispose();
```

Sehingga pemain akan kembali ke Main Menu setelah permainan selesai.

StatisticsFrame:
### StatisticsFrame.java

Class `StatisticsFrame` digunakan untuk menampilkan statistik pemain yang sedang login. Halaman ini akan menunjukkan jumlah kemenangan, kekalahan, hasil seri, dan total score yang dimiliki pemain berdasarkan data yang tersimpan di database.

Ketika pemain menekan tombol **Statistics** pada Main Menu, maka class ini akan dijalankan dan menampilkan data terbaru dari database.

---

#### Menyimpan Data Player

Saat objek `StatisticsFrame` dibuat, data pemain yang sedang login disimpan terlebih dahulu.

```java
this.player = player;
```

Data ini digunakan untuk mengetahui ID dan username pemain yang statistiknya ingin ditampilkan.

---

#### Membuat Tampilan Statistik

Tampilan Statistics menggunakan `JPanel` dengan `GridLayout` agar data statistik tersusun rapi ke bawah.

```java
panel.setLayout(new GridLayout(5, 1, 5, 5));
```

Artinya terdapat 5 baris dan 1 kolom dengan jarak antar komponen sebesar 5 pixel.

---

#### Mengambil Data Statistik dari Database

Sebelum ditampilkan ke layar, program mengambil data terbaru dari tabel `players`.

```java
String sql = "SELECT wins, losses, draws, score "
           + "FROM players WHERE id = ?";
```

Query tersebut digunakan untuk mengambil data statistik berdasarkan ID pemain yang sedang login.

---

#### Menentukan ID Pemain

ID pemain dikirim ke query menggunakan:

```java
stmt.setInt(1, player.getId());
```

Sehingga data yang diambil benar-benar milik pemain yang sedang menggunakan aplikasi.

---

#### Menjalankan Query

Query dijalankan menggunakan:

```java
ResultSet rs = stmt.executeQuery();
```

Jika data ditemukan, nilai wins, losses, draws, dan score akan disimpan ke dalam variabel.

```java
if (rs.next()) {
    wins = rs.getInt("wins");
    losses = rs.getInt("losses");
    draws = rs.getInt("draws");
    score = rs.getInt("score");
}
```

Dengan ini statistik yang ditampilkan selalu mengikuti data terbaru yang ada di database.

---

#### Menangani Error

Jika terjadi kesalahan saat mengakses database, program akan menampilkan pesan error pada console.

```java
catch (Exception e) {
    System.out.println(
        "Statistics error: "
        + e.getMessage()
    );
}
```

---

#### Menampilkan Statistik ke GUI

Setelah data berhasil diambil dari database, seluruh informasi ditampilkan menggunakan `JLabel`.

```java
panel.add(new JLabel(
    "Username : " + player.getUsername()
));
```

Untuk menampilkan username pemain.

```java
panel.add(new JLabel("Wins : " + wins));
panel.add(new JLabel("Losses : " + losses));
panel.add(new JLabel("Draws : " + draws));
panel.add(new JLabel("Score : " + score));
```

Keempat label tersebut digunakan untuk menampilkan jumlah kemenangan, kekalahan, hasil seri, dan score pemain.

---

#### Menampilkan Panel ke Frame

Terakhir panel ditambahkan ke dalam frame menggunakan:

```java
add(panel);
```

Sehingga seluruh data statistik dapat ditampilkan pada window Statistics saat dibuka oleh pemain.


TopScorersFrame:

### TopScorersFrame.java

Class `TopScorersFrame` digunakan untuk menampilkan 5 pemain dengan score tertinggi yang tersimpan di database. Data tersebut ditampilkan dalam bentuk tabel menggunakan `JTable`.

Saat tombol **Top Scorers** pada Main Menu ditekan, maka frame ini akan terbuka.

Pertama dibuat objek `PlayerService` yang digunakan untuk mengambil data pemain dari database.

```java
playerService = new PlayerService();
```

Kemudian dibuat nama-nama kolom yang akan ditampilkan pada tabel.

```java
String[] columns = {
    "Username",
    "Wins",
    "Losses",
    "Draws",
    "Score"
};
```

Setelah itu dibuat `DefaultTableModel` sebagai tempat penyimpanan data sebelum ditampilkan ke tabel.

```java
DefaultTableModel model =
    new DefaultTableModel(columns, 0);
```

#### TODO: Get Top 5 players from playerService

Pada bagian ini dilakukan pengambilan data 5 pemain dengan score tertinggi dari database menggunakan method `getTopFiveScorers()` yang terdapat pada class `PlayerService`.

```java
ArrayList<Player> players =
    playerService.getTopFiveScorers();
```

Data yang diperoleh akan disimpan dalam `ArrayList<Player>`.

#### TODO: Add each player data into the table model

Setelah data berhasil diperoleh, dilakukan perulangan untuk memasukkan data setiap pemain ke dalam tabel.

```java
for (Player p : players) {

    model.addRow(new Object[]{
        p.getUsername(),
        p.getWins(),
        p.getLosses(),
        p.getDraws(),
        p.getScore()
    });
}
```

Setiap objek `Player` akan ditambahkan sebagai satu baris pada tabel yang berisi username, jumlah win, loss, draw, dan score.

Setelah semua data masuk ke model, tabel dibuat menggunakan:

```java
table = new JTable(model);
```

Agar tampilan lebih rapi, isi tabel dan header tabel dibuat rata tengah menggunakan `DefaultTableCellRenderer`.

```java
centerRenderer.setHorizontalAlignment(
    SwingConstants.CENTER
);
```

Terakhir, tabel ditampilkan menggunakan `JScrollPane`.

```java
add(new JScrollPane(table));
```

Dengan demikian, pemain dapat melihat daftar 5 pemain dengan score tertinggi yang tersimpan di database.

## Screenshots

<h3 align="center">Login Window</h3>

<p align="center">
  <img src="screenshots/login-window.png" width="600">
</p>

<h3 align="center">Failed Login</h3>

<p align="center">
  <img src="screenshots/login-failed.png" width="600">
</p>

<h3 align="center">Successful Login</h3>

<p align="center">
  <img src="screenshots/login-success.png" width="600">
</p>

<h3 align="center">Main Menu Window</h3>

<p align="center">
  <img src="screenshots/main-menu-window.png" width="600">
</p>

<h3 align="center">Statistics Window</h3>

<p align="center">
  <img src="screenshots/statistics-window.png" width="600">
</p>

<h3 align="center">Top 5 Scorers Window</h3>

<p align="center">
  <img src="screenshots/top-scorers-window.png" width="600">
</p>

<h3 align="center">Game Window</h3>

<p align="center">
  <img src="screenshots/game-window.png" width="600">
</p>

<h3 align="center">Game Result - Win</h3>

<p align="center">
  <img src="screenshots/game-win.png" width="600">
</p>

<h3 align="center">Game Result - Lose</h3>

<p align="center">
  <img src="screenshots/game-lose.png" width="600">
</p>

<h3 align="center">Game Result - Draw</h3>

<p align="center">
  <img src="screenshots/game-draw.png" width="600">
</p>

## Video Link
YouTube: https://youtu.be/p3T-FfiDuUE
