
package view;

public class alexincOrcamento extends javax.swing.JInternalFrame {

       public alexincOrcamento() {
        initComponents();
        
        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        idOr = new javax.swing.JTextField();
        dtOrc = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btVoltar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        pesquisar = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        idEngRes = new javax.swing.JTextField();

        jLabel2.setText("id Orçamento");

        jLabel3.setText("Data aprovação");

        idOr.setColumns(34);

        dtOrc.setColumns(34);

        jButton2.setText("Alterar");

        jLabel1.setText("Gerenciar orçamento");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        jButton1.setText("Pesquisar");

        pesquisar.setColumns(34);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "idOrcamento ", "dtAprovacao ", "idEngenheiroResponsavel "
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jLabel4.setText("id Engenheiro Responsavel ");

        idEngRes.setColumns(34);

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
                    .addComponent(idOr, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel3, 0, 432, Short.MAX_VALUE)
                    .addComponent(dtOrc, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel4, 0, 432, Short.MAX_VALUE)
                    .addComponent(idEngRes, 0, 432, Short.MAX_VALUE)
                    .addComponent(jButton2, 0, 432, Short.MAX_VALUE)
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
                .addComponent(idOr, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(dtOrc, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(idEngRes, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        idOr.setFont(new java.awt.Font("Arial", 0, 13));
        idOr.setForeground(new java.awt.Color(40, 40, 40));
        idOr.setBackground(new java.awt.Color(255, 255, 255));
        dtOrc.setFont(new java.awt.Font("Arial", 0, 13));
        dtOrc.setForeground(new java.awt.Color(40, 40, 40));
        dtOrc.setBackground(new java.awt.Color(255, 255, 255));
        jButton2.setFont(new java.awt.Font("Arial", 0, 13));
        jButton2.setForeground(new java.awt.Color(40, 40, 40));
        jButton2.setBackground(new java.awt.Color(235, 235, 235));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));
        jButton1.setFont(new java.awt.Font("Arial", 0, 13));
        jButton1.setForeground(new java.awt.Color(40, 40, 40));
        jButton1.setBackground(new java.awt.Color(235, 235, 235));
        pesquisar.setFont(new java.awt.Font("Arial", 0, 13));
        pesquisar.setForeground(new java.awt.Color(40, 40, 40));
        pesquisar.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setFont(new java.awt.Font("Arial", 0, 13));
        jScrollPane2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setFont(new java.awt.Font("Arial", 0, 13));
        jTable2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setBackground(new java.awt.Color(255, 255, 255));
        jTable2.setRowHeight(28);
        jLabel4.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel4.setForeground(new java.awt.Color(40, 40, 40));
        idEngRes.setFont(new java.awt.Font("Arial", 0, 13));
        idEngRes.setForeground(new java.awt.Color(40, 40, 40));
        idEngRes.setBackground(new java.awt.Color(255, 255, 255));

        setPreferredSize(new java.awt.Dimension(480, 660));
        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable2.setFillsViewportHeight(true);
        jTable2.getColumnModel().getColumn(0).setPreferredWidth(100);
        jTable2.getColumnModel().getColumn(1).setPreferredWidth(150);
        jTable2.getColumnModel().getColumn(2).setPreferredWidth(220);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btVoltar;
    private javax.swing.JTextField dtOrc;
    private javax.swing.JTextField idEngRes;
    private javax.swing.JTextField idOr;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField pesquisar;
    // End of variables declaration//GEN-END:variables
}
