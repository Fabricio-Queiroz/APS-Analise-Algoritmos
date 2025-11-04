import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import com.formdev.flatlaf.FlatDarkLaf;

public class InterfaceGrafica {

    private static JTable tabelaResultados;
    private static DefaultTableModel modeloTabela;
    private static JButton botaoExecutar;
    private static List<JCheckBox> checkboxesAlgoritmos;
    private static ButtonGroup grupoTamanho;
    private static ButtonGroup grupoCenario;
    private static JRadioButton cenarioArquivo; 
    private static File arquivoSelecionado; 

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel( new FlatDarkLaf() );
        } catch( Exception ex ) {
            System.err.println( "Falha ao inicializar o tema escuro. Usando tema padrão." );
        }
        SwingUtilities.invokeLater(() -> criarEmostrarGUI());
    }

    private static void criarEmostrarGUI() {
        JFrame frame = new JFrame("APS - Análise de Performance de Algoritmos de Ordenação");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1024, 768);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel painelConfig = new JPanel();
        painelConfig.setLayout(new BoxLayout(painelConfig, BoxLayout.Y_AXIS));
        painelConfig.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        checkboxesAlgoritmos = new ArrayList<>();
        JPanel painelAlgoritmos = new JPanel(new GridLayout(0, 1));
        painelAlgoritmos.setBorder(BorderFactory.createTitledBorder("Algoritmos"));
        String[] nomesAlgoritmos = {"Bubble Sort", "Insertion Sort", "Merge Sort", "Quick Sort"};
        for (String nome : nomesAlgoritmos) {
            JCheckBox checkBox = new JCheckBox(nome, true);
            checkboxesAlgoritmos.add(checkBox);
            painelAlgoritmos.add(checkBox);
        }
        
        JPanel painelTamanho = new JPanel(new GridLayout(0, 1));
        painelTamanho.setBorder(BorderFactory.createTitledBorder("Tamanho do Vetor"));
        JRadioButton tamPequeno = new JRadioButton("1.000 elementos", true);
        JRadioButton tamMedio = new JRadioButton("10.000 elementos");
        JRadioButton tamGrande = new JRadioButton("50.000 elementos");
        grupoTamanho = new ButtonGroup();
        grupoTamanho.add(tamPequeno);
        grupoTamanho.add(tamMedio);
        grupoTamanho.add(tamGrande);
        painelTamanho.add(tamPequeno);
        painelTamanho.add(tamMedio);
        painelTamanho.add(tamGrande);

        JPanel painelCenario = new JPanel(new GridLayout(0, 1));
        painelCenario.setBorder(BorderFactory.createTitledBorder("Cenário dos Dados"));
        JRadioButton cenarioAleatorio = new JRadioButton("Aleatório", true);
        JRadioButton cenarioOrdenado = new JRadioButton("Já Ordenado");
        JRadioButton cenarioInverso = new JRadioButton("Ordem Inversa");
        JRadioButton cenarioSemiOrdenado = new JRadioButton("Semi-Ordenado");
        cenarioArquivo = new JRadioButton("Carregar de Arquivo...");
        grupoCenario = new ButtonGroup();
        grupoCenario.add(cenarioAleatorio);
        grupoCenario.add(cenarioOrdenado);
        grupoCenario.add(cenarioInverso);
        grupoCenario.add(cenarioSemiOrdenado);
        grupoCenario.add(cenarioArquivo);
        painelCenario.add(cenarioAleatorio);
        painelCenario.add(cenarioOrdenado);
        painelCenario.add(cenarioInverso);
        painelCenario.add(cenarioSemiOrdenado);
        painelCenario.add(cenarioArquivo);

        botaoExecutar = new JButton("EXECUTAR ANÁLISE");
        botaoExecutar.addActionListener(e -> executarAnalise());

        painelConfig.add(painelAlgoritmos);
        painelConfig.add(painelTamanho);
        painelConfig.add(painelCenario);
        painelConfig.add(Box.createVerticalStrut(20));
        painelConfig.add(botaoExecutar);

        frame.add(painelConfig, BorderLayout.WEST);

        String[] colunas = {"Algoritmo", "Tempo (ms)", "Comparações", "Trocas"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaResultados = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabelaResultados);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultados da Análise"));
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    private static void executarAnalise() {
        if (cenarioArquivo.isSelected()) {
            JFileChooser seletorArquivo = new JFileChooser("."); 
            FileNameExtensionFilter filtro = new FileNameExtensionFilter("Arquivos de Texto", "txt");
            seletorArquivo.setFileFilter(filtro);
            int retorno = seletorArquivo.showOpenDialog(null);
            if (retorno == JFileChooser.APPROVE_OPTION) {
                arquivoSelecionado = seletorArquivo.getSelectedFile();
            } else {
                return; 
            }
        }
        
        botaoExecutar.setEnabled(false);
        botaoExecutar.setText("Analisando...");
        modeloTabela.setRowCount(0);

        SwingWorker<List<ResultadoAnalise>, String> worker = new SwingWorker<List<ResultadoAnalise>, String>() {
            @Override
            protected List<ResultadoAnalise> doInBackground() throws Exception {
                analisador an = new analisador();
                geradordedados gerador = new geradordedados();
                List<ResultadoAnalise> resultados = new ArrayList<>();
                int[] vetorParaAnalise = null;

                if (cenarioArquivo.isSelected()) {
                    vetorParaAnalise = gerador.lerVetorDeArquivo(arquivoSelecionado.getAbsolutePath());
                } else {
                    int tamanhoVetor = 0;
                    for (var btn : java.util.Collections.list(grupoTamanho.getElements())) {
                        if (btn.isSelected()) {
                            if (btn.getText().startsWith("1.000")) tamanhoVetor = 1000;
                            else if (btn.getText().startsWith("10.000")) tamanhoVetor = 10000;
                            else tamanhoVetor = 50000;
                            break;
                        }
                    }
                    for (var btn : java.util.Collections.list(grupoCenario.getElements())) {
                        if (btn.isSelected()) {
                            if (btn.getText().equals("Aleatório")) vetorParaAnalise = gerador.gerarVetorAleatorio(tamanhoVetor);
                            else if (btn.getText().equals("Já Ordenado")) vetorParaAnalise = gerador.gerarVetorOrdenado(tamanhoVetor);
                            else if (btn.getText().equals("Ordem Inversa")) vetorParaAnalise = gerador.gerarVetorOrdemInversa(tamanhoVetor);
                            else if (btn.getText().equals("Semi-Ordenado")) vetorParaAnalise = gerador.gerarVetorSemiOrdenado(tamanhoVetor);
                            break;
                        }
                    }
                }

                if (vetorParaAnalise == null) throw new Exception("Vetor não foi gerado ou selecionado.");

                for (JCheckBox checkBox : checkboxesAlgoritmos) {
                    if (checkBox.isSelected()) {
                        publish("Analisando " + checkBox.getText() + "...");
                        resultados.add(an.executarEmedirTempo(vetorParaAnalise, checkBox.getText(), vetorParaAnalise.length));
                    }
                }
                return resultados;
            }

            @Override
            protected void process(List<String> chunks) {
                botaoExecutar.setText(chunks.get(chunks.size() - 1));
            }

            @Override
            protected void done() {
                try {
                    List<ResultadoAnalise> resultados = get();
                    for (ResultadoAnalise res : resultados) {
                        modeloTabela.addRow(new Object[]{
                                res.getNomeAlgoritmo(), res.getTempoExecucaoMs(),
                                res.getComparacoes(), res.getTrocas()
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Ocorreu um erro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
                botaoExecutar.setEnabled(true);
                botaoExecutar.setText("EXECUTAR ANÁLISE");
            }
        };
        worker.execute();
    }
}