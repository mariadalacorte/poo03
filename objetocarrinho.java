package POO;

public class objetocarrinho {

	public static void main(String[] args) {
		carrinho CarrinhoNotebook = new carrinho ();
		
		//atributos
		CarrinhoNotebook.setTamanho("106cm"); 
		CarrinhoNotebook.setCor("Cinza Escuro");
		CarrinhoNotebook.setPortas(4);
		CarrinhoNotebook.setMarca("TES GUARDIAN");
		
		System.out.println ("----CARRINHO----");
		System.out.println (CarrinhoNotebook.getTamanho());
		System.out.println (CarrinhoNotebook.getCor());
		System.out.println (CarrinhoNotebook.getPortas());
		System.out.println (CarrinhoNotebook.getMarca());
		
        //metodos
		System.out.println("Modo:" + CarrinhoNotebook.movimentar());
		System.out.println("Modo: " + CarrinhoNotebook.armazenamento());
		System.out.println("Modo: " + CarrinhoNotebook.eletricidade());
		System.out.println("Modo: " + CarrinhoNotebook.trancarPorta ());
	}

}

