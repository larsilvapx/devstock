DevStock --- API de Gestão de Ativos de TI
API REST desenvolvida com Java e Spring Boot para gerenciar ativos de TI
e apoiar o processo de onboarding de desenvolvedores.

O DevStock nasceu como um projeto prático de aprendizado backend,
inspirado em necessidades reais de controle de ativos de TI. A aplicação
permite gerenciar notebooks, desenvolvedores, kits de equipamentos,
processos de onboarding, entregas, devoluções, ocorrências e histórico
de movimentações.

Além da implementação da API, o projeto evoluiu para incluir testes
automatizados, ambiente containerizado e integração do PostgreSQL com
GitHub Copilot por meio do Model Context Protocol (MCP).
Objetivos do projeto
- Aplicar conceitos de desenvolvimento backend em um cenário próximo
  ao ambiente corporativo.
- Desenvolver uma API REST organizada em camadas.
- Implementar regras de negócio e validações.
- Trabalhar com persistência relacional utilizando PostgreSQL e JPA.
- Melhorar a qualidade por meio de testes automatizados.
- Explorar Docker, Testcontainers e integração de ferramentas de
  desenvolvimento com MCP.
Tecnologias utilizadas
Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- Maven
Banco de dados e infraestrutura
- PostgreSQL 18
- Docker
- Docker Compose
- Testcontainers
Documentação e testes
- Springdoc OpenAPI
- Swagger UI
- JUnit 5
- Mockito
- MockMvc
Ferramentas e integração com IA
- Git e GitHub
- Visual Studio Code
- GitHub Copilot
- Model Context Protocol (MCP)
- PostgreSQL MCP (@microsoft/postgres-mcp)
- Node.js 24.11.1
Consulte o pom.xml para verificar as versões exatas das dependências
Java utilizadas no projeto.

Funcionalidades implementadas
Gerenciamento de notebooks
- Listagem de notebooks cadastrados.
- Consulta de notebook por identificador.
- Cadastro e atualização de notebooks.
- Exclusão respeitando as restrições de integridade do banco.
- Validação de unicidade do número de série.
- Patrimônio opcional.
- Controle de status do equipamento.
Gerenciamento de desenvolvedores
- Cadastro e listagem de desenvolvedores.
- Consulta por identificador.
- Controle de informações cadastrais.
- Validação de duplicidade de e-mail e matrícula.
Gerenciamento de kits
- Cadastro e gerenciamento de kits.
- Associação de itens aos kits.
- Organização dos equipamentos que compõem cada kit.
- Utilização dos itens cadastrados na preparação do onboarding.
Processo de onboarding
- Criação de onboarding vinculando desenvolvedor e kit.
- Associação dos itens do kit ao processo.
- Identificação do notebook pelo número de série.
- Verificação da disponibilidade do notebook antes de associá-lo ao
  onboarding.
- Impedimento de novo onboarding enquanto existir outro em andamento
  para o mesmo desenvolvedor.
- Preservação do histórico de onboardings anteriores.
- Consulta de todos os onboardings e consulta por identificador.
- Confirmação da entrega dos equipamentos.
- Registro da data e do responsável pela entrega.
- Atualização do notebook para EM_USO após a entrega.
- Confirmação da devolução dos equipamentos.
- Registro da situação individual dos itens devolvidos.
- Atualização do status do notebook conforme sua condição física.
- Encerramento do onboarding após a devolução.
Regras de devolução
  Situação do item    Status resultante do notebook
  BOM_ESTADO        DISPONIVEL
DANIFICADO        MANUTENCAO
NAO_APRESENTADO   Permanece EM_USO

Quando um notebook é marcado como NAO_APRESENTADO, o onboarding pode
ser encerrado, mas o notebook permanece EM_USO e não recebe uma
movimentação de devolução.
Histórico de movimentações
A aplicação registra e consulta movimentações relacionadas aos
notebooks.

  Tipo           Descrição
  ENTREGA      Registro da entrega do notebook ao desenvolvedor.
DEVOLUCAO    Registro da devolução física do notebook.
OCORRENCIA   Registro de ocorrências relacionadas ao equipamento.

Regras implementadas:
- Entregas e devoluções são registradas automaticamente durante os
  respectivos processos de onboarding.
- Ocorrências podem ser registradas independentemente da existência de
  onboarding.
- O registro de ocorrência não altera automaticamente o status do
  notebook.
