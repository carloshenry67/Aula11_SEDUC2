import static java.lang.IO.*;
void main() {
    IO.print("Digite os três números para a soma\n ");
    int a = Integer.parseInt(readln("Primeiro número:"));
    int b = Integer.parseInt(readln("Segundo número:"));
    int c = Integer.parseInt(readln("Terceiro número:"));
int soma = a + b +c;
    //processamento
    if (a + b + c >= 100){
        print("A soma é: " + soma);
    }
    else{
        print("Esse número não é maior que 100");
    }
    
}