import { defineConfig } from '@playwright/test';
import { loadEnvFile } from 'node:process';

// Carga las variables de entorno.
loadEnvFile('.env');

// Configuracion general de Playwright.
export default defineConfig({

    // Ubicacion de los casos de prueba.
    testDir: './tests',

    // Tiempo maximo de ejecucion por prueba.
    timeout: 30000,

    // Configuracion de ejecucion.
    fullyParallel: false,
    workers: 1,
    retries: 0,

    // Configuracion de las peticiones HTTP.
    use: {
        baseURL: process.env.BASE_URL,

        extraHTTPHeaders: {
            'Accept': 'application/json'
        },

        ignoreHTTPSErrors: false
    },

    // Configuracion de los reportes.
    reporter: [
        ['list'],
        ['html', {
            outputFolder: 'reports/html',
            open: 'never'
        }]
    ],

    // Ubicacion de los archivos de ejecucion.
    outputDir: 'reports/test-results'

});