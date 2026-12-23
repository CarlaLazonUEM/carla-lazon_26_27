package view;
import javax.swing.*;
import model.Orden;
import model.Article;
import java.awt.*;
public class OrderView extends JFrame {
    private JTextField searchField = new JTextField(10);
    private JButton searchButton = new JButton("Search");
    private JTextArea resultArea = new JTextArea(10, 40);
    private DefaultListModel<String> idsListModel = new DefaultListModel<>();
    private JList<String> idsList = new JList<>(idsListModel);
    private JButton createButton = new JButton("Crear Pedido");
    private JButton deleteButton = new JButton("Borrar Pedido");
    private JButton editButton = new JButton("Editar Pedido");

    public OrderView() {
        setTitle("Order Management");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        //add new JLabel("Order ID:");
        add(new JLabel("Order ID:"));
        //add to view the search field
        add(searchField);
        // add to view the search button
        add(searchButton);
        // add to view the result area inside a JScrollPane
        add(new JScrollPane(resultArea));

        idsList.setPreferredSize(new Dimension(100, 160));
        idsList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && idsList.getSelectedValue() != null) {
                searchField.setText(idsList.getSelectedValue());
            }
        });
        add(new JScrollPane(idsList));
        add(createButton);
        add(deleteButton);
        add(editButton);

        pack();
        setVisible(true);
        try {
            java.awt.Image icon = java.awt.Toolkit.getDefaultToolkit().getImage("app.png");
            this.setIconImage(icon);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el icono app.png: " + e.getMessage());
        }
    }
    public String getSearchId() {
        //...
        return searchField.getText();
    }

    public JButton getSearchButton() {
        //...
        return searchButton;
    }
    public void displayOrder(Orden order, double rate) {
        //Display order details in resultArea
        if (order != null) {
            double totalEuros = order.getDiscountedTotal(rate);
            double tipoCambio = 1.05;
            double totalDolares = totalEuros * tipoCambio;
            String textoMostrar = order.toString() +
                    String.format("Total: %.2f € / %.2f $", totalEuros, totalDolares);
            resultArea.setText(textoMostrar);
        } else {
            resultArea.setText("Order no encontrada.");
        }
    }
    public JButton getCreateButton() { return createButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getEditButton() { return editButton; }

    public void setOrderIds(java.util.List<String> ids) {
        idsListModel.clear();
        for (String id : ids) idsListModel.addElement(id);
    }

    public void clearResult() {
        resultArea.setText("");
        searchField.setText("");
    }

    public Orden showCreateDialog() {
        JTextField idField = new JTextField(10);
        DefaultListModel<Article> tempModel = new DefaultListModel<>();
        JTextField nombreF = new JTextField(10);
        JTextField precioF = new JTextField(6);
        JTextField cantF = new JTextField(4);
        JTextField descF = new JTextField(4);
        JButton addArtBtn = new JButton("Añadir artículo");

        addArtBtn.addActionListener(e -> {
            try {
                Article a = new Article();
                a.setNombre(nombreF.getText().trim());
                a.setPrecio(Double.parseDouble(precioF.getText().trim()));
                a.setCantidad(Integer.parseInt(cantF.getText().trim()));
                a.setDescuento(Double.parseDouble(descF.getText().trim()));
                tempModel.addElement(a);
                nombreF.setText(""); precioF.setText(""); cantF.setText(""); descF.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Datos de artículo no válidos.");
            }
        });

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JPanel top = new JPanel();
        top.add(new JLabel("ID Único:")); top.add(idField);
        panel.add(top, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2));
        form.add(new JLabel("Nombre:")); form.add(nombreF);
        form.add(new JLabel("Precio:")); form.add(precioF);
        form.add(new JLabel("Cantidad:")); form.add(cantF);
        form.add(new JLabel("Descuento:")); form.add(descF);
        form.add(new JLabel("")); form.add(addArtBtn);
        panel.add(form, BorderLayout.CENTER);
        panel.add(new JScrollPane(new JList<>(tempModel)), BorderLayout.SOUTH);

        if (JOptionPane.showConfirmDialog(this, panel, "Nuevo Pedido", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            if (idField.getText().trim().isEmpty() || tempModel.isEmpty()) return null;
            java.util.List<Article> lista = new java.util.ArrayList<>();
            for (int i = 0; i < tempModel.size(); i++) lista.add(tempModel.getElementAt(i));
            Orden nueva = new Orden();
            nueva.setidPedido(idField.getText().trim());
            nueva.setArticulos(lista);
            return nueva;
        }
        return null;
    }

    public boolean showEditDialog(Orden order) {
        java.util.List<Article> arts = order.getArticulos();
        if (arts == null || arts.isEmpty()) return false;

        JPanel panel = new JPanel(new GridLayout(arts.size() + 1, 3, 5, 5));
        panel.add(new JLabel("Artículo"));
        panel.add(new JLabel("Cantidad"));
        panel.add(new JLabel("Descuento"));

        JTextField[] cants = new JTextField[arts.size()];
        JTextField[] descs = new JTextField[arts.size()];
        for (int i = 0; i < arts.size(); i++) {
            panel.add(new JLabel(arts.get(i).getNombre()));
            cants[i] = new JTextField(String.valueOf(arts.get(i).getCantidad()));
            descs[i] = new JTextField(String.valueOf(arts.get(i).getDescuento()));
            panel.add(cants[i]);
            panel.add(descs[i]);
        }

        if (JOptionPane.showConfirmDialog(this, panel, "Editar Pedido " + order.getidPedido(), JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                for (int i = 0; i < arts.size(); i++) {
                    arts.get(i).setCantidad(Integer.parseInt(cants[i].getText().trim()));
                    arts.get(i).setDescuento(Double.parseDouble(descs[i].getText().trim()));
                }
                return true;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Valores numéricos inválidos.");
            }
        }
        return false;
    }
}

