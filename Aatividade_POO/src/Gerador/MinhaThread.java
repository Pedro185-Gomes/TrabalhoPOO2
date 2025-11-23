package Gerador;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ThreadFactory;

import lixo.Lixo;
import lixo.Metal;
import lixo.Organico;
import lixo.Papel;
import lixo.Plastico;
import lixo.Vidro;

public class MinhaThread extends Thread{
	
	private Queue<Lixo> listaLixo;
	private int quantGerados = 0;
	private Random random = new Random();
	private Lixo [] geradorLixo;
	

	public MinhaThread(Queue<Lixo> listaLixo) {
		super();
		this.listaLixo = listaLixo;
		
		geradorLixo = new Lixo[] {
				new Papel(),
				new Metal(),
				new Plastico(),
				new Vidro(),
				new Organico()
				
		};
		
	}
	public void run() {
        while (true) {
            try {
                
                Lixo lixoGerado = geradorLixo[random.nextInt(geradorLixo.length)];

                synchronized (listaLixo) {
                    listaLixo.add(lixoGerado);
                }

                quantGerados++;

                Thread.sleep(300);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}