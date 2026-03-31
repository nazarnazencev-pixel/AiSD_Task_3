package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainWindow::new);
    }
}

class MainWindow extends JFrame {

    private JTextField pathField;
    private JTextField extField;

    private JRadioButton queueRadio;
    private JRadioButton stackRadio;

    private JRadioButton standardImplRadio;
    private JRadioButton customImplRadio;

    private DefaultListModel<String> listModel;
    private JLabel statusLabel;

    public MainWindow() {
        setTitle("Поиск файлов по расширению");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 8, 6));
        inputPanel.setBorder(new EmptyBorder(10, 10, 4, 10));

        pathField = new JTextField(System.getProperty("user.dir"));
        extField  = new JTextField("java");

        inputPanel.add(new JLabel("Путь к папке:"));
        inputPanel.add(pathField);
        inputPanel.add(new JLabel("Расширение:"));
        inputPanel.add(extField);

        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        modePanel.setBorder(new EmptyBorder(0, 10, 0, 10));

        queueRadio = new JRadioButton("Очередь ", true);
        stackRadio  = new JRadioButton("Стек ");
        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(queueRadio);
        modeGroup.add(stackRadio);

        modePanel.add(new JLabel("Режим:"));
        modePanel.add(queueRadio);
        modePanel.add(stackRadio);

        JPanel implPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        implPanel.setBorder(new EmptyBorder(0, 10, 0, 10));

        standardImplRadio = new JRadioButton("ArrayDeque (Java)", true);
        customImplRadio   = new JRadioButton("SimpleDeque (самописная)");
        ButtonGroup implGroup = new ButtonGroup();
        implGroup.add(standardImplRadio);
        implGroup.add(customImplRadio);

        implPanel.add(new JLabel("Реализация:"));
        implPanel.add(standardImplRadio);
        implPanel.add(customImplRadio);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        btnPanel.setBorder(new EmptyBorder(0, 10, 4, 10));

        JButton searchBtn = new JButton("Найти");
        searchBtn.setFont(searchBtn.getFont().deriveFont(Font.BOLD));
        searchBtn.addActionListener(e -> runSearch());
        btnPanel.add(searchBtn);

        listModel = new DefaultListModel<>();
        JList<String> resultList = new JList<>(listModel);
        resultList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(resultList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Результаты"));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new EmptyBorder(0, 10, 0, 10));
        centerPanel.add(scrollPane);

        statusLabel = new JLabel("Введите путь, расширение и нажмите «Найти»");
        statusLabel.setBorder(new EmptyBorder(4, 12, 6, 10));
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.ITALIC));

        JPanel topBlock = new JPanel(new BorderLayout());
        topBlock.add(inputPanel, BorderLayout.NORTH);

        JPanel radioBlock = new JPanel(new GridLayout(3, 1));
        radioBlock.add(modePanel);
        radioBlock.add(implPanel);
        radioBlock.add(btnPanel);
        topBlock.add(radioBlock, BorderLayout.SOUTH);

        add(topBlock, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void runSearch() {
        String path = pathField.getText().trim();
        String ext  = extField.getText().trim().replaceAll("^\\.", "");

        if (path.isEmpty() || !new File(path).isDirectory()) {
            JOptionPane.showMessageDialog(this,
                    "Указанная папка не существует!", "Ошибка", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (ext.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Введите расширение файла!", "Ошибка", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean useStack = stackRadio.isSelected();
        boolean useCustom = customImplRadio.isSelected();

        String mode = useStack ? "Стек " : "Очередь";
        String impl = useCustom ? "SimpleDeque" : "ArrayDeque";

        System.out.println("Поиск файлов");
        System.out.println("  Папка:       " + path);
        System.out.println("  Расширение:  ." + ext);
        System.out.println("  Режим:       " + mode);
        System.out.println("  Реализация:  " + impl);


        List<String> results;
        results = TaskLogic.solve(ext , path, useStack, useCustom);

        if (results.isEmpty()) {
            System.out.println("Файлы не найдены.");
        } else {
            results.forEach(System.out::println);
        }

        listModel.clear();
        if (results.isEmpty()) {
            listModel.addElement("Файлы с расширением ." + ext + " не найдены ");
        } else {
            results.forEach(listModel::addElement);
        }
    }
}