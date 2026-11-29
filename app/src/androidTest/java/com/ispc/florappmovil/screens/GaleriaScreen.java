package com.ispc.florappmovil.screens;

import com.ispc.florappmovil.R;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isDialog;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.anything;

/** Screen Object de la Galería (GaleriaActivity) y su modal de salida. */
public class GaleriaScreen extends BaseScreen {

    // Espera la respuesta del servidor y verifica "Mi Perfil" en la barra
    public GaleriaScreen verificarSesionActiva() {
        esperarVisible(withId(R.id.txtIngreso));
        onView(withId(R.id.txtIngreso)).check(matches(withText("Mi Perfil")));
        return this;
    }

    // Espera a que el Spinner y al menos 1 ficha carguen desde Django
    public GaleriaScreen esperarFichasCargadas() {
        esperarVisible(withId(R.id.spinnerCategorias));
        esperarVisible(withId(R.id.contenedorEspecies));
        onView(withId(R.id.contenedorEspecies)).check(matches(hasMinimumChildCount(1)));
        return this;
    }

    // Selecciona una categoría por su posición en el Spinner (0 = Todas, 1 = primera categoría, etc.)
    public GaleriaScreen seleccionarCategoriaPorPosicion(int posicion) {
        onView(withId(R.id.spinnerCategorias)).perform(click());
        onData(anything())
                .inRoot(isPlatformPopup())
                .atPosition(posicion)
                .perform(click());
        return this;
    }

    // Selecciona una categoría por su texto exacto (ej: "arbol", "arbusto", "hierba")
    public GaleriaScreen seleccionarCategoriaPorTexto(String categoria) {
        onView(withId(R.id.spinnerCategorias)).perform(click());
        onView(withText(categoria))
                .inRoot(isPlatformPopup())
                .perform(click());
        return this;
    }

    // Verifica que después de filtrar el contenedor siga mostrando al menos 1 ficha
    public GaleriaScreen verificarResultadosVisibles() {
        esperarVisible(withId(R.id.contenedorEspecies));
        onView(withId(R.id.contenedorEspecies)).check(matches(hasMinimumChildCount(1)));
        return this;
    }

    // Presiona Atrás y verifica que aparezca el modal
    public GaleriaScreen presionarAtras() {
        pressBack();
        onView(withId(R.id.tvModalSalirTitulo))
                .inRoot(isDialog())
                .check(matches(withText("¿Deseás cerrar sesión?")));
        return this;
    }

    // Toca "Aceptar" en el modal y vuelve a la pantalla de Ingreso
    public IngresoScreen aceptarCerrarSesion() {
        onView(withId(R.id.btnModalSalirAceptar)).inRoot(isDialog()).perform(click());
        return new IngresoScreen();
    }
}