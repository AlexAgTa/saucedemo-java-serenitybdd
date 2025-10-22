describe('SauceDemo purchase flow', () => {
  beforeEach(() => {
    cy.fixture('user').as('userData')
    // reset the application state before each test
    cy.visit('/')
    cy.clearLocalStorage()
    cy.clearCookies()

    // Configure Allure for this test
    if (Cypress.env('allure')) {
      cy.allure()
        .epic('E2E Tests')
        .feature('Purchase Flow')
        .story('User can complete a purchase')
    }
  })

  it('logs in, adds two products, checks out and completes purchase', function() {
    // login
    cy.visit('/')
    cy.get('#user-name').type(this.userData.username)
    cy.get('#password').type(this.userData.password)
    cy.get('#login-button').click()

    // verify login success and wait for inventory
    cy.get('#inventory_container', { timeout: 10000 }).should('be.visible')

    // get all add to cart buttons and click first two
    cy.get('button.btn_primary.btn_inventory').then($buttons => {
      cy.wrap($buttons[0]).click()
      cy.wrap($buttons[1]).click()
    })

    // verify cart badge shows 2 items
    cy.get('.shopping_cart_badge').should('have.text', '2')

    // go to cart
    cy.get('.shopping_cart_link').click()
    
    // verify we're on cart page and items are loaded
    cy.url().should('include', '/cart.html')
    cy.get('.cart_item').should('have.length', 2)

    // click checkout using the correct class selector
    cy.get('.checkout_button')
      .should('exist')
      .should('have.class', 'btn_action')
      .click()

    // verify we reached checkout and fill form
    cy.url().should('include', '/checkout-step-one.html')
    
    // wait for form to be loaded
    cy.get('.checkout_info', { timeout: 10000 }).should('be.visible')
    
    // fill form
    cy.get('#first-name').should('be.visible').type(this.userData.firstName)
    cy.get('#last-name').should('be.visible').type(this.userData.lastName)
    cy.get('#postal-code').should('be.visible').type(this.userData.postalCode)
    
    // click continue button using the correct selector
    cy.get('input.btn_primary.cart_button[type="submit"]', { timeout: 10000 })
      .should('be.visible')
      .should('have.value', 'CONTINUE')
      .click()

    // complete purchase
    cy.url().should('include', '/checkout-step-two.html')
    cy.get('.cart_button')
      .should('be.visible')
      .and('have.text', 'FINISH')
      .click()

    // verify success
    cy.url().should('include', '/checkout-complete.html')
    cy.get('.complete-header')
      .should('be.visible')
      .and('have.text', 'THANK YOU FOR YOUR ORDER')
  })
})
