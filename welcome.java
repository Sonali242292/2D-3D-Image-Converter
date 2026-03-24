package cafe_management_system;
    public class Welcome extends javax.swing.JFrame {

       public Welcome() {
        initComponents();
      }
 private void initComponents() {
     jLabel1 = new javax.swing.JLabel();
     jLabel2 = new javax.swing.JLabel();
     btnsignup = new javax.swing.JButton();
     btnlogin = new javax.swing.JButton();
     jLabel4 = new javax.swing.JLabel();
     jLabel3 = new javax.swing.JLabel();
     jLabel5 = new javax.swing.JLabel();

     setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
     setUndecorated(true);
     getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

     jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 80));
     jLabel1.setForeground(new java.awt.Color(255, 255, 255));
     jLabel1.setText("Welcome To");
     getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 500, -1));

     jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 100));
     jLabel2.setForeground(new java.awt.Color(255, 255, 255));''
     jLabel2.setText("Mood Lift Cafe");
     getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 750, -1));

     btnsignup.setFont(new java.awt.Font("Segoe UI", 1, 18));
     btnsignup.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/signup.png")));
     btnsignup.setText("Signup");
     btnsignup.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
          btnsignupActionPerformed(evt);
        }
      });
     getContentPane().add(btnsignup, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 470, -1, -1));

     btnlogin.setFont(new java.awt.Font("Segoe UI", 1, 18));
     btnlogin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/login.png")));
     btnlogin.setText("Login");
     btnlogin.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
           btnloginActionPerformed(evt);
        }
     });
     getContentPane().add(btnlogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 470, -1, -1));

     jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 20));
     jLabel4.setForeground(new java.awt.Color(255, 255, 255));
     jLabel4.setText("A Genuine Smile Of Welcome Can Take A Bad Day Into A Good One");
     getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 630, -1, -1));

     jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/13 (1).jpg")));
     getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

     jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Front page.jpg")));
     getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));
     pack();
     }
     
     private void btnsignupActionPerformed(java.awt.event.ActionEvent evt) {
       setVisible(false);
       new Signup().setVisible(true);
     }//GEN-LAST:event_btnsignupActionPerformed

     private void btnloginActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new Login().setVisible(true);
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
        java.util.logging.Logger.getLogger(Welcome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(Welcome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(Welcome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(Welcome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
      }

      java.awt.EventQueue.invokeLater(new Runnable() {
         public void run() {
            new Welcome().setVisible(true);
        }
      });
    }
    private javax.swing.JButton btnlogin, btnsignup;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5;
 }