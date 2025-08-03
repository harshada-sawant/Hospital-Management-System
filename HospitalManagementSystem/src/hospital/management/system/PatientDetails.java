package hospital.management.system;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.AbstractButton;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PatientDetails extends JFrame {
	protected static final AbstractButton textFieldR = null;

	PatientDetails() {
		JPanel panel = new JPanel();
		panel.setBounds(5, 5, 940, 490);
		panel.setBackground(new Color(90, 156, 163));
		panel.setLayout(null);
		add(panel);
		ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icons/updated.png"));
		Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
		ImageIcon imageIcon1 = new ImageIcon(image);
		JLabel label = new JLabel(imageIcon1);
		label.setBounds(500, 60, 300, 300);
		panel.add(label);

		JLabel label1 = new JLabel("Update Patient Detail");
		label1.setBounds(124, 11, 222, 25);
		label1.setFont(new Font("Tahona", Font.BOLD, 20));
		label1.setForeground(Color.white);
		panel.add(label1);

		JLabel label2 = new JLabel("Name:");
		label2.setBounds(25, 88, 46, 14);
		label2.setFont(new Font("Tahona", Font.PLAIN, 16));
		label2.setForeground(Color.white);
		panel.add(label2);

		Choice choice = new Choice();
		choice.setBounds(249, 85, 150, 25);
		panel.add(choice);

		try {
			conn c = new conn();
			ResultSet resultSet = c.statement.executeQuery("select * from paitent_info");
			while (resultSet.next()) {
				choice.add(resultSet.getString("Name"));
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		JLabel label3 = new JLabel("Room Number:");
		label3.setBounds(25, 129, 150, 14);
		label3.setFont(new Font("Tahona", Font.PLAIN, 16));
		label3.setForeground(Color.white);
		panel.add(label3);

		JTextField textFieldR = new JTextField();
		textFieldR.setBounds(248, 129, 140, 20);
		panel.add(textFieldR);

		JLabel label4 = new JLabel("In-Time:");
		label4.setBounds(25, 174, 100, 14);
		label4.setFont(new Font("Tahona", Font.PLAIN, 16));
		label4.setForeground(Color.white);
		panel.add(label4);

		JTextField textFieldINTIME = new JTextField();
		textFieldINTIME.setBounds(248, 174, 140, 20);
		panel.add(textFieldINTIME);

		JLabel label5 = new JLabel("Amount Paid(Rs):");
		label5.setBounds(25, 216, 150, 14);
		label5.setFont(new Font("Tahona", Font.PLAIN, 16));
		label5.setForeground(Color.white);
		panel.add(label5);

		JTextField textFieldAmount = new JTextField();
		textFieldAmount.setBounds(248, 216, 140, 20);
		panel.add(textFieldAmount);

		JLabel label6 = new JLabel("Pending Amount(Rs):");
		label6.setBounds(25, 261, 150, 14);
		label6.setFont(new Font("Tahona", Font.PLAIN, 16));
		label6.setForeground(Color.white);
		panel.add(label6);

		JTextField textFieldPending = new JTextField();
		textFieldPending.setBounds(248, 261, 140, 20);
		panel.add(textFieldPending);

		JButton check = new JButton("CHECK");
		check.setBounds(281, 378, 89, 23);
		check.setBackground(Color.black);
		check.setForeground(Color.white);
		panel.add(check);
		check.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String id = choice.getSelectedItem();
				String q = "select * from paitent_info where Name='" + id + "'";
				try {
					conn c = new conn();
					ResultSet resultSet = c.statement.executeQuery(q);
					while (resultSet.next()) {
						textFieldR.setText(resultSet.getString("Room_Number"));
						textFieldINTIME.setText(resultSet.getString("Time"));
						textFieldAmount.setText(resultSet.getString("Deposite"));
					}
					ResultSet resultSet1 = c.statement
							.executeQuery("select * from Room where Room_No='" + textFieldR.getText() + "'");
					while (resultSet1.next()) {
						String price = resultSet1.getString("Price");
						int amountPaid = Integer.parseInt(price) - Integer.parseInt(textFieldAmount.getText());
						textFieldPending.setText("" + amountPaid);

					}

				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
			}
		});

		JButton Update = new JButton("UPDATE");
		Update.setBounds(56, 378, 89, 23);
		Update.setBackground(Color.black);
		Update.setForeground(Color.white);
		panel.add(Update);
		Update.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				try {
					conn c = new conn();
					String q = choice.getSelectedItem();
					String room = textFieldR.getText();
					String time = textFieldINTIME.getText();
					String amount = textFieldAmount.getText();
					c.statement.executeUpdate("update paitent_info set Room_Number ='" + room + "',Time='" + time
							+ "',Deposite='" + amount + "'where Name='" + q + "'");
					JOptionPane.showMessageDialog(null, "Updated Successfully");
					setVisible(false);

				} catch (Exception e2) {
					// TODO: handle exception
					e2.printStackTrace();
				}
			}
		});

		JButton Back = new JButton("BACK");
		Back.setBounds(168, 378, 89, 23);
		Back.setBackground(Color.black);
		Back.setForeground(Color.white);
		panel.add(Back);
		Back.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setVisible(false);
			}
		});
		setSize(950, 500);
		setLocation(400, 250);
		setLayout(null);
		setVisible(true);

	}

	public static void main(String[] args) {
		new PatientDetails();
	}

}
