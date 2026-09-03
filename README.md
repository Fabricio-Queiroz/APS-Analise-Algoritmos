# Analise de Performance de Algoritmos de Ordenacao

![Java](https://img.shields.io/badge/java-Swing-16233D)
![Swing](https://img.shields.io/badge/GUI-Swing%20%2B%20FlatLaf-5B3B8C)
![APS](https://img.shields.io/badge/APS-4%C2%BA%20semestre-4A5670)

Aplicacao desktop em Java que mede e compara o desempenho de quatro algoritmos de
ordenacao — **Bubble Sort, Insertion Sort, Merge Sort e Quick Sort** — sob cenarios
e tamanhos de entrada diferentes.

Atividades Praticas Supervisionadas (APS) do 4º semestre de Ciencia da Computacao,
UNIP Aracatuba.

---

## O que o programa mede

Para cada combinacao de algoritmo, cenario e tamanho de vetor, a aplicacao registra
tres grandezas — nao apenas o relogio:

| Metrica | Por que importa |
|---|---|
| Tempo de execucao | O numero que se sente na pratica, mas depende de maquina e JIT |
| Numero de comparacoes | Independe de hardware — e a complexidade aparecendo direto |
| Numero de trocas | Separa algoritmos que comparam parecido mas movimentam muito mais |

Os cenarios de entrada sao o que revelam a diferenca entre o caso medio e o pior
caso: vetor **aleatorio**, **ja ordenado**, **em ordem inversa** e variacoes. E ai
que o Bubble Sort e o Quick Sort trocam de lugar no ranking, e o Merge Sort mostra
por que o `O(n log n)` dele nao tem pior caso ruim.

## Como executar

```bash
git clone https://github.com/Fabricio-Queiroz/APS-Analise-Algoritmos.git
```

Abra a pasta `Estrutura/` numa IDE Java (IntelliJ IDEA ou VS Code com o Extension
Pack for Java) e execute o `main` de:

```
InterfaceGrafica.java
```

O `flatlaf-3.4.1.jar` precisa estar no classpath — na maioria das IDEs basta
adiciona-lo como biblioteca do projeto.

## Estrutura do repositorio

```
.
├── Doc/
│   └── ...                       relatorio final: fundamentacao, resultados e discussao
└── Estrutura/
    ├── InterfaceGrafica.java     janela principal (ponto de entrada)
    ├── analisador.java           implementacao dos quatro algoritmos e a instrumentacao
    ├── geradordedados.java       gera os vetores de teste em cada cenario
    ├── ResultadoAnalise.java     estrutura que carrega tempo, comparacoes e trocas
    ├── dados.txt                 massa de dados de exemplo
    └── flatlaf-3.4.1.jar         tema escuro da interface
```

## Tecnologias

- **Java** — linguagem principal
- **Swing** — toda a interface grafica
- **FlatLaf** — tema escuro aplicado sobre o Swing
- **SwingWorker** — roda a analise numa thread separada, para a janela nao congelar
  enquanto um Bubble Sort de 100 mil elementos termina

O `SwingWorker` e o detalhe menos obvio e o mais importante: sem ele a interface
trava durante a medicao, e uma medicao que trava a janela tambem mede errado.

## Integrantes

| Nome | RA |
|---|---|
| Fabricio Queiroz | G9406C1 |
| Felipe Feitosa | G943449 |
| Paulo Eduardo | G902416 |
| Aliffer Luan | G925BF8 |

## Relatorio

A analise completa — fundamentacao teorica, tabelas de resultado e discussao — esta
no documento dentro de [`Doc/`](Doc).
