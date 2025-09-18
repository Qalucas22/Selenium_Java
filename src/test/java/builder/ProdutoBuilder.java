//TODO: builder é uma classe que vai retornar ela mesmo dentro do metodos, pode alterar pelo metodo ou atributos
// o certo é alterar pelo metodo, para evitar alterar pela propriedade colocar como privado os objetos da classe builder
package builder;

import org.openqa.selenium.WebDriver;
import pages.ControleDeProdutoPO;

// Todo classe que sabe construir ou adicionar um produto na tela
public class ProdutoBuilder {

    public String codigo = "0001";
    public String nome = "Produto Padrão";
    public Integer quantidade = 1;
    public Double valor = 1.0;
    public  String data = "11/09/2025" ;

    private ControleDeProdutoPO controleDeProdutoPO;

    // Todo: Recebendo a propria tela de controle de produto, quando for contruir um produto builder tenho que passar a tela a qual
    //  tenho que criar o produto ou seja a tela de controle de produto

    // contrutor do produto builder que receber a pagina de controle do protudo
    public ProdutoBuilder (ControleDeProdutoPO controleDeProdutoPO){
        this.controleDeProdutoPO = controleDeProdutoPO ;
    }

    // Metodo que sabe adicionar um codigo ao builder
    public ProdutoBuilder adicionarCodigo(String codigo) {
        this.codigo = codigo ;
        return this;
    }

    public ProdutoBuilder adicionarNome(String nome) {
        this.nome = nome ;
        return this;
    }

    public ProdutoBuilder adicionarQuantidade(Integer quantidade) {
        this.quantidade = quantidade ;
        return this;
    }

    public ProdutoBuilder adicionarValor(Double valor) {
        this.valor = valor ;
        return this;
    }

    public ProdutoBuilder adicionarData(String data) {
        this.data = data ;
        return this;
    }

    //TODO: Criando metodo builder, que vai ser o metodo que vai construir o produto
    // Isolando toda a logica de criação de produto

    //Metodo que constroi o produto
    public void builder(){
        controleDeProdutoPO.escrever(controleDeProdutoPO.inputCodigo, codigo);
        controleDeProdutoPO.escrever(controleDeProdutoPO.iptNome, nome);
        controleDeProdutoPO.escrever(controleDeProdutoPO.iptQuantidade, (quantidade != null) ? quantidade.toString() : ""); //TODO: ISSO É UM TERNARIO SE QUANTIDADE TIVER ALGUM VALOR PEGA A QUANTIDADE DA O TO.STRIG SE NAO COLOCA ""
        controleDeProdutoPO.escrever(controleDeProdutoPO.iptValor, (valor != null) ? valor.toString(): "");
        controleDeProdutoPO.escrever(controleDeProdutoPO.iptData, data);
        controleDeProdutoPO.btnSAlvar.click();
    }

}
