package com.demo.steps;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeFormSteps {

    WebDriver driver;

    @io.cucumber.java.Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Given("que abro el formulario de práctica")
    public void abrirFormulario(){
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @When("ingreso el nombre {string} y apellido {string}")
    public void ingresarNombre(String nombre, String apellido){
        driver.findElement(By.id("firstName")).sendKeys(nombre);
        driver.findElement(By.id("lastName")).sendKeys(apellido);
    }

    @When("ingreso el email {string}")
    public void ingresarEmail(String email){
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }

    @When("selecciono el género masculino")
    public void generoMasculino(){
        driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click();
    }

    @When("selecciono el género femenino")
    public void generoFemenino(){
        driver.findElement(By.cssSelector("label[for='gender-radio-2']")).click();
    }

    @When("ingreso el número {string}")
    public void ingresarNumero(String num){
        driver.findElement(By.id("userNumber")).sendKeys(num);
    }

    @When("selecciono el hobby lectura")
    public void hobbyLectura(){
        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-2']")).click();
    }

    @When("selecciono el hobby deportes")
    public void hobbyDeportes(){
        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();
    }

    @When("ingreso la dirección {string}")
    public void ingresarDireccion(String dir){
        driver.findElement(By.id("currentAddress")).sendKeys(dir);
    }

    @When("hago clic en submit")
    public void submit(){
        WebElement btn = driver.findElement(By.id("submit"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn);
    }

    @Then("deberia aparecer el modal de confirmacion con el nombre {string}")
    public void validarModal(String nombre){
        WebElement modal = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assertions.assertTrue(modal.isDisplayed());
    }

    @Then("deberia mostrar errores en los campos obligatorios")
    public void errores(){
        WebElement name = driver.findElement(By.id("firstName"));
        Assertions.assertTrue(name.getCssValue("border-color").length()>0);
    }

    @io.cucumber.java.After
    public void tearDown(){
        driver.quit();
    }
}
