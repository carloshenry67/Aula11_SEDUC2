import static java.lang.IO.*;
void main() {
    //entradas
    IO.print("Digite o primeiro número: ");
    int varA = Integer.parseInt(readln());

    IO.print("Digite o número: ");
    int varB = Integer.parseInt(readln());

    //processamento
    if (varA > varB) {
        IO.print(varA + " - " + varB + " = " + (varA - varB));
    }
    else if (varB > varA){
        IO.print(varB + " - " + varA + " = " + (varB - varA));
    }
    else{
        IO.print(varB + " = " + varA);
    }
}