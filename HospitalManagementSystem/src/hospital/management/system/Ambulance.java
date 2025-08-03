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

public class Ambulance extends JFrame {

	Ambulance() {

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
			String q = "select * from Ambulance";
			ResultSet resultSet = c.statement.executeQuery(q);
			table.setModel(DbUtils.resultSetToTableModel(resultSet));

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		JLabel label1 = new JLabel("Name");
		label1.setBounds(31, 11, 100, 14);
		label1.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label1);

		JLabel label2 = new JLabel("Gender");
		label2.setBounds(200, 9, 70, 20);
		label2.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label2);

		JLabel label3 = new JLabel("Car Name");
		label3.setBounds(366, 9, 100, 20);
		label3.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label3);

		JLabel label4 = new JLabel("Available");
		label4.setBounds(560, 9, 70, 20);
		label4.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label4);

		JLabel label5 = new JLabel("Loaction");
		label5.setBounds(750, 9, 70, 20);
		label5.setFont(new Font("Tahona", Font.BOLD, 16));
		panel.add(label5);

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

		new Ambulance();
	}

}
