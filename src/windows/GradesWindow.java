package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        String[] columns = { "Subject", "Grade" };
        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };
        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        MyTextField gradeField = new MyTextField("Nota", baseTheme);
        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);

        JLabel averageLabel = new JLabel("Promedio: -");
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));

        MyPanel bottomPanel = new MyPanel(baseTheme, 10, new GridLayout(2, 3, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottomPanel.setPreferredSize(new Dimension(0, 110));
        bottomPanel.add(subjectField);
        bottomPanel.add(gradeField);
        bottomPanel.add(addButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(averageButton);
        bottomPanel.add(averageLabel);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        Runnable showAverage = () -> {
            if (table.getRowCount() == 0) {
                averageLabel.setText("No hay notas");
            } else {
                averageLabel.setText("Promedio: " + String.format("%.2f", table.getAverage()));
            }
        };

        addButton.addActionListener(e -> {
            String subject = subjectField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (subject.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La materia no puede estar vacía.");
                return;
            }

            int grade;
            try {
                grade = Integer.parseInt(gradeText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La nota debe ser un número entero.");
                return;
            }

            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "La nota debe estar entre 0 y 100.");
                return;
            }

            table.addRow(new Object[] { subject, grade });
            subjectField.setText("");
            gradeField.setText("");
            showAverage.run();
        });

        deleteButton.addActionListener(e -> {
            if (table.removeSelectedRow()) {
                showAverage.run();
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.");
            }
        });

        averageButton.addActionListener(e -> showAverage.run());

        setVisible(true);
    }
}