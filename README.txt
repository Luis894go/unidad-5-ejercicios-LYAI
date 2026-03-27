PROYECTO: Analizador Sintáctico LL(1) - Diseño Profesional

Cómo abrirlo en IntelliJ IDEA:
1. Descomprime el archivo ZIP.
2. En IntelliJ IDEA selecciona Open.
3. Abre la carpeta analizador-ll1-pro.
4. Espera a que Maven cargue las dependencias.
5. Ejecuta MainApplication.java.

Qué probar:
- Correctas: a+b*c | (a+b)*c | a*(b+c)
- Incorrectas: a+*b | (a+b | +a

Recomendación:
Usa JDK 17 o JDK 21 para evitar advertencias con JavaFX.
