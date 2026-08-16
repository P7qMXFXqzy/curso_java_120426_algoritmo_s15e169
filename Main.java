package s15e169;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		/*
		 * Fazer um programa para ler o caminho de um arquivo .csv contendo os dados de itens vendidos. 
		 * Cada item possui um nome, preço unitário e quantidade, separados por vírgula. Você deve gerar 
		 * um novo arquivo chamado "summary.csv", localizado em uma subpasta chamada "out" a partir da pasta 
		 * original do arquivo de origem, contendo apenas o nome e o valor total para aquele item 
		 * (preço unitário multiplicado pela quantidade).
		 */
		FileManager file_manager = new FileManager("D:\\programacao\\algoritmos\\temp");
		
		try {
			List<String> linhas_no_arquivo = file_manager.lerLinhas("\\items.csv");
			List<String> produtos_calculados = file_manager.calcular_totais_dos_produtos(linhas_no_arquivo);
			Boolean gerado_com_sucesso = file_manager.escrever_arquivo("\\out\\summary.csv", produtos_calculados);
			if (gerado_com_sucesso) {
				System.out.println("Arquivo gerado!");
			}
			else {
				System.out.println("Erro na geração do arquivo.");
			}
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Arquivo não encontrado");
			e.printStackTrace();
		}
		
	}

}
