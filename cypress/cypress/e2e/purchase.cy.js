describe('SauceDemo purchase flow', () => {
  beforeEach(() => {
    cy.fixture('user').as('userData')
  })

  it('logs in, adds two products, checks out and completes purchase', function() {
    cy.visit('/')
    cy.get('#user-name').type(this.userData.username)
    cy.get('#password').type(this.userData.password)
    cy.get('#login-button').click()

  // verify login success - inventory container visible
  cy.get('#inventory_container').should('be.visible')

    // add two products
    cy.get('button.btn_inventory').should('have.length.gte', 2)
    cy.get('button.btn_inventory').eq(0).click()
    cy.get('button.btn_inventory').eq(1).click()

  // view cart
    cy.get('a.shopping_cart_link').click()

    // checkout
    cy.get('#checkout').click()
    cy.get('#first-name').type(this.userData.firstName)
    cy.get('#last-name').type(this.userData.lastName)
    cy.get('#postal-code').type(this.userData.postalCode)
    cy.get('#continue').click()
    cy.get('#finish').click()

  // assert success
  cy.get('h2.complete-header').should('be.visible')

  })
})
