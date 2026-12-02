package com.valoinfo.service;

import com.valoinfo.model.ContaRiot;
import com.valoinfo.repository.ContaRiotRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ContaRiotService {

    private final ContaRiotRepository contaRiotRepository;
    private final PasswordEncoder passwordEncoder;

    public ContaRiotService(ContaRiotRepository contaRiotRepository,
                            PasswordEncoder passwordEncoder) {
        this.contaRiotRepository = contaRiotRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ContaRiot cadastrar(ContaRiot conta) {
        if (contaRiotRepository.existsByNick(conta.getNick())) {
            throw new IllegalArgumentException("Esse nick ja esta em uso");
        }
        conta.setPassword(passwordEncoder.encode(conta.getPassword()));
        return contaRiotRepository.save(conta);
    }

    public Optional<ContaRiot> autenticar(String nick, String senha) {
        return contaRiotRepository.findByNick(nick)
                .filter(conta -> passwordEncoder.matches(senha, conta.getPassword()));
    }
}