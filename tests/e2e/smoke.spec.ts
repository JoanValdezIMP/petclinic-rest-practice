import { test, expect } from '@playwright/test';

// Smoke E2E del frontend Angular servido con `ng serve` en la raiz (http://host:4200/).
// La app usa <base href="/petclinic">: se entra por la raiz y se navega con el menu,
// como haria un usuario, en lugar de abrir rutas profundas.

// Riesgo cubierto: el frontend no arranca (errores de compilacion, scripts no servidos).
test('la pagina principal de PetClinic carga', async ({ page }) => {
  await page.goto('/');
  await expect(page.getByRole('heading', { name: 'Welcome to Petclinic' })).toBeVisible();
});

// Riesgo cubierto: integracion frontend-backend (URL del API, CORS, backend caido o sin datos).
test('la busqueda de propietarios muestra datos del backend', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('button', { name: /Owners/ }).click();

  const ownersResponse = page.waitForResponse(
    (r) => r.url().includes('/petclinic/api/owners') && r.request().method() === 'GET',
  );
  await page.getByRole('link', { name: /Search/ }).click();

  const response = await ownersResponse;
  expect(response.status()).toBe(200);
  await expect(page.getByRole('heading', { name: 'Owners' })).toBeVisible();
  // George Franklin forma parte de los datos iniciales de H2 del backend.
  await expect(page.locator('td.ownerFullName', { hasText: 'George Franklin' })).toBeVisible();
});
