# RangoJá – Programação Orientada a Objetos (FURB)

Projeto Maven (Java 17+, JUnit 5).

## Estrutura
```
src/main/java/rangoja   -> classes do diagrama + App (main)
src/test/java/rangoja   -> classes de teste (sufixo Test)
PLANO_DE_TESTES.md      -> plano de testes por classe
RESPOSTAS.md            -> respostas das 4 perguntas
```

## No VS Code
1. Instale o "Extension Pack for Java" (inclui Maven e Test Runner).
2. Abra a pasta do projeto (`File > Open Folder`) e aguarde o Java importar o `pom.xml`.
3. Rodar o app: abra `App.java` e clique em **Run**.
4. Rodar os testes: ícone de **Testing** (béquer) na barra lateral, ou **Run Test** em cada classe.

## Pelo terminal (com Maven instalado)
```
mvn test
mvn compile exec:java -Dexec.mainClass=rangoja.App
```
