
package com.mycompany.actividad6;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import javax.swing.JOptionPane;

public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    public VentanaPrincipal() {
         initComponents();
    setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblName = new javax.swing.JLabel();
        lblNumber = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtNumber = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnRead = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Friends Contact");
        setResizable(false);

        lblName.setText("Name");

        lblNumber.setText("Number");

        btnCreate.setText("Create");
        btnCreate.addActionListener(this::btnCreateActionPerformed);

        btnRead.setText("Read");
        btnRead.addActionListener(this::btnReadActionPerformed);

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setText("Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);

        btnExit.setText("Exit");
        btnExit.addActionListener(this::btnExitActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblNumber, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                            .addComponent(txtNumber))
                        .addContainerGap(122, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCreate)
                        .addGap(45, 45, 45)
                        .addComponent(btnRead)
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnExit)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnUpdate)
                                .addGap(38, 38, 38)
                                .addComponent(btnDelete)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnClear)
                                .addGap(28, 28, 28))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblName)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNumber)
                    .addComponent(txtNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreate)
                    .addComponent(btnRead)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnClear))
                .addGap(18, 18, 18)
                .addComponent(btnExit)
                .addContainerGap(170, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
txtName.setText("");
txtNumber.setText("");        // TODO add your handling code here:
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
   
try {
    String newName = txtName.getText().trim();
long newNumber = Long.parseLong(txtNumber.getText().trim());

    String nameNumberString;
    String name;
    long number;

    File file = new File("friendsContact.txt");

    if (!file.exists()) {
        file.createNewFile();
    }

    RandomAccessFile raf = new RandomAccessFile(file, "rw");
    boolean found = false;

    while (raf.getFilePointer() < raf.length()) {

        nameNumberString = raf.readLine();

        String[] lineSplit = nameNumberString.split("!");

        name = lineSplit[0];
        number = Long.parseLong(lineSplit[1]);

        if (name.equals(newName) && number == newNumber) {
            found = true;
            break;
        }
    }

    if (found == false) {

        nameNumberString = newName + "!" 
                + String.valueOf(newNumber);

        raf.writeBytes(nameNumberString);
        raf.writeBytes(System.lineSeparator());

        JOptionPane.showMessageDialog(this,
                "The friend " + newName + " was added.");

    } else {

        JOptionPane.showMessageDialog(this,
                "The friend already exists.");
    }

    raf.close();

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, e);
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Enter a valid number.");
}// TODO add your handling code here:
    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnReadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReadActionPerformed
try {
    String newName = txtName.getText().trim();

    String nameNumberString;
    String name;
    long number;

    File file = new File("friendsContact.txt");

    if (!file.exists()) {
        file.createNewFile();
    }

    boolean found = false;

    try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {

        while (raf.getFilePointer() < raf.length()) {

            nameNumberString = raf.readLine();

            String[] lineSplit = nameNumberString.split("!");

            name = lineSplit[0];
            number = Long.parseLong(lineSplit[1]);

            if (name.equals(newName)) {

                txtName.setText(name);
                txtNumber.setText(String.valueOf(number));

                found = true;
                break;
            }
        }
    }

    if (found == false) {
        txtNumber.setText("");

        JOptionPane.showMessageDialog(this,
                "The friend does not exist.");
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, e);
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Invalid number in the file.");
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnReadActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
System.exit(0);        // TODO add your handling code here:
    }//GEN-LAST:event_btnExitActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
try {
    String newName = txtName.getText().trim();
    long newNumber = Long.parseLong(txtNumber.getText().trim());

    String nameNumberString;
    String name;
    int index;

    File file = new File("friendsContact.txt");

    if (!file.exists()) {
        file.createNewFile();
    }

    boolean found = false;

    try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {

        while (raf.getFilePointer() < raf.length()) {

            nameNumberString = raf.readLine();

            String[] lineSplit = nameNumberString.split("!");

            name = lineSplit[0];

            if (name.equals(newName)) {
                found = true;
                break;
            }
        }

        if (found == true) {

            File tmpFile = new File("temp.txt");

            try (RandomAccessFile tmpraf =
                    new RandomAccessFile(tmpFile, "rw")) {

                tmpraf.setLength(0);
                raf.seek(0);

                boolean updated = false;

                while (raf.getFilePointer() < raf.length()) {

                    nameNumberString = raf.readLine();

                    index = nameNumberString.indexOf('!');
                    name = nameNumberString.substring(0, index);

                    if (name.equals(newName) && updated == false) {

                        nameNumberString = name + "!"
                                + String.valueOf(newNumber);

                        updated = true;
                    }

                    tmpraf.writeBytes(nameNumberString);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);

                while (tmpraf.getFilePointer() < tmpraf.length()) {

                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }

                raf.setLength(raf.getFilePointer());
            }

            tmpFile.delete();

            JOptionPane.showMessageDialog(this,
                    "The friend " + newName + " was updated.");

        } else {

            JOptionPane.showMessageDialog(this,
                    "The friend does not exist.");
        }
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, e);

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Enter a valid number.");
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
try {
    String newName = txtName.getText().trim();

    String nameNumberString;
    String name;
    int index;

    File file = new File("friendsContact.txt");

    if (!file.exists()) {
        file.createNewFile();
    }

    boolean found = false;

    try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {

        while (raf.getFilePointer() < raf.length()) {

            nameNumberString = raf.readLine();

            String[] lineSplit = nameNumberString.split("!");

            name = lineSplit[0];

            if (name.equals(newName)) {
                found = true;
                break;
            }
        }

        if (found == true) {

            File tmpFile = new File("temp.txt");

            try (RandomAccessFile tmpraf =
                    new RandomAccessFile(tmpFile, "rw")) {

                tmpraf.setLength(0);
                raf.seek(0);

                boolean deleted = false;

                while (raf.getFilePointer() < raf.length()) {

                    nameNumberString = raf.readLine();

                    index = nameNumberString.indexOf('!');
                    name = nameNumberString.substring(0, index);

                    if (name.equals(newName) && deleted == false) {
                        deleted = true;
                        continue;
                    }

                    tmpraf.writeBytes(nameNumberString);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);

                while (tmpraf.getFilePointer() < tmpraf.length()) {

                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }

                raf.setLength(raf.getFilePointer());
            }

            tmpFile.delete();

            JOptionPane.showMessageDialog(this,
                    "The friend " + newName + " was deleted.");

            txtName.setText("");
            txtNumber.setText("");

        } else {

            JOptionPane.showMessageDialog(this,
                    "The friend does not exist.");
        }
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(this, e);
}        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteActionPerformed

  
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
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnRead;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblNumber;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNumber;
    // End of variables declaration//GEN-END:variables
}
