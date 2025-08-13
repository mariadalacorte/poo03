package POO;

public class objetocarro {

	public static void main(String[] args) {
    carro carroAmarelo = new carro ();
	carro carroAzul = new carro ();	
	
		//atributos
		carroAmarelo.setModelo("Lancer"); 
		carroAmarelo.setCor("Amarelo");
		carroAmarelo.setAno(2014);
		carroAmarelo.setMarca("Mitsubishi");
		
		System.out.println ("----CARRO1----");
		System.out.println (carroAmarelo.getModelo());
		System.out.println (carroAmarelo.getCor());
		System.out.println (carroAmarelo.getAno());
		System.out.println (carroAmarelo.getMarca());
		
		//metodos
		System.out.println("Modo:" + carroAmarelo.acelerar());
		System.out.println("Modo: " + carroAmarelo.estacionar());
		System.out.println("Modo: " + carroAmarelo.acionarLimpador());
		System.out.println("Modo: " + carroAmarelo.acionarTurbo());
		
		//atributos
		carroAzul.setModelo("Lancer"); 
		carroAzul.setCor("Azul");
		carroAzul.setAno(2014);
		carroAzul.setMarca("Mitsubishi");
		
		System.out.println("----CARRO2----");
		System.out.println("Modelo: " + carroAzul.getModelo());
		System.out.println("Cor: " + carroAzul.getCor());
		System.out.println("Ano: " + carroAzul.getAno());
		System.out.println("Marca: " + carroAzul.getMarca());
		
		//metodos
		System.out.println("Modo acelerar ativado:" + carroAzul.acelerar());
		System.out.println("Modo: " + carroAzul.estacionar());
		System.out.println("Modo: " + carroAzul.acionarLimpador());
		System.out.println("Modo: " + carroAmarelo.acionarTurbo());
		}
	}




	


