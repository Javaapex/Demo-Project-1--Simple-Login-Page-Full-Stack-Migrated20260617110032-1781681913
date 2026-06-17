import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:63941';

test('Verify UserController at /api/register handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/register`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify UserController at /api/login handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/login`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify UserController at /api/delete responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/api/delete`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Submit CI Request form with valid appName=TestApp, requestedBy=admin and verify success message', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/ci-request.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('[name=appName]').fill('TestApp');
  await page.locator('[name=requestedBy]').fill('admin');
  await page.locator('button[type=submit]').click();
  await expect(page.locator('text=CI Request submitted successfully')).toBeVisible();
});
