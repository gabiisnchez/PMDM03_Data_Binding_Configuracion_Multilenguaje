# 📏 PMDM03: Data Binding, Configuración y Multilenguaje (EU2US Size Converter)

Este repositorio contiene dos proyectos de Android nativo en Java que implementan la misma lógica de conversión de tallas de calzado (EU a US). El propósito es comparar dos enfoques fundamentales en la interacción de la interfaz de usuario: el método tradicional (`findViewById`) y la implementación moderna con **Data Binding**.

Los proyectos están comprimidos en archivos `.rar` para facilitar la gestión del gran volumen de archivos generados por Android Studio.

---

## 📂 Contenido del Repositorio

| Archivo `.rar` | Nombre del Proyecto | Enfoque de UI |
| :--- | :--- | :--- |
| `EU2US_Size_Converter.rar` | **EU2US\_Size\_Converter** | **Tradicional (`findViewById`)** |
| `EU2US_Size_Converter_Databinding.rar` | **EU2US\_Size\_Converter\_Databinding** | **Moderno (Data Binding)** |

---

## ✨ Características Comunes

Ambas versiones implementan:

* **Lógica de Conversión:** Una tabla de equivalencias de tallas del calzado EU a US.
* **Validación de Entrada:** Manejo de errores para entradas no numéricas o tallas fuera de rango.
* **Multilenguaje:** Todos los textos y mensajes se gestionan a través de `strings.xml`, incluyendo el uso de formato (`%1$.1f`) para la salida numérica.

---

## 🛠️ Diferencias en la Implementación (Java)

| Aspecto | `EU2US_Size_Converter_Traditional` | `EU2US_Size_Converter_DataBinding` |
| :--- | :--- | :--- |
| **Inicialización de UI** | `setContentView(R.layout.activity_main);` | `binding = DataBindingUtil.setContentView(...)` |
| **Acceso a Vistas** | Múltiples llamadas a `findViewById(R.id.id_vista)` | Acceso directo vía `binding.idVistaCamelCase` |
| **Variables de Clase** | Declaración de `private EditText size;` etc. | Solo se declara el objeto `private ActivityMainBinding binding;` |

---

## 🚀 Instalación y Ejecución

Para acceder y ejecutar cualquiera de los proyectos:

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/gabiisnchez/PMDM03_Data_Binding_Configuracion_Multilenguaje.git](https://github.com/gabiisnchez/PMDM03_Data_Binding_Configuracion_Multilenguaje.git)
    ```
2.  **Descomprimir los Archivos:**
    Descomprime el archivo `.rar` del proyecto que deseas abrir (ej. `EU2US_Size_Converter_DataBinding.rar`).
3.  **Abrir en Android Studio:**
    Abre la carpeta resultante de la descompresión como un proyecto existente en Android Studio.
4.  **Sincronizar y Ejecutar:**
    Espera la sincronización de Gradle y ejecuta el proyecto en tu dispositivo o emulador.

---

## 👥 Autores

### Alejandro Martínez Bou

[![GitHub](https://img.shields.io/badge/GitHub-AlejandroBou-181717?style=for-the-badge&logo=github)](https://github.com/AlejandroBou)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Alejandro_Martínez_Bou-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/alejandro-mart%C3%ADnez-bou-3666a6349/)

### Gabriel Sánchez Heredia

[![GitHub](https://img.shields.io/badge/GitHub-gabiisnchez-181717?style=for-the-badge&logo=github)](https://github.com/gabiisnchez)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Gabriel_Sánchez_Heredia-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/gabrielsanher/)

## 📧 Contacto

Para preguntas o sugerencias sobre el proyecto:

- 📫 Abre un issue en el repositorio
- 💬 Inicia una discusión en la pestaña Discussions
- ⭐ Da una estrella si te ha sido útil

---

<div align="center">

⭐ **¡No olvides dar una estrella al proyecto si te ha sido útil!** ⭐

**Desarrollado con ❤️ como proyecto de PMDM.**

[🔝 Volver arriba](#-pmdm03-data-binding-configuración-y-multilenguaje-eu2us-size-converter)

</div>
