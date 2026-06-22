package Evento;

public class TestaIngresso {

    public static void main(String[] args) {
        
        // Criando dois objetos Ingressos
        Ingressos ingresso1 = new Ingressos(1, 150.00, "VIP", "Disponível", "15/07/2026");
        Ingressos ingresso2 = new Ingressos(2, 80.00, "Pista", "Esgotado", "15/07/2026");
        Ingressos ingresso3 = new Ingressos(3, 150.00, "Vip", "Esgotado", "16/07/2026");

        // Exibindo os dados
        ingresso1.visualizar();
        ingresso2.visualizar();
        ingresso3.visualizar();
    }
}
