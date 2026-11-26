
package view;


public class excluirUsuarios extends javax.swing.JInternalFrame {

    public excluirUsuarios() {
        initComponents();
       

        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btExcluir = new javax.swing.JButton();
        btVoltar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        pesquisar = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        codUser = new javax.swing.JTextField();
        nomeUser = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        emailFase = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        senhaFase = new javax.swing.JTextField();

        jLabel1.setText("Excluir Usuários");

        btExcluir.setText("Excluir");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        jButton1.setText("Pesquisar");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome", "Email", "Senha"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        pesquisar.setColumns(34);

        jLabel2.setText("Código");

        jLabel3.setText("Nome");

        codUser.setColumns(34);

        nomeUser.setColumns(34);

        jLabel4.setText("Email");

        emailFase.setColumns(34);

        jLabel5.setText("Senha");

        senhaFase.setColumns(34);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, 0, 432, Short.MAX_VALUE)
                    .addComponent(pesquisar, 0, 432, Short.MAX_VALUE)
                    .addComponent(jButton1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel2, 0, 432, Short.MAX_VALUE)
                    .addComponent(codUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel3, 0, 432, Short.MAX_VALUE)
                    .addComponent(nomeUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel4, 0, 432, Short.MAX_VALUE)
                    .addComponent(emailFase, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel5, 0, 432, Short.MAX_VALUE)
                    .addComponent(senhaFase, 0, 432, Short.MAX_VALUE)
                    .addComponent(btExcluir, 0, 432, Short.MAX_VALUE)
                    .addComponent(btVoltar, 0, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(codUser, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(nomeUser, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(emailFase, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(senhaFase, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(btExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btExcluir.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluir.setForeground(new java.awt.Color(40, 40, 40));
        btExcluir.setBackground(new java.awt.Color(235, 235, 235));
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));
        jButton1.setFont(new java.awt.Font("Arial", 0, 13));
        jButton1.setForeground(new java.awt.Color(40, 40, 40));
        jButton1.setBackground(new java.awt.Color(235, 235, 235));
        jScrollPane2.setFont(new java.awt.Font("Arial", 0, 13));
        jScrollPane2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setFont(new java.awt.Font("Arial", 0, 13));
        jTable2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setBackground(new java.awt.Color(255, 255, 255));
        jTable2.setRowHeight(28);
        pesquisar.setFont(new java.awt.Font("Arial", 0, 13));
        pesquisar.setForeground(new java.awt.Color(40, 40, 40));
        pesquisar.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        codUser.setFont(new java.awt.Font("Arial", 0, 13));
        codUser.setForeground(new java.awt.Color(40, 40, 40));
        codUser.setBackground(new java.awt.Color(255, 255, 255));
        nomeUser.setFont(new java.awt.Font("Arial", 0, 13));
        nomeUser.setForeground(new java.awt.Color(40, 40, 40));
        nomeUser.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel4.setForeground(new java.awt.Color(40, 40, 40));
        emailFase.setFont(new java.awt.Font("Arial", 0, 13));
        emailFase.setForeground(new java.awt.Color(40, 40, 40));
        emailFase.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel5.setForeground(new java.awt.Color(40, 40, 40));
        senhaFase.setFont(new java.awt.Font("Arial", 0, 13));
        senhaFase.setForeground(new java.awt.Color(40, 40, 40));
        senhaFase.setBackground(new java.awt.Color(255, 255, 255));

        setPreferredSize(new java.awt.Dimension(480, 660));
        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable2.setFillsViewportHeight(true);
        jTable2.getColumnModel().getColumn(0).setPreferredWidth(100);
        jTable2.getColumnModel().getColumn(1).setPreferredWidth(150);
        jTable2.getColumnModel().getColumn(2).setPreferredWidth(150);
        jTable2.getColumnModel().getColumn(3).setPreferredWidth(150);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btExcluir;
    private javax.swing.JButton btVoltar;
    private javax.swing.JTextField codUser;
    private javax.swing.JTextField emailFase;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField nomeUser;
    private javax.swing.JTextField pesquisar;
    private javax.swing.JTextField senhaFase;
    // End of variables declaration//GEN-END:variables
}
