# Sonora - Fase 03 - Planos de Teste

## PL01 - Validar Musica.getDuracaoFormatada()

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Duração com minutos e segundos | Música de 125 segundos | `02:05` |
| 2 | Duração redonda em minutos | Música de 90 segundos | `01:30` |
| 3 | Menos de um minuto, com zero à esquerda | Música de 5 segundos | `00:05` |
| 4 | Dois dígitos nos minutos | Música de 600 segundos | `10:00` |
| 5 | Valor logo abaixo de dez minutos | Música de 599 segundos | `09:59` |

## PL02 - Validar construtor de Música com dados inválidos

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Título vazio deve ser rejeitado | título `""`, artista `"Queen"`, duração 355 | Lança `IllegalArgumentException` |
| 2 | Título nulo deve ser rejeitado | título `null`, artista `"Queen"`, duração 355 | Lança `IllegalArgumentException` |
| 3 | Artista vazio deve ser rejeitado | título `"Bohemian Rhapsody"`, artista `""`, duração 355 | Lança `IllegalArgumentException` |
| 4 | Duração zero deve ser rejeitada | título válido, artista válido, duração 0 | Lança `IllegalArgumentException` |
| 5 | Duração negativa deve ser rejeitada | título válido, artista válido, duração -10 | Lança `IllegalArgumentException` |
| 6 | Dados válidos criam a música | `"Bohemian Rhapsody"`, `"Queen"`, 355 | Objeto criado com id maior que zero |

## PL03 - Playlist.adicionar(música)

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Adicionar uma música com espaço retorna true e aumenta a quantidade | Playlist vazia + 1 música válida | Retorna `true`; quantidade passa para 1 |
| 2 | Adicionar várias músicas enquanto há espaço mantém todas na playlist | Playlist vazia + 3 músicas válidas | Todas retornam `true`; quantidade fica 3 |
| 3 | Adicionar além da capacidade retorna false e não aumenta a quantidade | Playlist com 100 músicas + 1 música | Retorna `false`; quantidade continua 100 |

## PL04 - Playlist.getNaPosicao(indice)

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Posição válida devolve a música correta | Playlist com 2 músicas, índice 1 | Retorna a segunda música |
| 2 | Índice negativo deve lançar IndexOutOfBoundsException | Índice -1 | Lança `IndexOutOfBoundsException` |
| 3 | Índice além da quantidade deve lançar IndexOutOfBoundsException | Playlist com 2 músicas, índice 2 | Lança `IndexOutOfBoundsException` |

## PL05 - Playlist.removerNaPosicao(indice)

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Remover posição válida reorganiza a playlist sem deixar buraco | 3 músicas, remover índice 1 | Retorna `true`; quantidade 2; terceira assume índice 1 |
| 2 | Remover a primeira posição faz a música seguinte assumir seu lugar | 3 músicas, remover índice 0 | Retorna `true`; segunda assume índice 0 |
| 3 | Índice negativo deve lançar IndexOutOfBoundsException | Índice -1 | Lança `IndexOutOfBoundsException` |
| 4 | Índice além da quantidade deve lançar IndexOutOfBoundsException | 3 músicas, índice 3 | Lança `IndexOutOfBoundsException` |

## PL06 - Plataforma.buscarMusica(título) e buscarMusicaPorId(id)

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Buscar por título cadastrado devolve a música correta | Título de uma música cadastrada | Retorna a música correta |
| 2 | Buscar por ID cadastrado devolve a música correta | ID de uma música cadastrada | Retorna a música correta |
| 3 | Buscar por título inexistente retorna null | Título não cadastrado | Retorna `null` |
| 4 | Buscar por ID inexistente retorna null | ID -999 | Retorna `null` |

## PL07 - Musica.reproduzir()

| Caso | Descrição | Entrada | Saída esperada |
|---|---|---|---|
| 1 | Música nova começa com zero reproduções | Música recém-criada | `getReproducoes()` retorna 0 |
| 2 | Uma chamada de reproduzir aumenta o contador em um | 1 chamada de `reproduzir()` | Contador passa de 0 para 1 |
| 3 | Cada nova chamada de reproduzir aumenta novamente o contador em um | 3 chamadas sucessivas | Contador assume 1, depois 2, depois 3 |
