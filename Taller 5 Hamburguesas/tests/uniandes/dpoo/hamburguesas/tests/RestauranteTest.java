package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.io.File;

import uniandes.dpoo.hamburguesas.excepciones.HamburguesaException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class RestauranteTest {
	private Restaurante restaurante;
	@BeforeEach
	void setUp() {
		restaurante = new Restaurante();
	}
	@Test
	void testGetPedidoEnCurso() throws YaHayUnPedidoEnCursoException {
		restaurante.iniciarPedido("Juan", "La Candelaria");
		assertEquals(new Pedido("Juan", "La Candelaria"), restaurante.getPedidoEnCurso(), "El pedido en curso no fue el esperado.");
	}
	@Test
	void testGetPedidos() throws YaHayUnPedidoEnCursoException, NoHayPedidoEnCursoException, IOException{
		restaurante.iniciarPedido("Pedro", "Teusaquillo");
		restaurante.cerrarYGuardarPedido();
		
		restaurante.iniciarPedido("Luis", "Ternera");
		restaurante.cerrarYGuardarPedido();
		
		ArrayList<Pedido> pedidosEsperados = new ArrayList<Pedido>();
		Pedido pedido1 = new Pedido("Pedro", "Teusaquillo");
		Pedido pedido2 = new Pedido("Luis", "Ternera");
		pedidosEsperados.add(pedido1);
		pedidosEsperados.add(pedido2);
		
		assertEquals(pedidosEsperados, restaurante.getPedidos(), "Los pedidos guardados no coinciden con los esperados.");
	}
	@Test
	void testGetMenuBase() throws NumberFormatException, HamburguesaException, IOException {
		File ingredientes = new File("data/ingredientes.txt");
		File menu = new File("data/menu.txt");
		File combos = new File("data/combos.txt");
		
		restaurante.cargarInformacionRestaurante(ingredientes, menu, combos);
		
		//CASO DESEADO
		ProductoMenu producto1 = new ProductoMenu("lechuga", 1000);
		ProductoMenu producto2 = new ProductoMenu("tomate", 1000);
		ProductoMenu producto3 = new ProductoMenu("cebolla", 1000);
		ProductoMenu producto4 = new ProductoMenu("queso mozzarella", 2500);
		ProductoMenu producto5 = new ProductoMenu("huevo", 2500);
		ProductoMenu producto6 = new ProductoMenu("queso americano", 2500);
		ProductoMenu producto7 = new ProductoMenu("tocineta express", 2500);
		ProductoMenu producto8 = new ProductoMenu("papa callejera", 2000);
		ProductoMenu producto9 = new ProductoMenu("pepinillos", 2500);
		ProductoMenu producto10 = new ProductoMenu("cebolla grille", 2500);
		ProductoMenu producto11 = new ProductoMenu("suero costeño", 3000);
		ProductoMenu producto12 = new ProductoMenu("frijol refrito", 4500);
		ProductoMenu producto13 = new ProductoMenu("queso fundido", 4500);
		ProductoMenu producto14 = new ProductoMenu("tocineta picada", 6000);
		ProductoMenu producto15 = new ProductoMenu("piña", 2500);
		
		ArrayList<ProductoMenu> menuBaseDeseado = new ArrayList<ProductoMenu>();
		menuBaseDeseado.add(producto1);
		menuBaseDeseado.add(producto2);
		menuBaseDeseado.add(producto3);
		menuBaseDeseado.add(producto4);
		menuBaseDeseado.add(producto5);
		menuBaseDeseado.add(producto6);
		menuBaseDeseado.add(producto7);
		menuBaseDeseado.add(producto8);
		menuBaseDeseado.add(producto9);
		menuBaseDeseado.add(producto10);
		menuBaseDeseado.add(producto11);
		menuBaseDeseado.add(producto12);
		menuBaseDeseado.add(producto13);
		menuBaseDeseado.add(producto14);
		menuBaseDeseado.add(producto15);
		
		assertEquals(menuBaseDeseado, restaurante.getMenuBase(), "No se encuentran los mismos productos esperados en el menú.");
	}

}