- O histórico por notebook é apresentado da movimentação mais recente
  para a mais antiga.
Cada movimentação armazena notebook, onboarding associado quando
aplicável, tipo, data e hora, responsável e observação.
Arquitetura
A aplicação utiliza uma organização em camadas para separar
responsabilidades:
  Camada                              Responsabilidade
  Controller                          Receber requisições HTTP e retornar
respostas da API.

  Service                             Centralizar as regras de negócio.

  Repository                          Realizar operações de persistência
por meio do Spring Data JPA.

  Entity                              Representar as entidades
persistidas no banco.

  DTO                                 Organizar e validar os dados de
entrada e saída.

  Exception                           Organizar exceções específicas e o
tratamento de erros.

  Enum                                Padronizar valores utilizados nas
regras de negócio.
Config                              Centralizar configurações da
aplicação.
Essa separação facilita a manutenção, a evolução das funcionalidades e a
realização de testes.
Banco de dados
O PostgreSQL é utilizado para armazenar as informações da aplicação. O
modelo contempla as seguintes entidades:
- desenvolvedor
- notebook
- kit
- kit_item
- onboarding
- onboarding_item
- movimentacao
Relacionamentos principais
- Um desenvolvedor pode possuir vários registros de onboarding ao
  longo do tempo.
- Um kit pode conter diversos itens.
- Um onboarding está associado a um desenvolvedor e a um kit.
- Um onboarding possui seus próprios itens, preservando as informações
  do processo.
- Um item de onboarding pode estar associado a um notebook.
- Uma movimentação está vinculada a um notebook e pode estar associada
  a um onboarding.
Ponto de atenção técnico: durante a inspeção do schema por meio do
PostgreSQL MCP, foi observada uma divergência entre o relacionamento
declarado na entidade JPA e as chaves estrangeiras encontradas no
banco: não foi identificada uma FK de movimentacao.onboarding_id
para onboarding. Essa divergência permanece como item de
investigação e não deve ser considerada corrigida.

Endpoints
A API disponibiliza endpoints REST para gerenciamento de notebooks,
desenvolvedores, kits, onboardings e movimentações.
Notebooks
Endpoint-base: /api/notebooks

  Método   Endpoint                Descrição               Sucesso
  GET      /api/notebooks        Lista notebooks         200 OK
GET      /api/notebooks/{id}   Busca notebook por ID   200 OK
POST     /api/notebooks        Cadastra notebook       201 Created
PUT      /api/notebooks/{id}   Atualiza notebook       200 OK
DELETE   /api/notebooks/{id}   Exclui notebook         204 No Content
Desenvolvedores
Endpoint-base: /api/desenvolvedores
  Método            Endpoint                      Descrição         Sucesso
  GET               /api/desenvolvedores        Lista             200 OK
desenvolvedores   

  GET               /api/desenvolvedores/{id}   Busca             200 OK
desenvolvedor por
ID                
POST              /api/desenvolvedores        Cadastra          200 OK
desenvolvedor
Kits
Endpoint-base: /api/kits

  Método   Endpoint           Descrição          Sucesso
  GET      /api/kits        Lista kits         200 OK
GET      /api/kits/{id}   Busca kit por ID   200 OK
POST     /api/kits        Cadastra kit       201 Created
PUT      /api/kits/{id}   Atualiza kit       200 OK
Onboarding
Endpoint-base: /api/onboardings
  Método            Endpoint                                      Descrição         Sucesso
  GET               /api/onboardings                            Lista onboardings 200 OK

  GET               /api/onboardings/{id}                       Busca onboarding  200 OK
por ID            

  POST              /api/onboardings                            Cria onboarding   201 Created

  PUT               /api/onboardings/{id}/confirmar-entrega     Confirma entrega  200 OK
dos equipamentos  
PUT               /api/onboardings/{id}/confirmar-devolucao   Confirma          200 OK
devolução dos
equipamentos
O endpoint de criação retorna o recurso criado no corpo da resposta e
informa sua localização no cabeçalho Location.
Movimentações
Endpoint-base: /api/notebooks/{notebookId}
  Método            Endpoint                                      Descrição         Sucesso
  POST              /api/notebooks/{notebookId}/ocorrencias     Registra          201 Created
