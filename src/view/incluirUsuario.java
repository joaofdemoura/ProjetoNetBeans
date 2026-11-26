
package view;


public class incluirUsuario extends javax.swing.JInternalFrame {

    public incluirUsuario() {
        initComponents();
 

        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btIncluir = new javax.swing.JButton();
        btLimpar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btVoltar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        emailUser = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        codUser = new javax.swing.JTextField();
        nomeUser = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        senhaUser = new javax.swing.JTextField();

        btIncluir.setText("Incluir");

        btLimpar.setText("Limpar");

        jLabel1.setText("Incluir Usuários");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        jLabel4.setText("Email do Usuário");

        emailUser.setColumns(34);

        jLabel2.setText("Código do Usuário");

        jLabel3.setText("Nome do Usuário");

        codUser.setColumns(34);

        nomeUser.setColumns(34);

        jLabel5.setText("Senha do Usuário");

        senhaUser.setColumns(34);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel2, 0, 432, Short.MAX_VALUE)
                    .addComponent(codUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel3, 0, 432, Short.MAX_VALUE)
                    .addComponent(nomeUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel4, 0, 432, Short.MAX_VALUE)
                    .addComponent(emailUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel5, 0, 432, Short.MAX_VALUE)
                    .addComponent(senhaUser, 0, 432, Short.MAX_VALUE)
                    .addComponent(btIncluir, 0, 432, Short.MAX_VALUE)
                    .addComponent(btLimpar, 0, 432, Short.MAX_VALUE)
                    .addComponent(btVoltar, 0, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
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
                .addComponent(emailUser, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(senhaUser, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(btIncluir, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        btIncluir.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluir.setForeground(new java.awt.Color(40, 40, 40));
        btIncluir.setBackground(new java.awt.Color(235, 235, 235));
        btLimpar.setFont(new java.awt.Font("Arial", 0, 13));
        btLimpar.setForeground(new java.awt.Color(40, 40, 40));
        btLimpar.setBackground(new java.awt.Color(235, 235, 235));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));
        jLabel4.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel4.setForeground(new java.awt.Color(40, 40, 40));
        emailUser.setFont(new java.awt.Font("Arial", 0, 13));
        emailUser.setForeground(new java.awt.Color(40, 40, 40));
        emailUser.setBackground(new java.awt.Color(255, 255, 255));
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
        jLabel5.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel5.setForeground(new java.awt.Color(40, 40, 40));
        senhaUser.setFont(new java.awt.Font("Arial", 0, 13));
        senhaUser.setForeground(new java.awt.Color(40, 40, 40));
        senhaUser.setBackground(new java.awt.Color(255, 255, 255));

        setPreferredSize(new java.awt.Dimension(480, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btIncluir;
    private javax.swing.JButton btLimpar;
    private javax.swing.JButton btVoltar;
    private javax.swing.JTextField codUser;
    private javax.swing.JTextField emailUser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField nomeUser;
    private javax.swing.JTextField senhaUser;
    // End of variables declaration//GEN-END:variables
}
