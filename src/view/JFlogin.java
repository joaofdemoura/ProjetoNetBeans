
package view;

import java.awt.GridBagConstraints;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Supplier;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class JFlogin extends javax.swing.JFrame {

    private final Deque<JInternalFrame> anteriores = new ArrayDeque<>();
    private JInternalFrame atual;
    private model.usuarios usuarioAutenticado;
    private javax.swing.SwingWorker<model.usuarios, Void> autenticacao;
    private boolean encerrada;

    public JFlogin() {
        configurarVisual();
        initComponents();
        setTitle("Balança Mas Não Cai - Controle de Obras");
        setSize(540, 760);
        setMinimumSize(new java.awt.Dimension(540, 740));
        setLocationRelativeTo(null);
        getRootPane().setDefaultButton(jButton1);
    }

    private static void configurarVisual() {
        javax.swing.plaf.metal.MetalLookAndFeel.setCurrentTheme(
            new javax.swing.plaf.metal.DefaultMetalTheme() {
                private final javax.swing.plaf.ColorUIResource claro =
                    new javax.swing.plaf.ColorUIResource(235, 235, 235);
                private final javax.swing.plaf.ColorUIResource medio =
                    new javax.swing.plaf.ColorUIResource(190, 190, 190);
                private final javax.swing.plaf.ColorUIResource escuro =
                    new javax.swing.plaf.ColorUIResource(80, 80, 80);
                @Override protected javax.swing.plaf.ColorUIResource getPrimary1() { return escuro; }
                @Override protected javax.swing.plaf.ColorUIResource getPrimary2() { return medio; }
                @Override protected javax.swing.plaf.ColorUIResource getPrimary3() { return claro; }
            });
        try {
            javax.swing.UIManager.setLookAndFeel(new javax.swing.plaf.metal.MetalLookAndFeel());
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            throw new IllegalStateException("Não foi possível iniciar a interface Swing.", ex);
        }
        javax.swing.UIManager.put("Panel.background", java.awt.Color.WHITE);
        javax.swing.UIManager.put("Desktop.background", new java.awt.Color(245, 245, 245));
        javax.swing.UIManager.put("Button.gradient", null);
        javax.swing.UIManager.put("Table.selectionBackground", new java.awt.Color(220, 220, 220));
        javax.swing.UIManager.put("Table.selectionForeground", java.awt.Color.BLACK);
        javax.swing.UIManager.put("TableHeader.background", new java.awt.Color(235, 235, 235));
    }

    public static void abrirTela(JInternalFrame origem, Supplier<JInternalFrame> criarTela) {
        java.awt.Window janela = javax.swing.SwingUtilities.getWindowAncestor(origem);
        if (!(janela instanceof JFlogin)) {
            throw new IllegalStateException("Abra as telas pela janela principal.");
        }
        JFlogin principal = (JFlogin) janela;
        if (principal.usuarioAutenticado == null) {
            throw new IllegalStateException("Faça login antes de acessar as telas.");
        }
        if (principal.atual != origem || !origem.isVisible()) {
            throw new IllegalStateException("Navegue a partir da tela atual.");
        }
        JInternalFrame proxima = criarTela.get();
        principal.anteriores.push(origem);
        origem.setVisible(false);
        principal.mostrarTela(proxima);
    }

    private void mostrarTela(JInternalFrame tela) {
        if (usuarioAutenticado == null) {
            throw new IllegalStateException("Faça login antes de acessar as telas.");
        }
        atual = tela;
        // O GridBagLayout mantém a tela centralizada ao redimensionar a janela.
        jDesktopPane1.add(tela, new GridBagConstraints());
        tela.setClosable(true);
        tela.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        tela.addInternalFrameListener(new InternalFrameAdapter() {
            @Override public void internalFrameClosed(InternalFrameEvent evento) {
                if (atual != tela) {
                    return;
                }
                jDesktopPane1.remove(tela);
                if (anteriores.isEmpty()) {
                    atual = null;
                    usuarioAutenticado = null;
                    lEmail.setText("");
                    lSenha.setText("");
                    jLabelMensagem.setText(" ");
                    jPanel6.setVisible(true);
                    getRootPane().setDefaultButton(jButton1);
                    lEmail.requestFocusInWindow();
                } else {
                    atual = anteriores.pop();
                    atual.setVisible(true);
                }
                jDesktopPane1.revalidate();
                jDesktopPane1.repaint();
            }
        });
        tela.setVisible(true);
        jDesktopPane1.revalidate();
        jDesktopPane1.repaint();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new JFlogin().setVisible(true));
    }

    @Override
    public void dispose() {
        encerrada = true;
        usuarioAutenticado = null;
        anteriores.clear();
        super.dispose();
    }

    private void fazerLogin() {
        if (encerrada || autenticacao != null || usuarioAutenticado != null) {
            return;
        }
        final String email = lEmail.getText().trim();
        final char[] senha = lSenha.getPassword();
        if (email.isEmpty() || senha.length == 0) {
            java.util.Arrays.fill(senha, '\0');
            lSenha.setText("");
            jLabelMensagem.setText("Informe o e-mail e a senha.");
            return;
        }

        lSenha.setText("");
        lEmail.setEnabled(false);
        lSenha.setEnabled(false);
        jButton1.setEnabled(false);
        jButton1.setText("Entrando...");
        jLabelMensagem.setText("Verificando acesso...");
        // A consulta roda fora da thread da interface para não travar a janela.
        autenticacao = new javax.swing.SwingWorker<model.usuarios, Void>() {
            @Override
            protected model.usuarios doInBackground() throws java.sql.SQLException {
                try {
                    return Dao.Daousuario.autenticar(email, senha);
                } finally {
                    java.util.Arrays.fill(senha, '\0');
                }
            }

            @Override
            protected void done() {
                if (encerrada) {
                    return;
                }
                try {
                    model.usuarios usuario = get();
                    if (usuario == null) {
                        jLabelMensagem.setText("E-mail ou senha inválidos.");
                        return;
                    }
                    usuarioAutenticado = usuario;
                    jLabelMensagem.setText(" ");
                    jPanel6.setVisible(false);
                    getRootPane().setDefaultButton(null);
                    mostrarTela(new menuFinal());
                } catch (java.lang.InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    jLabelMensagem.setText("Login interrompido. Tente novamente.");
                } catch (java.util.concurrent.ExecutionException ex) {
                    jLabelMensagem.setText("Não foi possível conectar ao banco. Tente novamente.");
                } finally {
                    autenticacao = null;
                    lEmail.setEnabled(true);
                    lSenha.setEnabled(true);
                    jButton1.setEnabled(true);
                    jButton1.setText("Entrar");
                    if (usuarioAutenticado == null) {
                        lSenha.requestFocusInWindow();
                    }
                }
            }
        };
        autenticacao.execute();
    }

   
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jPanel6 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lEmail = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        lSenha = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jLabelMensagem = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jDesktopPane1.setOpaque(false);
        jDesktopPane1.setLayout(new java.awt.GridBagLayout());

        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel11.setText("Acesso ao sistema");

        jLabel13.setText("E-mail");

        lEmail.setColumns(34);

        jLabel14.setText("Senha");

        lSenha.setColumns(34);

        jButton1.setText("Entrar");
        jLabelMensagem.setText(" ");
        jLabelMensagem.setFont(new java.awt.Font("Arial", 0, 12));
        jLabelMensagem.setForeground(new java.awt.Color(40, 40, 40));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(lEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(lSenha, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                    .addComponent(jLabelMensagem, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(lSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jLabelMensagem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        jDesktopPane1.add(jPanel6, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jDesktopPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jDesktopPane1)
        );

        // Visual simples: propriedades também salvas no arquivo .form.
        jDesktopPane1.setFont(new java.awt.Font("Arial", 0, 13));
        jDesktopPane1.setForeground(new java.awt.Color(40, 40, 40));
        jDesktopPane1.setBackground(new java.awt.Color(245, 245, 245));
        jPanel6.setFont(new java.awt.Font("Arial", 0, 13));
        jPanel6.setForeground(new java.awt.Color(40, 40, 40));
        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Arial", 1, 22));
        jLabel11.setForeground(new java.awt.Color(40, 40, 40));
        jLabel13.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel13.setForeground(new java.awt.Color(40, 40, 40));
        lEmail.setFont(new java.awt.Font("Arial", 0, 13));
        lEmail.setForeground(new java.awt.Color(40, 40, 40));
        lEmail.setBackground(new java.awt.Color(255, 255, 255));
        jLabel14.setFont(new java.awt.Font("Arial", 0, 13));
        jLabel14.setForeground(new java.awt.Color(40, 40, 40));
        lSenha.setFont(new java.awt.Font("Arial", 0, 13));
        lSenha.setForeground(new java.awt.Color(40, 40, 40));
        lSenha.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Arial", 0, 13));
        jButton1.setForeground(new java.awt.Color(40, 40, 40));
        jButton1.setBackground(new java.awt.Color(235, 235, 235));

        jPanel6.setPreferredSize(new java.awt.Dimension(480, 660));
        setPreferredSize(new java.awt.Dimension(540, 760));
        setMinimumSize(new java.awt.Dimension(540, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        fazerLogin();
    }//GEN-LAST:event_jButton1ActionPerformed

    

   
  

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabelMensagem;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField lEmail;
    private javax.swing.JPasswordField lSenha;
    // End of variables declaration//GEN-END:variables
}
