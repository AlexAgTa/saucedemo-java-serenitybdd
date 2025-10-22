Conclusiones del ejercicio

- Se implementó un flujo E2E tanto en Java (Serenity Screenplay) como en Cypress.
- Se usaron fixtures para parametrizar datos de usuario y checkout en ambos frameworks.
- El test valida: login, añadir productos, visualizar carrito, completar formulario y finalizar compra.
- Notas y limitaciones:
  - La implementación de Screenplay es básica; para producción convendría mejorar selectors (usar ids específicos), separar responsabilidades y añadir pasos/expectativas intermedias.
  - El test Java actualmente usa un selector genérico para añadir items (el mismo botón para todos); en entornos reales elegiríamos items por nombre.
  - Si el sitio cambia estructura, los tests deberán actualizarse; añadir PageObjects más robustos y mapeo por producto es recomendable.
