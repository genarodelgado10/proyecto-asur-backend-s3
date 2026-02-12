package manosunidasuy.proyectoasurs3;

import manosunidasuy.proyectoasurs3.service.ReportesService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReportesServiceTest {

    private final ReportesService reportesService = new ReportesService();


    public static class PersonaDummy {
        private final String nombre;
        private final int edad;
        private final LocalDate fechaNacimiento;

        public PersonaDummy(String nombre, int edad, LocalDate fechaNacimiento) {
            this.nombre = nombre;
            this.edad = edad;
            this.fechaNacimiento = fechaNacimiento;
        }
    }

    @Test
    void crearReporteExitoso() throws Exception {
        PersonaDummy p1 = new PersonaDummy("Juan", 30, LocalDate.of(1993, 5, 12));
        PersonaDummy p2 = new PersonaDummy("Ana", 25, LocalDate.of(1998, 3, 8));
        List<PersonaDummy> lista = List.of(p1, p2);

        byte[] excelBytes = reportesService.crearReporte(lista);
        assertNotNull(excelBytes);
        assertTrue(excelBytes.length > 0);


        try (Workbook workbook = new XSSFWorkbook(new ByteArrayInputStream(excelBytes))) {
            Sheet sheet = workbook.getSheetAt(0);
            Row header = sheet.getRow(0);


            assertEquals("nombre", header.getCell(0).getStringCellValue());
            assertEquals("edad", header.getCell(1).getStringCellValue());
            assertEquals("fechaNacimiento", header.getCell(2).getStringCellValue());


            Row row1 = sheet.getRow(1);
            assertEquals("Juan", row1.getCell(0).getStringCellValue());
            assertEquals("30", row1.getCell(1).getStringCellValue());
            assertEquals("1993-05-12", row1.getCell(2).getStringCellValue());


            Row row2 = sheet.getRow(2);
            assertEquals("Ana", row2.getCell(0).getStringCellValue());
            assertEquals("25", row2.getCell(1).getStringCellValue());
            assertEquals("1998-03-08", row2.getCell(2).getStringCellValue());
        }
    }
}
