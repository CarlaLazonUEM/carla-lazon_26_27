package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.example.Main;
import model.Orden;
import org.example.Searcher;
import view.OrderView;

public class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    //Atributo de clase OrderView
    private OrderView view;

    //Lista de orders
    private List<Orden> listaProductos;
    //Atributo de clase Searcher
    private Searcher searcher;

    public OrderController(OrderView view, List<Orden> orders) {
        //Initialize attributes
        this.view = view;
        this.listaProductos = orders;
        this.searcher = new Searcher();

        //Adding action listener to the search button, call searchOrder on click
        this.view.getSearchButton().addActionListener(e -> searchOrder());
    }

    private void searchOrder() {
        String id = view.getSearchId();
        //... display order if found, else display "Order not found."
        Orden orderEncontrada = null;
        if (listaProductos != null && id != null) {
            for (Orden order : listaProductos) {
                if (id.trim().equalsIgnoreCase(order.getidPedido())) {
                    orderEncontrada = order;
                    break;
                }
            }
        }

        if (orderEncontrada != null) {
            // Muestra los datos de la orden
            view.displayOrder(orderEncontrada, 0.0);
            log.debug("Order encontrada: {}", id);
        } else {
            view.displayOrder(null, 0.0);
            log.debug("Order no encontrada con ID: {}", id);
        }
    }
}


