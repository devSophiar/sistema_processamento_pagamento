interface PagamentoStrategy{ double fazerPagamento(double valor);}

class Pix implements PagamentoStrategy{
    public double fazerPagamento(double valor){
        double desconto = valor*0.10;
        System.out.println("Valor no pix com 10% de desconto: "+(valor-desconto));
        return valor-desconto;
    }
}

class CartaoCredito implements PagamentoStrategy{
    public double fazerPagamento(double valor){
        System.out.println("Valor no cartão de crédito: "+valor);
        return valor;
    }
}

class Boleto implements PagamentoStrategy{
    public double fazerPagamento(double valor){
        double desconto = valor*0.05;
        System.out.println("Valor no boleto com 5% de desconto: "+(valor-desconto));
        return valor-desconto;
    }
}

class PagamentoFactory{
    public static PagamentoStrategy pagamento(String tipo){
        if(tipo.equals("pix")){
            return new Pix();
        } else if (tipo.equals("credito")){
            return new CartaoCredito();
        } else if(tipo.equals("boleto")){
            return new Boleto();
        }
        throw new IllegalArgumentException("Pagamento desconhecido");
    }
}

class AuditoriaLog{
    private static AuditoriaLog instancia;

    private AuditoriaLog() { }

    public static synchronized AuditoriaLog getInstancia(){
        if (instancia == null){
            instancia = new AuditoriaLog();
        }
        return instancia;
    }
    public void registrar(String msg){
        System.out.println("LOG: " + msg);
    }
}

public class Main {
    public static void main(String[] args) {
        double valorCarrinho = 100.0;
        String tipo = "boleto";
        
        System.out.println("Valor atual do carrinho: " +valorCarrinho);
        System.out.println("Forma de pagamento: " +tipo);

        try{
            PagamentoStrategy estrategia = PagamentoFactory.pagamento(tipo);
            double valorFinal = estrategia.fazerPagamento(valorCarrinho);

            AuditoriaLog log = AuditoriaLog.getInstancia();
            log.registrar("Pagamento de: " + valorFinal + " realizado via " + tipo);

        } 
        catch (IllegalArgumentException e){
            System.out.println("Erro" + e.getMessage());
        }

        //testes de funcionamento: 
        PagamentoStrategy a = PagamentoFactory.pagamento("pix");
        a.fazerPagamento(200);
        PagamentoStrategy b = PagamentoFactory.pagamento("credito");
        b.fazerPagamento(200);
        PagamentoStrategy c = PagamentoFactory.pagamento("boleto");
        c.fazerPagamento(200);
    }
    
}
