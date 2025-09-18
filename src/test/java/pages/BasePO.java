package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

// Classe base para criação das novas PagesObjects
// Toda Page deve ser herdadas desta classe
public abstract class BasePO {
    // Driver base que será usado pelas pages
    protected WebDriver driver;

    //Construor base para criação da fabrica de elementos
    // @param driver da pagina atual.
    public BasePO(WebDriver driver){
        this.driver = driver ;
        PageFactory.initElements(driver, this);
    }

    /* Metodo que retornar o titulo da pagina Atual*/
    public String obterTituloDaPagina(){
        return driver.getTitle();
    }

    /*
    * Metodo que sabe escrever em qualquer WebElement do tipo input e da um TAB ao final.
    * @param input input a qual será escrito
    * @param texto Texto que será escrito no input
    */
    public void escrever(WebElement input , String texto){
        input.clear();
        input.sendKeys(texto + Keys.TAB); // keys.tab serve pra da um tab e sair do campo e ir para proxima linha
    }
}
