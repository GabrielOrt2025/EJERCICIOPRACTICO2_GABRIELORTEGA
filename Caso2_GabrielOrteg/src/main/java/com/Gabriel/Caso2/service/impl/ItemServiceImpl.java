/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.service.impl;

import com.Gabriel.Caso2.dao.FacturaDao;
import com.Gabriel.Caso2.dao.VentaDao;
import com.Gabriel.Caso2.domain.Usuario;
import com.Gabriel.Caso2.domain.Factura;
import com.Gabriel.Caso2.domain.Item;
import com.Gabriel.Caso2.domain.Venta;
import com.Gabriel.Caso2.service.ItemService;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.Gabriel.Caso2.dao.PeliculaDao;
import com.Gabriel.Caso2.dao.UsuarioDao;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private HttpSession session;

    @Autowired
    private UsuarioDao usuarioDao;
    @Autowired
    private PeliculaDao peliculaDao; // Antes ProductoDao
    @Autowired
    private FacturaDao facturaDao;
    @Autowired
    private VentaDao ventaDao;

    @Override
    public List<Item> gets() {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        return listaItems;
    }

    @Override
    public Item get(Item item) {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        if (listaItems != null) {
            for (Item i : listaItems) {
                if (Objects.equals(i.getIdPelicula(), item.getIdPelicula())) {
                    return i;
                }
            }
        }
        return null;
    }

    @Override
    public void delete(Item item) {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        if (listaItems != null) {
            var posicion = -1;
            var existe = false;
            for (var i : listaItems) {
                posicion++;
                if (Objects.equals(i.getIdPelicula(), item.getIdPelicula())) {
                    existe = true;
                    break;
                }
            }
            if (existe) {
                listaItems.remove(posicion);
                session.setAttribute("listaItems", listaItems);
            }
        }
    }

    @Override
    public void save(Item item) {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        if (listaItems == null) {
            listaItems = new ArrayList<>();
        }
        var existe = false;
        for (var i : listaItems) {
            if (Objects.equals(i.getIdPelicula(), item.getIdPelicula())) {
                existe = true;
                if (i.getCantidad() < i.getBoletosDisponibles()) {
                    i.setCantidad(i.getCantidad() + 1);
                }
                break;
            }
        }
        if (!existe) {
            item.setCantidad(1);
            listaItems.add(item);
        }
        session.setAttribute("listaItems", listaItems);
    }

    @Override
    public void update(Item item) {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        if (listaItems != null) {
            for (var i : listaItems) {
                if (Objects.equals(i.getIdPelicula(), item.getIdPelicula())) {
                    i.setCantidad(item.getCantidad());
                    session.setAttribute("listaItems", listaItems);
                    break;
                }
            }
        }
    }

    @Override
    public void facturar() {
        // Obtener el usuario autenticado
        String username = "";
        var principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (principal instanceof UserDetails userDetails) {
            username = userDetails.getUsername();
        } else if (principal != null) {
            username = principal.toString();
        }

        if (username.isBlank()) {
            System.out.println("username en blanco...");
            return;
        }

        Usuario usuario = usuarioDao.findByUsername(username);
        if (usuario == null) {
            System.out.println("Usuario no existe en usuarios...");
            return;
        }

        // Registrar la factura
        Factura factura = new Factura();
        factura.setIdUsuario(usuario.getIdUsuario());
        factura = facturaDao.save(factura);

        // Registrar las ventas de cada película
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        if (listaItems != null) {
            double total = 0;
            for (Item i : listaItems) {
                var pelicula = peliculaDao.getReferenceById(i.getIdPelicula());
                if (pelicula.getBoletosDisponibles() >= i.getCantidad()) {
                    Venta venta = new Venta();
                    venta.setIdFactura(factura.getIdFactura());
                    venta.setIdPelicula(i.getIdPelicula());
                    venta.setPrecio(i.getPrecioEntrada());
                    venta.setCantidad(i.getCantidad());
                    ventaDao.save(venta);

                    // Actualizar boletos disponibles
                    pelicula.setBoletosDisponibles(pelicula.getBoletosDisponibles() - i.getCantidad());
                    peliculaDao.save(pelicula);

                    total += i.getCantidad() * i.getPrecioEntrada();
                }
            }

            // Registrar total en la factura
            factura.setTotal(total);
            facturaDao.save(factura);

            // Limpiar carrito
            listaItems.clear();
            session.setAttribute("listaItems", listaItems);
        }
    }

    @Override
    public double getTotal() {
        @SuppressWarnings("unchecked")
        List<Item> listaItems = (List<Item>) session.getAttribute("listaItems");
        double total = 0;
        if (listaItems != null) {
            for (Item i : listaItems) {
                total += i.getCantidad() * i.getPrecioEntrada();
            }
        }
        return total;
    }
}
