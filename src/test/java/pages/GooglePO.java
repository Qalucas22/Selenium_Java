package pages;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GooglePO extends BasePO {

    @FindBy(name = "q")
    public WebElement inputPesquisa;

    @FindBy(xpath = "//*[contains(text(),'Sobre esta página')]")
    public WebElement textoEsperado;

    /* Construtor que vai criar a pagina do google
    * @param driver da pagina do google
    * */
    public GooglePO(WebDriver driver) {
        super(driver);
    }

    /* Metodo que ira realizar uma pesquisa no google baseando no texto informando e concluindo com enter
    * */
    public void escrever(String texto){
        inputPesquisa.sendKeys(texto + Keys.ENTER);
    }

    /* metodo que retorna resultado esperado da pesquisa */
    public String obterResultadoDaPesquisa(){
        return textoEsperado.getText();
    }
}
