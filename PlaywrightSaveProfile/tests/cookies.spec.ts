import { test ,Page,chromium, Browser, BrowserContext} from '@playwright/test';
import * as fs from 'fs';
import * as path from 'path';

const COOKIE_FILE = path.join(__dirname, '../cookies.json');


test('Cookies Login Test', async () => {
    const browser = await chromium.launch({ headless: false });
    const context: BrowserContext = await browser.newContext();
    const page: Page = await context.newPage();
    
    try {
        if (!fs.existsSync(COOKIE_FILE)) {
            console.log('First run login');
            await page.goto('https://github.com/login');
            await page.fill('input[name="login"]', getEmail());
            await page.fill('input[name="password"]', getPassword());
            await page.click('input[type="submit"]');
            
            await saveCookies(context);
            console.log('Run the script again to test!');
            
        } else {
            console.log('Loading saved cookies');
            await loadCookies(context);
            
            await page.goto('https://github.com');
            await page.waitForTimeout(3000);
            
            console.log('Page Title:', await page.title());
            console.log('Current URL:', page.url());
        }
        
        await page.waitForTimeout(5000);
        
    } catch (error) {
        console.error('Error:', error);
    } finally {
        await browser.close();
    }
});

async function saveCookies(context: BrowserContext): Promise<void> {
    const cookies = await context.cookies();
    fs.writeFileSync(COOKIE_FILE, JSON.stringify(cookies, null, 2));
    console.log(`Cookies saved Total: ${cookies.length}`);
}

async function loadCookies(context: BrowserContext): Promise<void> {
    if (!fs.existsSync(COOKIE_FILE)) {
        return;
    }
    
    const cookies = JSON.parse(fs.readFileSync(COOKIE_FILE, 'utf-8'));
    await context.addCookies(cookies);
    console.log(`Cookies loaded Total: ${cookies.length}`);
}












function getEmail():string{
    return "arshpreet0907singh@gmail.com";
}
function getPassword():string{
    return "#Yashkijay@123";
}
