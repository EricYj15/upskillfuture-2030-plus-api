package com.upskillfuture.upskillfuture2030plus.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.upskillfuture.upskillfuture2030plus.dto.usuario.UsuarioInputDTO;
import com.upskillfuture.upskillfuture2030plus.entity.NivelCarreira;
import com.upskillfuture.upskillfuture2030plus.entity.RiscoAutomacao;
import com.upskillfuture.upskillfuture2030plus.entity.Usuario;
import com.upskillfuture.upskillfuture2030plus.exception.RegraNegocioException;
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
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private UsuarioInputDTO input;

    @BeforeEach
    void setUp() {
        input = new UsuarioInputDTO();
        input.setNome("Teste Futuro");
        input.setEmail("teste@futuro.com");
        input.setAreaAtuacao("Tecnologia");
        input.setNivelCarreira(NivelCarreira.JUNIOR);
        input.setRiscoAutomacao(RiscoAutomacao.BAIXO);
    }

    @Test
    void deveCriarUsuarioComSucesso() {
        Usuario entidadeSalva = Usuario.builder()
                .id(1L)
                .nome(input.getNome())
                .email(input.getEmail())
                .areaAtuacao(input.getAreaAtuacao())
                .nivelCarreira(input.getNivelCarreira())
                .riscoAutomacao(input.getRiscoAutomacao())
                .dataCadastro(LocalDate.now())
                .build();

        when(usuarioRepository.findByEmailIgnoreCase(input.getEmail())).thenReturn(Optional.empty());
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(entidadeSalva);

        var resultado = usuarioService.criar(input);

        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getEmail()).isEqualTo(input.getEmail());
        assertThat(resultado.getDataCadastro()).isNotNull();
    }

    @Test
    void deveLancarErroQuandoEmailJaExistir() {
        Usuario existente = new Usuario();
        existente.setId(99L);
        existente.setEmail(input.getEmail());

        when(usuarioRepository.findByEmailIgnoreCase(input.getEmail())).thenReturn(Optional.of(existente));

        assertThatThrownBy(() -> usuarioService.criar(input))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("E-mail já cadastrado");
    }
}
