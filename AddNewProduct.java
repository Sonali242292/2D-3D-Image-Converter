package cafe_management_system;
import java.util.ArrayList;
import model.Category;
import model.Product;
import dao.CategoryDao;
import java.util.Iterator;
import dao.ProductDao;

public class AddNewProduct extends javax.swing.JFrame {
   public AddNewProduct() {
     initComponents();
     btnsave.setEnabled(false);
    }
    public void validateFields(){
        String name = txtname.getText();
        String price = txtprice.getText();
        if(!name.equals("") && !price.equals(""))
           btnsave.setEnabled(true);
        else
           btnsave.setEnabled(false);
        }
    private void initComponents() {
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        txtprice = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        txtcategory = new javax.swing.JComboBox<>();
        btnsave = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/9.01.jpg")));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(350, 134));
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
           public void componentShown(java.awt.event.ComponentEvent evt) {
             formComponentShown(evt);
           }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/new product.png")));
        jLabel1.setText("New Product");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 18, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 100, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel3.setText("Category");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 154, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel4.setText("Price");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 208, -1, -1));

        txtname.setFont(new java.awt.Font("Segoe UI", 1, 18));
        txtname.addKeyListener(new java.awt.event.KeyAdapter() {
          public void keyReleased(java.awt.event.KeyEvent evt) {
            txtnameKeyReleased(evt);
          }
        });
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(248, 97, 320, -1));

        txtprice.setFont(new java.awt.Font("Segoe UI", 1, 18));
        txtprice.addKeyListener(new java.awt.event.KeyAdapter() {
          public void keyReleased(java.awt.event.KeyEvent evt) {
            txtpriceKeyReleased(evt);
            }
        });
        getContentPane().add(txtprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(248, 205, 320, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png")));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
             jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(644, 18, -1, -1));

        txtcategory.setFont(new java.awt.Font("Segoe UI", 1, 18));
        getContentPane().add(txtcategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(248, 151, 320, -1));

        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnsave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png")));
        btnsave.setText("Save");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
             btnsaveActionPerformed(evt);
           }
        });
    
        getContentPane().add(btnsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(249, 259, -1, -1));

        btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnclear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png")));
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
             btnclearActionPerformed(evt);
            }
        });
        getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(479, 259, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Smallbackground.jpg")));

        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
      }
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
      }
    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {
        Product product = new Product();
        product.setName(txtname.getText());
        product.setCategory((String)txtcategory.getSelectedItem());
        product.setPrice(txtprice.getText());
        ProductDao.save(product);
        setVisible(false);
        new AddNewProduct().setVisible(true);
      }
    private void txtnameKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
      }
    private void txtpriceKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
      }
    private void formComponentShown(java.awt.event.ComponentEvent evt) {
        ArrayList<Category> list = CategoryDao.getAllRecorded();
        Iterator<Category> itr = list.iterator();
        while(itr.hasNext()){
          Category categoryobj = itr.next();
          txtcategory.addItem(categoryobj.getName());
        }
    }
    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new AddNewProduct().setVisible(true);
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
      java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
      java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
      java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
      java.util.logging.Logger.getLogger(AddNewProduct.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

      java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
          new AddNewProduct().setVisible(true);
          }
      });
    }
    private javax.swing.JButton btnclear, btnsave, jButton2;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6;
    private javax.swing.JComboBox<String> txtcategory;
    private javax.swing.JTextField txtname, txtprice;
   }
   