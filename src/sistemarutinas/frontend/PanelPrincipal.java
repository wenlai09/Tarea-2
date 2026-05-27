
package sistemarutinas.frontend;



public class PanelPrincipal extends javax.swing.JFrame
        implements sistemarutinas.backend.SuscriptorEjercicios {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PanelPrincipal.class.getName());

    private sistemarutinas.backend.GestorEjercicios gestor;
    
    // Constructor
    public PanelPrincipal() {
        initComponents();
        
        setSize(1130, 740);            // Define el tamaño inicial ideal de tu menú
        setResizable(false);           // Bloquea por completo que cambien el tamaño
        setLocationRelativeTo(null);   // Centra la ventana principal en el monitor
        
    }
    // Segundo Constructor
    public PanelPrincipal(sistemarutinas.backend.GestorEjercicios gestor) {
        initComponents();

        setSize(1180, 740);            // Define el tamaño inicial ideal de tu menú
        setResizable(false);           // Bloquea por completo que cambien el tamaño
        setLocationRelativeTo(null);   // Centra la ventana principal en el monitor

        this.gestor = gestor;
        this.gestor.agregarSuscriptor(this);

        cargarTabla();
        actualizarEstadisticas();
        
        tblEjercicios.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            mostrarDetalleEjercicio();
        }
    });
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEjercicios = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtNombreEjercicio = new javax.swing.JTextField();
        cmbNivelIntensidad = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbTipoEjercicio = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        spnUltimaSemana = new javax.swing.JSpinner();
        jLabel11 = new javax.swing.JLabel();
        spnTiempoEstimado = new javax.swing.JSpinner();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        btnGenerarRutina = new javax.swing.JButton();
        btnCargarArchivo = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        panelEstadisticas = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        lblTiempo = new javax.swing.JLabel();
        lblEjercicios = new javax.swing.JLabel();
        Tipoejercicio = new javax.swing.JLabel();
        lblCardio = new javax.swing.JLabel();
        lblFuerza = new javax.swing.JLabel();
        Nivelintensidad = new javax.swing.JLabel();
        lblBasico = new javax.swing.JLabel();
        lblIntermedio = new javax.swing.JLabel();
        lblAvanzado = new javax.swing.JLabel();
        lblAlto = new javax.swing.JLabel();
        General = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Rutinas");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(30, 30, 30));

        tblEjercicios.setBackground(new java.awt.Color(153, 153, 153));
        tblEjercicios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Ejercicio", "Tipo", "Intensidad", "Tiempo", "Semana"
            }
        ));
        jScrollPane1.setViewportView(tblEjercicios);

        jPanel3.setBackground(new java.awt.Color(40, 40, 40));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Tipo de Ejercicio:");

        txtNombreEjercicio.setEditable(false);
        txtNombreEjercicio.setBackground(new java.awt.Color(153, 153, 153));
        txtNombreEjercicio.addActionListener(this::txtNombreEjercicioActionPerformed);

        cmbNivelIntensidad.setBackground(new java.awt.Color(153, 153, 153));
        cmbNivelIntensidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Básico", "Intermedio", "Avanzado", "Alto rendimiento" }));
        cmbNivelIntensidad.setEnabled(false);

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Código:");

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Nombre Ejercicio:");

        txtCodigo.setEditable(false);
        txtCodigo.setBackground(new java.awt.Color(153, 153, 153));
        txtCodigo.addActionListener(this::txtCodigoActionPerformed);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Nivel de Intensidad:");

        cmbTipoEjercicio.setBackground(new java.awt.Color(153, 153, 153));
        cmbTipoEjercicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cardiovascular", "Fuerza" }));
        cmbTipoEjercicio.setEnabled(false);

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Última semana usada:");

        spnUltimaSemana.setEnabled(false);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Tiempo Estimado (min):");

        spnTiempoEstimado.setEnabled(false);

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Descripción:");

        txtDescripcion.setEditable(false);
        txtDescripcion.setBackground(new java.awt.Color(153, 153, 153));
        txtDescripcion.setColumns(20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtDescripcion);

        btnGenerarRutina.setBackground(new java.awt.Color(46, 125, 50));
        btnGenerarRutina.setForeground(new java.awt.Color(255, 255, 255));
        btnGenerarRutina.setText("▶ Generar Rutina");
        btnGenerarRutina.addActionListener(this::btnGenerarRutinaActionPerformed);

        btnCargarArchivo.setBackground(new java.awt.Color(33, 150, 243));
        btnCargarArchivo.setFont(new java.awt.Font("Segoe UI Emoji", 0, 12)); // NOI18N
        btnCargarArchivo.setForeground(new java.awt.Color(255, 255, 255));
        btnCargarArchivo.setText("📂 Cargar BD / Archivo");
        btnCargarArchivo.setMaximumSize(new java.awt.Dimension(121, 23));
        btnCargarArchivo.setMinimumSize(new java.awt.Dimension(121, 23));
        btnCargarArchivo.setPreferredSize(new java.awt.Dimension(121, 23));
        btnCargarArchivo.addActionListener(this::btnCargarArchivoActionPerformed);

        jLabel13.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Detalle del Ejercicio");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(cmbNivelIntensidad, 0, 240, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel11)
                                        .addComponent(jLabel10))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(spnUltimaSemana, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(spnTiempoEstimado, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel7)
                                    .addGap(18, 18, 18)
                                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9)
                                        .addComponent(jLabel3))
                                    .addGap(28, 28, 28)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtNombreEjercicio)
                                        .addComponent(cmbTipoEjercicio, 0, 240, Short.MAX_VALUE)))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnCargarArchivo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(btnGenerarRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtNombreEjercicio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbTipoEjercicio, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbNivelIntensidad, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(spnTiempoEstimado, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(spnUltimaSemana, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel12))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnGenerarRutina, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(btnCargarArchivo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(93, 93, 93))
        );

        jLabel2.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SISTEMA DE RUTINAS PERSONALIZADAS");

        panelEstadisticas.setBackground(new java.awt.Color(40, 40, 40));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Estadísticas Generales");

        lblTiempo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTiempo.setForeground(new java.awt.Color(255, 255, 255));
        lblTiempo.setText("Tiempo total:");

        lblEjercicios.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblEjercicios.setForeground(new java.awt.Color(255, 255, 255));
        lblEjercicios.setText("Ejercicios cargados:");

        Tipoejercicio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        Tipoejercicio.setForeground(new java.awt.Color(255, 255, 255));
        Tipoejercicio.setText("Tipo ejercicio");

        lblCardio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblCardio.setForeground(new java.awt.Color(255, 255, 255));
        lblCardio.setText("Cardiovascular:");

        lblFuerza.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblFuerza.setForeground(new java.awt.Color(255, 255, 255));
        lblFuerza.setText("Fuerza:");

        Nivelintensidad.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        Nivelintensidad.setForeground(new java.awt.Color(255, 255, 255));
        Nivelintensidad.setText("Nivel intensidad");

        lblBasico.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblBasico.setForeground(new java.awt.Color(255, 255, 255));
        lblBasico.setText("Básico:");

        lblIntermedio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblIntermedio.setForeground(new java.awt.Color(255, 255, 255));
        lblIntermedio.setText("Intermedio:");

        lblAvanzado.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAvanzado.setForeground(new java.awt.Color(255, 255, 255));
        lblAvanzado.setText("Avanzado:");

        lblAlto.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAlto.setForeground(new java.awt.Color(255, 255, 255));
        lblAlto.setText("Alto rendimiento:");

        General.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        General.setForeground(new java.awt.Color(255, 255, 255));
        General.setText("General");

        javax.swing.GroupLayout panelEstadisticasLayout = new javax.swing.GroupLayout(panelEstadisticas);
        panelEstadisticas.setLayout(panelEstadisticasLayout);
        panelEstadisticasLayout.setHorizontalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelEstadisticasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                        .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTiempo)
                            .addComponent(lblEjercicios)
                            .addComponent(General))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                        .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFuerza)
                            .addComponent(Tipoejercicio)
                            .addComponent(lblCardio))
                        .addGap(56, 56, 56)))
                .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvanzado)
                    .addComponent(lblBasico)
                    .addComponent(Nivelintensidad)
                    .addComponent(lblIntermedio)
                    .addComponent(lblAlto))
                .addGap(79, 79, 79))
        );
        panelEstadisticasLayout.setVerticalGroup(
            panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEstadisticasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14)
                .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(Nivelintensidad))
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(General))
                    .addGroup(panelEstadisticasLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(Tipoejercicio)))
                .addGap(13, 13, 13)
                .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelEstadisticasLayout.createSequentialGroup()
                        .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEjercicios)
                            .addComponent(lblBasico))
                        .addGap(18, 18, 18)
                        .addGroup(panelEstadisticasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTiempo)
                            .addComponent(lblIntermedio)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelEstadisticasLayout.createSequentialGroup()
                        .addComponent(lblCardio)
                        .addGap(18, 18, 18)
                        .addComponent(lblFuerza)))
                .addGap(18, 18, 18)
                .addComponent(lblAvanzado)
                .addGap(18, 18, 18)
                .addComponent(lblAlto)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Lista de Ejercicios Cargados");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel8)
                            .addComponent(jScrollPane1)
                            .addComponent(panelEstadisticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelEstadisticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreEjercicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreEjercicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreEjercicioActionPerformed

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void btnCargarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarArchivoActionPerformed
        FrmCarga carga = new FrmCarga();
        carga.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCargarArchivoActionPerformed

    private void btnGenerarRutinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarRutinaActionPerformed
            if (gestor == null || gestor.getEjercicios().isEmpty()) {

                javax.swing.JOptionPane.showMessageDialog(
                this,
                        "Primero debes cargar ejercicios."
                );

        return;
        }
            
        FrmGeneracion generar = new FrmGeneracion(gestor);
        generar.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnGenerarRutinaActionPerformed

    private void cargarTabla() {
    javax.swing.table.DefaultTableModel modelo =
            (javax.swing.table.DefaultTableModel) tblEjercicios.getModel();

    modelo.setRowCount(0);

    for (sistemarutinas.backend.Ejercicio e : gestor.getEjercicios()) {
        modelo.addRow(new Object[]{
            e.getCodigo(),
            e.getNombre(),
            e.getTipoEjercicio(),
            e.getNivelIntensidad(),
            e.getTiempoEstimado(),
            e.getUltimaSemanaUsada()
        });
    }
}
    private void actualizarEstadisticas() {
    lblEjercicios.setText("Ejercicios cargados: " + gestor.getCantidadTotal());
    lblTiempo.setText("Tiempo total: " + gestor.calcularTiempoTotal() + " min");

    lblCardio.setText("Cardiovascular: " + gestor.contarPorTipo("Cardiovascular"));
    lblFuerza.setText("Fuerza: " + gestor.contarPorTipo("Fuerza"));

    lblBasico.setText("Básico: " + gestor.contarPorIntensidad("Básico"));
    lblIntermedio.setText("Intermedio: " + gestor.contarPorIntensidad("Intermedio"));
    lblAvanzado.setText("Avanzado: " + gestor.contarPorIntensidad("Avanzado"));
    lblAlto.setText("Alto rendimiento: " + gestor.contarPorIntensidad("Alto rendimiento"));
}

    @Override
    public void ejerciciosActualizados(sistemarutinas.backend.GestorEjercicios gestor) {
    this.gestor = gestor;
    cargarTabla();
    actualizarEstadisticas();
    }
    
    private void mostrarDetalleEjercicio() {
    int fila = tblEjercicios.getSelectedRow();

    if (fila == -1) {
        return;
    }

    txtCodigo.setText(tblEjercicios.getValueAt(fila, 0).toString());
    txtNombreEjercicio.setText(tblEjercicios.getValueAt(fila, 1).toString());

    cmbTipoEjercicio.setSelectedItem(
            tblEjercicios.getValueAt(fila, 2).toString()
    );

    cmbNivelIntensidad.setSelectedItem(
            tblEjercicios.getValueAt(fila, 3).toString()
    );

    spnTiempoEstimado.setValue(
            Integer.parseInt(tblEjercicios.getValueAt(fila, 4).toString())
    );

    spnUltimaSemana.setValue(
            Integer.parseInt(tblEjercicios.getValueAt(fila, 5).toString())
    );

    // Por ahora no tenemos descripción en la tabla,
    // así que la buscamos desde el gestor.
    String codigo = tblEjercicios.getValueAt(fila, 0).toString();

    for (sistemarutinas.backend.Ejercicio e : gestor.getEjercicios()) {
        if (e.getCodigo().equals(codigo)) {
            txtDescripcion.setText(e.getDescripcion());
            break;
        }
    }

}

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
        java.awt.EventQueue.invokeLater(() -> new PanelPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel General;
    private javax.swing.JLabel Nivelintensidad;
    private javax.swing.JLabel Tipoejercicio;
    private javax.swing.JButton btnCargarArchivo;
    private javax.swing.JButton btnGenerarRutina;
    private javax.swing.JComboBox<String> cmbNivelIntensidad;
    private javax.swing.JComboBox<String> cmbTipoEjercicio;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAlto;
    private javax.swing.JLabel lblAvanzado;
    private javax.swing.JLabel lblBasico;
    private javax.swing.JLabel lblCardio;
    private javax.swing.JLabel lblEjercicios;
    private javax.swing.JLabel lblFuerza;
    private javax.swing.JLabel lblIntermedio;
    private javax.swing.JLabel lblTiempo;
    private javax.swing.JPanel panelEstadisticas;
    private javax.swing.JSpinner spnTiempoEstimado;
    private javax.swing.JSpinner spnUltimaSemana;
    private javax.swing.JTable tblEjercicios;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtNombreEjercicio;
    // End of variables declaration//GEN-END:variables
}
