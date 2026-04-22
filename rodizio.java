import static java.lang.IO.*;
void main() {
    int placa = Integer.parseInt(readln("O ultimo numero da placa:"));
    if (placa == 1 || placa == 2){
        print("Segunda-feira");
    }
    else if(placa == 3 || placa == 4){
        print("Terça-feira");
    }
    else if (placa== 5 || placa == 6){
        print("Quarta-feira");
    }
    else if (placa == 7 || placa == 8){
        print("Quinta-feira");
    }
    else if (placa == 0 || placa ==9){
        print("Sexta-feira");
    }
    else{
        print("Placa Invalida");
    }

    
}