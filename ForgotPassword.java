package cafe_management_system;
       import javax.swing.JOptionPane;
       import model.User;
       import dao.Userdao;
       public class ForgotPassword extends javax.swing.JFrame {
          private String dbAnswer = null;
          private String email = null;
          private String emailPattern ="^[a-zA-Z0-9]+[@]+[a-zA-Z0-9]+[.]+[a-zA-Z0-9]+$";
          public ForgotPassword() {
             initComponents();
             btnupdate.setEnabled(false);
             btnsearch.setEnabled(false);
             txtsq.setEditable(false);
           }
           public void clear(){
              btnupdate.setEnabled(false);
              btnsearch.setEnabled(false);
              txtemail.setEditable(true);
              txtemail.setText("");
              txtsq.setText("");
              txtans.setText("");
              txtpassword.setText("");
           }
           public void validateEmail(){
              email = txtemail.getText();
              if(email.matches(emailPattern))
                btnsearch.setEnabled(true);
              else
                btnsearch.setEnabled(false);
              }
           public void validateFields(){
              String password = txtpassword.getText();
              String answer = txtans.getText();
              String securityQuestion = txtsq.getText();
              if(!password.equals("") && !answer.equals("") && !securityQuestion.equals(""))
                  btnupdate.setEnabled(true);
              else
                  btnupdate.setEnabled(false);
          }
           private void initComponents() {

              jLabel1 = new javax.swing.JLabel();
              jLabel2 = new javax.swing.JLabel();
              jLabel3 = new javax.swing.JLabel();
              jLabel4 = new javax.swing.JLabel();
              jLabel5 = new javax.swing.JLabel();
              txtemail = new javax.swing.JTextField();
              txtsq = new javax.swing.JTextField();
              txtans = new javax.swing.JTextField();
              txtpassword = new javax.swing.JPasswordField();
              btnupdate = new javax.swing.JButton();
              btnexit = new javax.swing.JButton();
              btnclear = new javax.swing.JButton();
              jButton4 = new javax.swing.JButton();
              jButton5 = new javax.swing.JButton();
              btnsearch = new javax.swing.JButton();
              jLabel6 = new javax.swing.JLabel();
              jLabel7 = new javax.swing.JLabel();

              setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
              setUndecorated(true);
              getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
              
              jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48));
              jLabel1.setForeground(new java.awt.Color(102, 0, 0));
              jLabel1.setText("Forgot Password");
              getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 140, -1, -1));

              jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18));
              jLabel2.setText("Email");
              getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 280, -1, -1));

              jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18));
              jLabel3.setText("Security Question");
              getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 320, -1, -1));

              jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18));
              jLabel4.setText("Answer");
              getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 369, -1, -1));

              jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18));
              jLabel5.setText("New Password");
              getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 422, -1, -1));

              txtemail.setFont(new java.awt.Font("Segoe UI", 1, 18));
              txtemail.addKeyListener(new java.awt.event.KeyAdapter() {
                  public void keyReleased(java.awt.event.KeyEvent evt) {
                     txtemailKeyReleased(evt);
                   }
              });
              getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(576, 268, 351, -1));
                
              txtsq.setFont(new java.awt.Font("Segoe UI", 1, 18));
              txtsq.addKeyListener(new java.awt.event.KeyAdapter() {
                 public void keyReleased(java.awt.event.KeyEvent evt) {
                    txtsqKeyReleased(evt);
                 }
              });
              getContentPane().add(txtsq, new org.netbeans.lib.awtextra.AbsoluteConstraints(576, 317, 351, -1));

              txtans.setFont(new java.awt.Font("Segoe UI", 1, 18));
              txtans.addKeyListener(new java.awt.event.KeyAdapter() {
                 public void keyReleased(java.awt.event.KeyEvent evt) {
                    txtansKeyReleased(evt);
                 }
              });
              getContentPane().add(txtans, new org.netbeans.lib.awtextra.AbsoluteConstraints(576, 366, 351, -1));
              txtpassword.setFont(new java.awt.Font("Segoe UI", 1, 18));
              txtpassword.addKeyListener(new java.awt.event.KeyAdapter() {
                 public void keyReleased(java.awt.event.KeyEvent evt) {
                    txtpasswordKeyReleased(evt);
              }
              });
              getContentPane().add(txtpassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(576, 419, 351, -1));

              btnupdate.setFont(new java.awt.Font("Segoe UI", 1, 14));
              btnupdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/save.png")));
              btnupdate.setText("Update");
              btnupdate.addActionListener(new java.awt.event.ActionListener() {
                  public void actionPerformed(java.awt.event.ActionEvent evt) {
                     btnupdateActionPerformed(evt);
                  }
              });
              getContentPane().add(btnupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(576, 476, -1, -1));

              btnexit.setFont(new java.awt.Font("Segoe UI", 1, 14));
              btnexit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exit small.png")));
              btnexit.setText("Exit");
              btnexit.addActionListener(new java.awt.event.ActionListener() {
                 public void actionPerformed(java.awt.event.ActionEvent evt) {
                    btnexitActionPerformed(evt);
                 }
              });
              getContentPane().add(btnexit, new org.netbeans.lib.awtextra.AbsoluteConstraints(849, 476, -1, -1));

              btnclear.setFont(new java.awt.Font("Segoe UI", 1, 14));
              btnclear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png")));
              btnclear.setText("Clear");
              btnclear.addActionListener(new java.awt.event.ActionListener() {
                  public void actionPerformed(java.awt.event.ActionEvent evt) {
                     btnclearActionPerformed(evt);
                  }
              });
              getContentPane().add(btnclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 480, -1, -1));

              jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14));
              jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/signup.png")));
              jButton4.setText("Signup");
              jButton4.addActionListener(new java.awt.event.ActionListener() {
                  public void actionPerformed(java.awt.event.ActionEvent evt) {
                     jButton4ActionPerformed(evt);
                  }
              });
              getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(638, 520, -1, -1));

              jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14));
              jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/login.png")));
              jButton5.setText("Login");
              jButton5.addActionListener(new java.awt.event.ActionListener() {
                  public void actionPerformed(java.awt.event.ActionEvent evt) {
                     jButton5ActionPerformed(evt);
                  }
              });
              getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(789, 520, -1, -1));

              btnsearch.setFont(new java.awt.Font("Segoe UI", 1, 14));
              btnsearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png")));
              btnsearch.setText("Search");
              btnsearch.addActionListener(new java.awt.event.ActionListener() {
                  public void actionPerformed(java.awt.event.ActionEvent evt) {
                     btnsearchActionPerformed(evt);
                  }
              });
              getContentPane().add(btnsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(945, 272, -1, -1));

              jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/11.1.jpg")));
              getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

              jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Forgot password page.jpg")));
              jLabel7.setText("jLabel7");
              getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

              pack();
       }
       private void txtemailKeyReleased(java.awt.event.KeyEvent evt) {
           validateEmail();
        }
       private void txtsqKeyReleased(java.awt.event.KeyEvent evt) {
           validateFields();
       }
       private void txtansKeyReleased(java.awt.event.KeyEvent evt) {
           validateFields();
       }
       private void txtpasswordKeyReleased(java.awt.event.KeyEvent evt) {
           validateFields();
       }
       private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {
           setVisible(false);
           new Thankyou().setVisible(true);
       }
       private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {
           clear();
       }
        private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {
           String answer = txtans.getText();
           String newPassword = txtpassword.getText();
           if(answer.equals(dbAnswer)){
           Userdao.update(email, newPassword);
              clear();
           }else{
              JOptionPane.showMessageDialog(null, "<html><b style=\"colorred\">Incorrect
       Answer</b></html>","Message",JOptionPane.ERROR_MESSAGE);
              }
       }
       private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {
           email = txtemail.getText();
           User user = null;
           user = Userdao.getSecurityQuestion(email);
           if(user == null)
              {
              JOptionPane.showMessageDialog(null, "<html><b style=\"colorred\">Incorrect
       Email</b></html>","Message",JOptionPane.ERROR_MESSAGE);
           }
           else{
              btnsearch.setEnabled(false);
              txtemail.setEditable(false);
              dbAnswer = user.getAnswer();
              txtsq.setText(user.getSecurityQuestion());
              validateFields();
              }
          }
       private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
           setVisible(false);
           new Signup().setVisible(true);
         }
       private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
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
         java.util.logging.Logger.getLogger(ForgotPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
       } catch (InstantiationException ex) {
         java.util.logging.Logger.getLogger(ForgotPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
       } catch (IllegalAccessException ex) {
         java.util.logging.Logger.getLogger(ForgotPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
       } catch (javax.swing.UnsupportedLookAndFeelException ex) {
         java.util.logging.Logger.getLogger(ForgotPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
       }

       java.awt.EventQueue.invokeLater(new Runnable() {
           public void run() {
              new ForgotPassword().setVisible(true);
              }
           });
       }

       private javax.swing.JButton btnclear, btnexit, btnsearch, btnupdate, jButton4, jButton5;
       private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7;
       private javax.swing.JTextField txtans, txtemail, txtsq;
       private javax.swing.JPasswordField txtpassword;
       }
