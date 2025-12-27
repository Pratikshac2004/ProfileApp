import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class ProfileApp extends JFrame{
		
	Container c;
	JLabel labHeader,labName,labPhone,labGender,labLanguages;
	JTextField txtName,txtPhone;
	JButton btnSubmit;
	JRadioButton rbMale, rbFemale;
	JCheckBox cbJava, cbJavascript, cbPython;
		
	ProfileApp(){

		c= getContentPane();
		c.setLayout(null);
		
		labHeader = new JLabel("Profile App");
		labName = new JLabel("Enter Name");
		txtName = new JTextField(10);
		labPhone = new JLabel("Enter Phone");
		txtPhone = new JTextField(10);
		labGender = new JLabel("Select Gender");
		rbMale = new JRadioButton("Male");
		rbFemale = new JRadioButton("Female");
		labLanguages = new JLabel("Select Languages");
		cbJava = new JCheckBox("Java");
		cbJavascript = new JCheckBox("Javascript");
		cbPython = new JCheckBox("Python");
		btnSubmit = new JButton("Submit");

		ButtonGroup bg = new ButtonGroup();
		bg.add(rbMale);
		bg.add(rbFemale);

		Font f = new Font("Arial",Font.BOLD,30);
		labHeader.setFont(f);
		labName.setFont(f);
		txtName.setFont(f);
		labPhone.setFont(f);
		txtPhone.setFont(f);
		labGender.setFont(f);
		rbMale.setFont(f);
		rbFemale.setFont(f);
		labLanguages.setFont(f);
		cbJava.setFont(f);
		cbJavascript.setFont(f);
		cbPython.setFont(f);
		btnSubmit.setFont(f);

		labHeader.setBounds(350,20,500,50);
		labName.setBounds(30,100,300,40);
		txtName.setBounds(400,100,300,40);
		labPhone.setBounds(30,170,300,40);
		txtPhone.setBounds(400,170,300,40);
		labGender.setBounds(30,240,300,40);
		rbMale.setBounds(400,240,300,40);
		rbFemale.setBounds(400,300,300,40);
		labLanguages.setBounds(30,350,300,40);
		cbJava.setBounds(400,350,300,40);
		cbJavascript.setBounds(400,400,300,40);
		cbPython.setBounds(400,450,300,40);
		btnSubmit.setBounds(300,550,300,40);
		c.add(labHeader);
		c.add(labName);
		c.add(txtName);
		c.add(labPhone);
		c.add(txtPhone);
		c.add(labGender);
		c.add(rbMale);
		c.add(rbFemale);
		c.add(labLanguages);
		c.add(cbJava);
		c.add(cbJavascript);
		c.add(cbPython);
		c.add(btnSubmit);

		ActionListener a = (ae) -> {
			
			String name = txtName.getText();
			if(name.equals("")){
				JOptionPane.showMessageDialog(c,"Please enter name");
				txtName.requestFocus();
				return;
			}		
		
			String phone = txtPhone.getText();
			if(phone.equals("")){
				JOptionPane.showMessageDialog(c,"Please enter phone");
				txtPhone.requestFocus();
				return;
			}

			String gender = "";
			if(rbMale.isSelected()) 	gender = "male";
			else	gender = "female";

			String languages = "";
			if(cbJava.isSelected())    	languages += "Java ";
			if(cbJavascript.isSelected())   languages += "Javascript ";
			if(cbPython.isSelected())    	languages += "Python ";


			String msg = name + " " + phone + " " + gender + " " + languages;
			JOptionPane.showMessageDialog(c,msg);


		try{

			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			
			String url = "jdbc:mysql://localhost:3306/profile_db";
			Connection con = DriverManager.getConnection(url,"Username","Password");

			String sql = "insert into candidates values(?,?,?,?)";
			PreparedStatement pst = con.prepareStatement(sql);
			pst.setString(1,name);
			pst.setString(2,phone);
			pst.setString(3,gender);
			pst.setString(4,languages);
			pst.executeUpdate();
			JOptionPane.showMessageDialog(c,"Saved successfully");

			txtName.setText("");
			txtPhone.setText("");
			txtName.requestFocus();
		
			bg.clearSelection();
			cbJava.setSelected(false);
			cbJavascript.setSelected(false);
			cbPython.setSelected(false);
			

		}
		catch(SQLException e){
			JOptionPane.showMessageDialog(c,"issue " + e);
		}




		};
		btnSubmit.addActionListener(a);


		setSize(900,700);
		setTitle("Profile App");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);

	}

}
class App{
	public static void main(String args[]){
		ProfileApp p = new ProfileApp();
}
}