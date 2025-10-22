import '@shelex/cypress-allure-plugin';

// Configure Allure plugin
Cypress.on('test:before:run', () => {
  if (Cypress.env('allure')) {
    cy.allure().feature('Purchase Flow');
  }
});