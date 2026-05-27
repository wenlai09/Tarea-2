package sistemarutinas.frontend;


public class FrmGeneracion extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmGeneracion.class.getName());

private sistemarutinas.backend.GestorEjercicios gestor;
    // Primer Constructor
    public FrmGeneracion() {
        initComponents();
        
        prepararSpinner(spnCantidadCardio1);
        prepararSpinner(spnCantidadFuerza);
        prepararSpinner(spnSemanaActual);

        this.pack();                      // Ajusta la ventana al tamaño real del diseño
        this.setResizable(false);         // Evita que el usuario la deforme
        this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }
     // Segundo Constructor
    public FrmGeneracion(sistemarutinas.backend.GestorEjercicios gestor) {
        initComponents();
        prepararSpinner(spnCantidadCardio1);
        prepararSpinner(spnCantidadFuerza);
        prepararSpinner(spnSemanaActual);

        this.gestor = gestor;

        this.pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
}

    private void prepararSpinner(javax.swing.JSpinner spinner) {

    javax.swing.JFormattedTextField txt =
            ((javax.swing.JSpinner.DefaultEditor) spinner.getEditor()).getTextField();

    txt.addFocusListener(new java.awt.event.FocusAdapter() {

        @Override
        public void focusGained(java.awt.event.FocusEvent e) {

            javax.swing.SwingUtilities.invokeLater(() -> {
                txt.selectAll();
            });

        }
    });
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanelGeneracion = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        spnCantidadFuerza = new javax.swing.JSpinner();
        spnCantidadCardio1 = new javax.swing.JSpinner();
        jLabel17 = new javax.swing.JLabel();
        cmbNivelIntensidad = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        spnSemanaActual = new javax.swing.JSpinner();
        btnGenerarRutina = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        mainPanelGeneracion.setBackground(new java.awt.Color(35, 35, 35));

        jLabel14.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Cantidad cardiovascular:");

        jLabel15.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("⚡ GENERACIÓN DE RUTINA");

        jLabel16.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Cantidad fuerza:");

        spnCantidadFuerza.setModel(new javax.swing.SpinnerNumberModel(0, 0, 10, 1));

        spnCantidadCardio1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 10, 1));

        jLabel17.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Nivel intensidad:");

        cmbNivelIntensidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Básico", "Intermedio", "Avanzado", "Alto rendimiento" }));

        jLabel18.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Semana actual:");

        spnSemanaActual.setModel(new javax.swing.SpinnerNumberModel(1, 1, 52, 1));

        btnGenerarRutina.setBackground(new java.awt.Color(46, 125, 50));
        btnGenerarRutina.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnGenerarRutina.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerarRutina.setText("⚡ Generar Rutina");
        btnGenerarRutina.addActionListener(this::btnGenerarRutinaActionPerformed);

        btnVolver.setBackground(new java.awt.Color(97, 97, 97));
        btnVolver.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("⬅ Volver");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout mainPanelGeneracionLayout = new javax.swing.GroupLayout(mainPanelGeneracion);
        mainPanelGeneracion.setLayout(mainPanelGeneracionLayout);
        mainPanelGeneracionLayout.setHorizontalGroup(
            mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelGeneracionLayout.createSequentialGroup()
                .addGap(151, 151, 151)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelGeneracionLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel15)
                        .addGap(212, 212, 212))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelGeneracionLayout.createSequentialGroup()
                        .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(mainPanelGeneracionLayout.createSequentialGroup()
                                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(spnCantidadFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelGeneracionLayout.createSequentialGroup()
                                        .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cmbNivelIntensidad, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(spnSemanaActual, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addComponent(spnCantidadCardio1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(mainPanelGeneracionLayout.createSequentialGroup()
                                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnGenerarRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(181, 181, 181))))
        );
        mainPanelGeneracionLayout.setVerticalGroup(
            mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelGeneracionLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(jLabel15)
                .addGap(38, 38, 38)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(spnCantidadCardio1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(spnCantidadFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(cmbNivelIntensidad, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(spnSemanaActual, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(mainPanelGeneracionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerarRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(79, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelGeneracion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelGeneracion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        PanelPrincipal volver = new PanelPrincipal(gestor);
        volver.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnGenerarRutinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarRutinaActionPerformed
            try {
                          if (gestor == null || gestor.getEjercicios().isEmpty()) {
                                javax.swing.JOptionPane.showMessageDialog(
                                this,
                                "No hay ejercicios cargados.\nPrimero debes cargar un archivo CSV."
                  );
            return;
        }
                  int cantidadCardio = (int) spnCantidadCardio1.getValue();
                  int cantidadFuerza = (int) spnCantidadFuerza.getValue();
                  int semanaActual = (int) spnSemanaActual.getValue();
                  String nivel = cmbNivelIntensidad.getSelectedItem().toString();

                  sistemarutinas.backend.GeneradorRutina generador =
                        new sistemarutinas.backend.GeneradorRutina();

                  sistemarutinas.backend.Rutina rutina =
                        generador.generarRutina(
                                gestor.getEjercicios(),
                                cantidadCardio,
                                cantidadFuerza,
                                nivel,
                                semanaActual
                );

        FrmRevision generar = new FrmRevision(rutina);
        generar.setVisible(true);
        this.dispose();
            } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnGenerarRutinaActionPerformed

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new FrmGeneracion().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerarRutina;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbNivelIntensidad;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JPanel mainPanelGeneracion;
    private javax.swing.JSpinner spnCantidadCardio1;
    private javax.swing.JSpinner spnCantidadFuerza;
    private javax.swing.JSpinner spnSemanaActual;
    // End of variables declaration//GEN-END:variables
}
