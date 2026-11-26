
package view;

public class incluirObras extends javax.swing.JInternalFrame {

    
    public incluirObras() {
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
        idObra = new javax.swing.JTextField();
        nomeObra = new javax.swing.JTextField();
        btIncluir = new javax.swing.JButton();
        btLimpar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btVoltar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        dataInicio = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        dataTermino = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        idEngenheiro = new javax.swing.JTextField();

        jLabel2.setText("id da Obra");

        jLabel3.setText("Nome da Obra");

        idObra.setColumns(34);

        nomeObra.setColumns(34);

        btIncluir.setText("Incluir");

        btLimpar.setText("Limpar");

        jLabel1.setText("Incluir Obras");

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        jLabel4.setText("Data de Início");

        dataInicio.setColumns(34);

        jLabel5.setText("Data de Termino");

        dataTermino.setColumns(34);

        jLabel6.setText("Id do Engenheiro");

        idEngenheiro.setColumns(34);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel2, 0, 432, Short.MAX_VALUE)
                    .addComponent(idObra, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel3, 0, 432, Short.MAX_VALUE)
                    .addComponent(nomeObra, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel4, 0, 432, Short.MAX_VALUE)
                    .addComponent(dataInicio, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel5, 0, 432, Short.MAX_VALUE)
                    .addComponent(dataTermino, 0, 432, Short.MAX_VALUE)
                    .addComponent(jLabel6, 0, 432, Short.MAX_VALUE)
                    .addComponent(idEngenheiro, 0, 432, Short.MAX_VALUE)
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
                .addComponent(idObra, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(nomeObra, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(dataInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(dataTermino, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(idEngenheiro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, Short.MAX_VALUE)
                .addComponent(btIncluir, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jLabel2.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        idObra.setFont(new java.awt.Font("Arial", 0, 13));
        idObra.setForeground(new java.awt.Color(40, 40, 40));
        idObra.setBackground(new java.awt.Color(255, 255, 255));
        nomeObra.setFont(new java.awt.Font("Arial", 0, 13));
        nomeObra.setForeground(new java.awt.Color(40, 40, 40));
        nomeObra.setBackground(new java.awt.Color(255, 255, 255));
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
        dataInicio.setFont(new java.awt.Font("Arial", 0, 13));
        dataInicio.setForeground(new java.awt.Color(40, 40, 40));
        dataInicio.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel5.setForeground(new java.awt.Color(40, 40, 40));
        dataTermino.setFont(new java.awt.Font("Arial", 0, 13));
        dataTermino.setForeground(new java.awt.Color(40, 40, 40));
        dataTermino.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel6.setForeground(new java.awt.Color(40, 40, 40));
        idEngenheiro.setFont(new java.awt.Font("Arial", 0, 13));
        idEngenheiro.setForeground(new java.awt.Color(40, 40, 40));
        idEngenheiro.setBackground(new java.awt.Color(255, 255, 255));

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
    private javax.swing.JTextField dataInicio;
    private javax.swing.JTextField dataTermino;
    private javax.swing.JTextField idEngenheiro;
    private javax.swing.JTextField idObra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JTextField nomeObra;
    // End of variables declaration//GEN-END:variables
}
