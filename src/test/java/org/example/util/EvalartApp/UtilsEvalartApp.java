package org.example.util.EvalartApp;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class UtilsEvalartApp {

    // Clase utilitaria para pausar la ejecución en Screenplay
    public static class Esperar implements Task {
        private final long milisegundos;

        public Esperar(long milisegundos) {
            this.milisegundos = milisegundos;
        }
        public static Esperar por(long milisegundos) {
            return new Esperar(milisegundos);
        }
        @Override
        public <T extends Actor> void performAs(T actor) {
            try {
                Thread.sleep(milisegundos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}