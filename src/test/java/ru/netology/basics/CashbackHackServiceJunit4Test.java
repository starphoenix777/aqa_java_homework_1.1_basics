package ru.netology.basics;

import org.junit.Assert;
import org.junit.Test;

public class CashbackHackServiceJunit4Test {

    private final CashbackHackService service = new CashbackHackService();

    @Test
    public void shouldRemain100WhenAmountIs900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldRemain0WhenAmountIs1000() {
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldRemain900WhenAmountIs100() {
        int amount = 100;
        int expected = 900;
        int actual = service.remain(amount);
        Assert.assertEquals(expected, actual);
    }
}
