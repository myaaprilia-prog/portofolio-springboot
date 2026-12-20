package com.portofolio.model;

public class Profile {
    private String nama;
    private String nim;
    private String programStudi;
    private String institusi;
    private String foto;
    private String deskripsi;
    private String email;
    private String github;

    public Profile() {}

    public Profile(String nama, String nim, String programStudi, String institusi,
                   String foto, String deskripsi, String email, String github) {
        this.nama = nama;
        this.nim = nim;
        this.programStudi = programStudi;
        this.institusi = institusi;
        this.foto = foto;
        this.deskripsi = deskripsi;
        this.email = email;
        this.github = github;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }
    public String getInstitusi() { return institusi; }
    public void setInstitusi(String institusi) { this.institusi = institusi; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public String getDescription() { return deskripsi; }
    public void setDescription(String description) { this.deskripsi = description; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }
}
