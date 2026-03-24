package teste;
import java.util.Scanner;
public class Conversoremdias {
	public static void main(String[] args) {
		int anos, meses, dias, diasVividos;
		Scanner informacoes= new Scanner (System.in);
		System.out.println("Informe oque será pedido");
		System.out.println("Quantos anos você tem?");
		anos = informacoes.nextInt();
		System.out.println("Em qual mês estamos?");
		meses = informacoes.nextInt();
		System.out.println("Que dia é hoje?");
		dias = informacoes.nextInt();
		
		diasVividos = (anos * 360) + (meses * 30) + dias;
		
		System.out.println("Seus dias de vida foram:" + diasVividos + " dias");
	}
}
