# INFORME DEL TALLER PRÁCTICO: LAYOUTS EN ANDROID STUDIO

**Asignatura:** Desarrollo de Aplicaciones Móviles  
**Institución:** Universidad Técnica Particular de Loja (UTPL)  
**Proyecto:** `MyApplication3`  
**Lenguaje:** Kotlin + XML Nativo (Views)  

---

## 1. DESCRIPCIÓN GENERAL DE LOS EJERCICIOS IMPLEMENTADOS

### Ejercicio 1: LinearLayout — Tarjeta de Perfil
- **Objetivo:** Diseñar una tarjeta de usuario estructurada verticalmente con botones en una fila horizontal usando pesos (`layout_weight`).
- **Componentes utilizados:** `LinearLayout` (vertical y horizontal), `ImageView`, `TextView` y `Button`.
- **Implementación:** Se utilizó un `LinearLayout` de orientación vertical con `gravity="center_horizontal"`. Para los botones "Seguir", "Mensaje" y "Compartir", se empleó un `LinearLayout` horizontal interno asignando `layout_width="0dp"` y combinando `layout_weight="1"` para Seguir/Compartir y `layout_weight="2"` para Mensaje. Además, se configuró `android:maxLines="3"` en el `TextView` de la biografía.

### Ejercicio 2: RelativeLayout — Tarjeta de Noticia
- **Objetivo:** Construir una tarjeta de noticias posicionando vistas en relación con otras vistas mediante identificadores únicos.
- **Componentes utilizados:** `RelativeLayout`, `ImageView`, `TextView` y `Button`.
- **Implementación:** Se colocó una imagen de la noticia a la izquierda (`android:id="@+id/imgNoticia"`). El título, la fecha y el autor se posicionaron a la derecha mediante `android:layout_toEndOf="@id/imgNoticia"` y apilados secuencialmente con `android:layout_below`. El botón "Leer más" se alineó al borde inferior de la imagen con `android:layout_alignBottom="@id/imgNoticia"` y al borde derecho del contenedor con `android:layout_alignParentEnd="true"`.

### Ejercicio 3: ConstraintLayout — Pantalla de Login
- **Objetivo:** Diseñar una pantalla de inicio de sesión flexible y responsiva con una línea guía (`Guideline`) al 50% que mantenga la usabilidad en orientación vertical y horizontal.
- **Componentes utilizados:** `ScrollView`, `ConstraintLayout`, `TextView`, `EditText`, `CheckBox`, `Button` y `Guideline`.
- **Implementación:** Se envolvió la vista en un `ScrollView` para evitar recortes al rotar la pantalla. Se estableció un `Guideline` vertical con `app:layout_constraintGuide_percent="0.5"`. El botón "Ingresar" se enlazó hacia la izquierda de la línea guía (`app:layout_constraintEnd_toStartOf="@id/guidelineCenter"`) y el botón "Cancelar" hacia la derecha (`app:layout_constraintStart_toEndOf="@id/guidelineCenter"`). Los campos de texto usaron `inputType="textEmailAddress"` y `inputType="textPassword"`.

### Ejercicio 4: FrameLayout — Notificaciones y Banner
- **Objetivo:** Superponer elementos en capas utilizando la jerarquía Z-Index de `FrameLayout`.
- **Componentes utilizados:** `LinearLayout`, `FrameLayout`, `ImageView`, `TextView`.
- **Implementación:** Se construyeron dos ejemplos:
  1. **Notificación con insignia:** Ícono de mensajes como capa base y una insignia roja (`TextView`) con el número "3" colocada en la capa superior alineada con `android:layout_gravity="bottom|end"`.
  2. **Banner publicitario:** Una vista de fondo degradado (`bg_banner_gradient`) en la capa inferior y un texto informativo centrado encima con `android:layout_gravity="center"`.

