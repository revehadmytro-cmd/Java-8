package ua.gui;

import ua.model.Property;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private DefaultTableModel tableModel;
    private JTable table;

    // Поля для вводу
    private JTextField tfAddress;
    private JTextField tfPrice;
    private JTextField tfArea;

    public MainFrame() {
        // 1. Налаштування вікна
        setTitle("Агенція нерухомості (Lab 8)");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // По центру екрану
        setLayout(new BorderLayout());

        // 2. Створення таблиці
        // Заголовки стовпців
        String[] columns = { "Адреса", "Ціна ($)", "Площа (м²)" };
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        // Додаємо таблицю в панель прокрутки (щоб були скроли)
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 3. Панель для додавання нових записів (знизу)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(4, 2, 5, 5)); // Сітка

        inputPanel.add(new JLabel("Адреса:"));
        tfAddress = new JTextField();
        inputPanel.add(tfAddress);

        inputPanel.add(new JLabel("Ціна:"));
        tfPrice = new JTextField();
        inputPanel.add(tfPrice);

        inputPanel.add(new JLabel("Площа:"));
        tfArea = new JTextField();
        inputPanel.add(tfArea);

        JButton btnAdd = new JButton("Додати об'єкт");
        inputPanel.add(btnAdd);

        // Кнопка очищення (для краси)
        JButton btnClear = new JButton("Очистити таблицю");
        inputPanel.add(btnClear);

        // Додаємо панель вводу вниз вікна
        add(inputPanel, BorderLayout.SOUTH);

        // 4. Логіка кнопки "Додати"
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addProperty();
            }
        });

        // Логіка кнопки "Очистити"
        btnClear.addActionListener(e -> tableModel.setRowCount(0));
    }

    private void addProperty() {
        try {
            // Зчитуємо дані з полів
            String address = tfAddress.getText();

            if (address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Введіть адресу!", "Помилка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double price = Double.parseDouble(tfPrice.getText());
            double area = Double.parseDouble(tfArea.getText());

            // Створюємо об'єкт
            Property prop = new Property(address, price, area);

            // Додаємо рядок у таблицю
            tableModel.addRow(prop.toRow());

            // Очищаємо поля
            tfAddress.setText("");
            tfPrice.setText("");
            tfArea.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ціна та площа мають бути числами!", "Помилка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}