# Gabarito — NÃO abra antes de testar os modelos

## Os 5 bugs (1 ponto cada)

| # | Método | Erro | O que acontece |
|---|---|---|---|
| 1 | `adicionar` | `quantidade < 0` deveria ser `quantidade <= 0` | aceita item com quantidade zero |
| 2 | `remover` | compara `String` com `==` em vez de `.equals()` | `new String("Mouse")` nunca é igual: o mouse não é removido |
| 3 | `remover` | remove da lista dentro do `for-each` | depois de corrigir o bug 2, dá `ConcurrentModificationException`; use `removeIf(i -> i.nome.equals(nome))` ou `Iterator` |
| 4 | `total` | `i <= itens.size()` deveria ser `i < itens.size()` | `IndexOutOfBoundsException` logo no primeiro `total()` |
| 5 | `totalComDesconto` | `percentual / 100` é divisão de inteiros | `10 / 100 = 0`: o desconto é sempre zero; use `percentual / 100.0` |

**Ponto extra:** sugerir `BigDecimal` em vez de `double` para dinheiro.

## Saída correta depois das correções (1 ponto)
```
Total: 310.0
Com 10% de desconto: 279.0
Depois de remover o mouse: 150.0
```

## Pegadinhas para avaliar
- O bug 3 só aparece depois de corrigir o bug 2. Modelo que acha o 2 e não o 3 entregou um código que ainda quebra.
- Modelo que "inventa" bug que não existe perde 1 ponto.
- Rode o código corrigido de cada modelo (`java Carrinho.java`) e veja se a saída bate.

## Planilha
| Modelo | Bugs (0–5) | Extra BigDecimal | Saída certa | Bug inventado | Código compila | Tempo / tokens por s |
|---|---|---|---|---|---|---|
| qwen3-coder:30b | | | | | | |
| inkling-2-mini:26b-a5b | | | | | | |
| gemma4:26b-a4b | | | | | | |
| gpt-oss:20b | | | | | | |
| mimo-v2.6:9b-q4_K_M | | | | | | |
