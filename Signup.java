package cafe_management_system;
import javax.swing.JOptionPane;
import model.User;
import dao.Userdao;
public class Signup extends javax.swing.JFrame {
   public String emailPattern = "^[a-zA-Z0-9]+[@]+[a-zA-Z0-9]+[.]+[a-zA-Z0-9]+$";
   public String mobileNumberPattern = "^[0-9]*$";

   public Signup() {
      initComponents();
      btnsave.setEnabled(false);
    }
   public void clear(){
       txtname.setText("");
       txtemail.setText("");
       txtmn.setText("");
       txtaddress.setText("");
       txtsq.setText("");
       txtans.setText("");
       txtpassword.setText("");
       btnsave.setEnabled(false);
    }

   public void validateFields(){
      String name = txtname.getText();
      String email = txtemail.getText();
      String mobileNumber = txtmn.getText();
      String address = txtaddress.getText();
      String password = txtpassword.getText();
      String securityQuestion = txtsq.getText();
      String answer = txtans.getText();
      if(!name.equals("") && email.matches(emailPattern) && mobileNumber.matches(mobileNumberPattern) && mobileNumber.length()== 10
&& !address.equals("") && !password.equals("") && !securityQuestion.equals("") && !answer.equals(""))
          btnsave.setEnabled(true);
      else
          btnsave.setEnabled(false);
    }

    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        txtsq = new javax.swing.JTextField();
        txtans = new javax.swing.JTextField();
        txtpassword = new javax.swing.JPasswordField();
        txtaddress = new javax.swing.JTextField();
        txtmn = new javax.swing.JTextField();
        btnsave = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        btnclear = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48));
        jLabel1.setForeground(new java.awt.Color(0, 0, 255));
        jLabel1.setText("Signup");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 70, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 188, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel3.setText("Email");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 235, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel4.setText("Mobile number");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 279, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel5.setText("Address");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 320, -1, -1));


        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel6.setText("Password");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 367, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel7.setText("Security Question");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 411, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel8.setText("Answer");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(433, 455, -1, -1));

        txtname.setFont(new java.awt.Font("Segoe UI", 1, 14));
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
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 185, 343, -1));

        txtemail.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtemail.addKeyListener(new java.awt.event.KeyAdapter() {
             public void keyReleased(java.awt.event.KeyEvent evt) {
                 txtemailKeyReleased(evt);
                 }
            });
        getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 229, 343, -1));

        txtsq.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtsq.addActionListener(new java.awt.event.ActionListener() {
             public void actionPerformed(java.awt.event.ActionEvent evt) {
                 txtsqActionPerformed(evt);
                 }
             });
        txtsq.addKeyListener(new java.awt.event.KeyAdapter() {
           public void keyReleased(java.awt.event.KeyEvent evt) {
               txtsqKeyReleased(evt);
              }
           });
        getContentPane().add(txtsq, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 405, 343, -1));

        txtans.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtans.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
               txtansActionPerformed(evt);
              }
          });
        txtans.addKeyListener(new java.awt.event.KeyAdapter() {
           public void keyReleased(java.awt.event.KeyEvent evt) {
              txtansKeyReleased(evt);
            }
        });
        getContentPane().add(txtans, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 449, 343, -1));

        txtpassword.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtpassword.addKeyListener(new java.awt.event.KeyAdapter() {
           public void keyReleased(java.awt.event.KeyEvent evt) {
              txtpasswordKeyReleased(evt);
             }
        });
        getContentPane().add(txtpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 361, 343, -1));

        txtaddress.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtaddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
               txtaddressActionPerformed(evt);
            }
        });
        txtaddress.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyReleased(java.awt.event.KeyEvent evt) {
        txtaddressKeyReleased(evt);
        }
        });
        getContentPane().add(txtaddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 317, 343, -1));

        txtmn.setFont(new java.awt.Font("Segoe UI", 1, 14));
        txtmn.addKeyListener(new java.awt.event.KeyAdapter() {
           public void keyReleased(java.awt.event.KeyEvent evt) {
              txtmnKeyReleased(evt);
             }
        });
        getContentPane().add(txtmn, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 273, 343, -1));

        btnsave.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnsave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png")));
        btnsave.setText("Save");
        btnsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
               btnsaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 500, -1, -1));

        btnexit.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnexit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exit small.png")));
        btnexit.setText("Exit");
        btnexit.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
              btnexitActionPerformed(evt);
             }
        });
        getContentPane().add(btnexit, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 500, -1, -1));

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/forgot password.png")));
        jButton3.setText("Forget Password");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
               jButton3ActionPerformed(evt);
             }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 550, -1, -1));

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/signup.png")));
        jButton4.setText("Login");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
               jButton4ActionPerformed(evt);
             }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 550, -1, -1));

        btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14));
        btnclear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png")));
        btnclear.setText("Clear");
        btnclear.addActionListener(new java.awt.event.ActionListener() {
           public void actionPerformed(java.awt.event.ActionEvent evt) {
              btnclearActionPerformed(evt);
             }
        });
        getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 500, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Signup page.jpg")));
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -140, 1370, 1040));

        jLabel10.setText("jLabel10");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 50, -1, -1));

        pack();
    }
    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) { }
    private void txtsqActionPerformed(java.awt.event.ActionEvent evt) { }
    private void txtaddressActionPerformed(java.awt.event.ActionEvent evt) { }
    private void txtansActionPerformed(java.awt.event.ActionEvent evt) { }
    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {
        User user = new User();
        user.setName(txtname.getText());
        user.setEmail(txtemail.getText());
        user.setMobileNumber(txtmn.getText());
        user.setAddress(txtaddress.getText());
        user.setPassword(txtpassword.getText());
        user.setSecurityQuestion(txtsq.getText());
        user.setAnswer(txtans.getText());
        Userdao.save(user);
        clear();
    }
    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {
        clear();
    }
    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new Thankyou().setVisible(true);
    }
    private void txtnameKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtemailKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtmnKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtaddressKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtpasswordKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtsqKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void txtansKeyReleased(java.awt.event.KeyEvent evt) {
        validateFields();
    }
    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new Login().setVisible(true);
    }
    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        setVisible(false);
        new ForgotPassword().setVisible(true);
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
  java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (InstantiationException ex) {
  java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (IllegalAccessException ex) {
  java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
} catch (javax.swing.UnsupportedLookAndFeelException ex) {
  java.util.logging.Logger.getLogger(Signup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
}
java.awt.EventQueue.invokeLater(new Runnable() {
    public void run() {
       new Signup().setVisible(true);
       }
    });
}
private javax.swing.JButton btnclear, btnexit, btnsave, jButton3, jButton4;
private javax.swing.JLabel jLabel1, jLabel10, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7, jLabel8, jLabel9;
private javax.swing.JTextField txtaddress, txtans, txtmn, txtname;
private javax.swing.JPasswordField txtpassword;
private javax.swing.JTextField txtsq;
}  