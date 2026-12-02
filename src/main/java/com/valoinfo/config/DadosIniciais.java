package com.valoinfo.config;

import com.valoinfo.model.ContaRiot;
import com.valoinfo.model.Personagem;
import com.valoinfo.repository.PersonagemRepository;
import com.valoinfo.service.ContaRiotService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DadosIniciais implements CommandLineRunner {

    private final PersonagemRepository personagemRepository;
    private final ContaRiotService contaRiotService;

    @Value("${ADMIN_NICK:}")
    private String adminNick;

    @Value("${ADMIN_SENHA:}")
    private String adminSenha;

    public DadosIniciais(PersonagemRepository personagemRepository,
                         ContaRiotService contaRiotService) {
        this.personagemRepository = personagemRepository;
        this.contaRiotService = contaRiotService;
    }

    @Override
    public void run(String... args) {
        if (personagemRepository.count() == 0) {
            personagemRepository.save(new Personagem("Jett", "Duelista",
                    "Jett e uma duelista sul-coreana extremamente agil. Usa o vento para dar impulsos no ar, criar cortinas de fumaca rapidas e eliminar inimigos com facas voadoras letais.",
                    "https://static.wikia.nocookie.net/valorant-lore/images/2/24/Jett_-_Full_body.png/revision/latest/scale-to-width-down/1000?cb=20241030123829"));
            personagemRepository.save(new Personagem("Sova", "Iniciador",
                    "Sova e um arqueiro russo especialista em rastreamento. Usa um dardo revelador e um drone para localizar inimigos atraves das paredes e elimina-los a distancia.",
                    "https://static.wikia.nocookie.net/valorant-lore/images/5/58/Sova_-_Full_body.png/revision/latest/scale-to-width-down/1000?cb=20241030123543"));
            personagemRepository.save(new Personagem("Brimstone", "Controlador",
                    "Brimstone e um comandante americano que lidera a equipe usando suporte tatico orbital. Posiciona fumacas de longa duracao, lanca um sinalizador que aumenta a cadencia de tiro dos aliados e dispara um laser orbital devastador.",
                    "https://static.wikia.nocookie.net/valorant-lore/images/9/9b/Brimstone_-_Full_body.png/revision/latest/scale-to-width-down/1000?cb=20241030122918"));
            personagemRepository.save(new Personagem("Cypher", "Sentinela",
                    "Cypher e um espiao marroquino especialista em vigilancia e controle de informacao. Espalha fios de tropeco invisiveis, lanca cameras para vigiar areas remotas e revela a posicao de todos os inimigos vivos com sua habilidade suprema.",
                    "https://static.wikia.nocookie.net/valorant-lore/images/e/e5/Cypher_-_Full_body.png/revision/latest/scale-to-width-down/1000?cb=20241030123423"));
        }

        if (!adminNick.isBlank() && !adminSenha.isBlank()) {
            try {
                ContaRiot admin = new ContaRiot();
                admin.setNick(adminNick);
                admin.setPassword(adminSenha);
                contaRiotService.cadastrar(admin);
            } catch (IllegalArgumentException e) {
                // admin ja existe, nada a fazer
            }
        }
    }
}