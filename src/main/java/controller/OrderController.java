package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.Orden;
import org.example.Searcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import view.OrderView;

import javax.swing.*;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    // Atributo de clase OrderView
    private OrderView view;

    // Lista de orders
    private List<Orden> listaProductos;
    // Atributo de clase Searcher
    private Searcher searcher;

    private File jsonFile;
    private ObjectMapper mapper = new ObjectMapper();

    public OrderController(OrderView view, List<Orden> orders, File jsonFile) {
        // Initialize attributes
        this.view = view;
        this.listaProductos = orders;
        this.jsonFile = jsonFile;

        refreshIds();

        this.view.getSearchButton().addActionListener(e -> buscarPedido());
        this.view.getCreateButton().addActionListener(e -> crearPedido());
        this.view.getDeleteButton().addActionListener(e -> borrarPedido());
        this.view.getEditButton().addActionListener(e -> editarPedido());
    }

    private void refreshIds() {
        List<String> ids = new ArrayList<>();
        if (listaProductos != null) {
            for (Orden o : listaProductos) {
                ids.add(o.getidPedido());
            }
        }
        view.setOrderIds(ids);
    }

    private void guardarJson() {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, listaProductos);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error al guardar JSON: " + e.getMessage());
        }
    }

    private void buscarPedido() {
        String id = view.getSearchId().trim();
        Orden encontrada = listaProductos.stream()
                .filter(o -> o.getidPedido().equalsIgnoreCase(id))
                .findFirst().orElse(null);
        if (encontrada != null) {
            log.debug("Order encontrada: {}", id);
        } else {
            log.debug("Order no encontrada con ID: {}", id);
        }
        view.displayOrder(encontrada, obtenerTipoCambioEurAUsd());
    }

    private void crearPedido() {
        Orden nueva = view.showCreateDialog();
        if (nueva == null) return;

        boolean existe = listaProductos.stream()
                .anyMatch(o -> o.getidPedido().equalsIgnoreCase(nueva.getidPedido()));
        if (existe) {
            JOptionPane.showMessageDialog(view, "El ID ya existe. Debe ser único.");
            return;
        }
        listaProductos.add(nueva);
        guardarJson();
        refreshIds();
        view.displayOrder(nueva, obtenerTipoCambioEurAUsd());
    }

    private void borrarPedido() {
        String id = view.getSearchId().trim();
        Orden encontrada = listaProductos.stream()
                .filter(o -> o.getidPedido().equalsIgnoreCase(id))
                .findFirst().orElse(null);
        if (encontrada == null) {
            JOptionPane.showMessageDialog(view, "Selecciona o busca un pedido válido para borrar.");
            return;
        }
        listaProductos.remove(encontrada);
        guardarJson();
        refreshIds();
        view.clearResult();
    }

    private void editarPedido() {
        String id = view.getSearchId().trim();
        Orden encontrada = listaProductos.stream()
                .filter(o -> o.getidPedido().equalsIgnoreCase(id))
                .findFirst().orElse(null);
        if (encontrada == null) {
            JOptionPane.showMessageDialog(view, "Busca primero un pedido para editarlo.");
            return;
        }
        if (view.showEditDialog(encontrada)) {
            guardarJson();
            view.displayOrder(encontrada, obtenerTipoCambioEurAUsd());
        }
    }

    public double obtenerTipoCambioEurAUsd() {
        try {
            URL url = new URL("https://open.er-api.com/v6/latest/EUR");
            HttpURLConnection request = (HttpURLConnection) url.openConnection();
            request.setRequestMethod("GET");
            request.connect();

            Scanner scanner = new Scanner(url.openStream());
            String response = scanner.useDelimiter("\\A").next();
            scanner.close();

            String searchKey = "USD:";
            int startIndex = response.indexOf(searchKey) + searchKey.length();
            int endIndex = response.indexOf(",", startIndex);

            return Double.parseDouble(response.substring(startIndex, endIndex).trim());

        } catch (Exception e) {
            System.err.println("Error en API de cambio. Usando fallback.");
            return 1.05;
        }
    }
}


