package main;

import java.util.LinkedList;
import java.util.Queue;

import Gerador.MinhaThread;
import lixo.Lixo;

public class Main {

	public static void main(String[] args) {

		Queue<lixo.Lixo> fila = new LinkedList<>();

		MinhaThread gerador = new MinhaThread(fila);

		gerador.start();

		System.out.println("Simulação iniciada! Gerador está produzindo lixo...\n");
		int reciclaveis = 0;
		int naoReciclaveis = 0;

		while (true) {
			try {
				Thread.sleep(2000);
				System.out.println("Tamanho da fila: " + fila.size());

				for (Lixo l : fila) {
					if (l.reciclar()) {
						reciclaveis++;
					} else {
						naoReciclaveis++;
					}
				}
				fila.clear();
				System.out.println("Tamanho da fila: " + fila.size());
				System.out.println("Recicláveis gerados: " + reciclaveis);
				System.out.println("Não recicláveis gerados: " + naoReciclaveis);
				System.out.println("-------------------------");

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}