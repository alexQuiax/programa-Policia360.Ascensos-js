
package com.mycompany.simuladorbalotario.util;

import java.util.HashMap;
import java.util.Map;

public class MapeadorTemasArchivos {
    
    private static final Map<String, String> MAPA_TEMAS_ARCHIVOS = new HashMap<>();
    
    static {
        // Inicializar el mapeo tema → archivo CSV
        MAPA_TEMAS_ARCHIVOS.put("Constitución Política", "1-200.csv");
        MAPA_TEMAS_ARCHIVOS.put("Declaración Universal de Derechos Humanos", "201-230.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley de la PNP", "231-410.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto legislativo N°1149", "411-630.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto legislativo N°1291", "631-730.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley N°30714 – régimen Disciplinario", "731-980.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto legislativo N°1318", "981-1060.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Supremo N°021-2019-JUS – Transparencia", "1061-1180.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley que regula los procesos de ascensos PNP", "1181-1260.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley 27444 – Ley del procedimiento administrativo", "1261-1500.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°957 – Código Procesal Penal", "1501-1840.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°635 – Código Penal", "1841-2180.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°1186 – Ley regula uso de la Fuerza", "2181-2270.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°1241 – Lucha contra tráfico drogas", "2271-2360.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°1106 – Lucha lavado de activos", "2361-2460.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley N°30364 – Prevenir violencia contra la mujer", "2461-2560.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley N°30077 – Contra crimen organizado", "2561-2610.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Supremo N°009-2018-JUS – Actuación Interinstitucional", "2611-2660.csv");
        MAPA_TEMAS_ARCHIVOS.put("Ley 32130 – Ley que modifica Código procesal penal", "2661-2750.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°1611 – Medidas investiga extorción", "2751-2800.csv");
        MAPA_TEMAS_ARCHIVOS.put("DDHH - Aplicados a la Función Policial", "2801-2950.csv");
        MAPA_TEMAS_ARCHIVOS.put("Decreto Legislativo N°1428 – Medidas para casos de desaparición de personas", "2951-3000.csv");
    }
    
    public static String obtenerArchivoPorTema(String tema) {
        return MAPA_TEMAS_ARCHIVOS.get(tema);
    }
    
    public static Map<String, String> getMapaTemasArchivos() {
        return new HashMap<>(MAPA_TEMAS_ARCHIVOS);
    }
}
