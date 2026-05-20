import java.util.Scanner;
 

public class TarificadorTaxiYopal {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        
        
        // 1. Leer y validar tipo de vehículo (V: 1-3)
        System.out.print("Ingrese tipo de vehículo (1=Motocarro, 2=Automóvil, 3=Camioneta 4x4): ");
        int V = entrada.nextInt();
        
        if (V < 1 || V > 3) {
            System.out.println("Tipo de vehículo no válido");
            entrada.close();
            return;
        }
        
        // 2. Leer y validar distancia en km (km > 0)
        System.out.print("Ingrese distancia del viaje en kilómetros: ");
        double km = entrada.nextDouble();
        
        if (km <= 0) {
            System.out.println("Distancia inválida");
            entrada.close();
            return;
        }
        
        // 3. Leer y validar hora (0-23)
        System.out.print("Ingrese hora de inicio del viaje (0-23): ");
        int hora = entrada.nextInt();
        
        if (hora < 0 || hora > 23) {
            System.out.println("Hora inválida");
            entrada.close();
            return;
        }
        
        // 4. Leer y validar domingo/festivo (D: S/N)
        System.out.print("¿El viaje se realiza un domingo o festivo? (S/N): ");
        String dStr = entrada.next();
        char D = dStr.charAt(0);
        
        if (D != 'S' && D != 'N') {
            System.out.println("Respuesta S/N inválida");
            entrada.close();
            return;
        }
        
        // 5. Leer y validar lluvia fuerte (L: S/N)
        System.out.print("¿Hay lluvia fuerte en la vía? (S/N): ");
        String lStr = entrada.next();
        char L = lStr.charAt(0);
        
        if (L != 'S' && L != 'N') {
            System.out.println("Respuesta S/N inválida");
            entrada.close();
            return;
        }
        
        // 6. Leer y validar viaje rural (R: S/N)
        System.out.print("¿El viaje es rural (fuera del casco urbano)? (S/N): ");
        String rStr = entrada.next();
        char R = rStr.charAt(0);
        
        if (R != 'S' && R != 'N') {
            System.out.println("Respuesta S/N inválida");
            entrada.close();
            return;
        }
        
        // 7. Leer y validar tipo de pasajero (P: 1-4)
        System.out.print("Ingrese tipo de pasajero (1=Frecuente, 2=Estudiante, 3=Adulto mayor, 4=Ocasional): ");
        int P = entrada.nextInt();
        
        if (P < 1 || P > 4) {
            System.out.println("Tipo de pasajero no válido");
            entrada.close();
            return;
        }
        
        // 8. Leer y validar edad (0-120)
        System.out.print("Ingrese edad del pasajero: ");
        int edad = entrada.nextInt();
        
        if (edad < 0 || edad > 120) {
            System.out.println("Edad fuera de rango");
            entrada.close();
            return;
        }
        
        entrada.close();
        
        // ==================== REGLA 1: TARIFA BASE ====================
        double tarifaPorKm;
        double tarifaMinima;
        String nombreVehiculo;
        
        // if-else if-else con 3 ramas (requisito técnico #10)
        if (V == 1) {
            tarifaPorKm = 1200.0;
            tarifaMinima = 5000.0;
            nombreVehiculo = "Motocarro";
        } else if (V == 2) {
            tarifaPorKm = 2000.0;
            tarifaMinima = 8000.0;
            nombreVehiculo = "Automóvil";
        } else { // V == 3
            tarifaPorKm = 2800.0;
            tarifaMinima = 12000.0;
            nombreVehiculo = "Camioneta 4x4";
        }
        
        double subtotal = km * tarifaPorKm;
        boolean aplicoTarifaMinimaRegla1 = false;
        
        // Ajustar a tarifa mínima si es necesario
        if (subtotal < tarifaMinima) {
            subtotal = tarifaMinima;
            aplicoTarifaMinimaRegla1 = true;
        }
        
        // ==================== REGLA 2: RECARGOS ====================
        // Variable booleana intermedia (requisito técnico #13)
        // Operador || (requisito técnico #12)
        boolean esNocturno = (hora >= 22 || hora < 5);
        boolean esDomingoFestivo = (D == 'S');
        boolean hayLluvia = (L == 'S');
        boolean esRural = (R == 'S');
        
        double porcentajeRecargo = 0.0;
        
