
package laboratorio_5;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;


public class GUI extends javax.swing.JFrame {
DefaultTableModel modeloNotas;
DefaultTableModel modeloResultados;
ArrayList<String> nombres = new ArrayList<>();
ArrayList<double[]> listaNotas = new ArrayList<>();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI.class.getName());
    public GUI() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTextField1 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextField5 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane3.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombres", "", "", ""
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setText("Crear tabla");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Calcular finales");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Mostrar historioco");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel1.setText("Cantidad de estudaintes ");

        jLabel2.setText("Cantidad de notas por estudaintes ");

        jLabel3.setText("Nombre estudiante ");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nombres", "Definitiva", "Resultado"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("Cargar CSV");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("Exportar CSV");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jButton1)
                                        .addComponent(jButton3))
                                    .addGap(70, 70, 70)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel3)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jTextField5))))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 324, Short.MAX_VALUE)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                            .addComponent(jTextField3))))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField2)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 323, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton5)
                .addGap(18, 18, 18)
                .addComponent(jButton6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton3)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 69, Short.MAX_VALUE)
                    .addComponent(jTextField2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(jButton6))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
        int nEst = Integer.parseInt(jTextField1.getText());
        int nNotas = Integer.parseInt(jTextField4.getText());

        // Crear modelo de la tabla de notas
        modeloNotas = new DefaultTableModel();
        modeloNotas.addColumn("Nombre");
        for (int i = 1; i <= nNotas; i++) {
            modeloNotas.addColumn("Nota " + i);
        }

        // Definir número de filas (estudiantes)
        modeloNotas.setRowCount(nEst);

        // Asignar el modelo a la tabla
        jTable1.setModel(modeloNotas);

        // Limpiar resultados anteriores
    } catch (Exception e) {
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       try {
        if (jTable1.isEditing()) {
            jTable1.getCellEditor().stopCellEditing();
        }

        // Crear modelo para los resultados
        modeloResultados = new DefaultTableModel(new Object[]{"Nombre", "Definitiva", "Resultado"}, 0);
        jTable2.setModel(modeloResultados);

        nombres.clear();
        listaNotas.clear();

        int aprobados = 0;
        int reprobados = 0;

        // Recorrer la tabla de notas
        for (int i = 0; i < modeloNotas.getRowCount(); i++) {
            String nombre = (String) modeloNotas.getValueAt(i, 0);
            if (nombre == null || nombre.trim().isEmpty()) continue;

            int nNotas = modeloNotas.getColumnCount() - 1;
            double suma = 0;
            double[] notas = new double[nNotas];

            // Calcular promedio
            for (int j = 0; j < nNotas; j++) {
                Object val = modeloNotas.getValueAt(i, j + 1);
                double nota = (val == null || val.toString().isEmpty()) ? 0 : Double.parseDouble(val.toString());
                notas[j] = nota;
                suma += nota;
            }

            double promedio = suma / nNotas;
            String resultado;

            // ===== Usar if para decidir si aprobó o reprobó =====
            if (promedio >= 3.0) {
                resultado = "APROBÓ";
                aprobados++;
            } else {
                resultado = "REPROBÓ";
                reprobados++;
            }

           modeloResultados.addRow(new Object[]{nombre, String.format("%.2f", promedio), resultado});

        // Guardar datos para luego graficar
        nombres.add(nombre);
        listaNotas.add(notas);
    }

    // ===== Mostrar estadísticas en texto =====
    int total = aprobados + reprobados;
    double porcAprob = (total > 0) ? (aprobados * 100.0 / total) : 0;
    double porcReprob = (total > 0) ? (reprobados * 100.0 / total) : 0;

    jTextField2.setText("Aprobó: " + String.format("%.1f", porcAprob) + "%\n" +
                       "Reprobó: " + String.format("%.1f", porcReprob) + "%");

    // ===== Crear gráfico de torta =====
    org.jfree.data.general.DefaultPieDataset dataset = new org.jfree.data.general.DefaultPieDataset();
    dataset.setValue("Aprobados (" + aprobados + ")", aprobados);
    dataset.setValue("Reprobados (" + reprobados + ")", reprobados);

    org.jfree.chart.JFreeChart chart = org.jfree.chart.ChartFactory.createPieChart(
            "Resultados Generales",
            dataset,
            true, // Mostrar leyenda
            true,
            false
    );

    // ===== Mostrar el gráfico dentro del botón =====
    org.jfree.chart.ChartPanel chartPanel = new org.jfree.chart.ChartPanel(chart);
    chartPanel.setPreferredSize(new java.awt.Dimension(jButton4.getWidth(), jButton4.getHeight()));
    chartPanel.setMouseWheelEnabled(true);

    jButton4.removeAll(); // Limpia el botón
    jButton4.setLayout(new java.awt.BorderLayout());
    jButton4.add(chartPanel, java.awt.BorderLayout.CENTER);
    jButton4.validate();
    jButton4.repaint();

    } catch (Exception e) {   
    }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {
        jTextField2.setText("");
        // Leer el nombre del estudiante desde el cuadro de texto
        
        String nombreBuscado = jTextField5.getText().trim();

        if (nombreBuscado.isEmpty()) {
            jTextField3.setText("Por favor ingrese el nombre del estudiante.");
            return;
        }

        // Buscar el estudiante en la lista
        int indice = -1;
        for (int i = 0; i < nombres.size(); i++) {
            if (nombres.get(i).equalsIgnoreCase(nombreBuscado)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            jTextField3.setText("El estudiante \"" + nombreBuscado + "\" no existe.");
            return;
        }

        // Obtener las notas del estudiante
        double[] notasEst = listaNotas.get(indice);

        // ===== Crear dataset XY =====
        org.jfree.data.xy.XYSeries serie = new org.jfree.data.xy.XYSeries("Notas");
        for (int i = 0; i < notasEst.length; i++) {
            serie.add(i + 1, notasEst[i]);
        }

        org.jfree.data.xy.XYSeriesCollection dataset = new org.jfree.data.xy.XYSeriesCollection();
        dataset.addSeries(serie);

        // ===== Crear gráfico XY (líneas y puntos) =====
        org.jfree.chart.JFreeChart chart = org.jfree.chart.ChartFactory.createXYLineChart(
                "Histórico de notas de " + nombreBuscado,
                "Evaluación",
                "Nota",
                dataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                false,  // leyenda
                true,   // tooltips
                false   // URLs
        );

        // Mostrar el gráfico dentro del mismo botón jButton4 (o donde prefieras)
        org.jfree.chart.ChartPanel chartPanel = new org.jfree.chart.ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(jButton4.getWidth(), jButton4.getHeight()));
        chartPanel.setMouseWheelEnabled(true);

        jButton4.removeAll();
        jButton4.setLayout(new java.awt.BorderLayout());
        jButton4.add(chartPanel, java.awt.BorderLayout.CENTER);
        jButton4.validate();
        jButton4.repaint();
         jTextField3.setText("Mostrando histórico de " + nombreBuscado);

    } catch (Exception e) {
        
    }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        JFileChooser chooser = new JFileChooser();
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos CSV", "csv");
    chooser.setFileFilter(filter);
    
    int result = chooser.showOpenDialog(this);
    if (result == JFileChooser.APPROVE_OPTION) {
        try (BufferedReader br = new BufferedReader(new FileReader(chooser.getSelectedFile()))) {
            String linea;
            modeloNotas.setRowCount(0); // limpia la tabla de notas
            nombres.clear();
            listaNotas.clear();

            while ((linea = br.readLine()) != null) {
                String[] valores = linea.split(",");
                if (valores.length >= 4) { // nombre + 3 notas
                    String nombre = valores[0];
                    double n1 = Double.parseDouble(valores[1]);
                    double n2 = Double.parseDouble(valores[2]);
                    double n3 = Double.parseDouble(valores[3]);
                    double[] notas = {n1, n2, n3};
                    nombres.add(nombre);
                    listaNotas.add(notas);
                    modeloNotas.addRow(new Object[]{nombre, n1, n2, n3});
                }
            }
            jTextField3.setText("Datos cargados correctamente desde CSV.");
        } catch (IOException | NumberFormatException e) {
            jTextField3.setText("Error al cargar el archivo: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Guardar archivo CSV");
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivos CSV", "csv");
    chooser.setFileFilter(filter);
    
    int result = chooser.showSaveDialog(this);
    if (result == JFileChooser.APPROVE_OPTION) {
        String ruta = chooser.getSelectedFile().getAbsolutePath();
        if (!ruta.toLowerCase().endsWith(".csv")) {
            ruta += ".csv";
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            // Exportar tabla de notas
            for (int i = 0; i < modeloNotas.getRowCount(); i++) {
                for (int j = 0; j < modeloNotas.getColumnCount(); j++) {
                    bw.write(modeloNotas.getValueAt(i, j).toString());
                    if (j < modeloNotas.getColumnCount() - 1) bw.write(",");
                }
                bw.newLine();
            }
            // Exportar tabla de resultados
            bw.newLine();
            bw.write("---- TABLA RESULTADOS ----");
            bw.newLine();
            for (int i = 0; i < modeloResultados.getRowCount(); i++) {
                for (int j = 0; j < modeloResultados.getColumnCount(); j++) {
                    bw.write(modeloResultados.getValueAt(i, j).toString());
                    if (j < modeloResultados.getColumnCount() - 1) bw.write(",");
                }
                bw.newLine();
            }
            jTextField3.setText("Datos exportados correctamente a " + ruta);
        } catch (IOException e) {
            jTextField3.setText("Error al exportar: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_jButton6ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}
