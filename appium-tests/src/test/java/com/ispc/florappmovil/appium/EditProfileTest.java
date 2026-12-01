package com.ispc.florappmovil.appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class EditProfileTest {

    private static final String APPIUM_URL = "http://127.0.0.1:4723/wd/hub";
    private static final String PAQUETE = "com.ispc.florappmovil";
    private static final String EMAIL = "qa-docente@gmail.com";
    private static final String PASSWORD = "QADoc12?";

    private AndroidDriver driver;
    private WebDriverWait espera;

    @Before
    public void abrirApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage(PAQUETE)
                .setAppActivity(".SplashActivity")
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(120))
                .setAdbExecTimeout(Duration.ofSeconds(120))
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(new URL(APPIUM_URL), options);
        espera = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void testTC_GP_02_EditarNombrePerfil() {
        // 1. Iniciar sesión con el usuario de QA
        WebElement btnLoginInicio = espera.until(
                ExpectedConditions.presenceOfElementLocated(id("btnLogin"))
        );
        btnLoginInicio.click();

        WebElement inputUsuario = espera.until(
                ExpectedConditions.presenceOfElementLocated(id("etUsuario"))
        );
        WebElement inputPassword = driver.findElement(id("etPassword"));
        WebElement btnConfirmarLogin = driver.findElement(id("btnLogin"));

        inputUsuario.sendKeys(EMAIL);
        inputPassword.sendKeys(PASSWORD);
        ocultarTeclado();
        btnConfirmarLogin.click();

        // 2. Navegar a "Mi Perfil"
        WebElement btnMiPerfilNav = espera.until(
                ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[contains(@text, 'Mi Perfil')]"))
        );
        btnMiPerfilNav.click();

        // 3. Esperar a que carguen los datos actuales en etNombre
        WebElement etNombre = espera.until(
                ExpectedConditions.visibilityOfElementLocated(id("etNombre"))
        );
        espera.until(d -> !etNombre.getText().trim().isEmpty());

        // 4. Editar el nombre con un valor nuevo y presionar Modificar
        String nuevoNombre = "Docente QA " + (System.currentTimeMillis() % 1000);
        etNombre.clear();
        etNombre.sendKeys(nuevoNombre);
        ocultarTeclado();


        WebElement btnModificar = driver.findElement(id("btnModificar"));
        btnModificar.click();

        // 5. Reingresar a Mi Perfil (o esperar actualización) y verificar persistencia en backend
        WebElement btnMiPerfilReload = espera.until(
                ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[contains(@text, 'Mi Perfil')]"))
        );
        btnMiPerfilReload.click();

        WebElement etNombreActualizado = espera.until(
                ExpectedConditions.visibilityOfElementLocated(id("etNombre"))
        );
        espera.until(ExpectedConditions.textToBePresentInElement(etNombreActualizado, nuevoNombre));

        assertEquals("El nombre actualizado debe persistir en el perfil",
                nuevoNombre, etNombreActualizado.getText().trim());
    }

    @After
    public void cerrarAppium() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignorado) {
                // Evita fallos si Android 13 demora al cerrar el proceso en teardown
            }
        }
    }

    private By id(String nombre) {
        return AppiumBy.id(PAQUETE + ":id/" + nombre);
    }

    private void ocultarTeclado() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignorado) {
        }
    }
}
