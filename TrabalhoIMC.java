void main() {

    IO.println("Cálculo de IMC");

    String nome = IO.readln("Digite seu nome: ");

    char genero = IO.readln("Informe seu gênero (M/F/N): ").charAt(0);

    IO.println("Digite seu peso em kg: ");
    double peso = Double.parseDouble(IO.readln());

    IO.println("Digite sua altura em metros (ex: 1.75): ");
    double altura = Double.parseDouble(IO.readln());

    double imc = peso / (altura * altura);

    String classificacao;

    switch (genero) {

        case 'M':
        case 'm':

            if (imc < 20) {
                classificacao = "Abaixo do normal";
            } else if (imc < 25) {
                classificacao = "Normal";
            } else if (imc < 30) {
                classificacao = "Obesidade leve";
            } else if (imc < 40) {
                classificacao = "Obesidade moderada";
            } else {
                classificacao = "Obesidade mórbida";
            }

            break;

        case 'F':
        case 'f':
        case 'N':
        case 'n':

            if (imc < 19) {
                classificacao = "Abaixo do normal";
            } else if (imc < 24) {
                classificacao = "Normal";
            } else if (imc < 29) {
                classificacao = "Obesidade leve";
            } else if (imc < 39) {
                classificacao = "Obesidade moderada";
            } else {
                classificacao = "Obesidade mórbida";
            }

            break;

        default:
            IO.println("Gênero inválido!");
            return;
    }

    IO.println("\n===== RESULTADO =====");
    IO.println("Nome: " + nome);
    IO.println("Gênero: " + genero);
    IO.println("IMC: " + String.format("%.2f", imc));
    IO.println("Classificação: " + classificacao);
}


