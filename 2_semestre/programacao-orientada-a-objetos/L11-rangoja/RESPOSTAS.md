# Para ir além – respostas

**1. Por que `proximoNumero` é static e `numero` não é?**
`proximoNumero` é um contador único, compartilhado por todos os pedidos: precisa pertencer à classe, e não a cada objeto, para que cada novo pedido continue a contagem de onde o anterior parou. Já `numero` é uma característica de cada pedido (o pedido 1 é sempre o 1), então cada instância guarda o seu valor.

**2. Por que `calcularPrecoComDesconto` é final e `calcularPreco` é abstract? Um mesmo método poderia ser as duas coisas?**
`final` impede que as subclasses sobrescrevam o método, garantindo que a regra do desconto seja igual para todos os itens. `abstract` obriga as subclasses a implementar o método, porque cada tipo de item calcula o preço do seu jeito. Os dois são opostos (um proíbe sobrescrever, o outro exige), então o mesmo método não pode ser as duas coisas: o compilador recusa.

**3. Se a navegação entre Pedido e Cliente fosse bidirecional, o que mudaria na classe Cliente?**
Cliente ganharia um atributo de associação, como `List<Pedido> pedidos`, e métodos para adicioná-los e consultá-los (por exemplo `getPedidos()`). Também seria preciso manter os dois lados consistentes: ao criar um Pedido, ele teria de ser registrado no Cliente.

**4. Por que `usarCashback` precisa de `throws` e `adicionarItem` não precisa, mesmo os dois lançando exceções?**
`SaldoInsuficienteException` estende `Exception`, então é verificável (checked): o compilador obriga a declarar `throws` ou tratar com try/catch. Já `IllegalArgumentException` e `IllegalStateException` estendem `RuntimeException`, são não verificáveis (unchecked), e não exigem declaração.
