# Portfolio Spring Boot

Aplikasi portofolio pribadi menggunakan Spring Boot, Thymeleaf, dan REST API. Data disimpan sementara di memori (`List`), sesuai opsi pada instruksi tugas.

## Persyaratan

- Java 25
- Maven 3.9 atau lebih baru
- VS Code atau IDE Java lainnya

## Cara menjalankan

1. Ekstrak ZIP.
2. Buka folder `portofolio-springboot` di VS Code.
3. Jalankan terminal pada folder project.
4. Jalankan aplikasi dengan Maven:
   ```powershell
   mvn spring-boot:run
   ```
5. Buka http://localhost:8080

Buka `src/main/java/com/portofolio/service/PortofolioService.java`, lalu ganti:

- `ISI_NIM_KAMU`
- `ISI_EMAIL_KAMU`
- `USERNAME_GITHUB`

Periksa kembali deskripsi profil, pendidikan, tingkat keahlian, dan deskripsi proyek agar sesuai dengan pekerjaan yang benar-benar pernah dibuat. Ganti `src/main/resources/static/images/profile.svg` dengan foto pribadi bernama `profile.jpg`, lalu ubah nilai `foto` pada data profil menjadi `/images/profile.jpg`.

## Endpoint

| Method | Endpoint             | Fungsi                  |
| ------ | -------------------- | ----------------------- |
| GET    | `/`                  | Halaman portofolio HTML |
| GET    | `/api/profile`       | Data profil             |
| GET    | `/api/skills`        | Daftar keahlian         |
| GET    | `/api/projects`      | Daftar proyek           |
| GET    | `/api/projects/{id}` | Detail proyek           |
| POST   | `/api/projects`      | Tambah proyek           |
| PUT    | `/api/projects/{id}` | Ubah proyek             |
| DELETE | `/api/projects/{id}` | Hapus proyek            |
| POST   | `/api/contact`       | Terima pesan kontak     |

## Contoh pengujian HTTPie

```bash
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1
http GET :8080/api/projects/999

http POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Deskripsi diperbarui" teknologi="Java"
http DELETE :8080/api/projects/1

http POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"
http POST :8080/api/contact nama="" email="salah" pesan=""
```

HTTPie command line perlu terpasang terpisah. Pastikan aplikasi berjalan sebelum mengirim request.

## Catatan

- Data proyek dan pesan kontak disimpan di memori; data akan kembali ke nilai awal saat aplikasi direstart.
- Project ini adalah starter yang harus diperiksa, disesuaikan, dijalankan, dan dipahami sebelum dikumpulkan.
- Sesuaikan semua data identitas dan pastikan hasil screenshot berasal dari aplikasi yang benar-benar dijalankan.
