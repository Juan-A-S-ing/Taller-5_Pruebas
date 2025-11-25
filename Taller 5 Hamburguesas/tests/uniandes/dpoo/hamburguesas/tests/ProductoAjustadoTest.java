package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
public class ProductoAjustadoTest {
	private ProductoMenu productoBase;
	private ProductoAjustado productoAjustado;
	
	@BeforeEach
	void setUp() {
		ProductoMenu productoBase = new ProductoMenu("Cheeseburger", 30000);
		productoAjustado = new ProductoAjustado(productoBase);
	}
	@Test
	void testGetNombre() {
		assertEquals("Cheeseburger", productoAjustado.getNombre(), "El nombre del producto no es el esperado.");
	}
	@Test
	void testGetPrecio
	@Test
	void testGenerarTextoFactura() {
		StringBuffer sb = new StringBuffer( );
        sb.append(productoBase);
        for( Ingrediente ing : agregados )
        {
            sb.append( "    +" + ing.getNombre( ) );
            sb.append( "                " + ing.getCostoAdicional( ) );
        }
	}

}
