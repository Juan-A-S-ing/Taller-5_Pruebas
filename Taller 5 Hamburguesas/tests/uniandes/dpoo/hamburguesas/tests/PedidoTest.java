package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.Producto;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import java.util.ArrayList;
import java.io.File;


public class PedidoTest {
	private Pedido pedido1;
	private static final String CARPETA_FACTURAS = "./facturas/";
	private static final String PREFIJO_FACTURAS = "factura_";
	@BeforeEach
	void setUp() 
	{
		pedido1 = new Pedido("Robert Robertson", "Avenida del Mar, Edificio Atlantis");
	}
	@Test
	void testGetIdPedido()
	{
		assertEquals(1, pedido1.getIdPedido(), "Resultado esperado no concuerda con el verdadero");
	}
	@Test
	void testGetNombreCliente()
	{
		assertEquals("Robert Robertson", pedido1.getNombreCliente(), "El nombre del cliente no es el esperado.");
	}
	@Test
	void testGetPrecioTotalPedido()
	{
		Producto producto1 = new ProductoMenu("Hamburguesa", 30000);
		Producto producto2 = new ProductoMenu("Botella de agua", 2000);
		pedido1.agregarProducto(producto1);
		pedido1.agregarProducto(producto2);
		
		int precioNetoPedido = producto1.getPrecio() + producto2.getPrecio();
		int precioIVAPedido = (int)(precioNetoPedido * 0.19);
		assertEquals(precioNetoPedido + precioIVAPedido, pedido1.getPrecioTotalPedido(), "El precio total del pedido no es el esperado.");
	}
	@Test
	void testGenerarTextoFactura() {
		Producto producto1 = new ProductoMenu("Hamburguesa", 30000);
		Producto producto2 = new ProductoMenu("Botella de agua", 2000);
		pedido1.agregarProducto(producto1);
		pedido1.agregarProducto(producto2);
		
		StringBuffer sb = new StringBuffer();
		int precioNetoPedido = producto1.getPrecio() + producto2.getPrecio();
		int precioIVAPedido = (int) (precioNetoPedido * 0.19);
		int precioTotalPedido = precioNetoPedido + precioIVAPedido;
		sb.append( "Cliente: " + "Robert Robertson" + "\n" );
        sb.append( "Dirección: " + "Avenida del Mar, Edificio Atlantis" + "\n" );
        sb.append( "----------------\n" );
        sb.append(producto1.generarTextoFactura());
        sb.append(producto2.generarTextoFactura());
        sb.append( "----------------\n" );
        sb.append( "Precio Neto:  " + precioNetoPedido + "\n" );
        sb.append( "IVA:          " + precioIVAPedido + "\n" );
        sb.append( "Precio Total: " + precioTotalPedido + "\n" );
        
        String facturaEsperada = sb.toString();
        
        assertEquals(facturaEsperada, pedido1.generarTextoFactura(), "No se pudo generar la factura como se había previsto.");
        
	}
	@Test
	void testGuardarFactura() {
		Producto producto1 = new ProductoMenu("Hamburguesa", 30000);
		Producto producto2 = new ProductoMenu("Botella de agua", 2000);
		pedido1.agregarProducto(producto1);
		pedido1.agregarProducto(producto2);
		
		String nombreArchivo = PREFIJO_FACTURAS + pedido1.getIdPedido() + ".txt";
		File nuevoArchivo = new File(CARPETA_FACTURAS + nombreArchivo);
		assertDoesNotThrow(() -> pedido1.guardarFactura(nuevoArchivo));
	}

}
