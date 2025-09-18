package testCases;

import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import pages.GooglePO;
import pages.LoginPO;

/*Vai execultar os testes de login seguindo essa  ordem, olhando os nomes*/
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTest extends BaseTeste {
    private static LoginPO loginPage;  // Criando atributo chamado googlepage


    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(BaseTeste.driver); // instancia do googlePO
    }

    @Test
    public  void TC001_loginCamposEmBranco() {
        /*loginPage.inputEmail.sendKeys("");
        loginPage.inputSenha.sendKeys("");*/
        // Aqui isolo a responsabilidade dentro de um metodo escrever
        loginPage.execultarAcaoDeLogar("" , "");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"Informe usuário e senha, os campos não podem ser brancos.");

    }

    @Test
    public  void TC002_loginCampoSenhaEmBranco() {
        loginPage.execultarAcaoDeLogar("Teste@teste.com","");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"Informe usuário e senha, os campos não podem ser brancos.");

    }

    @Test
    public  void TC003_loginCampoEmailEmBranco() {
        loginPage.execultarAcaoDeLogar("","teste");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"Informe usuário e senha, os campos não podem ser brancos.");

    }

    @Test
    public  void TC004_loginCredenciaisInvalidas() {
        loginPage.execultarAcaoDeLogar("sdasdsadsa", "dsadsa");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"E-mail ou senha inválidos");
    }
    @Test
    public  void TC005_loginSenhaInvalida() {
        loginPage.execultarAcaoDeLogar("Admin@admin.com.br","invalido");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"E-mail ou senha inválidos");
}
    @Test
    public  void TC006_loginEmailInvalida() {
        loginPage. execultarAcaoDeLogar("sdsadsadsa@asfsad","@admin");
        String textoEsperado = loginPage.obterTexto();
        Assert.assertEquals(textoEsperado,"E-mail ou senha inválidos");

    }

    @Test
    public  void TC007_loginSucesso() {
        loginPage.execultarAcaoDeLogar("admin@admin.com","admin@123");
        Assert.assertEquals(loginPage.obterTituloDaPagina(),"Controle de Produtos");

    }
}