ocorrência do
notebook          
GET               /api/notebooks/{notebookId}/movimentacoes   Consulta          200 OK
histórico do
notebook
Validações dos DTOs
A aplicação utiliza Jakarta Bean Validation e a anotação @Valid nos
endpoints correspondentes.
  DTO                            Campo                   Regra
  CriarOnboardingRequest       desenvolvedorId       Obrigatório e positivo

  CriarOnboardingRequest       kitId                 Obrigatório e positivo

  ConfirmarEntregaRequest      responsavel           Obrigatório, não pode
estar em branco e
máximo de 150
caracteres

  ConfirmarEntregaRequest      observacao            Opcional, máximo de 500
caracteres

  ConfirmarDevolucaoRequest    responsavel           Obrigatório, não pode
estar em branco e
máximo de 150
caracteres

  ConfirmarDevolucaoRequest    observacao            Opcional, máximo de 500
caracteres

  ConfirmarDevolucaoRequest    itens                 Lista obrigatória e não
vazia

  DevolucaoItemRequest         onboardingItemId      Obrigatório e positivo

  DevolucaoItemRequest         situacao              Obrigatória

  DevolucaoItemRequest         observacao            Opcional, máximo de 500
caracteres

  RegistrarOcorrenciaRequest   responsavel           Obrigatório, não pode
estar em branco e
máximo de 150
caracteres
RegistrarOcorrenciaRequest   observacao            Obrigatória, não pode
estar em branco e
máximo de 500
caracteres
Os itens da lista de devolução também são validados individualmente por
validação em cascata. Requisições inválidas retornam 400 Bad Request,
com resposta padronizada pelo tratamento global de exceções.
Documentação da API --- OpenAPI / Swagger
O projeto utiliza Springdoc OpenAPI para gerar a documentação dos
endpoints REST.

Com a aplicação em execução, os recursos ficam disponíveis em:

  Recurso                      Endereço
  Swagger UI                   http://localhost:8080/swagger-ui/index.html
Especificação OpenAPI JSON   http://localhost:8080/v3/api-docs

A interface permite visualizar endpoints, parâmetros, modelos de
requisição e resposta e executar chamadas diretamente pela documentação.
Captura de tela
Confirme se o arquivo abaixo existe no repositório. Ajuste o caminho
caso a pasta utilizada seja docs/imagens em vez de docs/images.

Exemplos de requisições
Criar onboarding
POST /api/onboardings
{
  "desenvolvedorId": 1,
  "kitId": 1
}
Exemplo ilustrativo de resposta:
{
  "id": 1,
  "desenvolvedorId": 1,
  "kitId": 1,
  "status": "EM_ANDAMENTO",
  "dataCriacao": "2026-11-10T16:20:11"
}
Confirmar entrega
PUT /api/onboardings/2/confirmar-entrega
{
  "responsavel": "Responsável pela entrega",
  "observacao": "Entrega do kit realizada e equipamentos conferidos."
}
A confirmação registra uma movimentação ENTREGA e atualiza o status do
notebook para EM_USO. Uma nova tentativa de confirmar a mesma entrega
é impedida pela regra de negócio, retornando 409 Conflict.
Confirmar devolução
PUT /api/onboardings/3/confirmar-devolucao

O processo registra o responsável, a data da operação e a situação
individual dos itens. O status do notebook é atualizado conforme as
regras de devolução descritas anteriormente.
Registrar ocorrência
POST /api/notebooks/{notebookId}/ocorrencias
{
  "responsavel": "Responsável pelo registro",
  "observacao": "Notebook apresentou falha na inicialização do sistema operacional."
}
O registro de ocorrência não exige vínculo com onboarding e não altera
automaticamente o status do notebook.
Consultar histórico
GET /api/notebooks/{notebookId}/movimentacoes

A API retorna as movimentações do notebook em ordem decrescente de data
e hora. Quando o notebook existe, mas ainda não possui movimentações,
retorna uma lista vazia ([]). Para notebook inexistente, retorna
404 Not Found.
Tratamento de erros
A aplicação possui tratamento global de exceções para padronizar as
respostas HTTP.
  Código HTTP                         Significado
  400 Bad Request                   Requisição malformada, validação ou
parâmetro inválido

  404 Not Found                     Recurso não encontrado

  409 Conflict                      Conflito de cadastro ou violação de
