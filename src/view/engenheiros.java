
package view;

public class engenheiros extends javax.swing.JInternalFrame {

    public engenheiros() {
        initComponents();
     
        setResizable(false);
        setMaximizable(false);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btIncluirEngenheiros = new javax.swing.JButton();
        btConsultarEngenheiros = new javax.swing.JButton();
        btAlterarEngenheiros = new javax.swing.JButton();
        btExcluirEngenheiros = new javax.swing.JButton();

        setClosable(true);

        jLabel1.setText("Engenheiros");

        btIncluirEngenheiros.setText("Incluir");
        btIncluirEngenheiros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btIncluirEngenheirosActionPerformed(evt);
            }
        });

        btConsultarEngenheiros.setText("Consultar");
        btConsultarEngenheiros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btConsultarEngenheirosActionPerformed(evt);
            }
        });

        btAlterarEngenheiros.setText("Alterar");
        btAlterarEngenheiros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btAlterarEngenheirosActionPerformed(evt);
            }
        });

        btExcluirEngenheiros.setText("Excluir");
        btExcluirEngenheiros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btExcluirEngenheirosActionPerformed(evt);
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
                    .addComponent(btIncluirEngenheiros, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btConsultarEngenheiros, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btAlterarEngenheiros, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btExcluirEngenheiros, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btIncluirEngenheiros, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btConsultarEngenheiros, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btAlterarEngenheiros, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btExcluirEngenheiros, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        btIncluirEngenheiros.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluirEngenheiros.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirEngenheiros.setBackground(new java.awt.Color(235, 235, 235));
        btConsultarEngenheiros.setFont(new java.awt.Font("Arial", 0, 13));
        btConsultarEngenheiros.setForeground(new java.awt.Color(40, 40, 40));
        btConsultarEngenheiros.setBackground(new java.awt.Color(235, 235, 235));
        btAlterarEngenheiros.setFont(new java.awt.Font("Arial", 0, 13));
        btAlterarEngenheiros.setForeground(new java.awt.Color(40, 40, 40));
        btAlterarEngenheiros.setBackground(new java.awt.Color(235, 235, 235));
        btExcluirEngenheiros.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluirEngenheiros.setForeground(new java.awt.Color(40, 40, 40));
        btExcluirEngenheiros.setBackground(new java.awt.Color(235, 235, 235));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btIncluirEngenheirosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btIncluirEngenheirosActionPerformed
        JFlogin.abrirTela(this, incluirEngenheiro::new);
    }//GEN-LAST:event_btIncluirEngenheirosActionPerformed

    private void btAlterarEngenheirosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btAlterarEngenheirosActionPerformed
        JFlogin.abrirTela(this, alterarEngenheiros::new);
    }//GEN-LAST:event_btAlterarEngenheirosActionPerformed

    private void btExcluirEngenheirosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btExcluirEngenheirosActionPerformed
        JFlogin.abrirTela(this, excluirEngenheiros::new);
    }//GEN-LAST:event_btExcluirEngenheirosActionPerformed

    private void btConsultarEngenheirosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btConsultarEngenheirosActionPerformed
        JFlogin.abrirTela(this, consultarEngenheiros::new);
    }//GEN-LAST:event_btConsultarEngenheirosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAlterarEngenheiros;
    private javax.swing.JButton btConsultarEngenheiros;
    private javax.swing.JButton btExcluirEngenheiros;
    private javax.swing.JButton btIncluirEngenheiros;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
