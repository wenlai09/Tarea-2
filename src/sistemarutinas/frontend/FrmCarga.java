package sistemarutinas.frontend;


public class FrmCarga extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmCarga.class.getName());

    private String rutaArchivoSeleccionado = "";
    
    // CONSTRUCTOR
    public FrmCarga() {
        initComponents();
        this.pack();                      // Ajusta la ventana al tamaño real del diseño
        this.setResizable(false);         // Evita que el usuario la deforme
        this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanelCarga = new javax.swing.JPanel();
        lblEstado = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        btnSeleccionarArchivo = new javax.swing.JButton();
        txtRutaArchivo = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        btnCargarEjercicios = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        mainPanelCarga.setBackground(new java.awt.Color(35, 35, 35));

        lblEstado.setFont(new java.awt.Font("Segoe UI Emoji", 1, 16)); // NOI18N
        lblEstado.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado.setText("Estado: Esperando archivo...");

        jLabel14.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("📂 CARGA DE EJERCICIOS");

        btnSeleccionarArchivo.setBackground(new java.awt.Color(33, 150, 243));
        btnSeleccionarArchivo.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnSeleccionarArchivo.setForeground(new java.awt.Color(255, 255, 255));
        btnSeleccionarArchivo.setText("📂 Seleccionar Archivo");
        btnSeleccionarArchivo.addActionListener(this::btnSeleccionarArchivoActionPerformed);

        txtRutaArchivo.setText("Ningún archivo seleccionado");

        jLabel15.setFont(new java.awt.Font("Segoe UI Emoji", 1, 16)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Archivo / BD");

        btnCargarEjercicios.setBackground(new java.awt.Color(46, 125, 50));
        btnCargarEjercicios.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnCargarEjercicios.setForeground(new java.awt.Color(255, 255, 255));
        btnCargarEjercicios.setText("✔ Cargar Ejercicios");
        btnCargarEjercicios.addActionListener(this::btnCargarEjerciciosActionPerformed);

        btnVolver.setBackground(new java.awt.Color(97, 97, 97));
        btnVolver.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("⬅ Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout mainPanelCargaLayout = new javax.swing.GroupLayout(mainPanelCarga);
        mainPanelCarga.setLayout(mainPanelCargaLayout);
        mainPanelCargaLayout.setHorizontalGroup(
            mainPanelCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelCargaLayout.createSequentialGroup()
                .addGroup(mainPanelCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelCargaLayout.createSequentialGroup()
                        .addGap(221, 221, 221)
                        .addComponent(jLabel14))
                    .addGroup(mainPanelCargaLayout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(mainPanelCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblEstado)
                            .addComponent(jLabel15)
                            .addGroup(mainPanelCargaLayout.createSequentialGroup()
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48)
                                .addComponent(btnCargarEjercicios, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtRutaArchivo)))
                    .addGroup(mainPanelCargaLayout.createSequentialGroup()
                        .addGap(220, 220, 220)
                        .addComponent(btnSeleccionarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(56, Short.MAX_VALUE))
        );
        mainPanelCargaLayout.setVerticalGroup(
            mainPanelCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelCargaLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel14)
                .addGap(35, 35, 35)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRutaArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(btnSeleccionarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58)
                .addComponent(lblEstado)
                .addGap(57, 57, 57)
                .addGroup(mainPanelCargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCargarEjercicios, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(88, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelCarga, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelCarga, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
            PanelPrincipal principal = new PanelPrincipal();
            principal.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnCargarEjerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarEjerciciosActionPerformed
            try {

        if (rutaArchivoSeleccionado.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Primero selecciona un archivo."
            );
            return;
        }

        sistemarutinas.backend.GestorEjercicios gestor;

        if (rutaArchivoSeleccionado.toLowerCase().endsWith(".csv")) {

            gestor = sistemarutinas.backend.LectorArchivo
                    .cargarDesdeCSV(rutaArchivoSeleccionado);

        } else if (rutaArchivoSeleccionado.toLowerCase().endsWith(".db")) {

            gestor = sistemarutinas.backend.LectorSQLite
                    .cargarDesdeSQLite(rutaArchivoSeleccionado);

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Formato no compatible.\nSelecciona un archivo .csv o .db."
            );

            return;
        }

        lblEstado.setText("Estado: Archivo cargado correctamente.");

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Ejercicios cargados correctamente."
        );

        PanelPrincipal principal = new PanelPrincipal(gestor);

        principal.setVisible(true);

        this.dispose();

    } catch (Exception e) {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Error al cargar archivo: " + e.getMessage()
        );

        lblEstado.setText("Estado: Error al cargar archivo.");
    }
    }//GEN-LAST:event_btnCargarEjerciciosActionPerformed

    private void btnSeleccionarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeleccionarArchivoActionPerformed
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        
        int opcion = chooser.showOpenDialog(this);
        
        if (opcion == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File archivo = chooser.getSelectedFile();
            rutaArchivoSeleccionado = archivo.getAbsolutePath();
            
            txtRutaArchivo.setText(rutaArchivoSeleccionado);
            lblEstado.setText("Estado: Archivo seleccionado.");
        }
    }//GEN-LAST:event_btnSeleccionarArchivoActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmCarga().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCargarEjercicios;
    private javax.swing.JButton btnSeleccionarArchivo;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JPanel mainPanelCarga;
    private javax.swing.JTextField txtRutaArchivo;
    // End of variables declaration//GEN-END:variables
}
