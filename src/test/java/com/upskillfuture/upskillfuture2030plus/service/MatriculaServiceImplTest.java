package com.upskillfuture.upskillfuture2030plus.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.upskillfuture.upskillfuture2030plus.dto.matricula.MatriculaInputDTO;
import com.upskillfuture.upskillfuture2030plus.entity.Matricula;
import com.upskillfuture.upskillfuture2030plus.entity.StatusMatricula;
import com.upskillfuture.upskillfuture2030plus.entity.Trilha;
import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import com.upskillfuture.upskillfuture2030plus.exception.RecursoNaoEncontradoException;
import com.upskillfuture.upskillfuture2030plus.repository.MatriculaRepository;
import com.upskillfuture.upskillfuture2030plus.repository.TrilhaRepository;
import com.upskillfuture.upskillfuture2030plus.repository.UsuarioRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MatriculaServiceImplTest {

    @Mock
    private MatriculaRepository matriculaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private TrilhaRepository trilhaRepository;

    @InjectMocks
    private MatriculaServiceImpl matriculaService;

    private Usuario usuario;
    private Trilha trilha;
    private MatriculaInputDTO input;

    @BeforeEach
    void setUp() {
        usuario = Usuario.builder().id(1L).nome("Lia Andrade").build();
        trilha = Trilha.builder().id(2L).nome("IA Generativa").ativo(true).build();

        input = new MatriculaInputDTO();
        input.setUsuarioId(1L);
        input.setTrilhaId(2L);
        input.setStatus(StatusMatricula.ATIVA);
    }

    @Test
    void deveCriarMatriculaComSucesso() {
        Matricula persisted = Matricula.builder()
                .id(10L)
                .usuario(usuario)
                .trilha(trilha)
                .status(StatusMatricula.ATIVA)
                .dataInscricao(LocalDate.now())
                .build();

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(trilhaRepository.findById(2L)).thenReturn(Optional.of(trilha));
        when(matriculaRepository.save(any(Matricula.class))).thenReturn(persisted);

        var dto = matriculaService.criar(input);

        assertThat(dto.getId()).isEqualTo(10L);
        assertThat(dto.getUsuarioId()).isEqualTo(1L);
        assertThat(dto.getTrilhaNome()).isEqualTo("IA Generativa");
    }

    @Test
    void deveFalharQuandoUsuarioNaoExiste() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> matriculaService.criar(input))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessageContaining("Usuário não encontrado");
    }
}
