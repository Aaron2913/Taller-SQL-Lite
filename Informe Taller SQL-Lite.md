# Taller de Registro de Medidores con GPS y SQLite

## 1. Introducción

El presente proyecto consiste en el desarrollo de una aplicación
móvil nativa para Android, destinada al registro y consulta de
medidores mediante la integración de servicios de geolocalización
y una base de datos local SQLite.

La aplicación permite almacenar el código del medidor, número,
barrio, latitud, longitud y fecha de registro. Además, incorpora
un historial que facilita la consulta de la información almacenada.

## 2. Objetivo general

Desarrollar una aplicación móvil en Android Studio que permita
registrar y consultar medidores mediante SQLite, integrando
la obtención de coordenadas geográficas del dispositivo.

## 3. Objetivos específicos

- Implementar una base de datos local mediante SQLite.
- Obtener la latitud y longitud del dispositivo móvil.
- Gestionar los permisos de ubicación precisa y aproximada.
- Validar la información ingresada por el usuario.
- Almacenar registros de manera persistente.
- Implementar un historial de medidores.
- Facilitar la búsqueda y autocompletado por código de medidor.

## 4. Tecnologías utilizadas

| Tecnología | Funcionalidad |
|---|---|
| Android Studio | Entorno de desarrollo. |
| Kotlin | Lenguaje de programación. |
| XML | Diseño de interfaces gráficas. |
| SQLite | Base de datos local. |
| SQLiteOpenHelper | Administración de la base de datos. |
| Google Play Services Location | Servicio de geolocalización. |
| FusedLocationProviderClient | Obtención de coordenadas. |
| RecyclerView | Visualización del historial. |
| Material Design | Componentes de interfaz gráfica. |
| AndroidX | Bibliotecas de desarrollo Android. |
| Gradle | Compilación y gestión de dependencias. |
| ADB | Instalación y depuración en dispositivos físicos. |
| Git y GitHub | Control de versiones. |

## 5. Funcionalidades implementadas

### 5.1. Registro de medidores

Se implementó un formulario que permite ingresar:

- Código del medidor.
- Número del medidor.
- Barrio.
- Latitud.
- Longitud.

La fecha del registro se genera automáticamente al guardar
la información, utilizando el formato dd/MM/yy.

### 5.2. Geolocalización GPS

La aplicación utiliza FusedLocationProviderClient, perteneciente
a Google Play Services, para obtener las coordenadas geográficas
del dispositivo móvil.

Se utiliza el método getCurrentLocation() para solicitar
la ubicación disponible del dispositivo.

Una vez obtenidas las coordenadas, se muestra un mensaje
Toast confirmando el resultado.

La latitud y longitud se transfieren automáticamente
al formulario de registro mediante ActivityResultContracts
y los datos adicionales de un Intent.

### 5.3. Permisos de ubicación

Para acceder a la ubicación del dispositivo, se configuraron
los siguientes permisos en AndroidManifest.xml:

