/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com;

import java.awt.event.ActionEvent;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import org.json.JSONArray;
import org.json.JSONObject;

public class Inicio extends javax.swing.JFrame {

    private final static String RUTA_DINO_JSON = "src/configuracion/dinoList.json";
    
    private List<Dinosaurio> listaDinos = new ArrayList<>();
    private Dinosaurio dinoActual;
    private int[] nivelesSubir = new int[6];
    private String nombreActual;
    private InicioListener listener;

    public Inicio() {
        initComponents();
        configSpinner();
        
        obtenerDinos();
        cargarComboDinos();
    }

   
    public void setInicioListener(InicioListener listener){
        this.listener = listener;
    }
    
    private void obtenerDinos() {
        try {
            InputStream is = Inicio.class
                    .getClassLoader()
                    .getResourceAsStream("resources/configuracion/dinoList.json");

            if (is == null) {
                throw new RuntimeException("No se encontró dinoList.json");
            }

            String text = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            JSONArray array = new JSONArray(text);

            listaDinos.clear();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                String nombre = obj.getString("nombre");
                int menu = obj.getInt("menu");
                boolean oxi = obj.getBoolean("oxi");
                boolean saddle = obj.getBoolean("saddle");

                Dinosaurio dino = new Dinosaurio(nombre, menu, oxi, saddle);
                listaDinos.add(dino);
            }
            
            // DEBUG opcional
            System.out.println("Dinos cargados: " + listaDinos.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void cargarComboDinos() {
        jComboBoxDinos.removeAllItems();

        for (Dinosaurio d : listaDinos) {
            jComboBoxDinos.addItem(d.getNombre());
        }
    }
    
    private void devolverDinoSeleccionado(java.awt.event.ActionEvent evt){
        //dinoActual = (Dinosaurio) jComboBoxDinos.getSelectedItem();
        
        String nombre = (String) jComboBoxDinos.getSelectedItem();

        for (Dinosaurio d : listaDinos) {
            if (d.getNombre().equals(nombre)) {
                dinoActual = d;
                System.out.println("Dino seleccionado: " + dinoActual.getNombre());
                break;
            }
        }
    }
    
    private void btnIniciarActionPerformed(ActionEvent evt){
        if(listener == null || dinoActual == null){
            JOptionPane.showMessageDialog(
                    this, 
                    "Select Dinosaur", 
                    "ALERT!", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        nivelesSubir[0] = (int) jSpinnerHealth.getValue();
        nivelesSubir[1] = (int) jSpinnerStamina.getValue();
        nivelesSubir[2] = (int) jSpinnerOxi.getValue();
        nivelesSubir[3] = (int) jSpinnerFood.getValue();
        nivelesSubir[4] = (int) jSpinnerWeight.getValue();
        nivelesSubir[5] = (int) jSpinnerMelee.getValue();
        
        nombreActual = (String) jFormattedTextFieldNombre.getValue();
        
        listener.onIniciarBot(dinoActual, nivelesSubir.clone(), nombreActual);
        
        JOptionPane.showMessageDialog(
                this,
                "Configuración guardada.\nPulsa F6 para usarla.",
                "OK",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    private void configSpinner(){
        jSpinnerHealth.setModel(new SpinnerNumberModel(0, 0, 99, 1));
        jSpinnerStamina.setModel(new SpinnerNumberModel(0, 0, 99, 1));
        jSpinnerOxi.setModel(new SpinnerNumberModel(0, 0, 99, 1));
        jSpinnerFood.setModel(new SpinnerNumberModel(0, 0, 99, 1));
        jSpinnerWeight.setModel(new SpinnerNumberModel(0, 0, 99, 1));
        jSpinnerMelee.setModel(new SpinnerNumberModel(0, 0, 99, 1));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBoxDinos = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jSpinnerFood = new javax.swing.JSpinner();
        jSpinnerWeight = new javax.swing.JSpinner();
        jSpinnerMelee = new javax.swing.JSpinner();
        jLabel7 = new javax.swing.JLabel();
        jFormattedTextFieldNombre = new javax.swing.JFormattedTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jSpinnerHealth = new javax.swing.JSpinner();
        jSpinnerStamina = new javax.swing.JSpinner();
        jSpinnerOxi = new javax.swing.JSpinner();
        jButtonEnviar = new javax.swing.JButton();
        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItemRestart = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jComboBoxDinos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxDinos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxDinosActionPerformed(evt);
            }
        });

        jLabel1.setText("Health:");

        jLabel2.setText("Stamina");

        jLabel3.setText("Oxigen");

        jLabel4.setText("Food:");

        jLabel5.setText("Weight:");

        jLabel6.setText("Melee:");

        jLabel7.setText("Nombre:");

        jLabel8.setText("Press ALT +F4 to start");

        jLabel9.setText("Dino:");

        jButtonEnviar.setText("Send");
        jButtonEnviar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEnviarActionPerformed(evt);
            }
        });

        jMenu3.setText("Menu");

        jMenuItemRestart.setText("Restart");
        jMenuItemRestart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemRestartActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItemRestart);

