package POO;

public class carro {
	String modelo;
	String cor;
	int ano;
	String marca;
	
	//atributos
	public String getModelo () {
		return modelo;
	}
	public void setModelo (String modelo) {
		this.modelo = modelo;
    }
	public String getCor () {
		return cor;
	}
	public void setCor (String cor) {
		this.cor = cor;
	}
	public int getAno() {
	    	return ano;
	} 
	public void setAno (int ano) {
		this.ano = ano;
	}
    public String getMarca () {
			return modelo;
	}
	public void setMarca (String marca) {
		this.marca = marca;
	}
	
	//metodos
	public String acelerar () {
	   return "Acelerando";
	}
	public String estacionar () {
		return "Estacionar";
	}
	public String acionarLimpador () {
	   return "Limpador ligado";
	}
	public int acionarTurbo () {
	   return 125;
	}
}

