package hospital.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class AllPatientInfo extends JFrame {

	AllPatientInfo() {
		JPanel panel = new JPanel();
		panel.setBounds(5, 5, 890, 590);
		panel.setBackground(new Color(90, 156, 163));
		panel.setLayout(null);
		add(panel);

		JTable table = new JTable();
		table.setBounds(10, 40, 900, 450);
		table.setBackground(new Color(90, 156, 163));
		table.setFont(new Font("Tahona", Font.BOLD, 14));
		panel.add(table);

		try {
			conn c = new conn();
			String q = "select * from paitent_info";
			ResultSet resultSet = c.statement.executeQuery(q);
			table.setModel(DbUtils.resultSetToTableModel(resultSet));

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		JLabel label1 = new JLabel("ID");
		label1.setBounds(31, 11, 100, 14);
		label1.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label1);

		JLabel label2 = new JLabel("Number");
		label2.setBounds(150, 9, 70, 20);
		label2.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label2);

		JLabel label3 = new JLabel("Name");
		label3.setBounds(270, 9, 70, 20);
		label3.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label3);

		JLabel label4 = new JLabel("Gender");
		label4.setBounds(360, 9, 70, 20);
		label4.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label4);

		JLabel label5 = new JLabel("Disease");
		label5.setBounds(480, 9, 70, 20);
		label5.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label5);

		JLabel label6 = new JLabel("Room");
		label6.setBounds(600, 9, 100, 20);
		label6.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label6);

		JLabel label7 = new JLabel("Time");
		label7.setBounds(700, 9, 70, 20);
		label7.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label7);

		JLabel label8 = new JLabel("Deposite");
		label8.setBounds(800, 9, 70, 20);
		label8.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label8);

		JButton button = new JButton("BACK");
		button.setBounds(450, 510, 120, 30);
		button.setBackground(Color.BLACK);
		button.setForeground(Color.white);
		panel.add(button);
		button.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				setVisible(false);
			}
		});

		setSize(900, 600);
		setLocation(300, 200);
		setLayout(null);
		setVisible(true);
	}

	public static void main(String[] args) {
		new AllPatientInfo();
	}

}
