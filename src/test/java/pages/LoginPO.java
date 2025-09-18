package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPO extends BasePO{

 //#region Região dos WebElements
    @FindBy(id = "email")
    public WebElement inputEmail;

    @FindBy(id = "senha")
    public WebElement inputSenha;

    @FindBy(id = "btn-entrar")
    public WebElement btnEntrar;

    @FindBy(css = "form.form-login>div.alert>span")
    public WebElement spanMsg;
  //#endregion Região dos WebElements

//    construtor padrão para criação de uma nova instancia de uma pagina de login
    public LoginPO(WebDriver driver) {
        super(driver);
    }

//#region Metodos

    public String obterTexto(){
      return spanMsg.getText();
    }
/* Method para tentar execultar login**/
    public void execultarAcaoDeLogar(String email , String senha){
        escrever(inputEmail,email);
        escrever(inputSenha,senha);
        btnEntrar.click();
    }
//#endregion Metodos

}
