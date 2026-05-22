package dia6uenobus;

public class Test {
	public static void main(String[] args) {
		
		//tipo nombre = new Constructor;
		Usuario pasajero = new Usuario();
		pasajero.setNombre("Laura");
		pasajero.setCedula(4641365);
		pasajero.setTelefono("0983883170");
		System.out.println("Pasajero " + pasajero.getNombre());
		//crear tarjeta
		Tarjeta tarjeta001 = new Tarjeta("001", pasajero);
		//cargar saldo
		Transaccion t1 = new Transaccion("recarga", 50000, "23/03/2025", tarjeta001);
		
		if(t1.procesar()) {
			System.out.println("Transaccion aceptada");
		}else {
			System.out.println("ERROR. No se pudo procesar.");
		}
		System.out.println("Tu saldo actual es: " + tarjeta001.getSaldo());
		
		System.out.println("---------------------------");
		//SEGUNDA TRANSACCION
		Transaccion t2 = new Transaccion("viaje", 4000, "26/03/2025", tarjeta001);
		
		if(t2.procesar()) {
			System.out.println("Transaccion aceptada");
		}else {
			System.out.println("ERROR. no se pudo procesar.");
		}
		System.out.println("Tu saldo actual es:" + tarjeta001.getSaldo());
		
		
	}

}
