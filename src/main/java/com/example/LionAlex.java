package com.example;

import java.util.List;

/*
Алекс из Мадагаскара
Особенности:
 - Всегда самец (поэтому конструктор принимает только Feline).
 - Нет львят.
 - Есть друзья и фиксированное место обитания.
*/

public class LionAlex extends Lion {

    public LionAlex (Feline feline)throws Exception {
        super("Самец", feline);
    }

    public List<String> getFriends() {
        return List.of("Марти", "Глория", "Мелман");
    }

    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }

    @Override
    public int getKittens() {
        return 0;
    }
}
