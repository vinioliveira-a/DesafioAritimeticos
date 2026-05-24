package desafio;

public class DesafioAritmeticos {
    public static void main(String[] args) {

        // Parte A Desafio
		double parteA = (6 * (3+2));
		double potencia1 = Math.pow(parteA, 2);
		double resultadoA = potencia1 / (3 * 2);
		
		// Parte B Desafio
		double parteB = ((1 - 5) * (2 - 7)) / 2;
		double resultadoB = Math.pow(parteB, 2);
		
		// Resultado Partes
		double subPartes = resultadoA - resultadoB;
		double powPartes = Math.pow(subPartes, 3);
		
		// Base Desafio
		double base = Math.pow(10, 3);
		
		// Cálculo
		double resultado = powPartes / base;
		System.out.printf("O resultado do desafio é: %f",
				resultado);
    }
}
