package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;


public class ComboTest {
	
	private Combo combo1;
	private ProductoMenu producto1;
	private ProductoMenu producto2;
	private ProductoMenu producto3;
	private ArrayList<ProductoMenu> items1;

	@BeforeEach
	void setUp() throws Exception
	{
		producto1 = new ProductoMenu("Hamburguesa", 30000);
		producto2 = new ProductoMenu("Papas fritas", 10000);
		producto3 = new ProductoMenu("Bebida Gaseosa", 10000);
		
		items1 = new ArrayList<ProductoMenu>();
		
		items1.add(producto1);
		items1.add(producto2);
		items1.add(producto3);
		
		combo1 = new Combo("Cajita Feliz", 0.2, items1);
	}
	@Test
	void testGetNombre()
	{
		assertEquals("Cajita Feliz", combo1.getNombre(), "El nombre del combo no es el esperado.");
	}
	@Test
	void testGetPrecio()
	{
		int precio = (int) ((producto1.getPrecio() + producto2.getPrecio() + producto3.getPrecio()) * 0.2);
		assertEquals(precio, combo1.getPrecio(), "El precio del combo no es el esperado");
	}
	@Test
	void testGenerarTextoFactura() {
		StringBuffer sb = new StringBuffer();
		sb.append("Combo Cajita Feliz" + "\n");
		sb.append(" Descuento: 0.2" + "\n");
		sb.append("            " + combo1.getPrecio() + "\n");
		
		String facturaEsperada = sb.toString();
		assertEquals(facturaEsperada, combo1.generarTextoFactura(), "La factura no se genero de la manera correcta");
	}

}
