# Proyecto E2E: Serenity BDD (Java) + Cypress

Este repositorio contiene una implementación de pruebas E2E para https://www.saucedemo.com/v1/ usando dos frameworks diferentes para comparación:

- Java + Serenity BDD (utilizando el patrón Screenplay)
- Cypress (JavaScript)

## Casos de Prueba Implementados

- Login exitoso con credenciales válidas
- Navegación por catálogo y selección de productos
- Añadir dos productos al carrito
- Verificación del carrito de compras
- Proceso de checkout completo usando fixtures
- Validación de confirmación de compra

## Pre-requisitos

- Java 21 (requerido para Serenity BDD)
- Maven 3.9.x o superior
- Node.js 14.x o superior
- npm 6.x o superior
- Chrome (o ajustar el driver en serenity.properties)
- Git

## Guía de Instalación

1. Clonar el repositorio:
```bash
git clone https://github.com/AlexAgTa/saucedemo-java-serenitybdd.git
cd screenplay-bdd
```

2. Configurar pruebas de Serenity:
```bash
mvn clean install
```

3. Configurar pruebas de Cypress:
```bash
cd cypress
npm install
```

## Ejecutar las Pruebas

### Serenity BDD (Java)

1. Ejecutar los tests:
```bash
cd ..  # Asegurarse de estar en la raíz del proyecto
mvn clean verify
```

2. Ver el reporte:
   - Navegar a `target/site/serenity/index.html`
   - Abrir el archivo en un navegador web

Los fixtures para Serenity se encuentran en `src/test/resources/fixtures/user.json`.

### Cypress

1. Modo headless (recomendado para CI/CD):
```bash
cd cypress
npx cypress run
```

2. Modo interactivo (útil durante desarrollo):
```bash
npx cypress open
```

3. Ver los reportes:
   - Navegar a `cypress/reports/`
   - Abrir el archivo `mochawesome_*.html` más reciente en un navegador

## Estructura del Proyecto

```
screenplay-bdd/
├── cypress/                     # Tests de Cypress
│   ├── cypress/
│   │   ├── e2e/               # Specs de pruebas
│   │   ├── fixtures/          # Datos de prueba
│   │   └── reports/          # Reportes Mochawesome
│   └── package.json
├── src/                        # Tests de Serenity
│   └── test/
│       ├── java/             # Código fuente
│       └── resources/        # Recursos y fixtures
└── serenity.properties        # Configuración de Serenity
```

## Reportes y Evidencias

### Serenity BDD
- Reportes HTML detallados con screenshots
- Métricas de ejecución
- Trazabilidad de requerimientos
- Ubicación: `target/site/serenity/index.html`

### Cypress
- Reportes HTML con Mochawesome
- Videos de la ejecución (en modo headless)
- Screenshots en caso de fallos
- Ubicación: `cypress/reports/mochawesome_*.html`

## Notas
- Los videos y screenshots se generan automáticamente pero no se incluyen en el repositorio (solo para cypress, ubicado en `cypress/cypress/videos/purchase.cy.js`)
- Los reportes se generan en cada ejecución y se sobrescriben
- Se recomienda ejecutar los tests en un ambiente limpio después de clonar

## Troubleshooting

Si encuentras problemas:

1. Verifica las versiones de Java y Node.js
2. Limpia las carpetas de reportes:
```bash
rm -rf cypress/reports/* target/
```
3. Reinstala las dependencias:
```bash
mvn clean install
cd cypress && npm install
```
