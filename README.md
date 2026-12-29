# LanHouseDB

Status do projeto: Em desenvolvimento

## Tecnologias aplicadas
- Java (Swing / JDBC)
- MySQL / MySQL Workbench
- Apache NetBeans IDE
- Git / GitHub

## Time de desenvolvedores
- Denis Sabino

## Objetivo do software
Sistema desktop para gestão operacional de uma lan house, com autenticação de utilizadores, cadastro de clientes, controlo de estações/computadores e registo de gastos com persistência em MySQL.

## Funcionalidades do sistema
- Autenticação de utilizadores (`TelaLogin`) com consulta na tabela `usuarios` (`ADMIN` / `ATENDENTE`).
- Navegação principal (`TelaPrincipal`).
- Gestão de clientes (`TelaClientes` e `ClienteDAO`).
- Controlo de computadores (`TelaComputadores`, `ComputadorDAO` e `ClienteDAO`, incluindo associação e libertação de estação).
- Gestão de gastos (`TelaGastos` e `GastoDAO`, com registo, filtro por categoria e remoção).
- Ligação centralizada à base de dados (`ConexaoBD`) com `PreparedStatement` e `try-with-resources`.

## Como executar
1. Importe o script `LanHouseDB.sql` no MySQL Workbench.
2. Abra o projeto `LanHousePI` no Apache NetBeans IDE.
3. (Opcional) Defina as variáveis de ambiente `LANHOUSE_DB_USER` e `LANHOUSE_DB_PASS`; por omissão o sistema usa `root` e senha vazia.
4. Execute o projeto.