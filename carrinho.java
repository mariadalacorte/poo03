package POO;

public class carrinho {
	String tamanho;
	String cor;
	String marca;
	int portas;
	
	//atributos
	public String getTamanho () {
		return tamanho;
	}
	public void setTamanho (String tamanho) {
		this.tamanho = tamanho;
    }
	public String getCor () {
		return cor;
	}
	public void setCor (String cor) {
		this.cor = cor;
	}
	public String getMarca () {
		return marca;
	}
	public void setMarca (String marca) {
		this.marca = marca;
	}
	public int getPortas () {
		return portas;
	}
	public void setPortas (int portas) {
		this.portas = portas;
	}
	
	//metodos
	public String movimentar () {
		   return "movimentando";
		}
		public String armazenamento () {
			return "armazenando 20 computadores";
		}
		public String eletricidade () {
		   return "ligada";
		}
		public String trancarPorta () {
			   return "trancada";
		}
}

	
	
	

