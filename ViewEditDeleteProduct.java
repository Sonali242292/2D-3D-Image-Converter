package cafe_management_system;
import dao.CategoryDao;
import model.Product;
import dao.ProductDao;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import model.Category;

public class ViewEditDeleteProduct extends javax.swing.JFrame {
  public ViewEditDeleteProduct() {
    initComponents();
    btnupdate.setEnabled(false);
    btndelete.setEnabled(false);
   }
   public void validateField() {
     String name = txtname.getText();
     String price = txtprice.getText();
     String category = (String) jComboBox1.getSelectedItem();
     if (!name.equals("") && !price.equals("") && category != null) {
        btnupdate.setEnabled(true);
      } else {
          btnupdate.setEnabled(false);
    }
 }

 private void initComponents() {
   jLabel1 = new javax.swing.JLabel();
   jButton1 = new javax.swing.JButton();
   jLabel2 = new javax.swing.JLabel();
   jLabel3 = new javax.swing.JLabel();
   jLabel4 = new javax.swing.JLabel();
   jLabel5 = new javax.swing.JLabel();
   txtid = new javax.swing.JLabel();
   txtname = new javax.swing.JTextField();
   jComboBox1 = new javax.swing.JComboBox<>();
   txtprice = new javax.swing.JTextField();
   btnupdate = new javax.swing.JButton();
   btnclear = new javax.swing.JButton();
   btndelete = new javax.swing.JButton();
   jScrollPane1 = new javax.swing.JScrollPane();
   jTable1 = new javax.swing.JTable();
   jLabel6 = new javax.swing.JLabel();

   setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
   setUndecorated(true);
   addComponentListener(new java.awt.event.ComponentAdapter() {
      public void componentShown(java.awt.event.ComponentEvent evt) {
         formComponentShown(evt);
       }
   });
   getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

   jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
   jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/view edit delete product.png")));
   jLabel1.setText("View, Edit & Delete Product");
   getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));
    
   jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png")));
   jButton1.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(java.awt.event.ActionEvent evt) {
         jButton1ActionPerformed(evt);
       }
    });
    getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1320, 30, -1, -1));

    jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18));
    jLabel2.setText("ID");
    getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, -1, -1));

    jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18));
    jLabel3.setText("Name");
    getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 172, -1, -1));

    jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18));
    jLabel4.setText("Category");
    getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 221, -1, -1));

    jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18));
    jLabel5.setText("Price");
    getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 270, -1, -1));

    txtid.setFont(new java.awt.Font("Segoe UI", 1, 18));
    txtid.setText("00");
    getContentPane().add(txtid, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 120, -1, -1));

    txtname.setFont(new java.awt.Font("Segoe UI", 1, 18));
    txtname.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
         txtnameActionPerformed(evt);
        }
    });
    txtname.addKeyListener(new java.awt.event.KeyAdapter() {
       public void keyReleased(java.awt.event.KeyEvent evt) {
         txtnameKeyReleased(evt);
       }
    });
    getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 169, 340, -1));

    jComboBox1.setFont(new java.awt.Font("Segoe UI", 1, 18));
    getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 218, 340, -1));

    txtprice.setFont(new java.awt.Font("Segoe UI", 1, 18));
    txtprice.addKeyListener(new java.awt.event.KeyAdapter() {
       public void keyReleased(java.awt.event.KeyEvent evt) {
         txtpriceKeyReleased(evt);
       }
    });
    getContentPane().add(txtprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 267, 340, -1));
    btnupdate.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnupdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png")));
    btnupdate.setText("Update");
    btnupdate.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(java.awt.event.ActionEvent evt) {
        btnupdateActionPerformed(evt);
      }
    });
    getContentPane().add(btnupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 320, -1, -1));

    btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnclear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png")));
    btnclear.setText("Clear");
    btnclear.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(java.awt.event.ActionEvent evt) {
        btnclearActionPerformed(evt);
       }
    });
    getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 320, -1, -1));

    btndelete.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btndelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delete.png")));
    btndelete.setText("Delete");
    btndelete.addActionListener(new java.awt.event.ActionListener() {
      public void actionPerformed(java.awt.event.ActionEvent evt) {
         btndeleteActionPerformed(evt);
       }
    });
    getContentPane().add(btndelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 320, -1, -1));

    jTable1.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jTable1.setModel(new javax.swing.table.DefaultTableModel(
      new Object [][] {

      },
      new String [] {
        "ID", "NAME", "CATEGORY", "PRICE"
      }
    ));
    jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
       public void mouseClicked(java.awt.event.MouseEvent evt) {
         jTable1MouseClicked(evt);
        }
    });
    jScrollPane1.setViewportView(jTable1);

    getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(765, 120, -1, -1));

    jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Big background.jpg")));
    getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

    pack();
   }
  private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
     setVisible(false);
   }
  private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {
     String id = txtid.getText();
     int a = JOptionPane.showConfirmDialog(null, " Do you want to Delete this product", "Select", JOptionPane.YES_NO_OPTION);
     if (a == 0) {
       ProductDao.delete(id);
       setVisible(false);
       new ViewEditDeleteProduct().setVisible(true);
       }
     }
  private void txtnameActionPerformed(java.awt.event.ActionEvent evt) { }
  private void txtnameKeyReleased(java.awt.event.KeyEvent evt) {

      validateField();
   }
  private void txtpriceKeyReleased(java.awt.event.KeyEvent evt) {
      validateField();
  }
  private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {
    roduct.setId(id);
    product.setName(txtname.getText());
    product.setCategory((String) jComboBox1.getSelectedItem());
    pProduct product = new Product();
    int id = Integer.parseInt(txtid.getText());
    product.setPrice(txtprice.getText());
    ProductDao.update(product);
    setVisible(false);
    new ViewEditDeleteProduct().setVisible(true);
  }

  private void formComponentShown(java.awt.event.ComponentEvent evt) {
    DefaultTableModel dtm = (DefaultTableModel) jTable1.getModel();
    ArrayList<Product> list = ProductDao.getAllRecords();
    Iterator<Product> itr = list.iterator();
    while (itr.hasNext()) {
      Product productObj = itr.next();
      dtm.addRow(new Object[]{productObj.getId(), productObj.getName(), productObj.getCategory(), productObj.getPrice()});
    }
 }
 private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {
    int index = jTable1.getSelectedRow();
    TableModel model = jTable1.getModel();
    String id = model.getValueAt(index, 0).toString();
    txtid.setText(id);
    String name = model.getValueAt(index, 1).toString();
    txtname.setText(name);
    String category = model.getValueAt(index, 2).toString();
    String price = model.getValueAt(index, 3).toString();
    txtprice.setText(price);

    btnupdate.setEnabled(true);
    btndelete.setEnabled(true);
    jComboBox1.removeAllItems();
    jComboBox1.addItem(category);
      ArrayList<Category> categoryList = CategoryDao.getAllRecorded();
      Iterator<Category> categoryItr = categoryList.iterator();
      while (categoryItr.hasNext()) {
         Category categoryObj = categoryItr.next();
      if (!categoryObj.getName().equals(category)) {
         jComboBox1.addItem(categoryObj.getName());
        }      
    }
 }
 private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {
   setVisible(false);
   new ViewEditDeleteProduct().setVisible(true);
  }
  public static void main(String args[]) {
    try {
      for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
        if ("Nimbus".equals(info.getName())) {
           javax.swing.UIManager.setLookAndFeel(info.getClassName());
           break;
       }
    }
 } catch (ClassNotFoundException ex) {
   java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
 } catch (InstantiationException ex) {
    java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
 } catch (IllegalAccessException ex) {
    java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
 } catch (javax.swing.UnsupportedLookAndFeelException ex) {
    java.util.logging.Logger.getLogger(ViewEditDeleteProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
 }
    java.awt.EventQueue.invokeLater(new Runnable() {
       public void run() {
          new ViewEditDeleteProduct().setVisible(true);
        }
    });
 } 
 private javax.swing.JButton btnclear, btndelete, btnupdate, jButton1;
 private javax.swing.JComboBox<String> jComboBox1;
 private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6;
 private javax.swing.JScrollPane jScrollPane1;
 private javax.swing.JTable jTable1;
 private javax.swing.JLabel txtid;
 private javax.swing.JTextField txtname, txtprice;
}