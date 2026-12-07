Banco de dados: MySQL

Login: /login
Cadastrar usuario: /cadastro
Listar clientes: /paginas/clientes
Ver detalhes do cliente: Ao clicar em seu nome na lista de clientes - /paginas/clientes/{id}
Cadastrar cliente: /paginas/clientes/nova
Listar pets: É redirecionado ao fazer login - /paginas/pets
Cadastrar pet: /paginas/pets/nova

1. Implementação da classe service de usuario.

2. Implementação da classe service de cliente e suas dependencias, como DAO e DAOJPA foram alteradas.

3. Implementação da regra de serviço para nunca deixar que o sistema crie um cadastro ou fazer a edição com um telefone relacionado a um cliente.

4. Implementação da lista de clientes o linkamento do seu nome redirecionando para a página de sua ficha detalhada com as suas informações e lista de seus pets.

5. Implementação da página de login e a implementação da classe de servico do usuário para quando sua senha for cadastrada no banco de dados seja enviada em forma de hash. Também foi adicionado o interceptador para fazer o controle de redirecionamento a página de login.

6.
Contrução de divs e estilização para botões;
Criação de cabeçalho;
Estilização de tables com espaçamentos para melhor visualização;
Estilização diferente para o body quando as paginas contém cabeçalho;
Fonte de texto apropriada ao projeto; 
Foi adicionado onclick em divs para estilizar botões.

As configurações de estilo de todas as paginas do projeto estão em /css/estilo.css .



