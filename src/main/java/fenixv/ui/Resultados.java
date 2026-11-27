package fenixv.ui;

import fenixv.play.Play;

public class Resultados extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Resultados.class.getName());

    public Resultados() {
        initComponents();
        setLocationRelativeTo(null);
        coletarElementos();
        
        // O ícone personalizado aparece na janela principal do sistema e também na segunda janela Resultados.
        setIconImage(new javax.swing.ImageIcon( getClass().getResource("/imagens/icone.png")).getImage());
    }
    
    private int idBotaoCapacidade = 0;
    private int idTiposDeDados = 0;
    private String idCapacidade = "";
    
    /*  Método chamado quando o usuário pressiona um dos botões de capacidade.
        Ele recebe uma referência ao botão pressionado, e o seu id.
        Ele altera a cor do botão pressionado, e dos outros botões,
        e atualiza as labels e as barras de progresso para exibir dados sobre cada algoritmo.
    */
    public void selecionarBotaoCapacidade(javax.swing.JButton botaoSelecionado, int idBotaoCapacidade, int idTiposDeDados){
        java.awt.Color corPadrao = new java.awt.Color(255,255,255);
        java.awt.Color corSelecionado = new java.awt.Color(0,180,80);

        jButton1000.setBackground(corPadrao);
        jButton10000.setBackground(corPadrao);
        jButton100000.setBackground(corPadrao);
        jButton500000.setBackground(corPadrao);
        jButton1000000.setBackground(corPadrao);

        botaoSelecionado.setBackground(corSelecionado);
        this.idBotaoCapacidade = idBotaoCapacidade;
        
        int offset = 0;
        switch (idBotaoCapacidade){
            case 2 -> offset = 3;
            case 3 -> offset = 6;
            case 4 -> offset = 9;
            case 5 -> offset = 12;
        }
        
        for (int i = 0; i < 5; i++){
            switch (idTiposDeDados) {
                case 0:
                    if (Play.dadosA[i][offset] != 0)
                        atualizarBarra(i, (Play.dadosA[i][offset] / 1_000_000.0), idBotaoCapacidade);
                    else resetarBarra(i, (Play.dadosA[i][offset] / 1_000_000.0));
                    if (Play.dadosA[i][offset + 1] != 0)
                        labels[i][0].setText(Long.toString(Play.dadosA[i][offset + 1]));
                    else labels[i][0].setText("-");
                    if (Play.dadosA[i][offset + 2] != 0)
                        labels[i][1].setText(Long.toString(Play.dadosA[i][offset + 2]));
                    else labels[i][1].setText("-");
                    break;
                case 1:
                    if (Play.dadosC[i][offset] != 0)
                        atualizarBarra(i, (Play.dadosC[i][offset] / 1_000_000.0), idBotaoCapacidade);
                    else resetarBarra(i, (Play.dadosDup[i][offset] / 1_000_000.0));
                    if (Play.dadosC[i][offset + 1] != 0)
                        labels[i][0].setText(Long.toString(Play.dadosC[i][offset + 1]));
                    else labels[i][0].setText("-");
                    if (Play.dadosC[i][offset + 2] != 0)
                        labels[i][1].setText(Long.toString(Play.dadosC[i][offset + 2]));
                    else labels[i][1].setText("-");
                    break;
                case 2:
                    if (Play.dadosD[i][offset] != 0)
                        atualizarBarra(i, (Play.dadosD[i][offset] / 1_000_000.0), idBotaoCapacidade);
                    else resetarBarra(i, (Play.dadosD[i][offset] / 1_000_000.0));
                    if (Play.dadosD[i][offset + 1] != 0)
                        labels[i][0].setText(Long.toString(Play.dadosD[i][offset + 1]));
                    else labels[i][0].setText("-");
                    if (Play.dadosD[i][offset + 2] != 0)
                        labels[i][1].setText(Long.toString(Play.dadosD[i][offset + 2]));
                    else labels[i][1].setText("-");
                    break;
                case 3:
                    if (Play.dadosDup[i][offset] != 0)
                        atualizarBarra(i, (Play.dadosDup[i][offset] / 1_000_000.0), idBotaoCapacidade);
                    else resetarBarra(i, (Play.dadosDup[i][offset] / 1_000_000.0));
                    if (Play.dadosDup[i][offset + 1] != 0)
                        labels[i][0].setText(Long.toString(Play.dadosDup[i][offset + 1]));
                    else labels[i][0].setText("-");
                    if (Play.dadosDup[i][offset + 2] != 0)
                        labels[i][1].setText(Long.toString(Play.dadosDup[i][offset + 2]));
                    else labels[i][1].setText("-");
                    break;
                default:
                    break;
            }
        }
    }
    
    // Atualiza a barra de progresso, especificada por id, para exibir o tempo de um algoritmo.
    private void atualizarBarra(int id, double valor, int capacidade){
        int escala = 5000;
        // Define o limite máximo da barra conforme a capacidade.
        if(capacidade == 3){
            escala *= 7;
            barras[id].setMaximum(escala);
        }
        else if(capacidade == 4){
            escala *= 15;
            barras[id].setMaximum(escala);
        }
        else if(capacidade == 5){
            escala *= 30;
            barras[id].setMaximum(escala);
        }
        else{
            barras[id].setMaximum(escala);
        }
        // Converte o tempo para uma escala visual.
        int progresso = (int) (valor * 1000);
        // Impede valores fora dos limites da barra.
        progresso = Math.max(0, Math.min(progresso, escala));
        barras[id].setValue(progresso);
        barras[id].setStringPainted(true);
        barras[id].setString("Tempo: " + String.format("%.3fms", valor));
    }

    
    // Limpa o valor previo da barra de progresso especificada por id.
    private void resetarBarra(int id, double valor){
        if (valor == 0){
            barras[id].setValue(0);
            barras[id].setString(" ");
        }
    }
    
    /*  Preenche os arrays com os elementos dinamicos da tela.
        Essa função existe porque os elementos precisam ser
        inicializados antes que possam ser referênciados.
    */
    private void coletarElementos(){
        labels = new javax.swing.JLabel[][]{{
            jLabelNomeResultadoQuickSortMovimentacoes,
            jLabelNomeResultadoQuickSortComparacoes,
        }, {
            jLabelNomeResultadoMergeSortMovimentacoes,
            jLabelNomeResultadoMergeSortComparacoes
        }, {
            jLabelNomeResultadoHeapSortMovimentacoes,
            jLabelNomeResultadoHeapSortComparacoes
        }, {
            jLabelNomeResultadoTimSortMovimentacoes,
            jLabelNomeResultadoTimSortComparacoes
        }, {
            jLabelNomeResultadoInsertionSortMovimentacoes,
            jLabelNomeResultadoInsertionSortComparacoes
        }};
        
        barras = new javax.swing.JProgressBar[]{
            jProgressBarQuickSort,
            jProgressBarMergeSort,
            jProgressBarHeapSort,
            jProgressBarTimSort,
            jProgressBarInsertionSort
        };
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelCapacidade = new javax.swing.JPanel();
        TituloCapacidade = new javax.swing.JLabel();
        Capacidade10000 = new javax.swing.JLabel();
        Capacidade1000 = new javax.swing.JLabel();
        jButton1000 = new javax.swing.JButton();
        jButton10000 = new javax.swing.JButton();
        jButton100000 = new javax.swing.JButton();
        jButton500000 = new javax.swing.JButton();
        jButton1000000 = new javax.swing.JButton();
        Capacidade1000000 = new javax.swing.JLabel();
        Capacidade500000 = new javax.swing.JLabel();
        Capacidade100000 = new javax.swing.JLabel();
        TiposDeDados = new javax.swing.JLabel();
        jComboBoxTiposDeDados = new javax.swing.JComboBox<>();
        jPanelResultados = new javax.swing.JPanel();
        TituloCapacidade1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabelMovimentacoes = new javax.swing.JLabel();
        jLabelTituloComparacoes = new javax.swing.JLabel();
        jLabelQuickSort = new javax.swing.JLabel();
        jLabelMergeSort = new javax.swing.JLabel();
        jLabelHeapSort = new javax.swing.JLabel();
        jLabelTimSort = new javax.swing.JLabel();
        jLabelInsertionSort = new javax.swing.JLabel();
        jLabelNomeResultadoQuickSortMovimentacoes = new javax.swing.JLabel();
        jLabelNomeResultadoHeapSortMovimentacoes = new javax.swing.JLabel();
        jLabelNomeResultadoTimSortMovimentacoes = new javax.swing.JLabel();
        jLabelNomeResultadoInsertionSortMovimentacoes = new javax.swing.JLabel();
        jLabelNomeResultadoMergeSortComparacoes = new javax.swing.JLabel();
        jLabelNomeResultadoHeapSortComparacoes = new javax.swing.JLabel();
        jLabelNomeResultadoTimSortComparacoes = new javax.swing.JLabel();
        jLabelNomeResultadoInsertionSortComparacoes = new javax.swing.JLabel();
        jProgressBarQuickSort = new javax.swing.JProgressBar();
        jLabelNomeResultadoMergeSortMovimentacoes = new javax.swing.JLabel();
        jLabelNomeResultadoQuickSortComparacoes = new javax.swing.JLabel();
        jProgressBarMergeSort = new javax.swing.JProgressBar();
        jLabelMovimentacoes1 = new javax.swing.JLabel();
        jLabelTituloComparacoes1 = new javax.swing.JLabel();
        jProgressBarTimSort = new javax.swing.JProgressBar();
        jLabelMovimentacoes2 = new javax.swing.JLabel();
        jLabelTituloComparacoes2 = new javax.swing.JLabel();
        jProgressBarHeapSort = new javax.swing.JProgressBar();
        jLabelMovimentacoes3 = new javax.swing.JLabel();
        jLabelTituloComparacoes3 = new javax.swing.JLabel();
        jProgressBarInsertionSort = new javax.swing.JProgressBar();
        jLabelMovimentacoes4 = new javax.swing.JLabel();
        jLabelTituloComparacoes4 = new javax.swing.JLabel();
        jButtonVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Resultados dos Algoritmos");
        setBackground(new java.awt.Color(255, 255, 255));

        jPanelCapacidade.setBackground(new java.awt.Color(255, 255, 255));
        jPanelCapacidade.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        TituloCapacidade.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TituloCapacidade.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TituloCapacidade.setText("Capacidade");

        Capacidade10000.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Capacidade10000.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Capacidade10000.setText("10.000");
        Capacidade10000.setPreferredSize(null);

        Capacidade1000.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Capacidade1000.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Capacidade1000.setText("1.000");
        Capacidade1000.setPreferredSize(null);

        jButton1000.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1000.setText("●");
        jButton1000.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton1000.setPreferredSize(null);
        jButton1000.addActionListener(this::jButton1000ActionPerformed);

        jButton10000.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton10000.setText("●");
        jButton10000.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton10000.setPreferredSize(null);
        jButton10000.addActionListener(this::jButton10000ActionPerformed);

        jButton100000.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton100000.setText("●");
        jButton100000.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton100000.setPreferredSize(null);
        jButton100000.addActionListener(this::jButton100000ActionPerformed);

        jButton500000.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton500000.setText("●");
        jButton500000.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton500000.setPreferredSize(null);
        jButton500000.addActionListener(this::jButton500000ActionPerformed);

        jButton1000000.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1000000.setText("●");
        jButton1000000.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton1000000.setPreferredSize(null);
        jButton1000000.addActionListener(this::jButton1000000ActionPerformed);

        Capacidade1000000.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Capacidade1000000.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Capacidade1000000.setText("1.000.000");
        Capacidade1000000.setPreferredSize(null);

        Capacidade500000.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Capacidade500000.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Capacidade500000.setText("500.000");

        Capacidade100000.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Capacidade100000.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Capacidade100000.setText("100.000");

        TiposDeDados.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TiposDeDados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TiposDeDados.setText("Tipos de Dados:");
        TiposDeDados.setPreferredSize(new java.awt.Dimension(78, 20));

        jComboBoxTiposDeDados.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Aleatório", "Crescente", "Decrescente", "Duplicidade" }));
        jComboBoxTiposDeDados.addActionListener(this::jComboBoxTiposDeDadosActionPerformed);

        javax.swing.GroupLayout jPanelCapacidadeLayout = new javax.swing.GroupLayout(jPanelCapacidade);
        jPanelCapacidade.setLayout(jPanelCapacidadeLayout);
        jPanelCapacidadeLayout.setHorizontalGroup(
            jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelCapacidadeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloCapacidade, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                        .addComponent(TiposDeDados, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBoxTiposDeDados, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                        .addComponent(jButton1000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton10000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton100000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton500000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addGap(6, 6, 6)
                        .addComponent(jButton1000000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                    .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                        .addComponent(Capacidade1000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Capacidade10000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Capacidade100000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addGap(6, 6, 6)
                        .addComponent(Capacidade500000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addGap(6, 6, 6)
                        .addComponent(Capacidade1000000, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)))
                .addGap(57, 57, 57))
        );
        jPanelCapacidadeLayout.setVerticalGroup(
            jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloCapacidade, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Capacidade100000, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Capacidade10000, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Capacidade1000, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Capacidade500000, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Capacidade1000000, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1000000, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton500000, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton100000, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10000, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1000, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanelCapacidadeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TiposDeDados, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelCapacidadeLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jComboBoxTiposDeDados)))
                .addContainerGap())
        );

        jPanelResultados.setBackground(new java.awt.Color(255, 255, 255));
        jPanelResultados.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        TituloCapacidade1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TituloCapacidade1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TituloCapacidade1.setText("Resultados dos Algoritmos");

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setMinimumSize(new java.awt.Dimension(476, 185));

        jLabelMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMovimentacoes.setText("Movimentações:");
        jLabelMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelTituloComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTituloComparacoes.setText("Comparações:");
        jLabelTituloComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelQuickSort.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelQuickSort.setText("QuickSort");

        jLabelMergeSort.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelMergeSort.setText("MergeSort");

        jLabelHeapSort.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelHeapSort.setText("HeapSort");

        jLabelTimSort.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelTimSort.setText("TimSort");

        jLabelInsertionSort.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelInsertionSort.setText("InsertionSort");

        jLabelNomeResultadoQuickSortMovimentacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoQuickSortMovimentacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoQuickSortMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoQuickSortMovimentacoes.setText("-");
        jLabelNomeResultadoQuickSortMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoQuickSortMovimentacoes.setOpaque(true);

        jLabelNomeResultadoHeapSortMovimentacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoHeapSortMovimentacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoHeapSortMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoHeapSortMovimentacoes.setText("-");
        jLabelNomeResultadoHeapSortMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoHeapSortMovimentacoes.setOpaque(true);

        jLabelNomeResultadoTimSortMovimentacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoTimSortMovimentacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoTimSortMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoTimSortMovimentacoes.setText("-");
        jLabelNomeResultadoTimSortMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoTimSortMovimentacoes.setOpaque(true);

        jLabelNomeResultadoInsertionSortMovimentacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoInsertionSortMovimentacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoInsertionSortMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoInsertionSortMovimentacoes.setText("-");
        jLabelNomeResultadoInsertionSortMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoInsertionSortMovimentacoes.setOpaque(true);

        jLabelNomeResultadoMergeSortComparacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoMergeSortComparacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoMergeSortComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoMergeSortComparacoes.setText("-");
        jLabelNomeResultadoMergeSortComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoMergeSortComparacoes.setOpaque(true);

        jLabelNomeResultadoHeapSortComparacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoHeapSortComparacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoHeapSortComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoHeapSortComparacoes.setText("-");
        jLabelNomeResultadoHeapSortComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoHeapSortComparacoes.setOpaque(true);

        jLabelNomeResultadoTimSortComparacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoTimSortComparacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoTimSortComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoTimSortComparacoes.setText("-");
        jLabelNomeResultadoTimSortComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoTimSortComparacoes.setOpaque(true);

        jLabelNomeResultadoInsertionSortComparacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoInsertionSortComparacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoInsertionSortComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoInsertionSortComparacoes.setText("-");
        jLabelNomeResultadoInsertionSortComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoInsertionSortComparacoes.setOpaque(true);

        jProgressBarQuickSort.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jProgressBarQuickSort.setForeground(new java.awt.Color(0, 0, 0));
        jProgressBarQuickSort.setMaximum(10000);
        jProgressBarQuickSort.setToolTipText("");

        jLabelNomeResultadoMergeSortMovimentacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoMergeSortMovimentacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoMergeSortMovimentacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoMergeSortMovimentacoes.setText("-");
        jLabelNomeResultadoMergeSortMovimentacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoMergeSortMovimentacoes.setOpaque(true);

        jLabelNomeResultadoQuickSortComparacoes.setBackground(new java.awt.Color(255, 255, 255));
        jLabelNomeResultadoQuickSortComparacoes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelNomeResultadoQuickSortComparacoes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoQuickSortComparacoes.setText("-");
        jLabelNomeResultadoQuickSortComparacoes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabelNomeResultadoQuickSortComparacoes.setOpaque(true);

        jProgressBarMergeSort.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jProgressBarMergeSort.setForeground(new java.awt.Color(0, 0, 0));
        jProgressBarMergeSort.setMaximum(10000);
        jProgressBarMergeSort.setToolTipText("");

        jLabelMovimentacoes1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMovimentacoes1.setText("Movimentações:");
        jLabelMovimentacoes1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelTituloComparacoes1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTituloComparacoes1.setText("Comparações:");
        jLabelTituloComparacoes1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jProgressBarTimSort.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jProgressBarTimSort.setForeground(new java.awt.Color(0, 0, 0));
        jProgressBarTimSort.setMaximum(10000);
        jProgressBarTimSort.setToolTipText("");

        jLabelMovimentacoes2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMovimentacoes2.setText("Movimentações:");
        jLabelMovimentacoes2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelTituloComparacoes2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTituloComparacoes2.setText("Comparações:");
        jLabelTituloComparacoes2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jProgressBarHeapSort.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jProgressBarHeapSort.setForeground(new java.awt.Color(0, 0, 0));
        jProgressBarHeapSort.setMaximum(10000);
        jProgressBarHeapSort.setToolTipText("");

        jLabelMovimentacoes3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMovimentacoes3.setText("Movimentações:");
        jLabelMovimentacoes3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelTituloComparacoes3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTituloComparacoes3.setText("Comparações:");
        jLabelTituloComparacoes3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jProgressBarInsertionSort.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        jProgressBarInsertionSort.setForeground(new java.awt.Color(0, 0, 0));
        jProgressBarInsertionSort.setMaximum(10000);
        jProgressBarInsertionSort.setToolTipText("");

        jLabelMovimentacoes4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMovimentacoes4.setText("Movimentações:");
        jLabelMovimentacoes4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabelTituloComparacoes4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTituloComparacoes4.setText("Comparações:");
        jLabelTituloComparacoes4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jProgressBarHeapSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jProgressBarQuickSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jProgressBarInsertionSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jProgressBarTimSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jProgressBarMergeSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelInsertionSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelMovimentacoes4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoInsertionSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelTituloComparacoes4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoInsertionSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelTimSort, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelMovimentacoes3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoTimSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelTituloComparacoes3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoTimSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelHeapSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelMovimentacoes2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoHeapSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelTituloComparacoes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoHeapSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelMergeSort, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelMovimentacoes1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoMergeSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelTituloComparacoes2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoMergeSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelQuickSort, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelMovimentacoes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoQuickSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelTituloComparacoes1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelNomeResultadoQuickSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabelHeapSort, jLabelInsertionSort, jLabelQuickSort, jLabelTimSort});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelMovimentacoes)
                        .addComponent(jLabelNomeResultadoQuickSortMovimentacoes))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelQuickSort)
                        .addComponent(jLabelNomeResultadoQuickSortComparacoes)
                        .addComponent(jLabelTituloComparacoes1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBarQuickSort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelMergeSort)
                    .addComponent(jLabelNomeResultadoMergeSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTituloComparacoes2)
                    .addComponent(jLabelMovimentacoes1)
                    .addComponent(jLabelNomeResultadoMergeSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBarMergeSort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelHeapSort)
                    .addComponent(jLabelNomeResultadoHeapSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTituloComparacoes)
                    .addComponent(jLabelNomeResultadoHeapSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelMovimentacoes2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBarHeapSort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTimSort)
                    .addComponent(jLabelMovimentacoes3)
                    .addComponent(jLabelNomeResultadoTimSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTituloComparacoes3)
                    .addComponent(jLabelNomeResultadoTimSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBarTimSort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelInsertionSort)
                    .addComponent(jLabelMovimentacoes4)
                    .addComponent(jLabelNomeResultadoInsertionSortMovimentacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTituloComparacoes4)
                    .addComponent(jLabelNomeResultadoInsertionSortComparacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jProgressBarInsertionSort, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jLabelHeapSort, jLabelInsertionSort, jLabelMergeSort, jLabelMovimentacoes, jLabelNomeResultadoHeapSortComparacoes, jLabelNomeResultadoHeapSortMovimentacoes, jLabelNomeResultadoInsertionSortComparacoes, jLabelNomeResultadoInsertionSortMovimentacoes, jLabelNomeResultadoMergeSortComparacoes, jLabelNomeResultadoMergeSortMovimentacoes, jLabelNomeResultadoQuickSortComparacoes, jLabelNomeResultadoQuickSortMovimentacoes, jLabelNomeResultadoTimSortComparacoes, jLabelNomeResultadoTimSortMovimentacoes, jLabelQuickSort, jLabelTimSort, jLabelTituloComparacoes, jProgressBarQuickSort});

        javax.swing.GroupLayout jPanelResultadosLayout = new javax.swing.GroupLayout(jPanelResultados);
        jPanelResultados.setLayout(jPanelResultadosLayout);
        jPanelResultadosLayout.setHorizontalGroup(
            jPanelResultadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelResultadosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelResultadosLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(TituloCapacidade1, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanelResultadosLayout.setVerticalGroup(
            jPanelResultadosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelResultadosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TituloCapacidade1, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jButtonVoltar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButtonVoltar.setText("Voltar");
        jButtonVoltar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButtonVoltar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButtonVoltar.addActionListener(this::jButtonVoltarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelCapacidade, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelResultados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButtonVoltar)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanelCapacidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelResultados, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonVoltar)
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // O botão "jButtonVoltarActionPerformed" volta para a primeira janela\Menu a segunda janela invisivel.
    private void jButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonVoltarActionPerformed
        Menu tela = new Menu();
        tela.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonVoltarActionPerformed
    // São os botões que cada um tem o seu id e chamando o método selecionarBotaoCapacidade().
    private void jButton1000ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1000ActionPerformed
        selecionarBotaoCapacidade(jButton1000, 1, idTiposDeDados);
        this.idCapacidade = "jButton1000";
    }//GEN-LAST:event_jButton1000ActionPerformed

    private void jButton10000ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10000ActionPerformed
        selecionarBotaoCapacidade(jButton10000, 2, idTiposDeDados);
        this.idCapacidade = "jButton10000";
    }//GEN-LAST:event_jButton10000ActionPerformed

    private void jButton100000ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton100000ActionPerformed
        selecionarBotaoCapacidade(jButton100000, 3, idTiposDeDados);
        this.idCapacidade = "jButton100000";
    }//GEN-LAST:event_jButton100000ActionPerformed

    private void jButton500000ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton500000ActionPerformed
        selecionarBotaoCapacidade(jButton500000, 4, idTiposDeDados);
        this.idCapacidade = "jButton500000";
    }//GEN-LAST:event_jButton500000ActionPerformed

    private void jButton1000000ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1000000ActionPerformed
        selecionarBotaoCapacidade(jButton1000000, 5, idTiposDeDados);
        this.idCapacidade = "jButton1000000";
    }//GEN-LAST:event_jButton1000000ActionPerformed

    // Garante que, quando selecionar tipo, vai ativar o evento automaticamente.
    private void jComboBoxTiposDeDadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxTiposDeDadosActionPerformed
         idTiposDeDados = jComboBoxTiposDeDados.getSelectedIndex();
        jButton1000.doClick();
    }//GEN-LAST:event_jComboBoxTiposDeDadosActionPerformed

    public static void main(String args[]){
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Resultados().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Capacidade1000;
    private javax.swing.JLabel Capacidade10000;
    private javax.swing.JLabel Capacidade100000;
    private javax.swing.JLabel Capacidade1000000;
    private javax.swing.JLabel Capacidade500000;
    private javax.swing.JLabel TiposDeDados;
    private javax.swing.JLabel TituloCapacidade;
    private javax.swing.JLabel TituloCapacidade1;
    private javax.swing.JButton jButton1000;
    private javax.swing.JButton jButton10000;
    private javax.swing.JButton jButton100000;
    private javax.swing.JButton jButton1000000;
    private javax.swing.JButton jButton500000;
    private javax.swing.JButton jButtonVoltar;
    private javax.swing.JComboBox<String> jComboBoxTiposDeDados;
    private javax.swing.JLabel jLabelHeapSort;
    private javax.swing.JLabel jLabelInsertionSort;
    private javax.swing.JLabel jLabelMergeSort;
    private javax.swing.JLabel jLabelMovimentacoes;
    private javax.swing.JLabel jLabelMovimentacoes1;
    private javax.swing.JLabel jLabelMovimentacoes2;
    private javax.swing.JLabel jLabelMovimentacoes3;
    private javax.swing.JLabel jLabelMovimentacoes4;
    private javax.swing.JLabel jLabelNomeResultadoHeapSortComparacoes;
    private javax.swing.JLabel jLabelNomeResultadoHeapSortMovimentacoes;
    private javax.swing.JLabel jLabelNomeResultadoInsertionSortComparacoes;
    private javax.swing.JLabel jLabelNomeResultadoInsertionSortMovimentacoes;
    private javax.swing.JLabel jLabelNomeResultadoMergeSortComparacoes;
    private javax.swing.JLabel jLabelNomeResultadoMergeSortMovimentacoes;
    private javax.swing.JLabel jLabelNomeResultadoQuickSortComparacoes;
    private javax.swing.JLabel jLabelNomeResultadoQuickSortMovimentacoes;
    private javax.swing.JLabel jLabelNomeResultadoTimSortComparacoes;
    private javax.swing.JLabel jLabelNomeResultadoTimSortMovimentacoes;
    private javax.swing.JLabel jLabelQuickSort;
    private javax.swing.JLabel jLabelTimSort;
    private javax.swing.JLabel jLabelTituloComparacoes;
    private javax.swing.JLabel jLabelTituloComparacoes1;
    private javax.swing.JLabel jLabelTituloComparacoes2;
    private javax.swing.JLabel jLabelTituloComparacoes3;
    private javax.swing.JLabel jLabelTituloComparacoes4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelCapacidade;
    private javax.swing.JPanel jPanelResultados;
    private javax.swing.JProgressBar jProgressBarHeapSort;
    private javax.swing.JProgressBar jProgressBarInsertionSort;
    private javax.swing.JProgressBar jProgressBarMergeSort;
    private javax.swing.JProgressBar jProgressBarQuickSort;
    private javax.swing.JProgressBar jProgressBarTimSort;
    // End of variables declaration//GEN-END:variables

    // Listas com os elementos que serão atualizados.
    // Para evitar de atualizar todos a mão, individualmente.
    static javax.swing.JLabel[][] labels;
    static javax.swing.JProgressBar[] barras;
}
