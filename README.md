# ProjetoNetBeans

Projeto Java Swing para controle de obras, desenvolvido no NetBeans com Java 21
e Ant. Mantém os packages `Dao`, `model` e `view`, com telas verticais e login
validado no MySQL.

## Executar

1. Abra a pasta do projeto no NetBeans.
2. Copie `database.properties.example` para `database.properties` na raiz.
3. Preencha os dados de conexão do seu MySQL no arquivo local.
4. Compile e execute com **F6**. Use um usuário cadastrado na tabela `usuarios`.

O driver MySQL Connector/J está incluído em `lib`. Após compilar, também é
possível executar `java -jar dist/Projeto_balanca.jar`.

`database.properties` não é versionado. Ao distribuir o JAR, configure esse
arquivo junto dele ou indique seu caminho com `-Dbalanca.db.config=CAMINHO`.

## Telas e validação

As 30 telas usam um layout vertical em tons de cinza. A navegação e o login têm
verificações locais com JDBC simulado em `tools`, sem acesso ao banco real.

Veja as [instruções completas](LEIA-ME.txt), a [prévia do menu](previas/menu.png)
e o [exemplo de cadastro de usuário](sql/criar_usuario.exemplo.sql).

Os botões de CRUD ainda sem implementação no projeto de referência continuam
sem ligação aos DAOs. O login está integrado ao banco; as limitações restantes
estão descritas nas instruções.
