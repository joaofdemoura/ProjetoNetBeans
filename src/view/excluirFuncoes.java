
package view;


public class excluirFuncoes extends javax.swing.JInternalFrame {


    public excluirFuncoes() {
        initComponents();
        

        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btVoltar = new javax.swing.JButton();
        pesquisar = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        codFun = new javax.swing.JTextField();
        nomeFun = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        btVoltar1 = new javax.swing.JButton();
        pesquisar1 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        codFun1 = new javax.swing.JTextField();
        nomeFun1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btExcluir = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();

        btVoltar.setText("Voltar ao Menu");

        pesquisar.setColumns(34);

        jButton1.setText("Pesquisar");

        jLabel2.setText("Código");

        jLabel3.setText("Nome");

        codFun.setColumns(34);

        nomeFun.setColumns(34);

        jLabel1.setText("ALTERAR FUNÇÕES ");

        jButton2.setText("Alterar");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        btVoltar1.setText("Voltar");
        btVoltar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltar1ActionPerformed(evt);
            }
        });

        pesquisar1.setColumns(34);

        jButton3.setText("Pesquisar");

        jLabel4.setText("Código");

        jLabel5.setText("Nome");

        codFun1.setColumns(34);

        nomeFun1.setColumns(34);

        jLabel6.setText("Excluir Funções");

        btExcluir.setText("Excluir");

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome"
            }
        ));
        jScrollPane3.setViewportView(jTable3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, 0, 432, Short.MAX_VALUE)
                    .addComponent(pesquisar1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jButton3, 0, 432, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel4, 0, 432, Short.MAX_VALUE)
                    .addComponent(codFun1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel5, 0, 432, Short.MAX_VALUE)
                    .addComponent(nomeFun1, 0, 432, Short.MAX_VALUE)
                    .addComponent(btExcluir, 0, 432, Short.MAX_VALUE)
                    .addComponent(btVoltar1, 0, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pesquisar1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(codFun1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(nomeFun1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(btExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));
        pesquisar.setFont(new java.awt.Font("Arial", 0, 13));
        pesquisar.setForeground(new java.awt.Color(40, 40, 40));
        pesquisar.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Arial", 0, 13));
        jButton1.setForeground(new java.awt.Color(40, 40, 40));
        jButton1.setBackground(new java.awt.Color(235, 235, 235));
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        codFun.setFont(new java.awt.Font("Arial", 0, 13));
        codFun.setForeground(new java.awt.Color(40, 40, 40));
        codFun.setBackground(new java.awt.Color(255, 255, 255));
        nomeFun.setFont(new java.awt.Font("Arial", 0, 13));
        nomeFun.setForeground(new java.awt.Color(40, 40, 40));
        nomeFun.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        jButton2.setFont(new java.awt.Font("Arial", 0, 13));
        jButton2.setForeground(new java.awt.Color(40, 40, 40));
        jButton2.setBackground(new java.awt.Color(235, 235, 235));
        jScrollPane2.setFont(new java.awt.Font("Arial", 0, 13));
        jScrollPane2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setFont(new java.awt.Font("Arial", 0, 13));
        jTable2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setBackground(new java.awt.Color(255, 255, 255));
        jTable2.setRowHeight(28);
        btVoltar1.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar1.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar1.setBackground(new java.awt.Color(235, 235, 235));
        pesquisar1.setFont(new java.awt.Font("Arial", 0, 13));
        pesquisar1.setForeground(new java.awt.Color(40, 40, 40));
        pesquisar1.setBackground(new java.awt.Color(255, 255, 255));
        jButton3.setFont(new java.awt.Font("Arial", 0, 13));
        jButton3.setForeground(new java.awt.Color(40, 40, 40));
        jButton3.setBackground(new java.awt.Color(235, 235, 235));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel4.setForeground(new java.awt.Color(40, 40, 40));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel5.setForeground(new java.awt.Color(40, 40, 40));
        codFun1.setFont(new java.awt.Font("Arial", 0, 13));
        codFun1.setForeground(new java.awt.Color(40, 40, 40));
        codFun1.setBackground(new java.awt.Color(255, 255, 255));
        nomeFun1.setFont(new java.awt.Font("Arial", 0, 13));
        nomeFun1.setForeground(new java.awt.Color(40, 40, 40));
        nomeFun1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel6.setForeground(new java.awt.Color(40, 40, 40));
        btExcluir.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluir.setForeground(new java.awt.Color(40, 40, 40));
        btExcluir.setBackground(new java.awt.Color(235, 235, 235));
        jScrollPane3.setFont(new java.awt.Font("Arial", 0, 13));
        jScrollPane3.setForeground(new java.awt.Color(40, 40, 40));
        jTable3.setFont(new java.awt.Font("Arial", 0, 13));
        jTable3.setForeground(new java.awt.Color(40, 40, 40));
        jTable3.setBackground(new java.awt.Color(255, 255, 255));
        jTable3.setRowHeight(28);

        setPreferredSize(new java.awt.Dimension(480, 660));
        jTable3.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable3.setFillsViewportHeight(true);
        jTable3.getColumnModel().getColumn(0).setPreferredWidth(100);
        jTable3.getColumnModel().getColumn(1).setPreferredWidth(150);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btVoltar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltar1ActionPerformed
        dispose();
    }//GEN-LAST:event_btVoltar1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btExcluir;
    private javax.swing.JButton btVoltar;
    private javax.swing.JButton btVoltar1;
    private javax.swing.JTextField codFun;
    private javax.swing.JTextField codFun1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTextField nomeFun;
    private javax.swing.JTextField nomeFun1;
    private javax.swing.JTextField pesquisar;
    private javax.swing.JTextField pesquisar1;
    // End of variables declaration//GEN-END:variables
}
