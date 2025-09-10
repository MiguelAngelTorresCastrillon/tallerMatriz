//
//### Diagrama de Flujo
//
//#### Inicio
//
//1. **Inicializar Variables**
//
//* Crear una matriz de ventas `Ventas[N][12]` donde `N` es el número de sucursales y las columnas representan los meses del año (de enero a diciembre).
//* Inicializar variables:
//
//* `TotalVentasCompania = 0`
//* `TotalSucursal[] = [0, 0, ..., 0]` (Un arreglo de tamaño N para almacenar las ventas totales por sucursal)
//* `SucursalMasVendio = 0` (Índice de la sucursal que más vendió)
//* `MaxVenta = 0` (Almacena la venta más alta)
//* `MinVenta = infinito` (Para encontrar el mes con la menor venta)
//* `MesMenosVendio = 0` (Índice del mes que menos vendió)
//2. **Leer Ventas**
//
//* Usar un ciclo doble:
//
//* El ciclo externo itera sobre las sucursales (de 1 a N).
//* El ciclo interno itera sobre los meses (de 1 a 12).
//* Sumar las ventas por cada sucursal y al total de la compañía:
//
//* `TotalSucursal[i] += Ventas[i][j]`
//* `TotalVentasCompania += Ventas[i][j]`
//3. **Buscar Sucursal que Más Vendió**
//
//* Comparar las ventas totales por sucursal con el valor de `MaxVenta`:
//
//* Si `TotalSucursal[i] > MaxVenta`, entonces:
//
//* `MaxVenta = TotalSucursal[i]`
//* `SucursalMasVendio = i`
//4. **Buscar Mes que Menos Vendió**
//
//* Usar un ciclo para sumar las ventas de cada mes durante el año:
//
//* Inicializar un arreglo `VentasPorMes[12] = [0, 0, ..., 0]` para acumular las ventas mensuales.
//* Para cada sucursal, sumar las ventas por mes:
//
//* `VentasPorMes[j] += Ventas[i][j]`
//* Después, comparar las ventas de cada mes con `MinVenta`:
//
//* Si `VentasPorMes[j] < MinVenta`, entonces:
//
//* `MinVenta = VentasPorMes[j]`
//* `MesMenosVendio = j`
//5. **Imprimir Resultados**
//
//* Imprimir el **total de ventas de la compañía**: `TotalVentasCompania`
//* Imprimir el **total de ventas por cada sucursal**.
//* Imprimir la **sucursal que más vendió**: `SucursalMasVendio`
//* Imprimir el **mes que menos vendió**: `MesMenosVendio`
//
//#### Fin
//
