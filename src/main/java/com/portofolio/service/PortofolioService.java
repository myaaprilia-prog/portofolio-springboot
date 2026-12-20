package com.portofolio.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.portofolio.model.ContactMessage;
import com.portofolio.model.Profile;
import com.portofolio.model.Project;
import com.portofolio.model.Skill;

@Service
public class PortofolioService {
    private final Profile profile = new Profile(
        "Mya Aprilia Melani Putri",
        "202515039",
        "Teknologi Rekayasa Perangkat Lunak",
        "Politeknik Kelapa Sawit Citra Widya Edukasi",
        "/images/profile.svg",
        "Saya adalah mahasiswa Teknologi Rekayasa Perangkat Lunak yang tertarik pada pengembangan aplikasi, desain antarmuka, dan pemanfaatan teknologi untuk menyelesaikan masalah.",
        "myaaprilia685@gmail.com",
        "https://github.com/myaaprilia-prog"
    );

    private final List<Skill> skills = List.of(
        new Skill("Java", "Dasar"),
        new Skill("HTML & CSS", "Dasar"),
        new Skill("MySQL", "Dasar"),
        new Skill("Spring Boot", "Dasar"),
        new Skill("UI/UX Design", "Menengah"),
        new Skill("Figma", "Menengah")
    );

    private final List<Project> projects = new ArrayList<>();
    private final List<ContactMessage> messages = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(5);

    public PortofolioService() {
        projects.add(new Project(1L, "SawiTara",
            "Perancangan UI/UX aplikasi untuk membantu pengelolaan persediaan barang operasional perkebunan kelapa sawit.",
            "Figma, UI/UX Design"));
        projects.add(new Project(2L, "ROOMIE",
            "Aplikasi pemesanan ruangan dan lapangan kampus untuk membantu proses reservasi fasilitas.",
            "Next.js, Prisma, MySQL"));
        projects.add(new Project(3L, "Data Inventory Minimarket",
            "Aplikasi Java untuk mengelola data barang minimarket dengan konsep pemrograman berorientasi objek.",
            "Java, OOP, ArrayList"));
        projects.add(new Project(4L, "Web Portofolio Pribadi",
            "Aplikasi portofolio web pribadi dengan tampilan HTML Thymeleaf dan endpoint REST JSON yang diuji menggunakan HTTPie.",
            "Java, Spring Boot, Thymeleaf, REST API"));
    }

    public Profile getProfile() { return profile; }
    public List<Skill> getSkills() { return skills; }
    public List<Project> getProjects() { return projects; }
    public Optional<Project> findProject(Long id) {
        return projects.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
    public Project addProject(Project project) {
        project.setId(nextId.getAndIncrement());
        projects.add(project);
        return project;
    }
    public Optional<Project> updateProject(Long id, Project updated) {
        return findProject(id).map(existing -> {
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return existing;
        });
    }
    public boolean deleteProject(Long id) {
        return projects.removeIf(project -> project.getId().equals(id));
    }
    public ContactMessage addMessage(ContactMessage message) {
        messages.add(message);
        return message;
    }
}
