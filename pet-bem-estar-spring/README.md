Enunciado: 3

Banco de dados: MySQL

Login: /login
Cadastrar usuario: /cadastro
Listar clientes: /paginas/clientes
Ver detalhes do cliente: Ao clicar em seu nome na lista de clientes - /paginas/clientes/{id}
Cadastrar cliente: /paginas/clientes/nova
Listar pets: É redirecionado ao fazer login - /paginas/pets
Cadastrar pet: /paginas/pets/nova

1. Implementação da classe service de usuario.

2.0 Implementação da classe service de cliente e suas dependencias, como DAO e DAOJPA foram alteradas.

3.0 Implementação da regra de serviço para nunca deixar que o sistema crie um cadastro ou fazer a edição com um telefone relacionado a um cliente.

4.0 Implementação da lista de clientes o linkamento do seu nome redirecionando para a página de sua ficha detalhada com as suas informações e lista de seus pets.

5.0 Implementação da página de login e a implementação da classe de servico do usuário para quando sua senha for cadastrada no banco de dados seja enviada em forma de hash. Também foi adicionado o interceptador para fazer o controle de redirecionamento a página de login.

6.0
Contrução de divs e estilização para botões;
Criação de cabeçalho;
Estilização de tables com espaçamentos para melhor visualização;
Estilização diferente para o body quando as paginas contém cabeçalho;
Fonte de texto apropriada ao projeto; 
Foi adicionado onclick em divs para estilizar botões.

As configurações de estilo de todas as paginas do projeto estão em /css/estilo.css .

Enunciado: 4

Banco de dados: MySQL

Login: /login
Cadastrar usuario: /cadastro
Listar clientes: /paginas/clientes
Ver detalhes do cliente: Ao clicar em seu nome na lista de clientes - /paginas/clientes/{id}
Cadastrar cliente: /paginas/clientes/nova
Listar pets: É redirecionado ao fazer login - /paginas/pets
Cadastrar pet: /paginas/pets/nova
Listar agendamentos: /paginas/agendamentos
Cadastrar agendamento: /paginas/agendamentos/nova
Visualizar faturamento: /paginas/faturamento

1. Foi implementa a classe de serviço para agendamentos, DAO, DAOJPA, rotas para as páginas via controller e as páginas html de formulário, lista e edição.


2. Foram implementadas regras de serviço para agendamentos, limitando a dias da semana conforme enunciado e impedindo cadastraento e dição com horários já cadastrados. 

3. Foi implementado detalhamento de agendamentos relacionados a um unico pet cliclando em seu nome na lista. Também foi implementado o calculo de faturamento mensal.

4. Adição de atributo boolean isAdmin ao usuario;
Criação de menu no cabecalho;
Alteração no controller do Faturamento para inserir nova regra de negócio com service do usuario verificando se é admn, usuario comum não acessa faturamento;


