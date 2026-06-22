package Evento;

public class Ingressos {

    
    int id;
    double preco;
    String tipo;
    String status;
    String data;

    
    public Ingressos(int id, double preco, String tipo, String status, String data) {
        this.id = id;
        this.preco = preco;
        this.tipo = tipo;
        this.status = status;
        this.data = data;
    }

    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }

   
    public void visualizar() {
        System.out.println("****************************************************");
        System.out.println("                  DADOS DO INGRESSO                 ");
        System.out.println("****************************************************");
        System.out.println("ID: " + id);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Tipo: " + tipo);
        System.out.println("Status: " + status);
        System.out.println("Data: " + data);
    }
}
