# Respuestas

**Estudiante:** Eduardo Gomez

## Desafío 1: Casos de prueba

### Casos de prueba para `ParkingFeeCalculator.calculate`

Para elegir los casos usé **partición de equivalencia** y **valores límite**, cubriendo entradas válidas, inválidas y bordes de cada regla.

| ID | Regla | Entrada (`minutes`, `vehicleType`, `weekend`) | Esperado | Por qué lo elegí |
|----|-------|-----------------------------------------------|----------|------------------|
| CP01 | R1 | `-1`, `"CAR"`, `false` | `IllegalArgumentException` | Para probar abajo del mínimo permitido (negativo). |
| CP02 | R1 | `1441`, `"CAR"`, `false` | `IllegalArgumentException` | Para probar arriba del máximo de 1440 minutos. |
| CP03 | R2 | `15`, `"CAR"`, `false` | `0` | Borde exacto del tiempo gratis (15 min no debería pagar). |
| CP04 | R2 | `16`, `"CAR"`, `false` | `1200` | Primer minuto que sí paga: cobra 1 hora de auto. |
| CP05 | R3 | `90`, `"CAR"`, `false` | `2400` | Hora y media en auto: verifica que la fracción cobra 2 horas. |
| CP06 | R3 | `61`, `"MOTORCYCLE"`, `false` | `1200` | Fracción en moto: verifica tarifa de $600 por 2 horas. |
| CP07 | R3 | `61`, `"PICKUP"`, `false` | `3000` | Fracción en camioneta: verifica tarifa de $1.500 por 2 horas. |
| CP08 | R3 | `30`, `"BUS"`, `false` | `IllegalArgumentException` | Tipo de vehículo que no existe. |
| CP09 | R3 | `30`, `null`, `false` | `IllegalArgumentException` | Para asegurar que `null` lanza excepción y no se cae distinto. |
| CP10 | R4 | `600`, `"MOTORCYCLE"`, `false` | `4800` | 10 horas en moto: verifica el tope diario de $4.800. |
| CP11 | R4 | `600`, `"PICKUP"`, `false` | `12000` | 10 horas en camioneta: verifica el tope diario de $12.000. |
| CP12 | R4 / R5 | `600`, `"CAR"`, `true` | `11520` | 10 horas en auto en fin de semana: tope $9.600 + 20 % después del tope. |

### Defectos encontrados y corrección

1. **Tiempo gratis de 15 minutos (`CP03` falló: devolvía `1200` en vez de `0`):**
   - **Causa:** En `ParkingFeeCalculator.calculate` las tres ramas de vehículo (`CAR`, `MOTORCYCLE` y `PICKUP`) usaban `minutes < 15` en vez de `minutes <= 15`, así que justo a los 15 minutos ya cobraba 1 hora.
   - **Corrección:** Cambiar la condición a `minutes <= 15` en los tres casos.
2. **Tope diario incorrecto para `MOTORCYCLE` (`CP10` falló: devolvía `6000` en vez de `4800`):**
   - **Causa:** En la rama de `MOTORCYCLE` quedó copiado el tope de `CAR` (`9600`) en vez de `4800` (8 horas * $600), así que en estadías largas de moto cobraba de más.
   - **Corrección:** Cambiar el tope de `MOTORCYCLE` de `9600` a `4800`.

## Desafío 2: Caja blanca

## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