        // Recargos acumulativos
        if (esNocturno) {
            porcentajeRecargo = porcentajeRecargo + 20.0;
        }
        
        if (esDomingoFestivo) {
            porcentajeRecargo = porcentajeRecargo + 15.0;
        }
        
        if (hayLluvia) {
            porcentajeRecargo = porcentajeRecargo + 10.0;
        }
        
        if (esRural) {
            porcentajeRecargo = porcentajeRecargo + 25.0;
        }
        
        double valorRecargo = subtotal * (porcentajeRecargo / 100.0);
        double totalConRecargos = subtotal + valorRecargo;
        
        // ==================== REGLA 3: DESCUENTO ====================
        // Validar consistencia adulto mayor (requisito de negocio)
        if (P == 3 && edad < 60) {
            System.out.println("Inconsistencia: edad no corresponde a adulto mayor");
            P = 4; // Reasignar a ocasional
        }
        
        double porcentajeDescuento;
        String tipoPasajeroNombre;
        
        // if-else if-else para tipo de pasajero
        if (P == 1) {
            porcentajeDescuento = 10.0;
            tipoPasajeroNombre = "Pasajero frecuente";
        } else if (P == 2) {
            porcentajeDescuento = 8.0;
            tipoPasajeroNombre = "Estudiante con carnet";
        } else if (P == 3) {
            porcentajeDescuento = 12.0;
            tipoPasajeroNombre = "Adulto mayor";
        } else { // P == 4
            porcentajeDescuento = 0.0;
            tipoPasajeroNombre = "Pasajero ocasional";
        }
        
        double valorDescuento = totalConRecargos * (porcentajeDescuento / 100.0);
        double totalFinal = totalConRecargos - valorDescuento;
        
        // ==================== REGLA 4: TARIFA SOLIDARIA ====================
        // Condición anidada (requisito técnico #11)
        // Operador && implícito en la lógica
        boolean aplicoTarifaSolidaria = false;
        
        if (esRural == false) { // Viaje urbano (R = 'N')
            if (totalFinal < tarifaMinima) {
                totalFinal = tarifaMinima;
                aplicoTarifaSolidaria = true;
            }
        }
        
        // ==================== SALIDA: RECIBO ====================
        System.out.println("\n========================================");
        System.out.println("       RECIBO DE VIAJE - TAXIYOPAL S.A.S.");
        System.out.println("========================================");
        System.out.println("Tipo de vehículo: " + nombreVehiculo);
        System.out.println("Kilómetros recorridos: " + km + " km");
        System.out.println("----------------------------------------");
        System.out.println("SUBTOTAL (Regla 1 - Tarifa base)");
        System.out.println("  Subtotal por tarifa base: $" + (int)subtotal);
        if (aplicoTarifaMinimaRegla1) {
            System.out.println("  ✓ Se aplicó tarifa mínima de $" + (int)tarifaMinima);
        } else {
            System.out.println("  - No se aplicó tarifa mínima");
        }
        System.out.println("----------------------------------------");
        System.out.println("RECARGOS (Regla 2)");
        System.out.println("  Porcentaje total de recargo: " + (int)porcentajeRecargo + "%");
        System.out.println("  Valor del recargo: $" + (int)valorRecargo);
        System.out.println("  Valor con recargos: $" + (int)totalConRecargos);
        if (porcentajeRecargo > 0) {
            if (esNocturno) System.out.println("    - Recargo nocturno (+20%) aplicado");
            if (esDomingoFestivo) System.out.println("    - Recargo domingo/festivo (+15%) aplicado");
            if (hayLluvia) System.out.println("    - Recargo por lluvia (+10%) aplicado");
            if (esRural) System.out.println("    - Recargo rural (+25%) aplicado");
        }
        System.out.println("----------------------------------------");
        System.out.println("DESCUENTO (Regla 3)");
        System.out.println("  Tipo de pasajero: " + tipoPasajeroNombre);
        System.out.println("  Porcentaje de descuento: " + (int)porcentajeDescuento + "%");
        System.out.println("  Valor del descuento: $" + (int)valorDescuento);
        System.out.println("----------------------------------------");
        System.out.println("TOTAL FINAL A PAGAR: $" + (int)totalFinal);
        if (aplicoTarifaSolidaria) {
            System.out.println("  ✓ Se aplicó tarifa solidaria mínima");
        }
        System.out.println("========================================");
    }
}