import java.awt.*;
import java.util.List;
import java.util.Optional;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class NikonLensesFrame extends JFrame {
    private final LensService service;
    private final CardLayout cardLayout;
    private final JPanel mainPanel;
    private DefaultTableModel tableModel;

    private JTextField tfInsertId, tfInsertModel, tfInsertPrice, tfInsertQty;
    private JComboBox<String> cbInsertMount, cbInsertType;

    private JTextField tfUpdateId, tfUpdateModel, tfUpdatePrice, tfUpdateQty;
    private JComboBox<String> cbUpdateMount, cbUpdateType;

    private JTextField tfDeleteId;

    public NikonLensesFrame(LensService service) {
        this.service = service;

        setTitle("Фотографски обективи Nikon (Z/F) | Дейвид Мариянов Пинджев, ФН: 24180272");
        setSize(900, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initMenu();

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createSelectPanel(), "SELECT");
        mainPanel.add(createInsertPanel(), "INSERT");
        mainPanel.add(createUpdatePanel(), "UPDATE");
        mainPanel.add(createDeletePanel(), "DELETE");

        getContentPane().add(mainPanel);
        loadData();
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Операции");

        JMenuItem itemSelect = new JMenuItem("Каталог обективи (SELECT)");
        JMenuItem itemInsert = new JMenuItem("Добавяне (INSERT)");
        JMenuItem itemUpdate = new JMenuItem("Редактиране (UPDATE)");
        JMenuItem itemDelete = new JMenuItem("Изтриване (DELETE)");
        JMenuItem itemAbout = new JMenuItem("За проекта");
        JMenuItem itemExit = new JMenuItem("Изход");

        itemSelect.addActionListener(e -> {
            loadData();
            cardLayout.show(mainPanel, "SELECT");
        });
        itemInsert.addActionListener(e -> cardLayout.show(mainPanel, "INSERT"));
        itemUpdate.addActionListener(e -> cardLayout.show(mainPanel, "UPDATE"));
        itemDelete.addActionListener(e -> cardLayout.show(mainPanel, "DELETE"));
        itemAbout.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "Тема: Фотографски обективи за Nikon (Z и F mount)\n"
                + "Изготвил: Дейвид Мариянов Пинджев\n"
                + "Факултетен номер: 24180272\n"
                + "Група: 1970",
            "За проекта",
            JOptionPane.INFORMATION_MESSAGE
        ));
        itemExit.addActionListener(e -> System.exit(0));

        menu.add(itemSelect);
        menu.add(itemInsert);
        menu.add(itemUpdate);
        menu.add(itemDelete);
        menu.addSeparator();
        menu.add(itemAbout);
        menu.add(itemExit);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    private JPanel createSelectPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Модел обектив", "Mount", "Тип", "Цена (лв.)", "Наличност", "Статус"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(1).setPreferredWidth(290);
        table.getColumnModel().getColumn(2).setPreferredWidth(55);
        table.getColumnModel().getColumn(3).setPreferredWidth(75);
        table.getColumnModel().getColumn(4).setPreferredWidth(95);
        table.getColumnModel().getColumn(5).setPreferredWidth(80);
        table.getColumnModel().getColumn(6).setPreferredWidth(110);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnRefresh = new JButton("Обнови данните");
        btnRefresh.addActionListener(e -> loadData());
        panel.add(btnRefresh, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createInsertPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 60, 25, 60));

        tfInsertId = new JTextField();
        tfInsertModel = new JTextField();
        cbInsertMount = new JComboBox<>(new String[]{"Z", "F"});
        cbInsertType = new JComboBox<>(new String[]{"Прайм", "Варио"});
        tfInsertPrice = new JTextField();
        tfInsertQty = new JTextField();

        panel.add(new JLabel("ID:"));
        panel.add(tfInsertId);
        panel.add(new JLabel("Модел обектив:"));
        panel.add(tfInsertModel);
        panel.add(new JLabel("Mount:"));
        panel.add(cbInsertMount);
        panel.add(new JLabel("Тип обектив:"));
        panel.add(cbInsertType);
        panel.add(new JLabel("Цена (евро):"));
        panel.add(tfInsertPrice);
        panel.add(new JLabel("Наличност (бр.):"));
        panel.add(tfInsertQty);

        JButton btnSave = new JButton("Добави обектив");
        btnSave.addActionListener(e -> insertData());
        panel.add(new JLabel());
        panel.add(btnSave);

        return panel;
    }

    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 60, 25, 60));

        tfUpdateId = new JTextField();
        tfUpdateModel = new JTextField();
        cbUpdateMount = new JComboBox<>(new String[]{"Z", "F"});
        cbUpdateType = new JComboBox<>(new String[]{"Прайм", "Варио"});
        tfUpdatePrice = new JTextField();
        tfUpdateQty = new JTextField();

        JPanel idRow = new JPanel(new BorderLayout(5, 0));
        idRow.add(tfUpdateId, BorderLayout.CENTER);
        JButton btnLoad = new JButton("Зареди");
        btnLoad.addActionListener(e -> loadRecordForUpdate());
        idRow.add(btnLoad, BorderLayout.EAST);

        panel.add(new JLabel("ID на обектив за редакция:"));
        panel.add(idRow);
        panel.add(new JLabel("Модел:"));
        panel.add(tfUpdateModel);
        panel.add(new JLabel("Mount:"));
        panel.add(cbUpdateMount);
        panel.add(new JLabel("Тип:"));
        panel.add(cbUpdateType);
        panel.add(new JLabel("Цена (лв.):"));
        panel.add(tfUpdatePrice);
        panel.add(new JLabel("Количество (бр.):"));
        panel.add(tfUpdateQty);

        JButton btnUpdate = new JButton("Запази промените");
        btnUpdate.addActionListener(e -> updateData());
        panel.add(new JLabel());
        panel.add(btnUpdate);

        return panel;
    }

    private JPanel createDeletePanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 50));

        tfDeleteId = new JTextField(12);
        JButton btnDelete = new JButton("Изтрий по ID");
        btnDelete.addActionListener(e -> deleteData());

        panel.add(new JLabel("Въведете ID за изтриване:"));
        panel.add(tfDeleteId);
        panel.add(btnDelete);

        return panel;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Lens> lenses = service.getAll();
            for (Lens lens : lenses) {
                tableModel.addRow(new Object[]{
                    lens.getId(),
                    lens.getModel(),
                    lens.getMount(),
                    lens.getLensType(),
                    String.format("%.2f", lens.getPrice()),
                    lens.getQty(),
                    lens.getStatus()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Грешка при четене: " + ex.getMessage());
        }
    }

    private void loadRecordForUpdate() {
        try {
            int id = Integer.parseInt(tfUpdateId.getText().trim());
            Optional<Lens> lensOpt = service.findById(id);
            if (lensOpt.isPresent()) {
                Lens lens = lensOpt.get();
                tfUpdateModel.setText(lens.getModel());
                cbUpdateMount.setSelectedItem(lens.getMount());
                cbUpdateType.setSelectedItem(lens.getLensType());
                tfUpdatePrice.setText(String.valueOf(lens.getPrice()));
                tfUpdateQty.setText(String.valueOf(lens.getQty()));
            } else {
                JOptionPane.showMessageDialog(this, "Не е намерен обектив с такова ID.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Грешка при зареждане: " + ex.getMessage());
        }
    }

    private void insertData() {
        try {
            Lens lens = new Lens(
                Integer.parseInt(tfInsertId.getText().trim()),
                tfInsertModel.getText().trim(),
                (String) cbInsertMount.getSelectedItem(),
                (String) cbInsertType.getSelectedItem(),
                Double.parseDouble(tfInsertPrice.getText().trim().replace(',', '.')),
                Integer.parseInt(tfInsertQty.getText().trim())
            );
            if (service.addLens(lens)) {
                JOptionPane.showMessageDialog(this, "Обективът е добавен успешно!");
                tfInsertId.setText("");
                tfInsertModel.setText("");
                tfInsertPrice.setText("");
                tfInsertQty.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Грешка при добавяне: " + ex.getMessage());
        }
    }

    private void updateData() {
        try {
            Lens lens = new Lens(
                Integer.parseInt(tfUpdateId.getText().trim()),
                tfUpdateModel.getText().trim(),
                (String) cbUpdateMount.getSelectedItem(),
                (String) cbUpdateType.getSelectedItem(),
                Double.parseDouble(tfUpdatePrice.getText().trim().replace(',', '.')),
                Integer.parseInt(tfUpdateQty.getText().trim())
            );
            if (service.updateLens(lens)) {
                JOptionPane.showMessageDialog(this, "Записът е обновен! Статус: " + lens.getAvailabilityStatus());
                loadData();
                cardLayout.show(mainPanel, "SELECT");
            } else {
                JOptionPane.showMessageDialog(this, "Не е намерен обектив с такова ID.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Грешка при редакция: " + ex.getMessage());
        }
    }

    private void deleteData() {
        try {
            int id = Integer.parseInt(tfDeleteId.getText().trim());
            if (service.removeLens(id)) {
                JOptionPane.showMessageDialog(this, "Обективът е изтрит успешно!");
                tfDeleteId.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Не е намерен обектив с такова ID.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Грешка при изтриване: " + ex.getMessage());
        }
    }
}