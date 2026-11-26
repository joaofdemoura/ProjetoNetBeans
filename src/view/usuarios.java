package view;

public class usuarios extends javax.swing.JInternalFrame {

    public usuarios() {
        initComponents();
      
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btIncluirUsuarios = new javax.swing.JButton();
        btConsultarUsuarios = new javax.swing.JButton();
        btAlterarUsuarios = new javax.swing.JButton();
        btExcluirUsuarios = new javax.swing.JButton();

        setClosable(true);

        jLabel1.setText("Usuários");

        btIncluirUsuarios.setText("Incluir");
        btIncluirUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btIncluirUsuariosActionPerformed(evt);
            }
        });

        btConsultarUsuarios.setText("Consultar");
        btConsultarUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btConsultarUsuariosActionPerformed(evt);
            }
        });

        btAlterarUsuarios.setText("Alterar");
        btAlterarUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btAlterarUsuariosActionPerformed(evt);
            }
        });

        btExcluirUsuarios.setText("Excluir");
        btExcluirUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btExcluirUsuariosActionPerformed(evt);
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
                    .addComponent(btIncluirUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btConsultarUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btAlterarUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btExcluirUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btIncluirUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btConsultarUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btAlterarUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btExcluirUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        btIncluirUsuarios.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluirUsuarios.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirUsuarios.setBackground(new java.awt.Color(235, 235, 235));
        btConsultarUsuarios.setFont(new java.awt.Font("Arial", 0, 13));
        btConsultarUsuarios.setForeground(new java.awt.Color(40, 40, 40));
        btConsultarUsuarios.setBackground(new java.awt.Color(235, 235, 235));
        btAlterarUsuarios.setFont(new java.awt.Font("Arial", 0, 13));
        btAlterarUsuarios.setForeground(new java.awt.Color(40, 40, 40));
        btAlterarUsuarios.setBackground(new java.awt.Color(235, 235, 235));
        btExcluirUsuarios.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluirUsuarios.setForeground(new java.awt.Color(40, 40, 40));
        btExcluirUsuarios.setBackground(new java.awt.Color(235, 235, 235));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btIncluirUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btIncluirUsuariosActionPerformed
        JFlogin.abrirTela(this, incluirUsuario::new);
    }//GEN-LAST:event_btIncluirUsuariosActionPerformed

    private void btAlterarUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btAlterarUsuariosActionPerformed
        JFlogin.abrirTela(this, alterarUsuarios::new);
    }//GEN-LAST:event_btAlterarUsuariosActionPerformed

    private void btConsultarUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btConsultarUsuariosActionPerformed
        JFlogin.abrirTela(this, consultarUsuarios::new);
    }//GEN-LAST:event_btConsultarUsuariosActionPerformed

    private void btExcluirUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btExcluirUsuariosActionPerformed
        JFlogin.abrirTela(this, excluirUsuarios::new);
    }//GEN-LAST:event_btExcluirUsuariosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAlterarUsuarios;
    private javax.swing.JButton btConsultarUsuarios;
    private javax.swing.JButton btExcluirUsuarios;
    private javax.swing.JButton btIncluirUsuarios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
