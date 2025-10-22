# Proyecto E2E: Serenity BDD (Java) + Cypress

Este repositorio contiene una implementación de pruebas E2E para https://www.saucedemo.com/v1/ usando:

- Java + Serenity BDD (Screenplay)
- Cypress (JavaScript)

Casos probados:
- Evaluar login
- Añadir dos productos al carrito
- Visualizar carrito
- Completar formulario de compra usando fixtures
- Finalizar compra y verificar mensaje de éxito

Requisitos previos:
- Java 11+, Maven, Node.js y npm instalados
- Chrome instalado (o ajustar driver en serenity.properties)

Ejecutar tests Serenity (Java):

```bash
cd d:/Projects/Java/002_Training/screenplay-bdd
mvn clean verify
```

Los fixtures para Serenity se encuentran en `src/test/resources/fixtures/user.json`.

Ejecutar tests Cypress:

```bash
cd d:/Projects/Java/002_Training/screenplay-bdd/cypress
npm install
npx cypress run --spec "cypress/e2e/purchase.cy.js"
```

O abrir la UI con `npx cypress open`.
