package sistemarutinas.frontend;


public class FrmRevision extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmRevision.class.getName());

    private sistemarutinas.backend.Rutina rutina;
    private int indiceActual = 0;

    public FrmRevision() {
        initComponents();
        this.pack();                      // Ajusta la ventana al tamaño real del diseño
        this.setResizable(false);         // Evita que el usuario la deforme
        this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }
    
    public FrmRevision(sistemarutinas.backend.Rutina rutina) {
    initComponents();

    this.rutina = rutina;

    this.pack();
    this.setResizable(false);
    this.setLocationRelativeTo(null);

    mostrarEjercicioActual();
}
    
    private void mostrarEjercicioActual() {
    sistemarutinas.backend.Ejercicio e =
            rutina.getEjercicios().get(indiceActual);

    lblNombreEjercicio.setText(e.getNombre());
    lblTipoEjercicio.setText(e.getTipoEjercicio());
    lblNivelIntensidad.setText(e.getNivelIntensidad());
    lblTiempoEstimado.setText(e.getTiempoEstimado() + " min");
    txtAreaDescripcion.setText(e.getDescripcion());

    lblPosicionRutina.setText(
            "Ejercicio " + (indiceActual + 1) + " de " + rutina.getEjercicios().size()
    );
    btnAnterior.setEnabled(indiceActual > 0);

    if (indiceActual == rutina.getEjercicios().size() - 1) {
    btnSiguiente.setText("📊 Resumen de Rutina");
} else {
    btnSiguiente.setText("Siguiente ➡");
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanelRevision = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        lblNombreEjercicio = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        lblTipoEjercicio = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        lblNivelIntensidad = new javax.swing.JLabel();
        lblTiempoEstimado = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaDescripcion = new javax.swing.JTextArea();
        lblPosicionRutina = new javax.swing.JLabel();
        btnAnterior = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        mainPanelRevision.setBackground(new java.awt.Color(35, 35, 35));

        jLabel15.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("📋 REVISIÓN DE RUTINA");

        jLabel14.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Nombre ejercicio:");

        lblNombreEjercicio.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblNombreEjercicio.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreEjercicio.setText("No disponible");

        jLabel16.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Tipo ejercicio:");

        lblTipoEjercicio.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblTipoEjercicio.setForeground(new java.awt.Color(255, 255, 255));
        lblTipoEjercicio.setText("No disponible");

        jLabel17.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Nivel intensidad:");

        jLabel18.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Tiempo estimado:");

        lblNivelIntensidad.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblNivelIntensidad.setForeground(new java.awt.Color(255, 255, 255));
        lblNivelIntensidad.setText("No disponible");

        lblTiempoEstimado.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblTiempoEstimado.setForeground(new java.awt.Color(255, 255, 255));
        lblTiempoEstimado.setText("No disponible");

        jLabel19.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Descripción:");

        txtAreaDescripcion.setEditable(false);
        txtAreaDescripcion.setColumns(20);
        txtAreaDescripcion.setLineWrap(true);
        txtAreaDescripcion.setRows(5);
        txtAreaDescripcion.setText("No hay descripción disponible");
        txtAreaDescripcion.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtAreaDescripcion);

        lblPosicionRutina.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblPosicionRutina.setForeground(new java.awt.Color(255, 255, 255));
        lblPosicionRutina.setText("Ejercicio 0 de 0");

        btnAnterior.setBackground(new java.awt.Color(97, 97, 97));
        btnAnterior.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnAnterior.setForeground(new java.awt.Color(255, 255, 255));
        btnAnterior.setText("⬅ Volver");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);

        btnSiguiente.setBackground(new java.awt.Color(33, 150, 243));
        btnSiguiente.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(255, 255, 255));
        btnSiguiente.setText("Siguiente ➡");
        btnSiguiente.addActionListener(this::btnSiguienteActionPerformed);

        javax.swing.GroupLayout mainPanelRevisionLayout = new javax.swing.GroupLayout(mainPanelRevision);
        mainPanelRevision.setLayout(mainPanelRevisionLayout);
        mainPanelRevisionLayout.setHorizontalGroup(
            mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                .addGap(245, 245, 245)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelRevisionLayout.createSequentialGroup()
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48))
                            .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(26, 26, 26)))
                        .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNivelIntensidad, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTipoEjercicio, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(182, 182, 182))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createSequentialGroup()
                        .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createSequentialGroup()
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblNombreEjercicio, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createSequentialGroup()
                                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTiempoEstimado, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createSequentialGroup()
                                    .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(55, 55, 55)
                                    .addComponent(btnSiguiente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelRevisionLayout.createSequentialGroup()
                                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelRevisionLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblPosicionRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(326, 326, 326))
        );
        mainPanelRevisionLayout.setVerticalGroup(
            mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(lblNombreEjercicio))
                .addGap(18, 18, 18)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(lblTipoEjercicio))
                .addGap(18, 18, 18)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(lblNivelIntensidad))
                .addGap(18, 18, 18)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(lblTiempoEstimado))
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jLabel19))
                    .addGroup(mainPanelRevisionLayout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(lblPosicionRutina)
                .addGap(41, 41, 41)
                .addGroup(mainPanelRevisionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnterior, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(86, 86, 86))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelRevision, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelRevision, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
            if (indiceActual > 0) {
                indiceActual--;
                mostrarEjercicioActual();
         }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteActionPerformed
                if (indiceActual < rutina.getEjercicios().size() - 1) {
                    indiceActual++;
                    mostrarEjercicioActual();
    } else {
                FrmResumen resumen = new FrmResumen(rutina);
                resumen.setVisible(true);
                this.dispose();
                }
    }//GEN-LAST:event_btnSiguienteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrmRevision().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblNivelIntensidad;
    private javax.swing.JLabel lblNombreEjercicio;
    private javax.swing.JLabel lblPosicionRutina;
    private javax.swing.JLabel lblTiempoEstimado;
    private javax.swing.JLabel lblTipoEjercicio;
    private javax.swing.JPanel mainPanelRevision;
    private javax.swing.JTextArea txtAreaDescripcion;
    // End of variables declaration//GEN-END:variables
}
