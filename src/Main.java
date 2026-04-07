void main(String[] args) {
    IO.println("Digite um número inteiro: ");
    int numero1 = Integer.parseInt(IO.readln());

    IO.println("Digite outro número inteiro: ");
    int numero2 = Integer.parseInt(IO.readln());

    IO.println("Digite o número da operação que deseja realizar:\n1-Soma\n2-Subtração\n3-Divisão\n4-Multiplicação ");
    int operacao = Integer.parseInt(IO.readln());

    float resultado = 0;
    switch (operacao){
        case 1:
            resultado = numero1 + numero2;
            break;

        case 2:
            resultado = numero1 - numero2;
            break;

        case 3:
            if(numero2 == 0){
                IO.println("Não é possível dividir por zero");
            }
            else{
                try {
                    resultado = numero1 / numero2;
                }
                catch (Exception t){
                    IO.println("Erro detectado: " + t.getMessage());
                }
            }
            break;

        case 4:
            resultado = numero1 * numero2;
        break;

        default:
            System.out.println("operação inválida");

    }

    System.out.println("O resultado é: " + resultado);
}
