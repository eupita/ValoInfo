package com.valoinfo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "conta_riot")
public class ContaRiot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe o nick")
    @Size(min = 3, max = 30, message = "O nick deve ter de 3 a 30 caracteres")
    @Column(unique = true, nullable = false, length = 30)
    private String nick;

    @NotBlank(message = "Informe a senha")
    @Column(nullable = false, length = 100)
    private String password;

    public ContaRiot() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNick() { return nick; }
    public void setNick(String nick) { this.nick = nick; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}