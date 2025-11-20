package com.upskillfuture.upskillfuture2030plus.config;

import com.upskillfuture.upskillfuture2030plus.entity.Matricula;
import com.upskillfuture.upskillfuture2030plus.entity.NivelCarreira;
import com.upskillfuture.upskillfuture2030plus.entity.NivelTrilha;
import com.upskillfuture.upskillfuture2030plus.entity.RiscoAutomacao;
import com.upskillfuture.upskillfuture2030plus.entity.StatusMatricula;
import com.upskillfuture.upskillfuture2030plus.entity.Trilha;
import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import com.upskillfuture.upskillfuture2030plus.repository.TrilhaRepository;
import com.upskillfuture.upskillfuture2030plus.repository.UsuarioRepository;
import com.upskillfuture.upskillfuture2030plus.repository.MatriculaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final TrilhaRepository trilhaRepository;
        private final MatriculaRepository matriculaRepository;

    @Override
    public void run(String... args) {
                if (usuarioRepository.count() == 0) {
                        List<Usuario> usuarios = List.of(
                    Usuario.builder()
                            .nome("Lia Andrade")
                            .email("lia.andrade@futuro.com")
                            .areaAtuacao("Tecnologia")
                            .nivelCarreira(NivelCarreira.PLENO)
                            .riscoAutomacao(RiscoAutomacao.MEDIO)
                            .build(),
                    Usuario.builder()
                            .nome("Mateus Sato")
                            .email("mateus.sato@futuro.com")
                            .areaAtuacao("Saúde")
                            .nivelCarreira(NivelCarreira.EM_TRANSICAO)
                            .riscoAutomacao(RiscoAutomacao.ALTO)
                            .build(),
                    Usuario.builder()
                            .nome("Ana Beatriz Lima")
                            .email("ana.lima@futuro.com")
                            .areaAtuacao("Finanças")
                            .nivelCarreira(NivelCarreira.SENIOR)
                            .riscoAutomacao(RiscoAutomacao.MEDIO)
                            .build()
            );
                        usuarioRepository.saveAll(usuarios);
        }

        if (trilhaRepository.count() == 0) {
            List<Trilha> trilhas = List.of(
                    Trilha.builder()
                            .nome("Fundamentos de IA Generativa")
                            .descricao("Entenda como projetar soluções com IA generativa ética e responsável.")
                            .nivel(NivelTrilha.INTERMEDIARIO)
                            .cargaHoraria(40)
                            .focoPrincipal("Inteligência Artificial")
                            .ativo(true)
                            .build(),
                    Trilha.builder()
                            .nome("Data Storytelling para Líderes")
                            .descricao("Transforme dados complexos em narrativas estratégicas.")
                            .nivel(NivelTrilha.AVANCADO)
                            .cargaHoraria(32)
                            .focoPrincipal("Análise de Dados")
                            .ativo(true)
                            .build(),
                    Trilha.builder()
                            .nome("Liderança Empática em Ambientes Híbridos")
                            .descricao("Desenvolva habilidades socioemocionais para liderar times distribuídos.")
                            .nivel(NivelTrilha.INICIANTE)
                            .cargaHoraria(24)
                            .focoPrincipal("Soft Skills 2030")
                            .ativo(true)
                            .build(),
                    Trilha.builder()
                            .nome("Design de Soluções Sustentáveis")
                            .descricao("Integre sustentabilidade e impacto social em produtos digitais.")
                            .nivel(NivelTrilha.INTERMEDIARIO)
                            .cargaHoraria(28)
                            .focoPrincipal("Sustentabilidade")
                            .ativo(true)
                            .build()
            );
                        trilhaRepository.saveAll(trilhas);
                }

                if (matriculaRepository.count() == 0) {
                        List<Usuario> usuarios = usuarioRepository.findAll();
                        List<Trilha> trilhas = trilhaRepository.findAll();

                        if (!usuarios.isEmpty() && !trilhas.isEmpty()) {
                                List<Matricula> matriculas = List.of(
                                                Matricula.builder()
                                                                .usuario(usuarios.get(0))
                                                                .trilha(trilhas.get(0))
                                                                .status(StatusMatricula.ATIVA)
                                                                .build(),
                                                Matricula.builder()
                                                                .usuario(usuarios.get(1 % usuarios.size()))
                                                                .trilha(trilhas.get(1 % trilhas.size()))
                                                                .status(StatusMatricula.ATIVA)
                                                                .build(),
                                                Matricula.builder()
                                                                .usuario(usuarios.get(2 % usuarios.size()))
                                                                .trilha(trilhas.get(2 % trilhas.size()))
                                                                .status(StatusMatricula.CONCLUIDA)
                                                                .build()
                                );
                                matriculaRepository.saveAll(matriculas);
                        }
        }
    }
}
