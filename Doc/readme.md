# APS 4º Semestre – Análise de Performance de Algoritmos de Ordenação

Este repositório contém o projeto final das Atividades Práticas Supervisionadas (APS) do 4º Semestre de Ciência da Computação.

**Curso:** Ciência da Computação
**Campus:** Unip Araçatuba

---

## 1. Integrantes do Grupo

* Fabrício Queiroz - RA: G9406C1
* Felipe Feitosa - RA: G943449
* Paulo Eduardo - RA: G902416
* Aliffer Luan - RA: G925BF8

## 2. Objetivo do Projeto

O objetivo deste trabalho foi desenvolver um sistema em Java, com interface gráfica, capaz de analisar e comparar o desempenho de quatro algoritmos de ordenação fundamentais: **Bubble Sort**, **Insertion Sort**, **Merge Sort** e **Quick Sort**.

A análise compara o tempo de execução, número de comparações e número de trocas em diferentes cenários (aleatório, ordenado, inverso, etc.) e com vetores de tamanhos variados.

## 3. Estrutura do Repositório

* **/Doc:** Contém o relatório final do projeto (`APS4.docx`) com toda a fundamentação teórica, análise de resultados e discussões.
* **/Estrutura:** Contém o código-fonte completo da aplicação Java.

## 4. Tecnologias Utilizadas

* **Java:** Linguagem principal do desenvolvimento.
* **Java Swing:** Biblioteca utilizada para a construção de toda a interface gráfica (GUI).
* **FlatLaf (Dark Theme):** Biblioteca externa utilizada para aplicar um tema escuro e moderno à interface.
* **SwingWorker:** Utilizado para executar as análises demoradas em uma *thread* separada, evitando que a interface do usuário congele.

## 5. Como Executar o Projeto

1.  Clone este repositório.
2.  Abra a pasta `/Estrutura` em uma IDE Java (como IntelliJ IDEA ou VS Code).
3.  Execute o método `main` localizado na classe `InterfaceGrafica.java`.