package testCases;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import pages.GooglePO;


public class GoogleTeste extends BaseTeste {

    private static GooglePO googlePage;  // Criando atributo chamado googlepage

    @BeforeClass
    public static void prepararTestes(){
        driver.get("https://www.google.com/");
        googlePage = new GooglePO(BaseTeste.driver); // instancia do googlePO

    }

    @Test
    public void pesquisaNoGoggle(){

        //WebElement campoPesquisa = driver.findElement(By.name("q"));
        googlePage.escrever("Batata frita");
        String textoEsperado = googlePage.obterResultadoDaPesquisa();

        Assert.assertTrue(textoEsperado, textoEsperado.contains("Sobre esta página"));
        BaseTeste.driver.quit();
    }
}
