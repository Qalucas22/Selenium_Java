package testCases;


import builder.ProdutoBuilder;
import org.junit.*;
import org.junit.runners.MethodSorters;
import pages.ControleDeProdutoPO;
import pages.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ControleDeProdutosTest extends BaseTeste{
    private static LoginPO loginPage;
    private static ControleDeProdutoPO controleDeProdutoOaPage;  // Criando atributo chamado googlepage

    @BeforeClass
    public static void prepararTestes() {
        loginPage = new LoginPO(BaseTeste.driver);
        loginPage.execultarAcaoDeLogar("admin@admin.com","admin@123");

        controleDeProdutoOaPage = new ControleDeProdutoPO(BaseTeste.driver); // instancia do googlePO
        Assert.assertEquals(controleDeProdutoOaPage.obterTituloDaPagina(), "Controle de Produtos");
    }

//    @AfterClass
//    public static void finalizar(){
//        driver.quit();
//    }

    @Test
    public void TC001_deveAbrirMoldaParaCadastroAoClicarNoBotaoCriar(){
        controleDeProdutoOaPage.btnCriar.click();
        //TODO: Remover esse clique assim que o sistema for corrigido
        controleDeProdutoOaPage.btnCriar.click();

        String tituloModal = controleDeProdutoOaPage.titleModalCriar.getText();
        Assert.assertEquals("Produto", tituloModal);
        controleDeProdutoOaPage.btnSair.click();
        //TODO: Remover esse clique assim que o sistema for corrigido
        controleDeProdutoOaPage.btnSair.click();
    }

//    @Test
//    public void TC002_NaoDeveSerPossivelCadastrarProdutoSemPreencherTodosOsCampos(){
//        controleDeProdutoOaPage.btnCriar.click();
//        //TODO: quando for rodar os testes em sequencia tirar o comando abaixo
//        controleDeProdutoOaPage.btnCriar.click();
////        //TODO: Remover esse clique assim que o sistema for corrigido
////        String tituloModal = controleDeProdutoOaPage.titleModalCriar.getText();
////        Assert.assertEquals("Produto", tituloModal);
//        controleDeProdutoOaPage.CadastrarProdutoo("001" ,"teclado", 10 , 59.9,"");
//
//        // Aqui vamos capturar a menssagem de erro
//       String msgCampoObrigatorio =controleDeProdutoOaPage.msgCamposObrigatorios.getText();
//       Assert.assertEquals("Todos os campos são obrigatórios para o cadastro!" , msgCampoObrigatorio);
//    }

    @Test
    public void TC002_NaoDeveSerPossivelCadastrarProdutoSemPreencherTodosOsCampos(){
        String msgCampoObrigatorio = "Todos os campos são obrigatórios para o cadastro!" ;
        controleDeProdutoOaPage.btnCriar.click();
//        controleDeProdutoOaPage.btnCriar.click();

        ProdutoBuilder produtoBuilder = new ProdutoBuilder(controleDeProdutoOaPage);
        // AQUI ESTAMOS TESTANDO SEO  PRODUTO E ADICIONANDO SEM CODIGO
        produtoBuilder
                .adicionarNome("")
                .builder();
        Assert.assertEquals(msgCampoObrigatorio, controleDeProdutoOaPage.msgCamposObrigatorios.getText());
        // AQUI ESTAMOS TESTANDO o produto sem adicionar quantidade
        produtoBuilder
                .adicionarCodigo("5.65")
                .adicionarQuantidade(null)
                .builder();
        Assert.assertEquals(msgCampoObrigatorio, controleDeProdutoOaPage.msgCamposObrigatorios.getText());
        controleDeProdutoOaPage.btnSair.click();

    }



    @Test
    public void TC003_CadastroDeProdutoComBuilder(){
        controleDeProdutoOaPage.btnCriar.click();
//        controleDeProdutoOaPage.btnCriar.click();
        //TODO: produtoBuilder vai erda todas as propriedades que criei prontas na classe ProdutoBuilder, com o valo que ja existe
        //TODO: Aqui cria o objeto para adicionar na tela
        ProdutoBuilder produtoBuilder = new ProdutoBuilder(controleDeProdutoOaPage);
        //TODO: Aqui adiciona as informações na tela

        //TODO: criando produto sem passar informações adicionando já informações fixa
        produtoBuilder.builder();
        //TODO: Criando produto passando informações
        produtoBuilder
                .adicionarCodigo("123")
                .adicionarNome("Joao")
                .adicionarQuantidade(5) // quando quiser fazer testes passando o campo em branco digitar null no parametro
                .builder();



//        String msgCampoObrigatorio =controleDeProdutoOaPage.msgCamposObrigatorios.getText();
//        Assert.assertEquals("Todos os campos são obrigatórios para o cadastro!" , msgCampoObrigatorio);
        controleDeProdutoOaPage.btnSair.click();


    }


    @Test
    public void TC004_ContinuarNaPaginaAoClicarNaLogoControleDeProdutos(){
        controleDeProdutoOaPage.logoControleDeProduto.click();
        Assert.assertEquals("Controle de Produtos", driver.getTitle());
    }

    @Test
    public void TC005_ValidarFecharModalDeCadastro(){
        controleDeProdutoOaPage.btnCriar.click();
        controleDeProdutoOaPage.btnCriar.click();
        controleDeProdutoOaPage.btnClose.click();
    }

}
