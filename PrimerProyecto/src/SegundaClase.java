
public class SegundaClase {
	//variables globales o de instancia se definen dentro de clase no dentro del metodo
	//se puede utilizar en todos los metodos
	
	// tipo de retorno nombre y valor
	int numeroInt = 5; //valor por defecto es 0 si no le asigno valor
	short numeroShort;//definiendo 
	byte numeroByte ;
	static long numeroLong=5L;
	public static void main(String[] args) {
		System.out.println("hola");
		
	segundoMetodo();
	segundoMetodo();
		
	//variales locales se definen dentro del metodo y solo se pueden utilizar dentro del mismo
	long nuemroLocalLong=45L; //solo tiene alcance en este metodo
	System.out.println(nuemroLocalLong);

	}
	public void primerMetodo() {
		System.out.println(this.numeroByte);   //this no funciona en metodos estaticos 
	}
	public static void segundoMetodo() {
		System.out.println(numeroLong);
	}

}
