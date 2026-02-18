import { test ,Page,chromium, Browser, BrowserContext} from '@playwright/test';
import * as path from 'path';
import * as fs from 'fs';

const AUTH_STATE_PATH = path.join(__dirname, '../auth-auto-state.json');

test('Automated Login Test', async () => {
    if (fs.existsSync(AUTH_STATE_PATH)) {
        console.log(AUTH_STATE_PATH)
        console.log('Using saved login state');
        await useExistingAuth();
    } else {
        console.log('No saved auth. Logging in for the first time');
        await loginAndSave();
    }
});

async function loginAndSave() {
    const browser: Browser = await chromium.launch({ headless: false });
    const context: BrowserContext = await browser.newContext();
    const page: Page = await context.newPage();
    
    try {
        console.log('GitHub login');
        await page.goto('https://github.com/login');
        
        await page.fill('input[name="login"]', getEmail());
        await page.fill('input[name="password"]', getPassword());
        await page.click('input[type="submit"]');
        
        console.log('Login successful!');
        
        await context.storageState({ path: AUTH_STATE_PATH });
        console.log('Login saved to:', AUTH_STATE_PATH );
        
        await page.waitForTimeout(3000);
        
    } catch (error) {
        console.error('Login failed:', error);
    } finally {
        await browser.close();
    }
}

async function useExistingAuth() {
    const browser: Browser = await chromium.launch({ headless: false });
    const context: BrowserContext = await browser.newContext({
        storageState: AUTH_STATE_PATH
    });
    const page: Page = await context.newPage();
    
    try {
        await page.goto('https://github.com');
        console.log('Logged in automatically!');
        console.log('Page Title:', await page.title());
        
        await page.waitForTimeout(5000);
        
    } catch (error) {
        console.error('Error:', error);
    } finally {
        await browser.close();
    }
}








function getEmail():string{
    return "arshpreet0907singh@gmail.com";
}
function getPassword():string{
    return "#Yashkijay@123";
}
