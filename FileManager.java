package s15e169;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FileManager {
	private String caminho_base;
	
	public FileManager(String caminho_base) {
		this.caminho_base = caminho_base;
	}
	
	public List<String> lerLinhas(String nome_arquivo) throws IOException {
		String arquivo = this.caminho_base + nome_arquivo;
		String linha_atual;
		List<String> linhas_lidas = new ArrayList<String>();
		
		FileReader arquivo_carregado = new FileReader(arquivo);
		BufferedReader leitor = new BufferedReader(arquivo_carregado);
		
		try {
			//Desta forma, com a primeira leitura antes do inicio do array e a adição no inicio, e a próxima verificação no vim, vai evitar de adicionar a linha "null" ao array.
			linha_atual = leitor.readLine();
			while (linha_atual != null) {
				linhas_lidas.add(linha_atual);
				linha_atual = leitor.readLine();
			}
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			leitor.close();
			arquivo_carregado.close();
		}
		
		return linhas_lidas;
	}
	
	public List<String> calcular_totais_dos_produtos(List<String> linhas_originais) {
		Double total_produto;
		String[] linha_dividida_por_virgula;
		String linha_atual_refeita;
		List<String> linhas_refeitas = new ArrayList<String>();
		
		for (String linha : linhas_originais) {
			linha_dividida_por_virgula = linha.split(",");
			total_produto = ((Double.parseDouble(linha_dividida_por_virgula[1])) * (Double.parseDouble(linha_dividida_por_virgula[2]))); //Converter o valor e a quantidade de String para Double e então multiplicar

			linha_atual_refeita = linha_dividida_por_virgula[0] + "," + String.format(Locale.US, "%.2f", total_produto); //Locale.US irá escrever as casas decimais com ponto ao invés de vírgula.
			linhas_refeitas.add(linha_atual_refeita);
		}
		
		return linhas_refeitas;
	}
	
	public Boolean escrever_arquivo(String caminho_arquivo, List<String> linhas) {
		Boolean gerado_com_sucesso = true;
		String arquivo = this.caminho_base + caminho_arquivo;
		
		try {
			FileWriter fw = new FileWriter(arquivo);
			BufferedWriter bw = new BufferedWriter(fw);
			
			for (String linha : linhas) {
				bw.write(linha);
				bw.newLine();
			}
			
			bw.close();
			fw.close();
		}
		catch (Exception e) {
			gerado_com_sucesso = false;
			e.printStackTrace();
		}
		finally {
		}
		
		return gerado_com_sucesso;
	}
}