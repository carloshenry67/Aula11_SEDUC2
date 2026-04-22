import static java.lang.IO.*;
void main() {
    int vel = Integer.parseInt(readln("Qual a sua velocidade na rodovia?\n"));
    if (vel > 0 && vel < 80){
        print("Sem multa");
    }
    else if (vel > 80 && vel <= 95){
        print("Multa Leve");
    }
    else{
        print("Multa Grave");
    }
    
}