# Instruções gerais do projeto DevStock

- Antes de alterar código, analise a implementação existente.
- Consulte a documentação em /docs antes de propor mudanças.
- Respeite a arquitetura e os padrões existentes.
- Não invente funcionalidades, endpoints, entidades ou regras.
- Não altere regras de negócio sem apresentar os impactos.
- Preserve a integridade dos dados do PostgreSQL.
- Não execute comandos destrutivos sem autorização explícita.
- Toda funcionalidade nova deve possuir testes.
- Não considere uma tarefa concluída sem validação.
- Atualize a documentação quando houver mudanças relevantes.
- Explique as alterações de maneira didática e incremental.
- Informe os arquivos alterados e os comandos de validação.
- Não faça commit ou push sem solicitação explícita.

Em caso de divergência, priorize o comportamento comprovado pelo código e pelos testes, sinalizando a documentação que precisa ser atualizada.

# DevStock - Instruções do Projeto

## Objetivo

O DevStock é uma API REST para gerenciamento de ativos de TI, desenvolvida com Java e Spring Boot.

O projeto contempla gerenciamento de notebooks, desenvolvedores, kits, onboarding, entrega, devolução, ocorrências e histórico de movimentações.

## Tecnologias

- Java 21
- Spring Boot 4.x
- Spring Data JPA
- Hibernate
- PostgreSQL 18
- Maven
- Docker Compose
- Springdoc OpenAPI
- JUnit 5
- Mockito
- MockMvc
- Testcontainers

Consultar sempre o pom.xml e os arquivos de configuração para confirmar as versões efetivamente utilizadas.

## Arquitetura

Respeitar a organização existente:

- Controller
- Service
- Repository
- Entity
- DTO
- Exception
- Enum
- Config

Não criar estruturas paralelas sem justificativa.

## Regras de negócio

1. O serial number do notebook é obrigatório e único.
2. O patrimônio do notebook é opcional.
3. Um desenvolvedor pode possuir apenas um onboarding EM_ANDAMENTO.
4. Onboardings encerrados ou cancelados preservam o histórico.
5. A entrega confirmada altera o notebook para EM_USO e registra ENTREGA.
6. Devolução BOM_ESTADO altera o notebook para DISPONIVEL.
7. Devolução DANIFICADO altera o notebook para MANUTENCAO.
8. Devolução NAO_APRESENTADO não altera o notebook para DISPONIVEL e não registra DEVOLUCAO.
9. OCORRENCIA pode existir sem onboarding.
10. OCORRENCIA não altera automaticamente o status do notebook.
11. O histórico de movimentações apresenta os registros mais recentes primeiro.

Antes de modificar qualquer regra, analisar os serviços e testes existentes.

## PostgreSQL MCP

Existe integração funcional com o PostgreSQL MCP.

Perfil: devstock  
Host: 127.0.0.1  
Porta: 5433  
Banco: devstock  
Usuário: devstock_mcp_ro  
Acesso: somente leitura.

Utilizar o MCP para inspeção, consultas e diagnóstico.

Nunca tentar executar escrita pelo MCP.

Não solicitar nem expor senhas.

Consultar o banco antes de propor alterações que dependam do schema.

## Desenvolvimento

Antes de implementar:

1. Inspecionar o código existente.
2. Entender o fluxo afetado.
3. Verificar as regras de negócio.
4. Avaliar o impacto no banco.
5. Apresentar o plano de implementação.

Após implementar:

1. Executar testes pertinentes.
2. Verificar regressões.
3. Atualizar documentação quando necessário.
4. Informar o resultado real da validação.

## Segurança e integridade

- Não apagar dados existentes.
- Não executar comandos destrutivos sem autorização.
- Não remover volumes Docker como solução padrão.
- Não alterar configurações de produção sem aprovação.
- Não expor credenciais ou arquivos .env.
- Não executar commit ou push sem solicitação.

## Documentação

O README.md é a referência documental do projeto.

Manter a checklist coerente com a implementação real.

Nunca marcar uma funcionalidade como concluída sem implementação e validação.

## Comunicação

Trabalhar de forma incremental, didática e objetiva.

Informar os arquivos envolvidos, comandos necessários, resultados esperados e critérios de validação.

Não inventar classes, endpoints, tabelas ou relacionamentos.
