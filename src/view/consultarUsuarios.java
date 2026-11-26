
package view;

public class consultarUsuarios extends javax.swing.JInternalFrame {

    public consultarUsuarios() {
        initComponents();
        

        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btVoltar = new javax.swing.JButton();

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome do Usuário", "Email do Usuário", "Senha do Usuário"
            }
        ));
        jScrollPane1.setViewportView(jTable2);

        jLabel1.setText("Consultar Usuários");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btVoltar, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addGap(16, 16, 16)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jScrollPane1.setFont(new java.awt.Font("Arial", 0, 13));
        jScrollPane1.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setFont(new java.awt.Font("Arial", 0, 13));
        jTable2.setForeground(new java.awt.Color(40, 40, 40));
        jTable2.setBackground(new java.awt.Color(255, 255, 255));
        jTable2.setRowHeight(28);
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));

        jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable2.setFillsViewportHeight(true);
        jTable2.getColumnModel().getColumn(0).setPreferredWidth(90);
        jTable2.getColumnModel().getColumn(1).setPreferredWidth(160);
        jTable2.getColumnModel().getColumn(2).setPreferredWidth(160);
        jTable2.getColumnModel().getColumn(3).setPreferredWidth(160);
        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable2;
    // End of variables declaration//GEN-END:variables
}
