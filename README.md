# Policía360.Ascensos - Simulador de Examen de Conocimientos

![Java Version](https://img.shields.io/badge/Java-SE%2017-blue.svg)
![Platform](https://img.shields.io/badge/Platform-Desktop%20(Java%20Swing)-lightgrey.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Status](https://img.shields.io/badge/Project%20Status-In%20Development-yellow.svg)

> Aplicación de escritorio desarrollada en Java para apoyar la preparación de efectivos de la Policía Nacional del Perú (PNP) en procesos de ascenso mediante simulacros basados en el balotario oficial.

---

## 📌 Descripción del Proyecto

**Policía360.Ascensos** es una herramienta educativa que simula exámenes de conocimientos en base al balotario oficial de la PNP, con más de 3,000 preguntas clasificadas en 21 temas legales. El software permite al usuario practicar mediante simulacros aleatorios o revisar todas las preguntas por tema, recibiendo retroalimentación inmediata.

Este repositorio centraliza el desarrollo colaborativo del proyecto, usando GitHub como herramienta principal para el control de versiones, seguimiento de tareas, y colaboración entre desarrolladores.

---

## 🚀 Características Principales

- ✅ Simulacros aleatorios de 20 preguntas con temporizador
- ✅ Visualización clara de preguntas y alternativas por tema
- ✅ Retroalimentación visual inmediata para respuestas
- ✅ Carga automática de más de 3,000 preguntas desde archivos CSV
- ✅ Interfaz amigable basada en Java Swing
- ✅ Funcionamiento completamente offline
- ✅ Arquitectura modular con patrón MVC
- ✅ Control de errores y manejo de excepciones robusto
- ✅ Desarrollo colaborativo usando ramas, PRs e issues

---

## 🧑‍💻 Tecnologías y Herramientas

- **Lenguaje:** Java SE 17
- **IDE:** Apache NetBeans 22
- **Interfaz Gráfica:** Java Swing
- **Control de versiones:** Git + GitHub
- **Arquitectura:** MVC (Modelo-Vista-Controlador)
- **Gestión de dependencias:** Manual (sin Maven/Gradle en esta fase)
- **Metodología:** Scrum ágil en iteraciones de 2 semanas
- **IA Generativa:** Asistencia en generación de código y refactorización

---

## 🗂️ Estructura del Proyecto
SimuladorBalotario/

├── src/

│ ├── com.mycompany.simuladorbalotario/

│ ├── com.mycompany.simuladorbalotario.gui/

│ ├── com.mycompany.simuladorbalotario.modelo/

│ └── com.mycompany.simuladorbalotario.util/

├── resources/

│ └── *.csv (archivos de preguntas por tema)

├── .gitignore

└── pom.xlm

---

## ⚙️ Instalación y Ejecución

### Requisitos

- Java Development Kit (JDK) 17+
- Apache NetBeans 22 (o cualquier IDE compatible con Java Swing)
- Sistema operativo: Windows (recomendado)

---

### Instrucciones

1. **Clona este repositorio:**

```bash
git clone https://github.com/tu_usuario/Policia360-Ascensos.git
```

2. **Abre el proyecto en NetBeans:**

- Selecciona File > Open Project
- Navega a la carpeta clonada y ábrela como proyecto Java

3. **Ejecuta el archivo principal:**

> SimuladorBalotario.java

4. **¡Empieza a usar el simulador!**

---

## 🧪 Pruebas

Actualmente en desarrollo de clases de prueba unitarias. Las pruebas manuales se realizan por iteración y revisión funcional.

---

## 🧠 Contribución

¡Este proyecto está abierto a la colaboración! Puedes contribuir de las siguientes maneras:

- Reportando bugs o errores aquí
- Proponiendo mejoras en los issues
- Creando pull requests con nuevas funcionalidades
- Ayudando a mejorar la documentación

**Reglas para Pull Requests**

- Utiliza ramas con el prefijo feature/, fix/ o refactor/
- Explica claramente los cambios realizados
- Asegúrate de que el código compila y funciona antes de hacer el PR

---

## 📄 Licencia

Este proyecto está licenciado bajo la Licencia MIT. Consulta el archivo LICENSE
 para más detalles.

---

## 👨‍🏫 Créditos

Desarrollado por un equipo multidisciplinario de estudiantes y profesionales en ingeniería de software como parte de un proyecto académico y de mejora continua.
Inspirado por las necesidades de formación continua de los efectivos de la Policía Nacional del Perú.

---

## 📬 Contacto

¿Tienes preguntas, sugerencias o ideas?
Puedes abrir un issue o escribirnos directamente a:

📧 https://t.me/AlexQuiax

---

## 🗺️ Próximos pasos

- Implementación de sistema de puntuación persistente
- Incorporación de base de datos local (SQLite)
- Modo examen oficial (sin feedback inmediato)
- Exportación de resultados en PDF
- Versión web y/o móvil

> "El conocimiento no solo se adquiere, se entrena. Policía360.Ascensos es tu gimnasio académico." 💪📘

---

### ✅ Siguientes pasos opcionales que podrías considerar:

- Crear el archivo `LICENSE` si vas a usar la licencia MIT u otra.
- Configurar un `CONTRIBUTING.md` si planeas abrir el proyecto a más colaboradores.
- Usar `GitHub Actions` para pruebas automáticas (si agregas test).
- Incluir imágenes o capturas de pantalla en el README si quieres hacerlo más visual (puedo ayudarte a prepararlas).



