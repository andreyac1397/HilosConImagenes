package andrey_tarea1_piv;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class Ventana_Principal extends JFrame {
    public Ventana_Principal() {
    initComponents(); // <-- ¡importante! Inicializa todos los elementos
    setTitle("Filtro de Inversión - Programación IV");
    setLocationRelativeTo(null); // Centrar en pantalla
    
    lblOriginal.setHorizontalAlignment(SwingConstants.CENTER);
    lblOriginal.setVerticalAlignment(SwingConstants.CENTER);
    lblOriginal.setHorizontalTextPosition(SwingConstants.CENTER);
    lblOriginal.setVerticalTextPosition(SwingConstants.CENTER);

    lblInvertida.setHorizontalAlignment(SwingConstants.CENTER);
    lblInvertida.setVerticalAlignment(SwingConstants.CENTER);
    lblInvertida.setHorizontalTextPosition(SwingConstants.CENTER);
    lblInvertida.setVerticalTextPosition(SwingConstants.CENTER);
}

    
// Lógica
private final Cargar_imagenes cargador = new Cargar_imagenes();
private final Procesar_Imagenes procesador = new Procesar_Imagenes();

// Estado
private java.io.File archivoOriginal;
private java.awt.image.BufferedImage imagenOriginal;
private java.awt.image.BufferedImage imagenInvertida;


 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        lblOriginal = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblInvertida = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        btn_Aplicar = new javax.swing.JButton();
        btn_Limpiar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txt_Hilos = new javax.swing.JTextField();
        btn_Salir = new javax.swing.JButton();
        btn_CargaImagen = new javax.swing.JButton();
        lblIcono = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 255)));

        lblOriginal.setText("Imagen original");
        lblOriginal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 0, 255)));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblOriginal, javax.swing.GroupLayout.DEFAULT_SIZE, 357, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblOriginal, javax.swing.GroupLayout.DEFAULT_SIZE, 467, Short.MAX_VALUE)
        );

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 0, 255)));

        lblInvertida.setText("Imagen Invertida");
        lblInvertida.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 0, 255)));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblInvertida, javax.swing.GroupLayout.DEFAULT_SIZE, 354, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblInvertida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI Historic", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 51, 153));
        jLabel1.setText("Invertir Imagenes");

        jLabel2.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel2.setText("Original");

        jLabel3.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel3.setText("Invertida");

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 51, 255)));

        btn_Aplicar.setBackground(new java.awt.Color(0, 0, 0));
        btn_Aplicar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_Aplicar.setForeground(new java.awt.Color(255, 255, 255));
        btn_Aplicar.setText("Aplicar");
        btn_Aplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_AplicarActionPerformed(evt);
            }
        });

        btn_Limpiar.setBackground(new java.awt.Color(0, 0, 0));
        btn_Limpiar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_Limpiar.setForeground(new java.awt.Color(255, 255, 255));
        btn_Limpiar.setText("Limpiar");
        btn_Limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LimpiarActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel4.setText("Digite la cantidad de regiones :");

        txt_Hilos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_HilosActionPerformed(evt);
            }
        });

        btn_Salir.setBackground(new java.awt.Color(0, 0, 0));
        btn_Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_Salir.setForeground(new java.awt.Color(255, 255, 255));
        btn_Salir.setText("Salir");
        btn_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SalirActionPerformed(evt);
            }
        });

        btn_CargaImagen.setBackground(new java.awt.Color(0, 0, 0));
        btn_CargaImagen.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btn_CargaImagen.setForeground(new java.awt.Color(255, 255, 255));
        btn_CargaImagen.setText("Cargar imagen");
        btn_CargaImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CargaImagenActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_Hilos, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btn_CargaImagen)
                .addGap(18, 18, 18)
                .addComponent(btn_Aplicar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_Limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btn_Salir, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txt_Hilos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Aplicar)
                    .addComponent(btn_Limpiar)
                    .addComponent(btn_Salir)
                    .addComponent(btn_CargaImagen))
                .addGap(42, 42, 42))
        );

        lblIcono.setIcon(new javax.swing.ImageIcon("C:\\Users\\andre\\Documents\\CUATRIMESTRE_3_2025\\T.I\\Programacion_IV\\Tarea1\\Imagenes_Invertir\\Logo_CUC_100x100.png")); // NOI18N
        lblIcono.setText("jLabel5");

        jLabel5.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 102, 153));
        jLabel5.setText("Autor: Andrey Calderon Vega");

        jLabel6.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 102, 153));
        jLabel6.setText("Correo: andrey.ac1397@gmail.com");

        jLabel7.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 102, 153));
        jLabel7.setText("Github: https://github.com/andreyac1397");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(321, 321, 321)
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(142, 142, 142)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addGap(181, 181, 181))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(117, 117, 117)
                                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblIcono, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 25, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7))
                    .addComponent(lblIcono, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_LimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LimpiarActionPerformed
        lblOriginal.setIcon(null);
        lblOriginal.setText("Imagen Original");

        lblInvertida.setIcon(null);
        lblInvertida.setText("Imagen Invertida");


        // Resetear estado interno
        imagenOriginal = null;
        imagenInvertida = null;
        archivoOriginal = null;

        JOptionPane.showMessageDialog(this, "Se limpiaron las imágenes.");
    }//GEN-LAST:event_btn_LimpiarActionPerformed

    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed
        this.dispose();
    }//GEN-LAST:event_btn_SalirActionPerformed

    private void btn_CargaImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CargaImagenActionPerformed
                                                
    try {
        // 1. Seleccionar archivo
        File seleccionado = cargador.SeleccionarImagen();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selección cancelada.");
            return;
        }

       
        BufferedImage img = cargador.CargarImagen(seleccionado);

        
        this.archivoOriginal = seleccionado;
        this.imagenOriginal = img;
        this.imagenInvertida = null;

        
        Image esc = imagenOriginal.getScaledInstance(
                lblOriginal.getWidth(), 
                lblOriginal.getHeight(), 
                Image.SCALE_SMOOTH
        );
        lblOriginal.setIcon(new ImageIcon(esc));
        lblOriginal.setText(null);

       
        lblInvertida.setIcon(null);
        lblInvertida.setText("Invertida");

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error al cargar la imagen: " + ex.getMessage());
    } 
    }//GEN-LAST:event_btn_CargaImagenActionPerformed

    private void btn_AplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AplicarActionPerformed
                                            
    if (imagenOriginal == null) {
        JOptionPane.showMessageDialog(this, "Primero cargue una imagen.");
        return;
    }

    try {
        
        int hilos = Integer.parseInt(txt_Hilos.getText().trim());
        procesador.ConfigurarHilos(hilos);

        
        BufferedImage resultado = procesador.aplicarFiltrarInverso(imagenOriginal);
        this.imagenInvertida = resultado;

        // 3. Mostrar en lblInvertida (escalar al tamaño del label)
        Image esc = imagenInvertida.getScaledInstance(
                lblInvertida.getWidth(),
                lblInvertida.getHeight(),
                Image.SCALE_SMOOTH
        );
        lblInvertida.setIcon(new ImageIcon(esc));
        lblInvertida.setText(null);

        // 4. Guardar imagen invertida junto a la original
        cargador.GuardarImagen(imagenInvertida, archivoOriginal);

        JOptionPane.showMessageDialog(this, "Inversión aplicada y guardada correctamente.");

    } catch (NumberFormatException nfe) {
        JOptionPane.showMessageDialog(this, "Debe ingresar un número válido de hilos.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error al aplicar la inversión: " + ex.getMessage());
    }
    }//GEN-LAST:event_btn_AplicarActionPerformed

    private void txt_HilosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_HilosActionPerformed
         try {
            int hilos = Integer.parseInt(txt_Hilos.getText().trim());
            procesador.ConfigurarHilos(hilos);
            JOptionPane.showMessageDialog(this, 
                "Cantidad de hilos configurada: " + procesador.getCantidadHilos());
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un número entero válido.");
        } catch (IllegalArgumentException iae) {
            JOptionPane.showMessageDialog(this, iae.getMessage());
        }
    }//GEN-LAST:event_txt_HilosActionPerformed
public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Ventana_Principal().setVisible(true);
        }
    });
}

  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_Aplicar;
    private javax.swing.JButton btn_CargaImagen;
    private javax.swing.JButton btn_Limpiar;
    private javax.swing.JButton btn_Salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblIcono;
    private javax.swing.JLabel lblInvertida;
    private javax.swing.JLabel lblOriginal;
    private javax.swing.JTextField txt_Hilos;
    // End of variables declaration//GEN-END:variables
}
