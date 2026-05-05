package ru.netology.basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTestng {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldRemain100WhenAmountIs900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldRemain0WhenAmountIs1000() {
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldRemain900WhenAmountIs100() {
        int amount = 100;
        int expected = 900;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected);
    }
}
