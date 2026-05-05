package examensegundodpo;

public class Parcial {
	
	public static int potenciacion(int b, int e) throws Exception {
		if (e < 0) {
			throw new Exception("No se puede elevar a un numero negativo");
		}
		
		if (b == 0 && e == 0) {
            throw new Exception("No se puede elevar 0 a la 0" );
        }
		if (e == 0) {
            return 1;
        }

		int respuesta = 1;
		
		for (int i = 0; i < e; i++) {
            if (b != 0 && respuesta > Integer.MAX_VALUE / b) {
                throw new Exception("El total excede la capacidad");
            }
            respuesta *= b;
        }
        return respuesta;
	}

}