regra de negócio
500 Internal Server Error         Erro inesperado no servidor
O tratamento contempla recursos não encontrados, conflitos de cadastro,
violações de integridade, erros de conversão de parâmetros, falhas de
validação e erros inesperados. As respostas seguem uma estrutura
padronizada com os campos erro e mensagem.
Testes automatizados
O projeto utiliza JUnit 5, Mockito, MockMvc e Testcontainers para
validar regras de negócio, endpoints HTTP, tratamento de erros e
integração com PostgreSQL.

A suíte registrada na última validação contempla 37 testes
automatizados, incluindo 11 testes de integração com PostgreSQL por
meio do Testcontainers.
Cobertura
- Testes unitários das regras de negócio.
- Testes dos controllers com MockMvc.
- Testes do tratamento global de exceções.
- Testes de integração com PostgreSQL em ambiente containerizado.
Resultado da última execução registrada
- 37 testes executados.
- 0 falhas.
- 0 erros.
- BUILD SUCCESS.
O resultado acima representa a última execução registrada no histórico
do projeto. Execute novamente a suíte após alterações para confirmar o
estado atual.

Executando os testes
No Windows PowerShell, na raiz do projeto:
.\mvnw.cmd clean test
Os testes de integração que utilizam Testcontainers dependem de Docker
disponível durante a execução.
Ambiente Docker
O projeto utiliza Docker Compose para facilitar a execução do PostgreSQL
em ambiente local.

A configuração utiliza PostgreSQL 18, com a porta do host 5433 mapeada
para a porta 5432 do container.
Subir o banco de dados
Com Docker Desktop em execução, na raiz do projeto:
docker compose up -d db
Verificar o estado dos serviços:
docker compose ps
O container do banco deve apresentar estado saudável (healthy) antes
de iniciar a aplicação.
Conexão local
  Propriedade     Valor
  Host            localhost ou 127.0.0.1
Porta no host   5433
Banco           devstock
Container       devstock-db
Imagem          postgres:18

Os usuários e senhas devem ser definidos por variáveis de ambiente no
arquivo .env, criado localmente a partir do modelo disponibilizado no
projeto, quando aplicável.

Atenção: não versione o arquivo .env nem publique credenciais
reais. Verifique o .gitignore antes de adicionar arquivos de
configuração.
Integração com IA --- GitHub Copilot e PostgreSQL MCP
Como parte da evolução do projeto, foi configurada a integração do
PostgreSQL com o GitHub Copilot por meio do Model Context Protocol
(MCP).

O objetivo é permitir que o Copilot consulte o contexto real do banco de
dados durante atividades de análise, investigação e desenvolvimento,
reduzindo a dependência de descrições manuais do schema.
Tecnologias utilizadas
- GitHub Copilot.
- Visual Studio Code.
- PostgreSQL MCP (@microsoft/postgres-mcp).
- PostgreSQL 18.7.
- Node.js 24.11.1.
Configuração
O servidor MCP está configurado no workspace do VS Code por meio do
arquivo:

.vscode/mcp.json

O perfil de conexão utilizado é:

  Propriedade      Configuração
  Perfil           devstock
Host             127.0.0.1
Porta            5433
Banco            devstock
Usuário          devstock_mcp_ro
Modo de acesso   Somente leitura (ro)

As credenciais são armazenadas pelo mecanismo oficial de gerenciamento
de credenciais do PostgreSQL MCP, fora do repositório e sem senha em
texto no arquivo de configuração versionado.
Segurança e permissões
Foi criada uma role específica no PostgreSQL para a integração, com
privilégios limitados.

Permissões efetivas verificadas na tabela public.notebook:

  Privilégio           Resultado
  SELECT             Permitido
INSERT             Não permitido
UPDATE             Não permitido
DELETE             Não permitido
CREATE no schema   Não permitido
USAGE no schema    Permitido

O perfil MCP utiliza o modo ro, e as permissões concedidas à role
PostgreSQL restringem as operações sobre os objetos do banco.

O servidor pode anunciar ferramentas de modificação em seu catálogo; por
isso, a segurança não deve ser inferida apenas pela lista de
ferramentas. O controle de acesso do banco é uma camada essencial de
proteção.
Validação realizada
A integração foi validada por chamadas reais do GitHub Copilot às
ferramentas PostgreSQL MCP.

