package testCases;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/** Classe base que serve de herança para todas as classes de testes*/
public abstract class BaseTeste {
/** Driver do navegador da pagina atual*/
    protected static WebDriver driver ;
/** caminho base da url a ser testado*/
    private static String urlBase = "file:///C:/Users/Lucas/Downloads/sistema/login.html" ;

/** Metodo para iniciar o driver do navegador antes de qualquer classe de teste*/
    @BeforeClass // é estatico tudo que tiver dentro deve ser estatico
    public static void iniciar(){
        driver = new ChromeDriver();
        driver.get(urlBase);
    }
/** Metodo que finalizar o driver do navegador depois de qualquer classe de teste*/
    @AfterClass
    public static void finalizar(){
//        driver.quit();
    }
}