        jMenuBar2.add(jMenu3);

        setJMenuBar(jMenuBar2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(33, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel8)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel3))
                                .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(jLabel1))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBoxDinos, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jFormattedTextFieldNombre)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jSpinnerHealth, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE)
                                    .addComponent(jSpinnerStamina)
                                    .addComponent(jSpinnerOxi, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(18, 18, Short.MAX_VALUE)
                                        .addComponent(jSpinnerMelee, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jSpinnerWeight, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jSpinnerFood, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addComponent(jButtonEnviar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxDinos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jSpinnerFood, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jSpinnerHealth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(jSpinnerStamina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jSpinnerWeight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5)))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jSpinnerMelee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6)
                        .addComponent(jSpinnerOxi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jFormattedTextFieldNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButtonEnviar)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxDinosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxDinosActionPerformed
        devolverDinoSeleccionado(evt);
    }//GEN-LAST:event_jComboBoxDinosActionPerformed

    private void jMenuItemRestartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemRestartActionPerformed

        jComboBoxDinos.setSelectedIndex(0);

        jSpinnerHealth.setValue(0);
        jSpinnerStamina.setValue(0);
        jSpinnerOxi.setValue(0);
        jSpinnerFood.setValue(0);
        jSpinnerWeight.setValue(0);
        jSpinnerMelee.setValue(0);

        jButtonEnviar.setEnabled(true);

        JOptionPane.showMessageDialog(
            this,
            "Configuración reiniciada",
            "Restart",
            JOptionPane.INFORMATION_MESSAGE
        );
        
        jButtonEnviar.setEnabled(true);
    }//GEN-LAST:event_jMenuItemRestartActionPerformed

    private void jButtonEnviarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEnviarActionPerformed
       if (listener == null || dinoActual == null) {
            JOptionPane.showMessageDialog(
                this,
                "Selecciona un dinosaurio antes de guardar",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int[] niveles = new int[6];
        niveles[0] = (int) jSpinnerHealth.getValue();
        niveles[1] = (int) jSpinnerStamina.getValue();
        niveles[2] = (int) jSpinnerOxi.getValue();
        niveles[3] = (int) jSpinnerFood.getValue();
        niveles[4] = (int) jSpinnerWeight.getValue();
        niveles[5] = (int) jSpinnerMelee.getValue();
        
        String nuevoNombre = (String) jFormattedTextFieldNombre.getText();
        
        if(nuevoNombre.contains("alonso")){
            nuevoNombre = nuevoNombre.replace("alonso", "ALFONSO");
        }

        listener.onIniciarBot(dinoActual, niveles, nuevoNombre);
        
        System.out.println("MENSAJE DESDE INICIO JBUTON: "+ nuevoNombre);

        JOptionPane.showMessageDialog(
            this,
            "Configuración guardada.\nPulsa F6 para ejecutarla.",
            "OK",
            JOptionPane.INFORMATION_MESSAGE
        );

        System.out.println("Configuración enviada a Main para: " + dinoActual.getNombre());
        
        jButtonEnviar.setEnabled(false);
    }//GEN-LAST:event_jButtonEnviarActionPerformed

    private void jSpinnerHealtActionPerformed(java.awt.event.ActionEvent evt){
        JFormattedTextField txt = ((JSpinner.NumberEditor) jSpinnerHealth.getEditor()).getTextField();
        ((AbstractDocument) txt.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(DocumentFilter.FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if ((fb.getDocument().getLength() + string.length()) <= 2 && string.matches("\\d+")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if ((fb.getDocument().getLength() - length + text.length()) <= 2 && text.matches("\\d+")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonEnviar;
    private javax.swing.JComboBox<String> jComboBoxDinos;
    private javax.swing.JFormattedTextField jFormattedTextFieldNombre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JMenuItem jMenuItemRestart;
    private javax.swing.JSpinner jSpinnerFood;
    private javax.swing.JSpinner jSpinnerHealth;
    private javax.swing.JSpinner jSpinnerMelee;
    private javax.swing.JSpinner jSpinnerOxi;
    private javax.swing.JSpinner jSpinnerStamina;
    private javax.swing.JSpinner jSpinnerWeight;
    // End of variables declaration//GEN-END:variables
}
