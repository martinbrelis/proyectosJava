//estructura: public class Nombre_Clase
public class PrimerClase {
   public static void main(String[] args) {
	   
	   System.out.println("hola mundo jjfhjfh");
		// metodo es la funcion que le da funcionalidad a la clase 
		System.out.println("Primer progrma en java en udemy  ");  
		//llamo a el metodo 
		mostrarMensaje();
		//llamo al metodo mostrar numero
		mostrarNumero(5);
		System.out.println("Resultado:"+calcularMultiplicacion(10, 10)); //todas las sentencias terminan con ;
		
		//datos primitivos
		//byte -128 , 128
		//short 
		//char
		//int
		//long se almacena numeros enteros muy grandes la letra L en mayuscula 
		//float al final se debe colocar la f 
		//double
		//boolean
		
		byte b=0;
		short s= 0;
		int i=10000000;
		long l = 100001000L;
		
		float f=5.5f;
		double d=5.5;
		boolean estatus =true;
		char c='&'; //en comillas simples
		String cadena ="ddfdfdfd"; // es una clase va con comillas dobles 
		System.out.println(SegundaClase.numeroLong); //llamo a una clase y luego a la variable que esta definida como static 
	   
   }
	
	// estructura basica:public tipode_retorno nombreMetodo(parametro)
	public static void mostrarMensaje () {
		System.out.println("entrando a el metodo mostrar mensaje!!!");
	}
	public static  void mostrarNumero(int numero) {
		System.out.println(numero);
	}
	public static int  calcularMultiplicacion(int primerNumero,int segundoNumero) {
		int resultado= primerNumero*segundoNumero;
		return resultado; //linea final de codigo
	}
}
