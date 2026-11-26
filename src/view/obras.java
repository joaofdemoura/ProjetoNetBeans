
package view;

public class obras extends javax.swing.JInternalFrame {

    public obras() {
        initComponents();

        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btIncluirObras = new javax.swing.JButton();
        btConsultarObras = new javax.swing.JButton();
        btAlterarObras = new javax.swing.JButton();
        btExcluirFases = new javax.swing.JButton();

        setClosable(true);

        jLabel1.setText("Obras");

        btIncluirObras.setText("Incluir");
        btIncluirObras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btIncluirObrasActionPerformed(evt);
            }
        });

        btConsultarObras.setText("Consultar");
        btConsultarObras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btConsultarObrasActionPerformed(evt);
            }
        });

        btAlterarObras.setText("Alterar");
        btAlterarObras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btAlterarObrasActionPerformed(evt);
            }
        });

        btExcluirFases.setText("Excluir");
        btExcluirFases.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btExcluirFasesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btIncluirObras, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btConsultarObras, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btAlterarObras, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btExcluirFases, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btIncluirObras, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btConsultarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btAlterarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btExcluirFases, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGap(24, 24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 472, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 620, Short.MAX_VALUE))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jPanel1.setFont(new java.awt.Font("Arial", 0, 13));
        jPanel1.setForeground(new java.awt.Color(40, 40, 40));
        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirObras.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluirObras.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirObras.setBackground(new java.awt.Color(235, 235, 235));
        btConsultarObras.setFont(new java.awt.Font("Arial", 0, 13));
        btConsultarObras.setForeground(new java.awt.Color(40, 40, 40));
        btConsultarObras.setBackground(new java.awt.Color(235, 235, 235));
        btAlterarObras.setFont(new java.awt.Font("Arial", 0, 13));
        btAlterarObras.setForeground(new java.awt.Color(40, 40, 40));
        btAlterarObras.setBackground(new java.awt.Color(235, 235, 235));
        btExcluirFases.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluirFases.setForeground(new java.awt.Color(40, 40, 40));
        btExcluirFases.setBackground(new java.awt.Color(235, 235, 235));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btIncluirObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btIncluirObrasActionPerformed
        JFlogin.abrirTela(this, incluirObras::new);
    }//GEN-LAST:event_btIncluirObrasActionPerformed

    private void btConsultarObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btConsultarObrasActionPerformed
        JFlogin.abrirTela(this, consultarObras::new);
    }//GEN-LAST:event_btConsultarObrasActionPerformed

    private void btAlterarObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btAlterarObrasActionPerformed
        JFlogin.abrirTela(this, alterarObras::new);
    }//GEN-LAST:event_btAlterarObrasActionPerformed

    private void btExcluirFasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btExcluirFasesActionPerformed
        JFlogin.abrirTela(this, excluirObras::new);
    }//GEN-LAST:event_btExcluirFasesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAlterarObras;
    private javax.swing.JButton btConsultarObras;
    private javax.swing.JButton btExcluirFases;
    private javax.swing.JButton btIncluirObras;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
