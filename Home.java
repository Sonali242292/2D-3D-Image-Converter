package cafe_management_system;
import javax.swing.JOptionPane;
public class Home extends javax.swing.JFrame {
   public String email;
   public Home() {
     initComponents();
 }

 public Home(String userEmail) {
    initComponents();
    email = userEmail;
    if (!email.equals("patilshriram200@gmail.com")) {
       btnmc.setVisible(false);
       btnnp.setVisible(false);
       btnvedp.setVisible(false);
       btnvu.setVisible(false);
    }
}
private void initComponents() {
    jButton1 = new javax.swing.JButton();
    jButton2 = new javax.swing.JButton();
    jButton3 = new javax.swing.JButton();
    jButton4 = new javax.swing.JButton();
    jButton5 = new javax.swing.JButton();
    jButton6 = new javax.swing.JButton();
    btnmc = new javax.swing.JButton();
    btnnp = new javax.swing.JButton();
    btnvedp = new javax.swing.JButton();
    btnvu = new javax.swing.JButton();
    jLabel1 = new javax.swing.JLabel();
    jLabel2 = new javax.swing.JLabel();

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setUndecorated(true);
    getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

    jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png")));
    jButton1.setText("Logout");
    jButton1.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
         jButton1ActionPerformed(evt);
       }
    });
    getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 40, -1, -1));

    jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Bills & Order Placed Details.png")));
    jButton2.setText("Bill & Order Details");
    jButton2.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
         jButton2ActionPerformed(evt);
        }
    });
    getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(414, 40, -1, -1));

    jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/place order.png")));
    jButton3.setText("Place Order");
    jButton3.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
          jButton3ActionPerformed(evt);
        }
    });
    getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 40, -1, -1));

    jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/change Password.png")));
    jButton4.setText("Change Password");
    jButton4.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           jButton4ActionPerformed(evt);
        }
    });
    getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(648, 40, -1, -1));

    jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/change Security Question.png")));
    jButton5.setText("Change Security Question");
    jButton5.addActionListener(new java.awt.event.ActionListener() {
       public void actionPerformed(java.awt.event.ActionEvent evt) {
          jButton5ActionPerformed(evt);
        }
    });
    getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 40, -1, -1));

    jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14));
    jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exit.png")));
    jButton6.setText("Exit");
    jButton6.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           jButton6ActionPerformed(evt);
        }
    });
    getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1145, 40, -1, -1));

    btnmc.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnmc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/category.png")));
    btnmc.setText("Manage Category");
    btnmc.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           btnmcActionPerformed(evt);
        }
    });
    getContentPane().add(btnmc, new org.netbeans.lib.awtextra.AbsoluteConstraints(214, 692, -1, -1));

    btnnp.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnnp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/new product.png")));
    btnnp.setText("New Product");
    btnnp.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           btnnpActionPerformed(evt);
        }
    });
    getContentPane().add(btnnp, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 692, -1, -1));

    btnvedp.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnvedp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/view edit delete product.png")));
    btnvedp.setText("View, Edit & Delete Product");
    btnvedp.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           btnvedpActionPerformed(evt);
        }
    });
    getContentPane().add(btnvedp, new org.netbeans.lib.awtextra.AbsoluteConstraints(629, 692, -1, -1));

    btnvu.setFont(new java.awt.Font("Segoe UI", 1, 14));
    btnvu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/verify users.png")));
    btnvu.setText("Verify Users");
    btnvu.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           btnvuActionPerformed(evt);
        }
    });
    getContentPane().add(btnvu, new org.netbeans.lib.awtextra.AbsoluteConstraints(918, 692, -1, -1));

    jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/7 (1).jpg")));
    getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

    jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Home page.jpg")));
    getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

     pack();
    }

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        new ChangeSecurityQuestion(email).setVisible(true);
        }
        private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
           int a = JOptionPane.showConfirmDialog(null, "Do you really want to Logout?", "Select", JOptionPane.YES_NO_OPTION);
           if (a == 0) {
              setVisible(false);
              new Login().setVisible(true);
            }
        }
        private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {
            setVisible(false);
            new Thankyou().setVisible(true);
        }
        private void btnmcActionPerformed(java.awt.event.ActionEvent evt) {
            new ManageCategory().setVisible(true);
    }
    private void btnnpActionPerformed(java.awt.event.ActionEvent evt) {
        new AddNewProduct().setVisible(true);
    }
    private void btnvedpActionPerformed(java.awt.event.ActionEvent evt) {
        new ViewEditDeleteProduct().setVisible(true);
    }
    private void btnvuActionPerformed(java.awt.event.ActionEvent evt) {
        new VerifyUsers().setVisible(true);
    }
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new PlaceOrder(email).setVisible(true);
    }
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new ViewBillPlaceOrderDetails().setVisible(true);
    }
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        new ChangePassword(email).setVisible(true);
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
      java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
      java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
      java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
      java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(new Runnable() {
      public void run() {
         new Home().setVisible(true);
         }
      });
    }
    
    private javax.swing.JButton btnmc, btnnp, btnvedp, btnvu, jButton1, jButton2, jButton3, jButton4, jButton5, jButton6;
    private javax.swing.JLabel jLabel1, jLabel2;
    }