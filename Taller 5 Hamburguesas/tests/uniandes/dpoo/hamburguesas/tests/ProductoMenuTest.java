package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {
	private ProductoMenu producto1;
	
	@BeforeEach
	void setUp ()
	{
		producto1 = new ProductoMenu("Botella de agua", 2500);
	}
	@Test
	void testGetNombre() {
		assertEquals("Botella de agua", producto1.getNombre(), "El nombre del producto no es el esperado.");
	}
	@Test
	void testGetPrecio() {
		assertEquals(2500, producto1.getPrecio(), "El precio del producto no es el esperado.");
	}
	//TODO: AÑADIR TEST PARA AGREGAR TEXTO FACTURA
	

}
