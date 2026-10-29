package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Orden;
import controller.OrderController;
import view.OrderView;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.List;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("orders.json");

            if (inputStream == null) {
                log.error("No se encontró el fichero orders.json");
                return;
            }

            List<Orden> orders = objectMapper.readValue(inputStream, new TypeReference<List<Orden>>() {});

            for (Orden order : orders) {
                log.debug("Loaded order: {}", order.getidPedido());
            }

            OrderView view = new OrderView();
            new OrderController(view, orders);

        } catch (Exception e) {
            log.error("Error al iniciar la aplicación", e);
        }
    }
}