### Ejercicio 5: GridLayout — Calculadora Interactiva
- **Objetivo:** Crear la interfaz de una calculadora distribuida en una cuadrícula de 4 columnas e implementar su funcionalidad en Kotlin.
- **Componentes utilizados:** `LinearLayout`, `TextView`, `GridLayout` (con `columnCount="4"` y `rowCount="5"`), `Button`.
- **Implementación:** El `TextView` superior actúa como pantalla (`textSize="40sp"`, `gravity="end"`). El teclado usa un `GridLayout` con 4 columnas donde cada botón especifica coordenadas explícitas `android:layout_row` y `android:layout_column`. El botón igual (`=`) abarca 2 columnas mediante `layout_columnSpan="2"`. En `Ejercicio5Activity.kt` se programó la lógica completa para operaciones aritméticas (+, -, ×, ÷), borrado con "C", punto decimal "." y cálculo de resultados con "=".

---

## 2. RESPUESTAS A LAS PREGUNTAS TEÓRICAS DEL TALLER

### 1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?
**Respuesta:**  
`ConstraintLayout` permite crear jerarquías de vistas planas (un solo nivel de profundidad en el árbol de vistas) sin necesidad de anidar múltiples contenedores. Esto reduce significativamente la complejidad del cálculo de diseño durante las fases de medición (*measure*) y distribución (*layout*) del sistema Android, mejorando el rendimiento de renderizado y evitando tirones en la interfaz de usuario (*UI jank*).

### 2. ¿Para qué sirve usar 0dp junto con layout_weight en LinearLayout?
**Respuesta:**  
Establecer `android:layout_width="0dp"` (o `layout_height="0dp"`) le indica al sistema que ignore la dimensión fija inicial de la vista y la calcule dinámicamente de forma proporcional según el valor asignado en `android:layout_weight`. Si se colocara un ancho distinto a `0dp` (como `wrap_content`), el cálculo del espacio resultante sumaría el tamaño del contenido previo al reparto proporcional, produciendo promedios de tamaño incorrectos.

### 3. ¿Cuál es la diferencia entre gravity y layout_gravity?
**Respuesta:**  
- `android:gravity`: Controla la alineación del **contenido interno** dentro de la propia vista (por ejemplo, alinear el texto a la derecha dentro de un `TextView`).
- `android:layout_gravity`: Controla la alineación de la **vista completa** con respecto al contenedor padre que la alberga (por ejemplo, alinear un `Button` a la derecha dentro de un `FrameLayout` o `LinearLayout`).

### 4. ¿Por qué se recomienda usar dp para medidas y sp para texto?
**Respuesta:**  
- **`dp` (Density-independent Pixels):** Asegura que los tamaños de componentes (márgenes, anchos, altos) mantengan una proporción visual física equivalente en pantallas de alta o baja densidad de píxeles.
- **`sp` (Scale-independent Pixels):** Es similar a `dp`, pero además escala en función de las **preferencias de accesibilidad del usuario** (si el usuario aumenta el tamaño de fuente global en los ajustes del sistema, los textos con `sp` aumentarán de tamaño proporcionalmente para facilitar la lectura).

### 5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?
**Respuesta:**  
El anidamiento excesivo de layouts (por ejemplo, múltiples `LinearLayout` jerárquicos) genera el problema conocido como **Layout Inflation Overhead** y **Deep View Hierarchy**. En cada fotograma, Android debe recorrer recursivamente el árbol de vistas para medir y colocar cada elemento. Si la jerarquía es profunda, los tiempos de cálculo superan los 16.6 ms requeridos para 60 FPS, causando tirones, lentitud y mayor consumo de memoria. Se evita sustituyendo la estructura anidada por un `ConstraintLayout` plano.

---

## 3. ESTADO DE LAS PRUEBAS (VERIFICADAS VS PENDIENTES EN EMULADOR)

### Pruebas Realizadas y Verificadas Automáticamente
1. **Compilación del Proyecto:** Se ejecutó la compilación de Gradle (`:app:assembleDebug`) obteniendo un resultado exitoso sin errores de sintaxis ni de recursos.
2. **Registro en AndroidManifest:** Se confirmó la declaración explícita de las 5 actividades (`Ejercicio1Activity` a `Ejercicio5Activity`) y la actividad previa `home`.
3. **Inspección Estática XML y Kotlin:** Se verificó la sintaxis de IDs, restricciones en `ConstraintLayout`, coordenadas de `GridLayout` y los controladores `WindowInsetsCompat`.

