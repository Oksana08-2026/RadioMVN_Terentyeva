package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test

    public void shouldSetRadioStation() { //тестируем выставление значения радостанции, например 7
        Radio radio = new Radio();

        radio.setNumberCurrentRadio(7);

        int expected = 7;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void shouldNotSetNumberRadioStationAboveMax() { //тестируем, что при попытке выставить номер радиостанции 10 текущая станция будет 0
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(10);

        int expected = 0;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotSetNumberRadioStationBelowMin() { //тестируем, что при попытке выставить номер радиостанции ниже 0, ничего не произойдет
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(-1);

        int expected = 0;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetToZeroWhenNumberCurrentRadioIsLast() { // тестируем, что при достижении станцией номера 9 и нажатия кнопки next номер станции становится 0
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(9);

        radio.next();

        int expected = 0;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetToNextNumberCurrentRadioWhenUsual() { // тестируем, что при обычном переключении номера станции при нажатии кнопки next номер станции становится больше на единицу, например со 2 на третью
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(2);

        radio.next();

        int expected = 3;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetMaxNumberCurrentRadioWhenZero() { // проверяем, что при текущем значении радиостанции 0 и нажатии кнопки назад отразится номер станции максимально возможный, т.е. 9
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(0);

        radio.prev();

        int expected = 9;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetToPrevNumberCurrentRadioWhenUsual() { // тестируем, что при текущем значении станции в допустимом диапазоне и нажатии кнопки назад, выставляется номер станции меньше на единицу, например с 5 на 4
        Radio radio = new Radio();
        radio.setNumberCurrentRadio(5);

        radio.prev();

        int expected = 4;
        int actual = radio.getNumberCurrentRadio();

        Assertions.assertEquals(expected, actual);
    }

    //Тесты для громкости радиоприемника - не изменились

    @Test

    public void shouldSetCurrentVolume() { //тестируем выставление значения громкости радиоприемника, например 25
        Radio volume = new Radio();

        volume.setCurrentVolume(25);

        int expected = 25;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);

    }


    @Test
    public void shouldNotIncreaseVolumeAboveMax() { // при громкости 100 нажатие (+) значение не меняет
        Radio volume = new Radio();
        volume.setCurrentVolume(100);

        volume.increaseVolume();

        int expected = 100;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotSetCurrentVolumeAboveMax() { //тестируем, что при попытке выставить громкость более 100, ничего не произойдет
        Radio volume = new Radio();
        volume.setCurrentVolume(100);
        volume.setCurrentVolume(101);

        int expected = 100;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotReduceVolumeBelowMin() { // при громкости 0 и нажатии (−) значение не меняется
        Radio volume = new Radio();
        volume.setCurrentVolume(0);

        volume.reductionVolume();

        int expected = 0;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotSetCurrentVolumeBelowMin() { //тестируем, что при текущем значение громкости 0 и нажатии (-), ничего не произойдет, значение останется 0
        Radio volume = new Radio();
        volume.setCurrentVolume(-1);

        int expected = 0;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetToIncreaseCurrentVolumeWhenUsual() { // тестируем, что при обычном переключении громкости при нажатии кнопки (+) громкость становится больше на единицу, например с 30 на 31
        Radio volume = new Radio();
        volume.setCurrentVolume(30);

        volume.increaseVolume();

        int expected = 31;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetToReductionCurrentVolumeWhenUsual() { // тестируем, что при текущем значении громкости в допустимом диапазоне и нажатии кнопки (-), громкость становится меньше на единицу, например с 30 на 29
        Radio volume = new Radio();
        volume.setCurrentVolume(30);

        volume.reductionVolume();

        int expected = 29;
        int actual = volume.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }
}
