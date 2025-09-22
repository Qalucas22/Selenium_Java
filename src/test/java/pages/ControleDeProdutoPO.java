package pages;

import builder.ProdutoBuilder;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ControleDeProdutoPO extends BasePO{
    public ControleDeProdutoPO(WebDriver driver) {
        super(driver);
    }

    // Mapiei os elementos que vou usar
    @FindBy(id = "btn-adicionar")
    public WebElement btnCriar;

    @FindBy(css = "ul>li>a.nav-link")
    public WebElement linkVoltar;


    @FindBy(css = "div.modal-header>h4")
    public WebElement titleModalCriar;

    @FindBy(id = "codigo")
    public WebElement inputCodigo;

    @FindBy(id = "nome")
    public WebElement iptNome;

    @FindBy(id = "quantidade")
    public WebElement iptQuantidade;

    @FindBy(id = "valor")
    public WebElement iptValor;

    @FindBy(id = "data")
    public WebElement iptData;

    @FindBy(id = "btn-salvar")
    public WebElement btnSAlvar;

    @FindBy(id = "btn-sair")
    public WebElement btnSair;

    @FindBy(id = "mensagem")
    public WebElement msgCamposObrigatorios;

    @FindBy(linkText = "Controle de produtos")
    public WebElement logoControleDeProduto;

    @FindBy(xpath=  "(//button[contains(@class, 'close')]) [1]")
    public WebElement btnClose;


    public void CadastrarProdutoo(String codigo, String nome, Integer quantidade, Double valor, String data){
        escrever(inputCodigo, codigo);
        escrever(iptNome, nome);
        escrever(iptQuantidade, quantidade.toString());
        escrever(iptValor, valor.toString());
        escrever(iptData, data);
        btnSAlvar.click();
    }

    public void CadastrarProduto(ProdutoBuilder produtoBuilder){
        escrever(inputCodigo, produtoBuilder.codigo);
        escrever(iptNome, produtoBuilder.nome);
        escrever(iptQuantidade, produtoBuilder.quantidade.toString());
        escrever(iptValor, produtoBuilder.valor.toString());
        escrever(iptData, produtoBuilder.data);
        btnSAlvar.click();
    }


}
