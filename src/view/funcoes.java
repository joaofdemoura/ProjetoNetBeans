package view;

public class funcoes extends javax.swing.JInternalFrame {


    public funcoes() {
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
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btIncluirFuncoes = new javax.swing.JButton();
        btConsultarFuncoes = new javax.swing.JButton();
        btAlterarFuncoes = new javax.swing.JButton();
        btExcluirFuncoes = new javax.swing.JButton();

        jLabel1.setText("Obras");

        btIncluirObras.setText("Incluir Obras");
        btIncluirObras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btIncluirObrasActionPerformed(evt);
            }
        });

        btConsultarObras.setText("Consultar Obras");

        btAlterarObras.setText("Alterar Obras");

        btExcluirFases.setText("Excluir Obras");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btIncluirObras, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btConsultarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btAlterarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btExcluirFases, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(12, 12, 12)
                .addComponent(btIncluirObras, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btConsultarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btAlterarObras, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btExcluirFases, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        jLabel2.setText("Sistema de Controle de Obras — Balança-Mas-Não-Cai");

        setClosable(true);

        jLabel3.setText("Funções");

        btIncluirFuncoes.setText("Incluir");
        btIncluirFuncoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btIncluirFuncoesActionPerformed(evt);
            }
        });

        btConsultarFuncoes.setText("Consultar");
        btConsultarFuncoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btConsultarFuncoesActionPerformed(evt);
            }
        });

        btAlterarFuncoes.setText("Alterar");
        btAlterarFuncoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btAlterarFuncoesActionPerformed(evt);
            }
        });

        btExcluirFuncoes.setText("Excluir");
        btExcluirFuncoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btExcluirFuncoesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btIncluirFuncoes, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btConsultarFuncoes, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btAlterarFuncoes, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btExcluirFuncoes, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btIncluirFuncoes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btConsultarFuncoes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btAlterarFuncoes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btExcluirFuncoes, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 472, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 620, Short.MAX_VALUE))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jPanel1.setFont(new java.awt.Font("Arial", 0, 13));
        jPanel1.setForeground(new java.awt.Color(40, 40, 40));
        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 0, 13));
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
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jPanel2.setFont(new java.awt.Font("Arial", 0, 13));
        jPanel2.setForeground(new java.awt.Color(40, 40, 40));
        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirFuncoes.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluirFuncoes.setForeground(new java.awt.Color(40, 40, 40));
        btIncluirFuncoes.setBackground(new java.awt.Color(235, 235, 235));
        btConsultarFuncoes.setFont(new java.awt.Font("Arial", 0, 13));
        btConsultarFuncoes.setForeground(new java.awt.Color(40, 40, 40));
        btConsultarFuncoes.setBackground(new java.awt.Color(235, 235, 235));
        btAlterarFuncoes.setFont(new java.awt.Font("Arial", 0, 13));
        btAlterarFuncoes.setForeground(new java.awt.Color(40, 40, 40));
        btAlterarFuncoes.setBackground(new java.awt.Color(235, 235, 235));
        btExcluirFuncoes.setFont(new java.awt.Font("Arial", 0, 13));
        btExcluirFuncoes.setForeground(new java.awt.Color(40, 40, 40));
        btExcluirFuncoes.setBackground(new java.awt.Color(235, 235, 235));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btIncluirObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btIncluirObrasActionPerformed
// TODO add your handling code here:
    }//GEN-LAST:event_btIncluirObrasActionPerformed

    private void btIncluirFuncoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btIncluirFuncoesActionPerformed
        JFlogin.abrirTela(this, incluirFuncoes::new);
    }//GEN-LAST:event_btIncluirFuncoesActionPerformed

    private void btConsultarFuncoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btConsultarFuncoesActionPerformed
        JFlogin.abrirTela(this, consultarFuncoes::new);
    }//GEN-LAST:event_btConsultarFuncoesActionPerformed

    private void btAlterarFuncoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btAlterarFuncoesActionPerformed
        JFlogin.abrirTela(this, alterarFuncoes::new);
    }//GEN-LAST:event_btAlterarFuncoesActionPerformed

    private void btExcluirFuncoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btExcluirFuncoesActionPerformed
        JFlogin.abrirTela(this, excluirFuncoes::new);

        // TODO add your handling code here:
    }//GEN-LAST:event_btExcluirFuncoesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAlterarFuncoes;
    private javax.swing.JButton btAlterarObras;
    private javax.swing.JButton btConsultarFuncoes;
    private javax.swing.JButton btConsultarObras;
    private javax.swing.JButton btExcluirFases;
    private javax.swing.JButton btExcluirFuncoes;
    private javax.swing.JButton btIncluirFuncoes;
    private javax.swing.JButton btIncluirObras;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
