package control;

public class OpController {
	public OpController() {
		super();
	}
	
	public int fat(int n) {
		if (n==1) { //condição de parada quando N for igual a 1
			return 1;
		}else {
			return n * fat(n-1); //condição de passo -> chama a função passando N - 1 
		}
	}
}
