package sistemarutinas.frontend;


public class FrmResumen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmResumen.class.getName());

private sistemarutinas.backend.Rutina rutina;
    // Constructor
    public FrmResumen() {
        initComponents();
        this.pack();                      // Ajusta la ventana al tamaño real del diseño
        this.setResizable(false);         // Evita que el usuario la deforme
        this.setLocationRelativeTo(null); // Centra la ventana en la pantalla
    }
    
    public FrmResumen(sistemarutinas.backend.Rutina rutina) {
    initComponents();

    this.rutina = rutina;

    this.pack();
    this.setResizable(false);
    this.setLocationRelativeTo(null);

    mostrarResumen();
    }
    
private void mostrarResumen() {
    int cardio = 0;
    int fuerza = 0;
    int basico = 0;
    int intermedio = 0;
    int avanzado = 0;
    int alto = 0;

    for (sistemarutinas.backend.Ejercicio e : rutina.getEjercicios()) {

        if (e.getTipoEjercicio().equalsIgnoreCase("Cardiovascular")) {
            cardio++;
        }

        if (e.getTipoEjercicio().equalsIgnoreCase("Fuerza")) {
            fuerza++;
        }

        if (e.getNivelIntensidad().equalsIgnoreCase("Básico")) {
            basico++;
        }

        if (e.getNivelIntensidad().equalsIgnoreCase("Intermedio")) {
            intermedio++;
        }

        if (e.getNivelIntensidad().equalsIgnoreCase("Avanzado")) {
            avanzado++;
        }

        if (e.getNivelIntensidad().equalsIgnoreCase("Alto rendimiento")) {
            alto++;
        }
    }

    lblCantidadCardio.setText("Cardiovascular: " + cardio);
    lblCantidadFuerza.setText("Fuerza: " + fuerza);

    lblBasico.setText("Básico: " + basico);
    lblIntermedio.setText("Intermedio: " + intermedio);
    lblAvanzado.setText("Avanzado: " + avanzado);
    lblAltoRendimiento.setText("Alto rendimiento: " + alto);

    lblTiempoTotalRutina.setText(rutina.calcularTiempoTotal() + " minutos");
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        lblCantidadCardio = new javax.swing.JLabel();
        lblCantidadFuerza = new javax.swing.JLabel();
        lblAltoRendimiento = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        lblBasico = new javax.swing.JLabel();
        lblIntermedio = new javax.swing.JLabel();
        lblAvanzado = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblTiempoTotalRutina = new javax.swing.JLabel();
        btnGuardarRutina = new javax.swing.JButton();
        btnVolverInicio = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(35, 35, 35));

        jPanel2.setBackground(new java.awt.Color(40, 40, 40));

        jLabel15.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("📊 RESUMEN DE RUTINA  ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(104, 104, 104)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel15)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(40, 40, 40));

        jLabel14.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Tipo ejercicio ");

        lblCantidadCardio.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblCantidadCardio.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidadCardio.setText("Cardiovascular:");

        lblCantidadFuerza.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblCantidadFuerza.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidadFuerza.setText("Fuerza:");

        lblAltoRendimiento.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblAltoRendimiento.setForeground(new java.awt.Color(255, 255, 255));
        lblAltoRendimiento.setText("Alto rendimiento:");

        jLabel19.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Nivel intensidad ");

        lblBasico.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblBasico.setForeground(new java.awt.Color(255, 255, 255));
        lblBasico.setText("Básico:");

        lblIntermedio.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblIntermedio.setForeground(new java.awt.Color(255, 255, 255));
        lblIntermedio.setText("Intermedio:");

        lblAvanzado.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        lblAvanzado.setForeground(new java.awt.Color(255, 255, 255));
        lblAvanzado.setText("Avanzado:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Tiempo total estimado");

        lblTiempoTotalRutina.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTiempoTotalRutina.setForeground(new java.awt.Color(255, 255, 255));
        lblTiempoTotalRutina.setText("0 minutos");

        btnGuardarRutina.setBackground(new java.awt.Color(46, 125, 50));
        btnGuardarRutina.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnGuardarRutina.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarRutina.setText("💾 Guardar Rutina");
        btnGuardarRutina.addActionListener(this::btnGuardarRutinaActionPerformed);

        btnVolverInicio.setBackground(new java.awt.Color(33, 150, 243));
        btnVolverInicio.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        btnVolverInicio.setForeground(new java.awt.Color(255, 255, 255));
        btnVolverInicio.setText("🏠 Volver al inicio");
        btnVolverInicio.addActionListener(this::btnVolverInicioActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnGuardarRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(lblCantidadFuerza, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCantidadCardio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                        .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(65, 70, Short.MAX_VALUE)
                        .addComponent(btnVolverInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAvanzado)
                            .addComponent(lblIntermedio)
                            .addComponent(lblAltoRendimiento)
                            .addComponent(lblBasico, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(lblTiempoTotalRutina))
                    .addComponent(jLabel1))
                .addGap(159, 159, 159))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblBasico)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblIntermedio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblAvanzado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblAltoRendimiento))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(18, 18, 18)
                        .addComponent(lblCantidadCardio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblCantidadFuerza)))
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTiempoTotalRutina)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolverInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(127, 127, 127)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(118, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVolverInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverInicioActionPerformed
        PanelPrincipal inicio = new PanelPrincipal();
        inicio.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnVolverInicioActionPerformed

    private void btnGuardarRutinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarRutinaActionPerformed
                  javax.swing.JOptionPane.showMessageDialog(
                    this,
                            "Rutina guardada correctamente."
                  );
    }//GEN-LAST:event_btnGuardarRutinaActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FrmResumen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardarRutina;
    private javax.swing.JButton btnVolverInicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblAltoRendimiento;
    private javax.swing.JLabel lblAvanzado;
    private javax.swing.JLabel lblBasico;
    private javax.swing.JLabel lblCantidadCardio;
    private javax.swing.JLabel lblCantidadFuerza;
    private javax.swing.JLabel lblIntermedio;
    private javax.swing.JLabel lblTiempoTotalRutina;
    // End of variables declaration//GEN-END:variables
}
