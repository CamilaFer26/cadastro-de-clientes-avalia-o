# Atividade Avaliativa - Cadastro de Clientes 

A aplicação desktop inicial para cadastro de clientes foi desenvolvida pelo professor dr. Lucas Marques da Cunha, 
e complementada por Camila Fernanda de Araujo Silva e Lara Pereira Ferreira como atividade avaliativa para a
disciplina de Programação Orientada a Objetos.

## Funcionalidades Adicionadas/complementadas

- Validação de dados com expressões regulares (nome, e-mail e telefone)
- Importação de aquivo CSV com validação dos dados
- Exportação de relatórios
- Inclusão do campo data de cadastro
- Menu Ferramentas:
- - Exportar relatório;
- - Importar CSV validado.
- Busca por nome diretamente no banco
- Busca por data de cadastro diretamente no banco
- Tratamento de excessões com mensagens amigáveis para o usuário utilizando janelas modais

## Classes Adicionais

Para a implementção de algumas funcionalidades, foram criadas as seguintes classes:
- Validar (util), para validação de dados com regex
- DatabaseException (dao), para excessões com mensagens personalizadas

## Obs.:
Devido a erros na importação do projeto, é necessário informar o caminho absoluto do banco de dados na classe Conexao (dao),
para o funcionamento correto da aplicação.
