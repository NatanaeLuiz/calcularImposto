import factory.ImpostoFactory;
import factory.TipoImposto;
import imposto.Imposto;
import model.Produto;
import model.ProdutoEspecifico;
import model.Servico;

public class Main {
    public static void main(String[] args) {

        //TODO ICMS
        System.out.println("::::::::::: ICMS :::::::::::");
        Imposto impostoICMS = ImpostoFactory.getImposto(TipoImposto.TIPOICMS);

        Produto produto = new Produto();
        produto.setCodigo(1);
        produto.setDescricao("Milho");
        produto.setValor(3);
        produto.setIndustrial(false);
        produto.setImpostoCalculado(impostoICMS.calcular(produto));
        produto.calcularTotal();

        System.out.println(produto.toString());
        System.out.println("\n");

        //TODO IPI
        System.out.println("::::::::::: IPI :::::::::::");
        Imposto impostoIPI = ImpostoFactory.getImposto(TipoImposto.TIPOIPI);

        System.out.println("Produto 1 - Não Industrial");
        Produto produtoNAOIndustrial = new Produto();
        produtoNAOIndustrial.setCodigo(2);
        produtoNAOIndustrial.setDescricao("Ovos");
        produtoNAOIndustrial.setValor(100);
        produtoNAOIndustrial.setIndustrial(false);
        produtoNAOIndustrial.setImpostoCalculado(impostoIPI.calcular(produtoNAOIndustrial));
        produtoNAOIndustrial.calcularTotal();

        System.out.println(produtoNAOIndustrial.toString());

        System.out.println("Produto 2 - Industrial");
        Produto produtoIndustrial = new Produto();
        produtoIndustrial.setCodigo(2);
        produtoIndustrial.setDescricao("Salsicha");
        produtoIndustrial.setValor(100);
        produtoIndustrial.setIndustrial(true);
        produtoIndustrial.setImpostoCalculado(impostoIPI.calcular(produtoIndustrial));
        produtoIndustrial.calcularTotal();

        System.out.println(produtoIndustrial.toString());
        System.out.println("\n");

        //TODO ISS
        Imposto impostoISS = ImpostoFactory.getImposto(TipoImposto.TIPOISS);

        // PRODUTO
        System.out.println("::::::::::: ISS - Produto :::::::::::");
        Produto produtoISS = new Produto();
        produtoISS.setCodigo(3);
        produtoISS.setDescricao("Arroz");
        produtoISS.setValor(100);
        produtoISS.setIndustrial(true);
        produtoISS.setImpostoCalculado(impostoISS.calcular(produtoISS));
        produtoISS.calcularTotal();

        System.out.println(produtoISS.toString());
        System.out.println("\n");

        //SERVIÇO
        System.out.println("::::::::::: ISS - Serviço :::::::::::");
        Servico servico = new Servico();
        servico.setCodigo(4);
        servico.setDescricao("Lavar Frutas");
        servico.setValor(100);
        servico.setImpostoCalculado(impostoISS.calcular(servico));
        servico.calcularTotal();

        System.out.println(servico.toString());
        System.out.println("\n");

        //TODO PIS
        Imposto impostoPIS = ImpostoFactory.getImposto(TipoImposto.TIPOPIS);
        System.out.println("::::::::::: PIS :::::::::::");
        Produto produtoPIS = new Produto();
        produtoPIS.setCodigo(5);
        produtoPIS.setDescricao("Macarrão");
        produtoPIS.setValor(100);
        produtoPIS.setIndustrial(true);
        produtoPIS.setImpostoCalculado(impostoPIS.calcular(produtoPIS));
        produtoPIS.calcularTotal();

        System.out.println(produtoPIS.toString());


        //Produto Especifico
        System.out.println("::::::::::: ICMS - Protudo Especifico :::::::::::");
        ProdutoEspecifico produto2 = new ProdutoEspecifico();
        produto2.setCodigo(2);
        produto2.setDescricao("Camisa");
        produto2.setValor(100);
        //produto2.setIndustrial(true);
        produto2.setDesconto(10);
        produto2.setImpostoCalculado(impostoICMS.calcular(produto));
        produto2.calcularTotal();

        System.out.println(produto2.toString());
        System.out.println("\n");
    }
}