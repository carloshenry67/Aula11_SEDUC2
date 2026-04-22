import static java.lang.IO.*;
void main() {
    //entrada
    IO.print("Olá, esse programa foi desenvolvido por Carlos\n");
    int num = Integer.parseInt(readln("Digite um número de 1 até 9: "));

    //processamento
    if (num > 0 && num < 10){
        IO.print("O valor está na faixa permitida!");
    }
    else {
       IO.print("O valor está fora da faixa permitida!");
    }
}

