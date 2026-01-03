package stockmanagementsystem;

import stockmanagementsystem.model.Product;
import stockmanagementsystem.service.ProductService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Inventory extends javax.swing.JFrame {
    private final ProductService services = new ProductService();
    private JTable productTable;
    private DefaultTableModel model;
    private JTextField txtName, txtDesc, txtCat, txtPrice, txtQty, txtSup;

    public Inventory() {
        setupUI();
        refreshTable();
    }

    private void setupUI() {
        setTitle("Product Inventory");
        setSize(1150, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header and Search
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel lblHeader = new JLabel(" Manage Stock Inventory", JLabel.LEFT);
        lblHeader.setFont(new Font("Tahoma", Font.BOLD, 20));
        topPanel.add(lblHeader, BorderLayout.WEST);

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JTextField searchTxt = new JTextField(15);
        JButton btnSearch = new JButton("Filter");
        btnSearch.addActionListener(e -> doSearch(searchTxt.getText()));
        searchBar.add(new JLabel("Keyword: "));
        searchBar.add(searchTxt);
        searchBar.add(btnSearch);
        topPanel.add(searchBar, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Data Table
        String[] cols = {"ID", "Product Name", "Description", "Category", "Price", "Qty", "Supplier"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        productTable = new JTable(model);
        add(new JScrollPane(productTable), BorderLayout.CENTER);

        // Sidebar Form
        JPanel sideForm = new JPanel(new GridLayout(10, 2, 8, 8));
        sideForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        sideForm.setPreferredSize(new Dimension(320, 0));

        sideForm.add(new JLabel("Name:")); txtName = new JTextField(); sideForm.add(txtName);
        sideForm.add(new JLabel("Info:")); txtDesc = new JTextField(); sideForm.add(txtDesc);
        sideForm.add(new JLabel("Type:")); txtCat = new JTextField(); sideForm.add(txtCat);
        sideForm.add(new JLabel("Rate:")); txtPrice = new JTextField(); sideForm.add(txtPrice);
        sideForm.add(new JLabel("Count:")); txtQty = new JTextField(); sideForm.add(txtQty);
        sideForm.add(new JLabel("Vendor:")); txtSup = new JTextField(); sideForm.add(txtSup);

        JButton btnAdd = new JButton("Save New");
        btnAdd.addActionListener(e -> saveAction());
        sideForm.add(btnAdd);

        JButton btnUpd = new JButton("Edit Selected");
        btnUpd.addActionListener(e -> editAction());
        sideForm.add(btnUpd);

        JButton btnDel = new JButton("Remove Item");
        btnDel.addActionListener(e -> deleteAction());
        sideForm.add(btnDel);

        JButton btnHome = new JButton("Return to Menu");
        btnHome.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            this.dispose();
        });
        sideForm.add(btnHome);

        add(sideForm, BorderLayout.WEST);
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Product> list = services.getAllProducts();
        for (Product p : list) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getDescription(), p.getCategory(), p.getPrice(), p.getQuantity(), p.getSupplier()});
        }
    }

    private void saveAction() {
        try {
            Product p = new Product(0, txtName.getText(), txtDesc.getText(), txtCat.getText(), 
                                    Double.parseDouble(txtPrice.getText()), Integer.parseInt(txtQty.getText()), txtSup.getText());
            if (services.addProduct(p)) {
                refreshTable();
                clear();
            }
        } catch (Exception x) { JOptionPane.showMessageDialog(this, "Input Error: Check numbers."); }
    }

    private void editAction() {
        int r = productTable.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Select a product first."); return; }
        int id = (int) model.getValueAt(r, 0);
        try {
            Product p = new Product(id, txtName.getText(), txtDesc.getText(), txtCat.getText(), 
                                    Double.parseDouble(txtPrice.getText()), Integer.parseInt(txtQty.getText()), txtSup.getText());
            if (services.updateProduct(p)) refreshTable();
        } catch (Exception x) { JOptionPane.showMessageDialog(this, "Input Error."); }
    }

    private void deleteAction() {
        int r = productTable.getSelectedRow();
        if (r == -1) return;
        int id = (int) model.getValueAt(r, 0);
        if (services.deleteProduct(id)) refreshTable();
    }

    private void doSearch(String key) {
        model.setRowCount(0);
        List<Product> results = services.searchProducts(key);
        for (Product p : results) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getDescription(), p.getCategory(), p.getPrice(), p.getQuantity(), p.getSupplier()});
        }
    }

    private void clear() {
        txtName.setText(""); txtDesc.setText(""); txtCat.setText(""); txtPrice.setText(""); txtQty.setText(""); txtSup.setText("");
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Inventory().setVisible(true));
    }
}
