
package view;

public class menuFinal extends javax.swing.JInternalFrame {

    public menuFinal() {
        initComponents();
      
    setClosable(false);
    setResizable(false);
    setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel14 = new javax.swing.JLabel();
        btObras = new javax.swing.JButton();
        btFases = new javax.swing.JButton();
        btOrca = new javax.swing.JButton();
        btEng = new javax.swing.JButton();
        btUsuer = new javax.swing.JButton();
        btFun = new javax.swing.JButton();
        btSair = new javax.swing.JButton();

        jLabel14.setText("Controle de Obras");

        btObras.setText("Obras");
        btObras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btObrasActionPerformed(evt);
            }
        });

        btFases.setText("Fases");
        btFases.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btFasesActionPerformed(evt);
            }
        });

        btOrca.setText("Orçamento");
        btOrca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btOrcaActionPerformed(evt);
            }
        });

        btEng.setText("Engenheiros");
        btEng.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btEngActionPerformed(evt);
            }
        });

        btUsuer.setText("Usuários");
        btUsuer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btUsuerActionPerformed(evt);
            }
        });

        btFun.setText("Funções");
        btFun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btFunActionPerformed(evt);
            }
        });

        btSair.setText("Sair");
        btSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btSairActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btObras, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btFases, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btOrca, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btEng, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btUsuer, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btFun, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE)
                    .addComponent(btSair, javax.swing.GroupLayout.DEFAULT_SIZE, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btObras, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btFases, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btOrca, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btEng, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btUsuer, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(btFun, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, Short.MAX_VALUE)
                .addComponent(btSair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jLabel14.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel14.setForeground(new java.awt.Color(40, 40, 40));
        btObras.setFont(new java.awt.Font("Arial", 0, 13));
        btObras.setForeground(new java.awt.Color(40, 40, 40));
        btObras.setBackground(new java.awt.Color(235, 235, 235));
        btFases.setFont(new java.awt.Font("Arial", 0, 13));
        btFases.setForeground(new java.awt.Color(40, 40, 40));
        btFases.setBackground(new java.awt.Color(235, 235, 235));
        btOrca.setFont(new java.awt.Font("Arial", 0, 13));
        btOrca.setForeground(new java.awt.Color(40, 40, 40));
        btOrca.setBackground(new java.awt.Color(235, 235, 235));
        btEng.setFont(new java.awt.Font("Arial", 0, 13));
        btEng.setForeground(new java.awt.Color(40, 40, 40));
        btEng.setBackground(new java.awt.Color(235, 235, 235));
        btUsuer.setFont(new java.awt.Font("Arial", 0, 13));
        btUsuer.setForeground(new java.awt.Color(40, 40, 40));
        btUsuer.setBackground(new java.awt.Color(235, 235, 235));
        btFun.setFont(new java.awt.Font("Arial", 0, 13));
        btFun.setForeground(new java.awt.Color(40, 40, 40));
        btFun.setBackground(new java.awt.Color(235, 235, 235));
        btSair.setFont(new java.awt.Font("Arial", 0, 13));
        btSair.setForeground(new java.awt.Color(40, 40, 40));
        btSair.setBackground(new java.awt.Color(235, 235, 235));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btFasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btFasesActionPerformed
        JFlogin.abrirTela(this, fases::new);
    }//GEN-LAST:event_btFasesActionPerformed

    private void btOrcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btOrcaActionPerformed
        JFlogin.abrirTela(this, orcamento::new);

        // TODO add your handling code here:
    }//GEN-LAST:event_btOrcaActionPerformed

    private void btObrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btObrasActionPerformed
        JFlogin.abrirTela(this, obras::new);
    }//GEN-LAST:event_btObrasActionPerformed

    private void btFunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btFunActionPerformed
        JFlogin.abrirTela(this, funcoes::new);
    }//GEN-LAST:event_btFunActionPerformed

    private void btEngActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btEngActionPerformed
        JFlogin.abrirTela(this, engenheiros::new);
    }//GEN-LAST:event_btEngActionPerformed

    private void btUsuerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btUsuerActionPerformed
        JFlogin.abrirTela(this, usuarios::new);
    }//GEN-LAST:event_btUsuerActionPerformed

    private void btSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSairActionPerformed

        dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_btSairActionPerformed


    public static void main(String args[]) {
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(menuFinal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(menuFinal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(menuFinal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(menuFinal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFlogin().setVisible(true);
            }
        });
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btEng;
    private javax.swing.JButton btFases;
    private javax.swing.JButton btFun;
    private javax.swing.JButton btObras;
    private javax.swing.JButton btOrca;
    private javax.swing.JButton btSair;
    private javax.swing.JButton btUsuer;
    private javax.swing.JLabel jLabel14;
    // End of variables declaration//GEN-END:variables
}

