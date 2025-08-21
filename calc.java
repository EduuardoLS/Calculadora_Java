import java.util.Scanner;

public class calc {

    static public void main(String[] args){
        Scanner scan=new Scanner(System.in);

    numero n1=new numero();
    numero n2=new numero();
    numero res=new numero();

    System.out.printf("%nDigite o valor 1:");
    n1.setValor(scan.nextDouble());

    System.out.printf("%nDigite o valor 2:");
    n2.setValor(scan.nextDouble());

    System.out.println("\n Escolha a operação:");
    System.out.println("1 - Soma");
    System.out.println("2 - Subtração");
    System.out.println("3 - Multiplicação");
    System.out.println("4 - Divisão");
    System.out.print("Opção: ");

    int opcao = scan.nextInt();

    switch (opcao) {
        case 1:
        res.setValor(n1.getValor() + n2.getValor());
        System.out.printf("%nA soma de %.2f mais %.2f é igual a: %.2f%n", n1.getValor(), n2.getValor(), res.getValor());
            break;

        case 2: 
        res.setValor(n1.getValor() - n2.getValor());
        System.out.printf("%nA subtração de %.2f menos %.2f é igual a: %.2f%n",n1.getValor(), n2.getValor(), res.getValor());
            break;

        case 3:
        res.setValor(n1.getValor() * n2.getValor());
        System.out.printf("%nA multiplicação entre %.2f e %.2f é igual a: %.2f%n", n1.getValor(), n2.getValor(), res.getValor());
            break;
        
        case 4:
            while (n2.getValor() == 0) {
                System.out.println("\nA divisão por zero não é permitida! Digite um numero valido: ");
                while (!scan.hasNextDouble()){
                    System.out.print("Valor invalido! Digite novamente: ");
                    scan.next();
                }
            n2.setValor(scan.nextDouble());
            }
            res.setValor(n1.getValor() / n2.getValor());
            System.out.printf("%nA divisão entre %.2f e %.2f é igual a: %.2f%n", n1.getValor(), n2.getValor(), res.getValor());
                break;
        
        default:
        System.out.println("\nOpção invalida!");
        }
        scan.close();
    }
}