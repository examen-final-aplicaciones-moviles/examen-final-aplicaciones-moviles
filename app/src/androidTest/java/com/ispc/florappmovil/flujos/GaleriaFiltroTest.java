package com.ispc.florappmovil.flujos;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.ispc.florappmovil.GaleriaActivity;
import com.ispc.florappmovil.screens.GaleriaScreen;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class GaleriaFiltroTest {

    @Rule
    public ActivityScenarioRule<GaleriaActivity> activityRule =
            new ActivityScenarioRule<>(GaleriaActivity.class);

    @Test
    public void tc01_filtrarPorPrimeraCategoriaYVolverATodas() {
        GaleriaScreen galeria = new GaleriaScreen();

        galeria.esperarFichasCargadas()
                .seleccionarCategoriaPorPosicion(1)
                .verificarResultadosVisibles()
                .seleccionarCategoriaPorPosicion(0)
                .verificarResultadosVisibles();
    }
}
