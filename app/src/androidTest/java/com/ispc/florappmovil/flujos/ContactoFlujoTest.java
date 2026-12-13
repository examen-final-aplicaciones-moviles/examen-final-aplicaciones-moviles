package com.ispc.florappmovil.flujos;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.ispc.florappmovil.ContactoActivity;
import com.ispc.florappmovil.screens.ContactoScreen;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ContactoFlujoTest {

    @Rule
    public ActivityScenarioRule<ContactoActivity> activityRule =
            new ActivityScenarioRule<>(ContactoActivity.class);

    @Test
    public void tc01_envioExitosoConsulta() {
        ContactoScreen contacto = new ContactoScreen();

        contacto.verificarPantallaVisible()
                .completarFormulario(
                        "maximino",
                        "maximino@gmail.com",
                        "Consulta testeando automaticamente"
                )
                .tocarEnviar()
                .esperarBotonEnviarHabilitado();
    }

    @Test
    public void tc02_envioConCamposVacios_noEnviaYContinuaEnPantalla() {
        ContactoScreen contacto = new ContactoScreen();

        contacto.verificarPantallaVisible()
                .completarFormulario("", "", "")
                .tocarEnviar()
                .verificarPantallaVisible()
                .esperarBotonEnviarHabilitado();
    }
}