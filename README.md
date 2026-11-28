# Arena de Modelos Locais

Compare modelos de IA que rodam **no seu próprio PC** (via [Ollama](https://ollama.com)) lado a lado: o mesmo pedido vai para cada modelo, um de cada vez, e a página mostra a resposta de cada um e quanto tempo levou. Sem API paga, sem nuvem, custo zero.

![Arena de Modelos Locais](docs/arena.png)

## O que ela mede

| Métrica | O que significa |
|---|---|
| **Tokens/s** | Velocidade escrevendo a resposta |
| **Carregar** | Tempo para colocar o modelo na memória |
| **1º token** | Espera até começar a responder (inclui ler o pedido) |
| **Leu / Escreveu** | Tokens do pedido e da resposta |
| **Tempo total** | Do envio até a última palavra |

Também mostra a resposta completa de cada modelo e o "raciocínio" (thinking) quando o modelo tem.

- **Os resultados ficam salvos** no navegador (localStorage). Eles continuam na tela depois de terminar e até se a aba recarregar. Só somem quando você clica em **Limpar resultados**.
- **Cada execução vira uma rodada nova.** Dá para trocar o pedido, a temperatura ou o contexto e comparar com as rodadas anteriores.
- **Avaliar a qualidade:** o pedido padrão pede para um modelo revisar um código Java com 5 bugs escondidos ([Carrinho.java](Carrinho.java)). As respostas certas estão em [GABARITO.md](GABARITO.md), com uma planilha para dar nota.

## Como usar

### 1. Instale o que precisa
- [Ollama](https://ollama.com/download)
- [Node.js](https://nodejs.org) (só para servir a página; não precisa de `npm install`)

### 2. Baixe alguns modelos
```bash
ollama pull gemma4:26b-a4b
ollama pull qwen3-coder:30b
ollama pull gpt-oss:20b
```
Use os que couberem na sua RAM/VRAM. Modelos de 9B a 30B rodam bem com 32 GB de RAM.

### 3. Abra a arena
**Windows:** dê dois cliques em `abrir-arena.bat`.

**Qualquer sistema:**
```bash
node servidor.js
```
e abra http://localhost:8765

### 4. Compare
1. Marque os modelos (a lista vem direto do Ollama).
2. Edite o pedido, se quiser.
3. Clique em **▶ Rodar comparação**.
4. Veja as respostas aparecendo ao vivo e o ranking de velocidade.
5. Confira a qualidade com o [GABARITO.md](GABARITO.md).

### Opções
- **Temperatura:** 0.2 deixa as respostas mais estáveis, o que é bom para comparar.
- **Contexto (tokens):** o tamanho da "memória" de cada conversa.
- **Descarregar cada modelo da memória ao terminar:** libera RAM entre um modelo e outro. Marque se tiver pouca memória.

## Dicas
- **Rode uma vez antes de anotar os números.** A primeira execução de cada modelo inclui o tempo de carregar do disco.
- **Feche outros programas pesados** para não distorcer a velocidade.
- **A aba pode recarregar sozinha.** Com modelos grandes, o Chrome às vezes descarrega abas para liberar memória. Os resultados não se perdem, mas o modelo que estava rodando é interrompido. Para evitar, em `chrome://settings/performance` adicione `localhost` em "Sempre manter estes sites ativos".

## Como funciona
- `arena.html`: a página inteira (HTML + CSS + JavaScript puro, sem dependências). Ela chama a API local do Ollama (`/api/tags` e `/api/generate` com streaming) e mede o tempo com os números que o próprio Ollama devolve (`eval_count`, `eval_duration`, `load_duration`…).
- `servidor.js`: um servidor Node de 8 linhas que serve a página em `localhost:8765`. O Ollama aceita chamadas vindas de `localhost`, por isso não precisa configurar CORS.

## Arquivos
| Arquivo | Para quê |
|---|---|
| `arena.html` | A arena |
| `servidor.js` | Serve a página em localhost:8765 |
| `abrir-arena.bat` | Atalho para Windows |
| `Carrinho.java` | Código com bugs usado no teste |
| `PROMPT.txt` | O pedido padrão |
| `GABARITO.md` | Respostas certas e planilha de notas |