### Pruebas Prácticas a Realizar por el Estudiante en el Emulador
Para completar la entrega del taller, realiza manualmente las siguientes validaciones en el emulador:
1. **Navegación General:** Presionar cada botón en `MainActivity` y verificar que abra la pantalla correspondiente, luego presionar "Volver al Menú" (o "Regresar").
2. **Proporción de Pesos (Ejercicio 1):** Verificar que el botón "Mensaje" tenga el doble de ancho que "Seguir" y "Compartir".
3. **Prueba de IDs (Ejercicio 2):** Eliminar temporalmente `android:id="@+id/imgNoticia"` en `ejercicio2.xml` para observar cómo los textos se desplazan a la esquina superior izquierda (0,0), y restaurarlo al finalizar.
4. **Rotación Horizontal (Ejercicio 3):** Abrir el ejercicio 3 y rotar el emulador horizontalmente (Landscape). Verificar que el `ScrollView` permita desplazarse sin cortar los botones.
5. **Superposición Z (Ejercicio 4):** Invertir temporalmente el orden de declaración en `ejercicio4.xml` colocando la `ImageView` al final para observar cómo la imagen cubre al texto, y restaurarlo al finalizar.
6. **Cálculos en Calculadora (Ejercicio 5):** Probar operaciones (+, -, ×, ÷), borrar con "C", ingresar decimales con "." y probar la división por cero para ver la alerta Toast.

---

## 4. CONCLUSIONES Y RECOMENDACIONES

### Conclusiones
1. Cada contenedor de layout (`LinearLayout`, `RelativeLayout`, `ConstraintLayout`, `FrameLayout`, `GridLayout`) satisface necesidades de diseño específicas; la elección adecuada depende de la complejidad de la vista.
2. `ConstraintLayout` combinado con `ScrollView` garantiza interfaces altamente adaptable a diferentes orientaciones y tamaños de pantalla.
3. El uso de recursos limpios en XML junto con una arquitectura en Kotlin ordenada facilita el mantenimiento y la evaluación docente del proyecto.

### Recomendaciones
1. Probar siempre las pantallas tanto en orientación vertical como horizontal antes de la entrega final.
2. Mantener las vistas con IDs descriptivos y comentadas estructuralmente para acelerar las revisiones.
3. Al entregar, adjuntar capturas claras de cada ejercicio funcionando en el emulador.

---

## 5. GUÍA DE ENTREGA Y COMANDOS DE GITHUB

### Archivos Creados
- **Activities:** [Ejercicio1Activity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/Ejercicio1Activity.kt), [Ejercicio2Activity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/Ejercicio2Activity.kt), [Ejercicio3Activity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/Ejercicio3Activity.kt), [Ejercicio4Activity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/Ejercicio4Activity.kt), [Ejercicio5Activity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/Ejercicio5Activity.kt)
- **Layouts XML:** [ejercicio1.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/ejercicio1.xml), [ejercicio2.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/ejercicio2.xml), [ejercicio3.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/ejercicio3.xml), [ejercicio4.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/ejercicio4.xml), [ejercicio5.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/ejercicio5.xml)
- **Drawables:** `ic_profile_avatar.xml`, `ic_news_photo.xml`, `ic_email_msg.xml`, `bg_banner_gradient.xml`, `bg_badge_red.xml`
- **Documentación:** `INFORME_TALLER.md`

### Archivos Modificados
- [AndroidManifest.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/AndroidManifest.xml) (Registro de las 5 nuevas actividades).
- [activity_main.xml](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/res/layout/activity_main.xml) (Añadido ScrollView y la botonera del taller).
- [MainActivity.kt](file:///C:/Users/jpzc2/AndroidStudioProjects/MyApplication3/app/src/main/java/com/example/myapplication3/MainActivity.kt) (Navegación con `Intent` hacia los 5 ejercicios y ventana `home`).

### Pasos para Subir el Proyecto a GitHub
Abre la terminal en la raíz de tu proyecto en Android Studio y ejecuta:

```bash
git add .
git commit -m "Revision final del taller de Layouts en Android Studio"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/MyApplication3.git
git push -u origin main
```
*(Reemplaza `TU_USUARIO` por tu usuario de GitHub).*
