
package view;
public class incluirFuncoes extends javax.swing.JInternalFrame {

    public incluirFuncoes() {
        initComponents();

        setClosable(false);
        setResizable(false);
        setMaximizable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btVoltar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        idFuncao = new javax.swing.JTextField();
        nomeFuncao = new javax.swing.JTextField();
        btIncluir = new javax.swing.JButton();
        btLimpar = new javax.swing.JButton();

        jLabel1.setText("Incluir Funções");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        jLabel2.setText("id da Função");

        jLabel3.setText("Nome da Fução ");

        idFuncao.setColumns(34);

        nomeFuncao.setColumns(34);

        btIncluir.setText("Incluir");

        btLimpar.setText("Limpar");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel2, 0, 432, Short.MAX_VALUE)
                    .addComponent(idFuncao, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel3, 0, 432, Short.MAX_VALUE)
                    .addComponent(nomeFuncao, 0, 432, Short.MAX_VALUE)
                    .addComponent(btIncluir, 0, 432, Short.MAX_VALUE)
                    .addComponent(btLimpar, 0, 432, Short.MAX_VALUE)
                    .addComponent(btVoltar, 0, 432, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(idFuncao, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(nomeFuncao, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(btIncluir, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 472, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 630, Short.MAX_VALUE)
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jPanel2.setFont(new java.awt.Font("Arial", 0, 13));
        jPanel2.setForeground(new java.awt.Color(40, 40, 40));
        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel1.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setFont(new java.awt.Font("Arial", 0, 13));
        btVoltar.setForeground(new java.awt.Color(40, 40, 40));
        btVoltar.setBackground(new java.awt.Color(235, 235, 235));
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        idFuncao.setFont(new java.awt.Font("Arial", 0, 13));
        idFuncao.setForeground(new java.awt.Color(40, 40, 40));
        idFuncao.setBackground(new java.awt.Color(255, 255, 255));
        nomeFuncao.setFont(new java.awt.Font("Arial", 0, 13));
        nomeFuncao.setForeground(new java.awt.Color(40, 40, 40));
        nomeFuncao.setBackground(new java.awt.Color(255, 255, 255));
        btIncluir.setFont(new java.awt.Font("Arial", 0, 13));
        btIncluir.setForeground(new java.awt.Color(40, 40, 40));
        btIncluir.setBackground(new java.awt.Color(235, 235, 235));
        btLimpar.setFont(new java.awt.Font("Arial", 0, 13));
        btLimpar.setForeground(new java.awt.Color(40, 40, 40));
        btLimpar.setBackground(new java.awt.Color(235, 235, 235));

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
    private javax.swing.JTextField idFuncao;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField nomeFuncao;
    // End of variables declaration//GEN-END:variables
}
