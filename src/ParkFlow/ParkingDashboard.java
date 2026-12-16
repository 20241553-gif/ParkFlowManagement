
package ParkFlow;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ParkingDashboard extends javax.swing.JFrame {
    
    private final ParkingLinkedList parkinglist = new ParkingLinkedList();
    private DefaultTableModel tableModel;

    public ParkingDashboard() {
        initComponents();
        setupTable();
    }
    
    private void setupTable() {
        String[] columns ={"Plate Number", "Owner Name", "Vehicle Type", "Time in"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tblVehicles.setModel(tableModel);
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        String selectedSort = cmbSort.getSelectedItem() .toString();
        
        VehicleRecord[] displayList;
        if (selectedSort.equals("Default (Oldest First)")) {
            displayList = parkinglist.getAllRecords();
        } else {
            displayList = parkinglist.getSortedRecords(selectedSort);
        }
        
        for (int i = 0; i < displayList.length; i++) {
            VehicleRecord v = displayList[i];
            tableModel.addRow(new Object[]{
                v.getPlateNumber(),
                v.getOwnerName(),
                v.getVehicleType(),
                v.getFormattedEntryTime()           
            });    
        }
        lblCount.setText("Active Vehicles: " + parkinglist.getCount());
    }
    
            
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCount = new javax.swing.JLabel();
        txtPlate = new javax.swing.JTextField();
        txtOwner = new javax.swing.JTextField();
        cmbType = new javax.swing.JComboBox<>();
        txtSearchPlate = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVehicles = new javax.swing.JTable();
        btnPark = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        cmbSort = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setText("Park Flow Management");

        lblCount.setText("Active Vehicle : 0");

        cmbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Car", "Motorcycle", "SUV/Van" }));

        tblVehicles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Plate Number", "Owner Name", "Vehicle Type", "Time in"
            }
        ));
        jScrollPane1.setViewportView(tblVehicles);

        btnPark.setText("Register Entry");
        btnPark.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnParkActionPerformed(evt);
            }
        });

        btnSearch.setText("Search Plate");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        btnExit.setText("Record Exit & Fee");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });

        btnRefresh.setText("Show All");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnLogout.setText("Log out");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        cmbSort.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Default", "Newest First", "Plate Number", "Owner Name" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblCount, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPlate)
                            .addComponent(txtOwner)
                            .addComponent(txtSearchPlate)
                            .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPark, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(cmbSort, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(19, 19, 19))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(229, 229, 229)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPlate, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOwner, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPark))
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSearch)
                        .addComponent(cmbSort, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtSearchPlate, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExit)
                    .addComponent(btnRefresh))
                .addGap(39, 39, 39)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnParkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnParkActionPerformed
        String plate = txtPlate.getText().trim();
        String owner = txtOwner.getText().trim();
        String type = cmbType.getSelectedItem().toString();
        
        if (plate.isEmpty() || owner.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both Plate Number and Owner Name.", 
                "Missing Input", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        VehicleRecord newRecord = new VehicleRecord(plate, owner, type);
        boolean added = parkinglist.addVehicle(newRecord);

        if (!added) {
            JOptionPane.showMessageDialog(this, 
                "Vehicle with plate [" + plate.toUpperCase() + "] is already parked!", 
                "Duplicate Plate", JOptionPane.ERROR_MESSAGE);
            return;
        }    
        
        txtPlate.setText("");
        txtOwner.setText("");
        refreshTable();
        JOptionPane.showMessageDialog(this, "Vehicle registered successfully."); 
    }//GEN-LAST:event_btnParkActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        String query = txtSearchPlate.getText() .trim();
        if (query.isEmpty()) {
           JOptionPane.showMessageDialog(this, "Enter a plate number to search.");
            return; 
        }
        
        VehicleRecord found = parkinglist.searchByPlate(query);
        if (found == null){
        JOptionPane.showMessageDialog(this, 
                "No parked vehicle found with plate: " + query.toUpperCase(), 
                "Search Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            tableModel.setRowCount(0);
            tableModel.addRow(new Object[]{
                found.getPlateNumber(),
                found.getOwnerName(),
                found.getVehicleType(),
                found.getFormattedEntryTime()
            });
            
            JOptionPane.showMessageDialog(this,
                "VEHICLE FOUND\n" +
                "Plate: " + found.getPlateNumber() + "\n" +
                "Owner: " + found.getOwnerName() + "\n" +
                "Type: " + found.getVehicleType() + "\n" +
                "Time In: " + found.getFormattedEntryTime(),
                "Match Found", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnSearchActionPerformed

        
    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
         String plate = txtSearchPlate.getText() .trim();
        
        if (plate.isEmpty() && tblVehicles.getSelectedRow() != -1){
            plate = tableModel.getValueAt(tblVehicles.getSelectedRow(),0).toString();
        }
        
        if (plate.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Enter a plate number or select a row in the table to process exit.");
            return;
        }
        
        VehicleRecord departing = parkinglist.removeByPlate(plate);
        if (departing == null) {
            JOptionPane.showMessageDialog(this, 
                "Plate number not found in active lot.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        LocalDateTime exitTime = LocalDateTime.now();
        double totalFee = departing.calculateFee(exitTime);
        String exitFormatted = exitTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        txtSearchPlate.setText("");
        refreshTable();
        
        String receipt = String.format(
            "=== METROPARK OFFICIAL RECEIPT ===\n" +
            "Plate Number : %s\n" +
            "Owner Name   : %s\n" +
            "Vehicle Type : %s\n" +
            "Time In      : %s\n" +
            "Time Out     : %s\n" +
            "----------------------------------\n" +
            "TOTAL FEE    : PHP %.2f",
            departing.getPlateNumber(),
            departing.getOwnerName(),
            departing.getVehicleType(),
            departing.getFormattedEntryTime(),
            exitFormatted,
            totalFee
        );
        
        JOptionPane.showMessageDialog(this, receipt, "Exit Processed", JOptionPane.INFORMATION_MESSAGE);  
    }//GEN-LAST:event_btnExitActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtSearchPlate.setText("");
        refreshTable();
 
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to Log out?", "Confirm Log out", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            LoginFrame login = new LoginFrame();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParkingDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ParkingDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ParkingDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ParkingDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ParkingDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPark;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbSort;
    private javax.swing.JComboBox<String> cmbType;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCount;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblVehicles;
    private javax.swing.JTextField txtOwner;
    private javax.swing.JTextField txtPlate;
    private javax.swing.JTextField txtSearchPlate;
    // End of variables declaration//GEN-END:variables
}
