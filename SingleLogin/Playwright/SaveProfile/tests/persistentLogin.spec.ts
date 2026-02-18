import { test ,chromium, Browser, BrowserContext} from '@playwright/test';
import * as path from 'path';
import * as os from 'os';

test('Persistent Login Test', async () => {
   
    const profilePath = path.join(os.homedir(), 'PlaywrightProfilePlaywright');
    
   
    const context: BrowserContext = await chromium.launchPersistentContext(profilePath, {
        headless: false,
        viewport: { width: 1280, height: 720 },
        args: ['--start-maximized']
    });
    
    const pages = context.pages();
    const page = pages.length > 0 ? pages[0] : await context.newPage();
    
    try {
 
        await page.goto('https://github.com');
        
        const signInButton = await page.$('a:has-text("Sign in")');
        
        if (signInButton) {
            await page.getByRole('link', { name: 'Sign in' }).click();
            await page.fill('input[name="login"]', getEmail());
            await page.fill('input[name="password"]', getPassword());
            await page.click('input[type="submit"]');
            
            console.log('Profile saved! Run the script again to test.');
        } else {
            
            await page.goto('https://github.com/settings/profile');
            await page.waitForTimeout(2000);
            console.log('Successfully accessed your profile page!');
        }
        
        console.log('\nCurrent URL:', page.url());
        console.log('Page Title:', await page.title());
        
        await page.waitForTimeout(5000);
        
    } catch (error) {
        console.error('Error:', error);
    } finally {
        await context.close();
    }
});



















function getEmail():string{
    return "arshpreet0907singh@gmail.com";
}
function getPassword():string{
    return "#Yashkijay@123";
}
