# Perbandingan Selection Sort dan Quick Sort pada Pengurutan Kota Berdasarkan Nama Negara

Tugas Besar Analisis Kompleksitas Algoritma (CAK2BAB2) · Studi Kasus No. 32: World Cities Database

## 1. Anggota

| Nama lengkap | NIM | Kontribusi |
|---|---|---|
| Isya Lamlam Al-Sabil | 103022500126 | `City`, `SortStrategy`, `CsvLoader`, `SelectionSort`, `SortMenu`, `Main`, ADR |
| Nadhifa Alfadhilah | 103022500038 | `QuickSort`, `Benchmark`, `Main`, grafik, analisis perbandingan |

Kelas SE-49-01 · Program Studi S1 Rekayasa Perangkat Lunak, Fakultas Informatika, Universitas Telkom · Dosen pengampu: Fauzan Firdaus, S.Kom., M.T.

## 2. Deskripsi Studi Kasus

**User story:** Sebagai pengembang aplikasi logistik, saya ingin mengurutkan daftar kota berdasarkan nama negara, sehingga saya bisa mengelompokkan kota per negara.

- **Dataset:** [World Cities Database](https://www.kaggle.com/datasets/juanmah/world-cities) (Kaggle, `juanmah/world-cities`), berisi 50.250 kota dari 242 negara/wilayah.
- **Kunci pengurutan:** kolom `country` (alfabetis). Kolom pendukung yang dibaca: `city_ascii`, `lat`, `lng`.
- **Fitur:** pengguna memilih algoritma (Selection Sort atau Quick Sort) dan jumlah data, lalu aplikasi menampilkan hasil urut, waktu eksekusi, dan jumlah perbandingan.
- **Ketentuan:** kedua algoritma ditulis sendiri tanpa fungsi sort bawaan Java dan diakses lewat interface yang sama (Strategy Pattern). Pengujian dilakukan pada 6 ukuran data (n = 100 sampai 1.000) dengan skenario best, average, dan worst case.
- **Karakter data:** banyak kota berbagi nama negara yang sama. Hal ini berpengaruh pada Quick Sort (lihat bagian 9).

## 3. Deskripsi Dua Algoritma dan Relevansinya

Kedua algoritma mengimplementasikan interface `SortStrategy` (`name()`, `sort(City[] a)`, `getComparisons()`), sehingga menu dan pengujian dapat menukar algoritma tanpa mengubah kode pemanggil.

### 3.1 Selection Sort (iteratif)

Pada iterasi ke-i, cari elemen dengan negara terkecil pada bagian yang belum terurut (indeks i sampai akhir), lalu tukar ke posisi i.

```
function SelectionSort(a)
  n = length(a)
  for i = 0 to n-2 do
    min = i
    for j = i+1 to n-1 do
      if a[j].country < a[min].country then
        min = j
      endif
    endfor
    swap(a[i], a[min])
  endfor
endfunction
```

- Operasi dasar: perbandingan kunci di loop dalam. Jumlahnya T(n) = (n-1) + (n-2) + ... + 1 = n(n-1)/2, sama untuk semua kondisi data.
- Kompleksitas waktu Θ(n²) pada best, average, dan worst case. Ruang tambahan O(1). Tidak stabil.

### 3.2 Quick Sort (rekursif)

Pilih pivot (elemen terakhir), pindahkan elemen yang negaranya kurang dari atau sama dengan pivot ke kiri, lalu urutkan kedua bagian secara rekursif. Base case: `lo >= hi` (rentang kosong atau satu elemen).

```
function QuickSort(a, lo, hi)
  if lo >= hi then return
  p = Partition(a, lo, hi)
  QuickSort(a, lo, p-1)
  QuickSort(a, p+1, hi)
endfunction

function Partition(a, lo, hi)
  pivot = a[hi].country
  i = lo - 1
  for j = lo to hi-1 do
    if a[j].country <= pivot then
      i = i + 1
      swap(a[i], a[j])
    endif
  endfor
  swap(a[i+1], a[hi])
  return i + 1
endfunction
```

- Best dan average case: partisi cukup seimbang, T(n) = 2T(n/2) + (n-1), T(1) = 0, sehingga T(n) = n·log₂n - n + 1 = Θ(n log n). Analisis ini mengasumsikan kunci umumnya berbeda.
- Worst case: pivot selalu elemen terbesar atau terkecil (misalnya data sudah terurut), T(n) = T(n-1) + (n-1), sehingga T(n) = n(n-1)/2 = Θ(n²).
- Ruang tambahan (stack rekursi): O(log n) rata-rata, O(n) pada worst case. Tidak stabil.

### 3.3 Relevansi dengan studi kasus

Aplikasi logistik mengurutkan data kota dalam jumlah besar, sehingga perbedaan Θ(n²) dan Θ(n log n) langsung berdampak pada waktu respons. Selection Sort dipakai sebagai pembanding yang waktunya mudah diprediksi, sedangkan Quick Sort mewakili algoritma yang umum dipakai untuk data besar.

## 4. Struktur Proyek

```
Isyalamlam_SE4901_SortingKota/
├── README.md
├── data/
│   └── worldcities.csv
├── screenshots/
│   ├── 01-MenuUtama.png
│   ├── 02-SelectionSort.png
│   ├── 03-QuickSort.png
│   ├── 04-Pengujian.png
│   ├── 05-GrafikWaktu.png
│   ├── 06-GrafikPerbandingan.png
│   └── 07-WaktuN1000.png
└── src/
    ├── Main.java
    ├── SortMenu.java
    ├── CsvLoader.java
    ├── City.java
    ├── SortStrategy.java
    ├── SelectionSort.java
    ├── QuickSort.java
    └── Benchmark.java
```

## 5. Cara Menjalankan

Prasyarat: JDK 21 (diuji dengan Java 21.0.12.1 LTS).

```
git clone https://github.com/isya-lamlam-alsabil/Isyalamlam_SE4901_SortingKota.git
cd Isyalamlam_SE4901_SortingKota
javac -d out src/*.java
java -cp out Main
```

Jalankan perintah dari folder utama proyek agar berkas `data/worldcities.csv` terbaca. Menu yang tersedia:

1. **Urutkan data:** pilih algoritma dan jumlah data (1 sampai 50.250). Aplikasi menampilkan waktu, jumlah perbandingan, status terurut, dan 10 data pertama.
2. **Jalankan pengujian:** menjalankan 6 ukuran data × 3 skenario × 2 algoritma, lalu mencetak tabel hasilnya.
3. **Keluar.**

## 6. Screenshot Aplikasi

**Menu utama.** Saat program dijalankan, aplikasi memuat 50.250 kota dari CSV dan menampilkan pilihan menu.

![Menu utama](screenshots/01-MenuUtama.png)

**Selection Sort.** Pengurutan 1.000 data dengan Selection Sort. Aplikasi menampilkan waktu, jumlah perbandingan (499.500, sama dengan n(n-1)/2), `Terurut: true`, dan 10 kota pertama yang sudah urut berdasarkan negara.

![Selection Sort](screenshots/02-SelectionSort.png)

**Quick Sort.** Pengurutan dengan data dan jumlah yang sama. Jumlah perbandingannya jauh lebih sedikit daripada Selection Sort, dan hasil urutnya sama.

![Quick Sort](screenshots/03-QuickSort.png)

**Pengujian.** Hasil menu pengujian: waktu rata-rata (µs) dan jumlah perbandingan untuk setiap ukuran data, skenario, dan algoritma.

![Hasil pengujian](screenshots/04-Pengujian.png)

Catatan membaca screenshot: waktu pada menu "Urutkan data" lebih besar daripada waktu di tabel pengujian karena menu itu hanya menjalankan satu kali tanpa pemanasan JIT. Jumlah perbandingan Quick Sort di menu juga bisa sedikit berbeda dari tabel pengujian karena sampel datanya diacak dengan cara yang berbeda dari `Benchmark`. Jumlah perbandingan Selection Sort selalu n(n-1)/2.

## 7. Hasil Pengujian dan Grafik Running Time

### 7.1 Metode pengujian

- Data uji diambil dari dataset asli (50.250 kota) dengan pengacakan seed tetap (42), lalu diambil n elemen pertama.
- Ukuran data: 100, 200, 400, 600, 800, dan 1.000.
- **Best:** data diurutkan lalu disusun ulang sehingga pivot setiap partisi jatuh di batas kelompok negara yang paling dekat dengan tengah.
- **Average:** data acak.
- **Worst:** data sudah terurut berdasarkan negara, sehingga pivot terakhir selalu elemen terbesar.
- Waktu diukur dengan `System.nanoTime()` hanya pada proses pengurutan. Setiap pengujian diawali 20 kali pemanasan, lalu diambil rata-rata dari 10 eksekusi. Hasil diperiksa terurut sebelum dicatat.
- Perangkat uji: ROG Strix, AMD Ryzen 7 4800H, RAM 24 GB, Windows.

### 7.2 Tabel hasil

Format: waktu rata-rata (µs) / jumlah perbandingan.

**Skenario Best**

| n | Selection Sort | Quick Sort |
|---|---|---|
| 100 | 42,75 / 4.950 | 19,72 / 608 |
| 200 | 161,68 / 19.900 | 22,94 / 1.795 |
| 400 | 376,29 / 79.800 | 73,48 / 5.464 |
| 600 | 794,04 / 179.700 | 92,32 / 11.200 |
| 800 | 1.421,13 / 319.600 | 162,76 / 18.388 |
| 1.000 | 2.223,91 / 499.500 | 258,66 / 28.153 |

**Skenario Average**

| n | Selection Sort | Quick Sort |
|---|---|---|
| 100 | 37,78 / 4.950 | 13,11 / 711 |
| 200 | 93,55 / 19.900 | 27,42 / 2.246 |
| 400 | 381,46 / 79.800 | 56,66 / 6.649 |
| 600 | 886,19 / 179.700 | 121,22 / 13.366 |
| 800 | 1.615,78 / 319.600 | 193,77 / 20.713 |
| 1.000 | 2.415,68 / 499.500 | 315,11 / 31.852 |

**Skenario Worst**

| n | Selection Sort | Quick Sort |
|---|---|---|
| 100 | 34,29 / 4.950 | 51,92 / 4.950 |
| 200 | 78,55 / 19.900 | 117,26 / 19.900 |
| 400 | 347,79 / 79.800 | 500,47 / 79.800 |
| 600 | 787,21 / 179.700 | 1.079,47 / 179.700 |
| 800 | 1.462,32 / 319.600 | 2.049,37 / 319.600 |
| 1.000 | 2.211,77 / 499.500 | 3.077,55 / 499.500 |

### 7.3 Grafik

**Waktu eksekusi.** Ketiga skenario memakai skala sumbu Y yang sama supaya bisa dibandingkan langsung. Pada Best dan Average garis Quick Sort jauh di bawah Selection Sort. Pada Worst kedua garis melengkung ke atas dan Quick Sort berada di atas Selection Sort.

![Grafik waktu](screenshots/05-GrafikWaktu.png)

**Jumlah perbandingan.** Kurva Selection Sort identik di ketiga skenario karena jumlah perbandingannya hanya bergantung pada n. Pada Worst kedua garis berimpit karena jumlah perbandingannya persis sama.

![Grafik perbandingan](screenshots/06-GrafikPerbandingan.png)

**Waktu pada n = 1.000.** Quick Sort 8,6 kali lebih cepat pada Best dan 7,7 kali lebih cepat pada Average, tetapi 1,4 kali lebih lambat pada Worst.

![Waktu pada n = 1.000](screenshots/07-WaktuN1000.png)

## 8. Rangkuman Kelas Kompleksitas

| Algoritma | Best | Average | Worst | Ruang tambahan |
|---|---|---|---|---|
| Selection Sort (iteratif) | Θ(n²) | Θ(n²) | Θ(n²) | O(1) |
| Quick Sort (rekursif) | Θ(n log n) | Θ(n log n) | Θ(n²) | O(log n) rata-rata, O(n) worst case |

Hasil empiris sesuai teori untuk Selection Sort (perbandingan selalu n(n-1)/2) dan untuk worst case Quick Sort (perbandingan persis n(n-1)/2). Pada Best dan Average, pertumbuhan Quick Sort berada di antara n log n dan n² karena nama negara yang kembar (bagian 9.5).

## 9. Analisis Perbandingan

**9.1 Selection Sort.** Jumlah perbandingan tepat n(n-1)/2 di semua skenario (499.500 untuk n = 1.000), sesuai Θ(n²). Saat n naik dari 400 ke 800, waktunya naik 3,8 sampai 4,2 kali di ketiga skenario, mendekati 4 kali seperti pola kuadratik. Waktu antar skenario relatif sama pada n besar (2.223,91; 2.415,68; dan 2.211,77 µs pada n = 1.000) karena algoritma ini selalu memeriksa seluruh sisa data apa pun urutan awalnya.

**9.2 Quick Sort worst case.** Pada data terurut, pivot terakhir selalu elemen terbesar sehingga partisi terbagi n-1 dan 0. Perbandingannya persis n(n-1)/2, sama dengan Selection Sort di semua ukuran. Waktunya naik sekitar 4,1 kali saat n berlipat dua (500,47 µs pada n = 400 menjadi 2.049,37 µs pada n = 800), sesuai Θ(n²). Karena ada beban pemanggilan rekursif dan penukaran, Quick Sort di skenario ini sekitar 1,4 kali lebih lambat daripada Selection Sort (3.077,55 vs 2.211,77 µs pada n = 1.000).

**9.3 Quick Sort average case.** Pada data acak, perbandingan jauh lebih kecil (31.852 pada n = 1.000, sekitar 15,7 kali lebih sedikit dari Selection Sort). Waktunya 7,7 kali lebih cepat pada n = 1.000, dan keunggulannya membesar seiring bertambahnya n.

**9.4 Quick Sort best case.** Dengan susunan data yang membuat pivot jatuh mendekati tengah, perbandingan turun menjadi 28.153 pada n = 1.000, sekitar 11 sampai 20% di bawah Average pada semua ukuran data (misalnya 608 vs 711 pada n = 100). Selisihnya relatif kecil karena sebagian besar perbandingan berasal dari kota dengan negara yang sama, yang tidak bisa dihindari dengan mengatur pivot.

**9.5 Pengaruh nama negara yang kembar.** Perbandingan Quick Sort pada Average (31.852 untuk n = 1.000) sekitar 3,2 kali lebih besar daripada n·log₂n (sekitar 9.966). Partisi yang dipakai selalu mengirim elemen yang sama dengan pivot ke sisi kiri, sehingga kota-kota dengan negara yang sama tidak pernah terpisah. Satu kelompok berisi k kota dari negara yang sama membutuhkan tepat k(k-1)/2 perbandingan di dalam kelompoknya. Pada sampel n = 1.000 terdapat 135 negara, dan jumlah k(k-1)/2 dari semua kelompok adalah 23.353, sekitar 73% dari 31.852 perbandingan. Bagian ini tumbuh kuadratik terhadap n, sehingga saat n naik dari 400 ke 800 perbandingan Quick Sort naik 3,1 kali (6.649 menjadi 20.713), lebih cepat daripada pola n log n murni yang sekitar 2,2 kali. Jadi pada data ini Quick Sort jauh lebih efisien daripada Selection Sort, tetapi pertumbuhannya berada di antara n log n dan n².

**9.6 Catatan waktu eksekusi.** Pada ukuran kecil ada hasil waktu yang tidak mengikuti pola (misalnya Selection Sort n = 200 skenario Best 161,68 µs padahal Average 93,55 µs, dengan jumlah perbandingan identik). Ini disebabkan fluktuasi pengukuran (kompilasi JIT dan cache), bukan perbedaan algoritma. Karena itu jumlah perbandingan dipakai sebagai bukti utama dan waktu sebagai pendukung.

## 10. Architecture Decision Record (ADR)

**Judul:** Pemilihan algoritma pengurutan kota berdasarkan nama negara · **Status:** Diusulkan · **Tanggal:** 29 Desember 2026

**Konteks.** Aplikasi logistik perlu mengurutkan kota berdasarkan nama negara. Dataset besar (50.250 kota) dan banyak kota berbagi nama negara yang sama. Kandidat: Selection Sort dan Quick Sort.

**Keputusan.** Gunakan Quick Sort sebagai algoritma utama dengan strategi penghindar worst case. Selection Sort dipertahankan hanya untuk data sangat kecil atau kebutuhan khusus.

**Alasan.**
1. Pada data acak n = 1.000, Quick Sort melakukan sekitar 15,7 kali lebih sedikit perbandingan dan 7,7 kali lebih cepat daripada Selection Sort, dengan keunggulan yang membesar seiring ukuran data.
2. Untuk seluruh dataset (n = 50.250), Selection Sort memerlukan n(n-1)/2, sekitar 1,26 miliar perbandingan. Quick Sort jauh lebih sedikit, walaupun di atas batas ideal n·log₂n (sekitar 785.000) karena nama negara yang kembar.
3. Worst case Quick Sort (Θ(n²)) sama buruknya dengan Selection Sort, tetapi hanya terjadi pada pemilihan pivot yang buruk dan dapat dicegah. Pada Selection Sort kompleksitas kuadratik terjadi selalu.

**Strategi menghindari worst case.**
1. Pivot acak atau median-of-three, supaya data terurut tidak menghasilkan partisi n-1 dan 0.
2. Three-way partition, yang mengelompokkan elemen sama dengan pivot dalam satu langkah. Paling relevan karena banyak kota berbagi nama negara.
3. Hybrid dengan Insertion Sort untuk partisi kecil.
4. Batas kedalaman rekursi (introsort): beralih ke Heap Sort bila rekursi terlalu dalam, sehingga O(n log n) terjamin.

**Konsekuensi.** Waktu respons stabil dan jauh lebih cepat untuk data besar, tetapi implementasi lebih kompleks dan kinerjanya bergantung pada pemilihan pivot. Kedua algoritma tidak stabil, sehingga bila urutan awal kota di dalam satu negara perlu dijaga, tambahkan kunci kedua (misalnya nama kota) atau gunakan algoritma stabil seperti Merge Sort. Karena kedua algoritma diakses lewat `SortStrategy`, penggantian algoritma tidak mengubah kode pemanggil.

## 11. Referensi

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2009). *Introduction to Algorithms* (3rd ed.). MIT Press.
2. Kaggle. *World Cities Database* (juanmah/world-cities). https://www.kaggle.com/datasets/juanmah/world-cities
