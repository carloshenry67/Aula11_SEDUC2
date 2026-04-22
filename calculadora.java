import static java.lang.IO.*;
void main() {
    int calculadora = Integer.parseInt(readln("Digite o número de 1 a 4 para fazer a conta"));
    switch (calculadora){
        case 1 -> print("Adição");
        case 2 -> print("Subtração");
        case 3 -> print("Multiplicação");
        case 4 -> print("Divisão");
    }
    print("1-Adição" +
            "2- Subtração" +
            "3-Multiplicação" +
            "4-Divisão");
}