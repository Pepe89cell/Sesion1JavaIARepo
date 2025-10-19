
package sesion1java;


public class Venta {
   public static void main(String[] args) {
      int codigo=111;
    String nombreProducto="Doritos";
    double precio=15.5;
    int cantidad=20;   
    //proceso operacion venta 
    double venta=precio*cantidad;
        System.out.println("Punto de venta\n"
                           +"\nCodigo producto:"+codigo
                           +"\nNombre producto:"+nombreProducto
                           +"\nPrecio producto:"+precio
                           +"\nCantidad de producto:"+cantidad
                           +"\nVenta:"+venta);
    }//termina main
   
    
    
}//termina clase programa 

