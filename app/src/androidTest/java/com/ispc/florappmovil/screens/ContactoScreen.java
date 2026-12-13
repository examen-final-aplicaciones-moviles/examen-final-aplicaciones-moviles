package com.ispc.florappmovil.screens;

import android.view.View;

import com.ispc.florappmovil.R;

import org.hamcrest.Matcher;

import static androidx.test.espresso.Espresso.closeSoftKeyboard;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.clearText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

public class ContactoScreen extends BaseScreen {

    private final Matcher<View> tituloContacto = withId(R.id.tvTituloContacto);
    private final Matcher<View> campoNombre = withId(R.id.etNombre);
    private final Matcher<View> campoEmail = withId(R.id.etEmail);
    private final Matcher<View> campoMensaje = withId(R.id.etMensaje);
    private final Matcher<View> botonEnviar = withId(R.id.btnEnviarContacto);

    public ContactoScreen verificarPantallaVisible() {
        esperarVisible(tituloContacto);
        onView(campoNombre).check(matches(isDisplayed()));
        onView(campoEmail).check(matches(isDisplayed()));
        onView(campoMensaje).check(matches(isDisplayed()));
        onView(botonEnviar).check(matches(isDisplayed()));
        return this;
    }

    public ContactoScreen completarFormulario(String nombre, String email, String mensaje) {
        onView(campoNombre).perform(clearText(), replaceText(nombre));
        onView(campoEmail).perform(clearText(), replaceText(email));
        onView(campoMensaje).perform(clearText(), replaceText(mensaje));
        closeSoftKeyboard();
        return this;
    }

    public ContactoScreen tocarEnviar() {
        onView(botonEnviar).perform(click());
        return this;
    }

    public ContactoScreen esperarBotonEnviarHabilitado() {
        esperarVisible(botonEnviar);
        onView(botonEnviar).check(matches(isEnabled()));
        return this;
    }

    public ContactoScreen verificarTextoVisible(String texto) {
        esperarVisible(withText(texto));
        return this;
    }
}