```xml
<uses-permission
    android:name="android.permission.ACCESS_FINE_LOCATION" />

<uses-permission
    android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

- ACCESS_FINE_LOCATION: permite solicitar la ubicación precisa.
- ACCESS_COARSE_LOCATION: permite obtener una ubicación aproximada.

La aplicación solicita ambos permisos durante su ejecución
y adapta la prioridad de localización según la autorización
concedida por el usuario.

### 5.4. Validación de información

Antes de almacenar un registro, la aplicación verifica que:

- El código del medidor no esté vacío.
- El número del medidor no esté vacío.
- El barrio no esté vacío.
- La latitud y longitud estén disponibles y sean numéricas.

Cuando los datos son válidos, se almacenan en SQLite,
se muestra un mensaje de confirmación y se limpia el formulario.

### 5.5. Autocompletado de medidores

Mediante TextWatcher, la aplicación detecta los cambios
en el campo Código del medidor y realiza una consulta
en la base de datos.

Si encuentra un registro anterior con el mismo código,
recupera el número del medidor y lo completa automáticamente,
siempre que el usuario no haya editado manualmente ese campo.

### 5.6. Historial de registros

Se implementó un historial utilizando RecyclerView,
que permite visualizar todos los medidores registrados.

Cada registro presenta:

- Identificador.
- Código del medidor.
- Número del medidor.
- Barrio.
- Latitud.
- Longitud.
- Fecha de registro.

Los registros se muestran ordenados cronológicamente,
desde el más reciente hasta el más antiguo.

También se incorpora un buscador que permite filtrar
los registros por coincidencia exacta del código del medidor.

## 6. Implementación de SQLite

SQLite es un motor de base de datos relacional integrado
en Android, que permite almacenar información directamente
en el dispositivo móvil.

La persistencia local permite guardar y consultar los datos
sin necesidad de utilizar un servidor externo.

Para gestionar SQLite se implementó la clase DBHelper.kt,
que extiende la clase SQLiteOpenHelper.

### 6.1. Configuración de la base de datos

- Nombre: medidores.db
- Versión: 1
- Tabla: medidores

### 6.2. Estructura de la tabla

| Campo | Tipo de dato | Restricción |
|---|---|---|
| id | INTEGER | PRIMARY KEY AUTOINCREMENT |
| codigo_medidor | TEXT | NOT NULL |
| numero_medidor | TEXT | NOT NULL |
| barrio | TEXT | NOT NULL |
| latitud | REAL | NOT NULL |
| longitud | REAL | NOT NULL |
| fecha | TEXT | NOT NULL |

### 6.3. Creación de la tabla

```sql
CREATE TABLE medidores (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    codigo_medidor TEXT NOT NULL,
    numero_medidor TEXT NOT NULL,
    barrio TEXT NOT NULL,
    latitud REAL NOT NULL,
    longitud REAL NOT NULL,
    fecha TEXT NOT NULL
);
```

El identificador autoincremental permite almacenar diferentes
registros de un mismo medidor, conservando su historial.

### 6.4. Operaciones implementadas

| Método | Descripción |
|---|---|
| onCreate() | Crea la tabla de medidores. |
| onUpgrade() | Gestiona los cambios de versión de SQLite. |
| insertar() | Almacena un nuevo registro. |
| obtenerTodos() | Recupera todos los registros. |
| buscarPorCodigo() | Consulta registros por código. |
| obtenerUltimoPorCodigo() | Recupera el último registro de un código. |
| extraerMedidorDeCursor() | Convierte los resultados SQL en objetos Kotlin. |

Para insertar los datos se utiliza ContentValues.

Para recuperar la información se utilizan SQLiteDatabase,
consultas SQL y Cursor.

Las búsquedas por código se realizan mediante consultas
parametrizadas.

### 6.5. Ejemplo de consulta

```sql
SELECT * FROM medidores;
```

### 6.6. Consulta por código de medidor

```sql
SELECT * FROM medidores
WHERE codigo_medidor = '007';
```

## 7. Arquitectura de funcionamiento

```mermaid
flowchart TD
    A[Usuario] --> B[Registro de medidores]
    B --> C[GPS del dispositivo]
    C --> D[Google Play Services Location]
    D --> E[Latitud y longitud]
    E --> B
    B --> F[Validación de datos]
    F --> G[DBHelper]
    G --> H[(SQLite - medidores.db)]
    I[Historial de medidores] --> G
    G --> I
    I --> J[MedidorAdapter]
    J --> K[RecyclerView]
```

## 8. Archivos principales del taller

| Archivo | Responsabilidad |
|---|---|
| GpsActivity.kt | Obtención de coordenadas y gestión de permisos. |
| RegistroMedidorActivity.kt | Registro, validación y autocompletado. |
| HistorialMedidoresActivity.kt | Consulta y búsqueda de medidores. |
| DBHelper.kt | Administración de SQLite. |
| Medidor.kt | Modelo de datos. |
| MedidorAdapter.kt | Visualización de los registros. |
| activity_gps.xml | Interfaz de geolocalización. |
| activity_registro_medidor.xml | Interfaz del formulario. |
| activity_historial_medidores.xml | Interfaz del historial. |
| item_medidor.xml | Diseño individual de cada registro. |
| AndroidManifest.xml | Declaración de actividades y permisos. |

## 9. Modelo de datos

La clase Medidor.kt permite representar la información
de cada registro mediante un objeto Kotlin.

```kotlin
data class Medidor(
    val id: Int = 0,
    val codigoMedidor: String,
    val numeroMedidor: String,
    val barrio: String,
    val latitud: Double,
    val longitud: Double,
    val fecha: String
)
```

## 10. Instalación y ejecución

### Clonar el repositorio

```bash
git clone https://github.com/Aaron2913/Taller-SQL-Lite.git
```

## 11. SQLite

<img width="1600" height="899" alt="WhatsApp Image 2026-12-18 at 17 16 41" src="https://github.com/user-attachments/assets/fb1c9328-c181-4e20-b5f6-66fb2e392467" />

## 12. Conclusiones

- SQLite permite implementar almacenamiento persistente
  directamente en dispositivos móviles.

- La integración de GPS facilita el registro de medidores
  asociados a coordenadas geográficas.

- El uso de SQLiteOpenHelper permite centralizar las
  operaciones de creación, inserción y consulta de datos.

- RecyclerView facilita la presentación organizada
  y dinámica del historial de medidores.

- La integración de Kotlin, SQLite y Google Play Services
  permite desarrollar una solución móvil que combina
  almacenamiento local y geolocalización.

## 13. Recomendaciones

- Verificar la precisión de la ubicación antes de registrar
  un medidor.
- Implementar mecanismos de respaldo de información.
- Incorporar migraciones que preserven los registros
  al actualizar la base de datos.
- Implementar pruebas automatizadas de SQLite y GPS.
- Incorporar futuras funcionalidades de edición y eliminación.

---

Proyecto académico de Desarrollo de Aplicaciones Móviles.

Repositorio:
https://github.com/Aaron2913/Taller-SQL-Lite
