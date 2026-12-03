# RangoJá — entrega de Programação Orientada a Objetos

## Como executar
- Requer JDK 17 ou compatível.
- No VS Code, abra a pasta `estudospP2` e execute `src/App.java`.
- Para rodar os testes no terminal, na pasta do projeto:

```bash
javac -encoding UTF-8 -d bin src/*.java
javac -encoding UTF-8 -cp "bin;lib/junit-platform-console-standalone-6.0.0.jar" -d bin test/*.java
java -jar lib/junit-platform-console-standalone-6.0.0.jar execute --class-path bin --scan-class-path
```

No Linux/macOS, substitua `;` por `:` no classpath do segundo comando.

## Plano resumido de testes
- **Cliente:** validação de nome, e-mail e idade; indicação e cashback; igualdade por e-mail; uso de saldo.
- **Prato:** tamanho permitido, cálculo de preço e desconto, preço base inválido.
- **Bebida:** acréscimo para bebida alcoólica, volume válido e representação textual.
- **Sobremesa:** cálculo proporcional ao peso, peso inválido e representação textual.
- **Pedido:** cliente obrigatório, subtotal/frete, restrição etária, quantidade, finalização, cashback e numeração sequencial.
- **AssinaturaClube:** dados obrigatórios, cobrança mensal e desconto de 12 meses.
- **CentralCobranca:** registro, soma polimórfica, comprovante e relatório.

## Perguntas para entrega
1. `proximoNumero` é `static` porque é compartilhado por todos os pedidos; `numero` é de instância porque cada pedido tem seu próprio número.
2. `calcularPrecoComDesconto` é `final` para impedir que subclasses alterem a regra comum. `calcularPreco` é `abstract` porque cada tipo de item calcula o preço de maneira diferente. Em Java, um método não pode ser abstrato e final ao mesmo tempo: abstrato exige implementação na subclasse, enquanto final a proíbe.
3. Com navegação bidirecional, `Cliente` precisaria guardar uma coleção de pedidos e métodos para consultar/manter essa associação.
4. `usarCashback` declara `throws` porque `SaldoInsuficienteException` estende `Exception` e é verificada pelo compilador. As exceções de `adicionarItem` são `IllegalArgumentException`/`IllegalStateException`, que são não verificadas (`RuntimeException`), então não exigem `throws`.

## Observações
Os comentários no código foram mantidos breves e voltados às regras importantes. O `App` trata as falhas previstas e permite tentar novamente quando a quantidade digitada não é válida.
