package org.course.tests;

import org.course.pages.CartPage;
import org.course.pages.MainPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WildberriesTest {
    private MainPage mainPage;

    @BeforeEach
    public void start(){
        mainPage = new MainPage();
        mainPage.openMainPage();
    }

    @Test
    public void testAddToCart(){
        String mainPageProductName1 = mainPage.getProductName(0);
        String mainPageProductName2 = mainPage.getProductName(1);

        String mainPagePrice1 = mainPage.getProductPrice(0);
        String mainPagePrice2 = mainPage.getProductPrice(1);

        mainPage.addProductToCart(0);
        mainPage.addProductToCart(1);

        CartPage cartPage = mainPage.goToCart();

        String cartPageProductName1 = cartPage.getProductName(0);
        String cartPageProductName2 = cartPage.getProductName(1);

        String cartPagePrice1 = cartPage.getSinglePrice(0);
        String cartPagePrice2 = cartPage.getSinglePrice(1);

        assertEquals(mainPageProductName1, cartPageProductName1);
        assertEquals(mainPageProductName2, cartPageProductName2);
        assertEquals(mainPagePrice1, cartPagePrice1);
        assertEquals(mainPagePrice2, cartPagePrice2);
    }
}
