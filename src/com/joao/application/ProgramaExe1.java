package com.joao.application;

import java.util.Scanner;

public class ProgramaExe1 {
	public static void main(String[] args) {
/*Uma loja possui vários pedidos feitos por clientes. Cada pedido contém N itens (N fornecido pelo usuário). Cada item do pedido possui: nome do produto, quantidade e preço unitário.
O programa deve ler os dados da loja, cadastrar os pedidos e ao final calcular o valor total de um pedido escolhido pelo usuário.*/
		Scanner scn = new Scanner(System.in);

		System.out.println("Entre com o número de pedidos: ");
		int i = scn.nextInt();
		scn.nextLine();
		System.out.print("Nome do produto: ");
		String name = scn.nextLine();
		System.out.print("Digite o id: ");
		int id = scn.nextInt();
		scn.nextLine();
		System.out.print("Digite o preço: ");
		double price = scn.nextDouble();
		
	}
}
