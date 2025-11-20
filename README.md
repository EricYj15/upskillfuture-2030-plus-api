# UpskillFuture 2030+

API RESTful desenvolvida para apoiar iniciativas de upskilling e reskilling focadas nos desafios do trabalho pós-2030. A plataforma conecta profissionais, áreas em transformação e trilhas de aprendizagem estratégicas para reduzir riscos de automação e acelerar transições de carreira.

## Contexto Acadêmico
Este projeto compõe a Global Solution e aborda "O Futuro do Trabalho" com ênfase em personalização de jornadas de aprendizagem, monitoramento de riscos de automação e curadoria de trilhas alinhadas às demandas emergentes.

O escopo também se conecta diretamente aos ODS 4 (Educação de Qualidade), 8 (Trabalho Decente e Crescimento Econômico), 9 (Indústria, Inovação e Infraestrutura) e 10 (Redução das Desigualdades) ao incentivar requalificação acessível, inclusão produtiva e inovação responsável.

## Integrantes do Grupo
- Nome 1 - RM
- Nome 2 - RM
- Nome 3 - RM

## Stack Tecnológica
- Java 21
- Spring Boot 3.2.4 (Web, Data JPA, Validation, DevTools)
- H2 Database (in-memory)
- Springdoc OpenAPI 2.5.0
- Lombok
- Maven 3.9+
- JUnit 5 + Mockito

## Requisitos de Ambiente
1. JDK 21 instalado e configurado (`JAVA_HOME`).
2. Maven 3.9 ou superior disponível no `PATH`.

## Como Executar
```bash
# Linux / macOS
./mvnw clean install
./mvnw spring-boot:run

# Windows PowerShell
./mvnw.cmd clean install
./mvnw.cmd spring-boot:run
```
A execução também pode ser feita com um Maven global (`mvn`) se estiver configurado.
A aplicação sobe em `http://localhost:8080`.

### Console do H2
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:upskillfuture`
- Usuário: `sa`
- Senha: *(vazio)*

## Domínio Principal
### Usuário
- Nome, e-mail único, área de atuação
- Enum de nível de carreira (JUNIOR/PLENO/SENIOR/EM_TRANSICAO)
- Enum de risco de automação (BAIXO/MEDIO/ALTO)
- `dataCadastro` automático

### Trilha
- Nome, descrição, nível (INICIANTE/INTERMEDIARIO/AVANCADO)
- Carga horária em horas, foco principal
- Flag `ativo` para soft delete

## Endpoints Principais
| Método | URI | Descrição |
| --- | --- | --- |
| `POST` | `/usuarios` | Cadastra um usuário |
| `GET` | `/usuarios` | Lista todos os usuários |
| `GET` | `/usuarios/{id}` | Detalha usuário |
| `PUT` | `/usuarios/{id}` | Atualiza usuário |
| `DELETE` | `/usuarios/{id}` | Remove usuário |
| `POST` | `/trilhas` | Cadastra trilha |
| `GET` | `/trilhas` | Lista trilhas |
| `GET` | `/trilhas/{id}` | Detalha trilha |
| `PUT` | `/trilhas/{id}` | Atualiza trilha |
| `DELETE` | `/trilhas/{id}` | Remove trilha |
| `GET` | `/trilhas/foco/{foco}` | Filtra trilhas por foco principal |
| `POST` | `/matriculas` | Inscreve usuário em uma trilha |
| `GET` | `/matriculas` | Lista todas as matrículas |
| `GET` | `/matriculas/{id}` | Detalha matrícula |
| `PUT` | `/matriculas/{id}` | Atualiza status/relacionamentos |
| `DELETE` | `/matriculas/{id}` | Cancela matrícula |
| `GET` | `/matriculas/usuario/{usuarioId}` | Lista matrículas por usuário |
| `GET` | `/matriculas/trilha/{trilhaId}` | Lista matrículas por trilha |

### Payloads Exemplo
**Criar Usuário**
```json
{
  "nome": "Lia Andrade",
  "email": "lia.andrade@futuro.com",
  "areaAtuacao": "Tecnologia",
  "nivelCarreira": "PLENO",
  "riscoAutomacao": "MEDIO"
}
```

**Criar Trilha**
```json
{
  "nome": "Fundamentos de IA Generativa",
  "descricao": "Projetar soluções éticas com IA generativa.",
  "nivel": "INTERMEDIARIO",
  "cargaHoraria": 40,
  "focoPrincipal": "Inteligência Artificial",
  "ativo": true
}
```

**Criar Matrícula (inscrição)**
```json
{
  "usuarioId": 1,
  "trilhaId": 2,
  "status": "ATIVA"
}
```

## Tratamento de Erros
- `400 Bad Request`: violações de validação são retornadas com lista de campos e mensagens.
- `404 Not Found`: `RecursoNaoEncontradoException` para IDs inexistentes.
- `400 Bad Request`: `RegraNegocioException` para regras como e-mail duplicado.

## Dados Iniciais
O `CommandLineRunner` popula automaticamente:
- 3 usuários (Tecnologia, Saúde em transição e Finanças)
- 4 trilhas (IA Generativa, Data Storytelling, Liderança Empática e Sustentabilidade)
- Matrículas conectando perfis e jornadas prioritárias (ex.: IA para tecnologia, Liderança Empática para saúde em transição)

## Documentação Interativa
Após subir a aplicação:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`

## Testes
Execute os testes unitários com:
```bash
mvn test
```
Inclui testes de serviço (`UsuarioServiceImplTest`) cobrindo criação com sucesso e e-mail duplicado.
