# Plano de testes – RangoJá

Convenção: `*` = caso obrigatório do enunciado; os demais são casos próprios.
Valores `double` são comparados com margem de 0,001.

## ClienteTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Idade negativa | Construtor valida idade via `setIdade` | idade = -1 | `IllegalArgumentException` |
| 2* | E-mail sem @ | Validação do e-mail | "ana.furb.br" | `IllegalArgumentException` |
| 3* | Indicação | Beto criado com Ana como indicadora | `new Cliente("Beto", ..., 17, ana)` | saldo da Ana = 10,00 |
| 4* | Saldo insuficiente | Ana com 10,00 usa 15,00 | `usarCashback(15)` | `SaldoInsuficienteException` |
| 5* | equals sem case | Mesmo e-mail, caixa diferente | "ana@furb.br" e "ANA@FURB.BR" | `equals` verdadeiro |
| 6 | Mensagem da exceção | Saldo 4,00, pede 10,00 | `usarCashback(10)` | "Saldo insuficiente: disponível R$ 4,00, solicitado R$ 10,00" |
| 7 | Uso válido | Saldo 10,00, usa 4,00 | `usarCashback(4)` | saldo = 6,00 |
| 8 | Nome nulo/vazio | Nome obrigatório | null e "" | `IllegalArgumentException` |
| 9 | Indicador nulo | Segundo construtor | indicadoPor = null | `IllegalArgumentException` |
| 10 | Valores não positivos | Crédito/uso ≤ 0 | 0 e -1 | `IllegalArgumentException` |
| 11 | Maioridade | Limite de 18 anos | 18 e 17 | true e false |
| 12 | Limites de idade | 0 e 120 válidos; 121 inválido | 0, 120, 121 | sem exceção, sem exceção, `IllegalArgumentException` |
| 13 | Saldo inicial e toString | Cliente novo | Ana Souza / ana@furb.br | saldo 0,00; "Ana Souza ana@furb.br" |

## ItemCardapioTest (via subclasse mínima)
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1 | Preço base não positivo | `validarPositivo` | 0 e -5 | `IllegalArgumentException` |
| 2 | Nome inválido | Nome obrigatório | null e " " | `IllegalArgumentException` |
| 3 | Desconto 20% | Aplica sobre `calcularPreco` | base 50, 20% | 40,00 |
| 4 | Desconto 0% e 100% | Limites válidos | 0 e 100 | 50,00 e 0,00 |
| 5 | Desconto fora do intervalo | Valida percentual | -1 e 100,1 | `IllegalArgumentException` |
| 6 | setPrecoBase | Valida e atribui | 60 e 0 | 60,00; `IllegalArgumentException` |
| 7 | toString | Nome e preço com 2 casas | "Item", 50 | "Item - R$ 50,00" |

## PratoTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Tamanho 'X' | Tamanho inválido | 'X' | `IllegalArgumentException` |
| 2* | Prato M com 10% | 30,00 × 1,3 × 0,9 | base 30, M, 10% | 35,10 |
| 3* | Desconto 120% | Percentual inválido | 120 | `IllegalArgumentException` |
| 4 | Preço por tamanho | P, M e G | base 30 | 30,00 / 39,00 / 48,00 |
| 5 | toString | Texto da superclasse + tamanho | Xis Salada, M | "Xis Salada - R$ 39,00 (tamanho M)" |
| 6 | Minúscula | 'm' não é aceito | 'm' | `IllegalArgumentException` |
| 7 | Preço base negativo | Validação herdada | -1 | `IllegalArgumentException` |

## BebidaTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Chopp alcoólico | +R$ 3,00 pelo lacre | 12,00; 500 ml; alcoólica | 15,00 |
| 2 | Sem álcool | Preço base | 6,00; 350 ml | 6,00 |
| 3 | Volume inválido | Volume deve ser positivo | 0 e -100 | `IllegalArgumentException` |
| 4 | toString | Volume e marcação | Chopp / Refri | "Chopp - R$ 15,00 (500 ml) [alcoólica]" / "Refri - R$ 6,00 (350 ml)" |

## SobremesaTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Pudim 150 g | Proporcional ao peso | 8,00/100 g; 150 g | 12,00 |
| 2 | Peso inválido | Deve ser positivo | 0 e -50 | `IllegalArgumentException` |
| 3 | 100 g | Preço = preço base | 8,00; 100 g | 8,00 |
| 4 | toString | Acrescenta o peso | Pudim 150 g | "Pudim - R$ 12,00 (150 g)" |

## PedidoTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Pedido misto | Xis 30 (M) + Refri 6 + Pudim 8/100 g (150 g) | – | subtotal 57,00; taxa 7,00; total 64,00 |
| 2* | Frete grátis | Dois Xis de 40,00 (G) | `adicionarItem(xis, 2)` | taxa 0,00; total 128,00 |
| 3* | Menor e chopp | Cliente de 17 anos | `adicionarItem(chopp)` | `IllegalArgumentException` |
| 4* | Quantidade 0 | Regra de quantidade | `adicionarItem(xis, 0)` | `IllegalArgumentException` |
| 5* | Finalizar vazio | Sem itens | `finalizar()` | `IllegalStateException` |
| 6* | Cashback | Subtotal 57,00 | `finalizar()` | cashback do cliente +2,85 |
| 7* | Numeração | Dois pedidos em sequência | – | diferença de números = 1 |
| 8 | Total de pedidos | Contador estático | 2 pedidos | total aumenta em 2 |
| 9 | Pedido sem cliente | Não consome número | null | `IllegalArgumentException`; total inalterado |
| 10 | Item nulo | Validação | null | `IllegalArgumentException` |
| 11 | Pedido finalizado | Adicionar/finalizar de novo | – | `IllegalStateException` |
| 12 | Maior de idade com chopp | Permitido | cliente 20 anos | 1 item no pedido |
| 13 | Frete no limite | Subtotal = 100,00 | Prato 100 (P) | taxa 0,00 |
| 14 | Quantidade 3 | Mesmo item 3 vezes | Refri × 3 | 3 itens; subtotal 18,00 |

## AssinaturaClubeTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1 | Sem desconto | < 12 meses | 20,00 × 6 | 120,00 |
| 2 | Com desconto | ≥ 12 meses: −15% | 19,90 × 12 | 202,98 |
| 3 | Dados inválidos | Cliente nulo, valor 0, meses 0 | – | `IllegalArgumentException` |
| 4 | Comprovante default | Usa `calcularValorCobrar` | 10,00 × 3 | "Valor a cobrar: R$ 30,00" |

## CentralCobrancaTest
| # | Caso | Descrição | Entrada | Saída esperada |
|---|------|-----------|---------|----------------|
| 1* | Pedido + assinatura | 64,00 + (19,90 × 12 com desconto) | – | 266,98 |
| 2 | Registrar nulo | Validação | null | `IllegalArgumentException` |
| 3 | Central vazia | Sem cobranças | – | total 0,00; 0 cobranças |
| 4 | Relatório | Uma linha por cobrança + total | pedido 64,00 + assinatura 30,00 | 3 linhas; "Total a receber: R$ 94,00" |
