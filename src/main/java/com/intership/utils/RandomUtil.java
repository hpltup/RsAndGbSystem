package com.intership.utils;

import java.util.Random;

public class RandomUtil
{
    static String[] randomLN = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9",
                         "A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                         "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T",
                         "U", "V", "W", "X", "Y", "Z"};

    public static String generateCarNo()
    {
        StringBuilder carNo = new StringBuilder();
        Random random = new Random();
        carNo.append("C");
        for (int i = 0; i < 11; i++)
        {
            carNo.append(randomLN[random.nextInt(36)]);
        }
        return carNo.toString();
    }

    public static String generateGroupNo()
    {
        StringBuilder groupNo = new StringBuilder();
        Random random = new Random();
        groupNo.append("G");
        for (int i = 0; i < 11; i++)
        {
            groupNo.append(randomLN[random.nextInt(36)]);
        }
        return groupNo.toString();
    }

    public static String generateOrderNo()
    {
        StringBuilder orderNo = new StringBuilder();
        Random random = new Random();
        orderNo.append("O");
        for (int i = 0; i < 11; i++)
        {
            orderNo.append(randomLN[random.nextInt(36)]);
        }
        return orderNo.toString();
    }
}
