package lixo;

public class Papel implements Lixo {

	@Override
	public String tipoLixo() {
		// TODO Auto-generated method stub
		return "Lixo Organico";
	}

	@Override
	public boolean reciclar() {
		// TODO Auto-generated method stub
		return true;
	}

}