Foram confirmados:
- Conexão com o banco devstock.
- Identificação do usuário devstock_mcp_ro e do schema public.
- Detecção do PostgreSQL 18.7.
- Consulta às sete tabelas do projeto.
- Inspeção dos relacionamentos e chaves estrangeiras disponíveis.
- Execução de consultas SQL de leitura.
- Verificação dos privilégios da role de integração.
Proteção do repositório
- O diretório .vscode/ está ignorado pelo Git neste workspace.
- O perfil de conexão fica fora do repositório, em
  ~/.postgres-mcp/connections.yaml.
- A senha não é armazenada em texto no README ou no arquivo de
  configuração do workspace.
- Nenhuma credencial real deve ser adicionada ao controle de versão.
Resultado: integração PostgreSQL MCP funcional para consultas e
inspeção do banco pelo GitHub Copilot. Não foram realizadas alterações
no código Java, nas migrations ou nos dados do DevStock durante a
validação descrita.
Checklist de evolução do projeto
Gestão de ativos
- [x] Implementar CRUD de notebooks.
- [x] Implementar cadastro e consulta de desenvolvedores.
- [x] Implementar gerenciamento de kits e itens.
- [x] Implementar validações de cadastro e tratamento de erros.
Processo de onboarding
- [x] Implementar criação de onboarding.
- [x] Validar disponibilidade dos equipamentos antes da associação.
- [x] Impedir onboardings simultâneos em andamento para o mesmo
  desenvolvedor.
- [x] Implementar confirmação de entrega.
- [x] Registrar automaticamente a movimentação ENTREGA.
- [x] Implementar processo de devolução.
- [x] Registrar responsável e data da devolução.
- [x] Registrar a situação individual dos itens.
- [x] Retornar notebook em bom estado para DISPONIVEL.
- [x] Alterar notebook danificado para MANUTENCAO.
- [x] Preservar o status EM_USO para item não apresentado.
- [x] Encerrar onboarding após a devolução.
- [x] Registrar movimentação DEVOLUCAO quando aplicável.
Movimentações
- [x] Implementar registro de ocorrências.
- [x] Permitir ocorrência sem onboarding associado.
- [x] Preservar o status do notebook ao registrar ocorrência.
- [x] Implementar histórico de movimentações por notebook.
Qualidade e documentação
- [x] Implementar tratamento global de exceções.
- [x] Revisar validações dos DTOs e aplicar @Valid.
- [x] Documentar a API com OpenAPI/Swagger.
- [x] Adicionar exemplos de requisições ao README.
- [x] Implementar testes automatizados.
- [x] Implementar testes de integração com PostgreSQL utilizando
  Testcontainers.
Infraestrutura e integração
- [x] Preparar ambiente com Docker Compose.
- [x] Configurar PostgreSQL 18 em container.
- [x] Configurar PostgreSQL MCP no VS Code.
- [x] Criar perfil devstock com acesso somente leitura.
- [x] Integrar PostgreSQL MCP ao GitHub Copilot.
- [x] Validar consultas SQL e inspeção do schema por meio do Copilot.
- [ ] Investigar divergência entre o relacionamento JPA e a FK
  movimentacao.onboarding_id.
- [ ] Criar agente especializado do GitHub Copilot para o DevStock.
- [ ] Consolidar instruções permanentes do projeto em
  .github/copilot-instructions.md.
Próximos passos
- Criar um agente especializado do GitHub Copilot com o contexto
  arquitetural e as regras de negócio do DevStock.
- Consolidar instruções permanentes para orientar futuras alterações.
- Investigar a divergência identificada entre o mapeamento JPA e o
  schema PostgreSQL.
- Continuar evoluindo a cobertura de testes e a documentação conforme
  novas funcionalidades forem implementadas.
Status
Projeto em evolução contínua.

A primeira fase funcional do DevStock contempla o gerenciamento de
notebooks, desenvolvedores, kits, onboarding, entregas, devoluções,
ocorrências e histórico de movimentações.

O projeto também conta com documentação OpenAPI/Swagger, ambiente
PostgreSQL em Docker, testes automatizados e integração PostgreSQL MCP
com GitHub Copilot.

Além da implementação backend, o DevStock é utilizado como ambiente
prático de aprendizado sobre arquitetura de software, qualidade de
código, infraestrutura, integração de ferramentas e utilização de
inteligência artificial como apoio ao desenvolvimento.
Autor
Desenvolvido por Luciano Rodrigues.
- GitHub: larsilvapx
- Repositório: DevStock