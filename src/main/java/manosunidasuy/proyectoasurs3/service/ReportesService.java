package manosunidasuy.proyectoasurs3.service;

import jakarta.validation.constraints.Null;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.List;

@Service
public class ReportesService {
    public <T> byte[] crearReporte(List<T> lista) /* Pido una lista */ throws Exception {
        try(Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()){// Creo el "libro" y el flujo de salida
            if(lista.isEmpty()){
                throw new NullPointerException("No hay datos para generar un reporte.");
            }
            Sheet sheet = workbook.createSheet(); // Creo la hoja de papel en Excel
            //El estilo del encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            // Creo los nombres de las columnas
            Row headerRow = sheet.createRow(0); // Crea la primera fila del Excel
            Field[] atributos = lista.getFirst().getClass().getDeclaredFields(); // Obtengo todos los atributos de la clase de la lista, hasta los privados
            String[] columnas = new String[atributos.length];
            for(int i=0; i < atributos.length; i++){
                columnas[i] = atributos[i].getName(); // Guardo los nombres de los atributos en las columnas
            }
            for(int i=0; i < columnas.length; i++){ // Recorro cada columna
                Cell cell = headerRow.createCell(i); // Creo la celda
                cell.setCellValue(columnas[i]); // Le asigno el nombre de la celda
                cell.setCellStyle(headerStyle); // Le aplico el estilo
            }
            int rowNum = 1; // Arranco la fila en 1 (0 es el encabezado)
            for(T entidad : lista){
                Row row = sheet.createRow(rowNum++); // Creo una nueva fila
                int contador = 0; // Inicializo un contador
                for(Field field : atributos){// Recorro los atributos
                    field.setAccessible(true); // Al atributo lo hago accesible para los valores tipo private
                    // Incremento el contador en 1
                    if(field.get(entidad) == null){
                        row.createCell(contador).setCellValue("null"); // Convierto en texto y lo escribo en la celda
                    } else {
                        Object valor = field.get(entidad); // Obtengo el valor de ese atributo
                        row.createCell(contador).setCellValue(valor.toString()); // Convierto en texto y lo escribo en la celda
                    }
                    contador++; // Incremento el contador en 1
                }

            }
            // Ajusto el ancho de las columnas
            for(int i = 0; i < columnas.length; i++){
                sheet.autoSizeColumn(i);
            }
            workbook.write(out); // Escribo el archivo
            return out.toByteArray(); // Devuelvo el archivo
        }
    }
}
