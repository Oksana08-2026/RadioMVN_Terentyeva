package ru.netology.services;

public class Radio {

    private int numberCurrentRadio; //задаем переменную номера текущей радиостанции
    private int amountOfRadioStations; //задаем переменную максимально допустимого количества радиостанций

    public Radio() {
        amountOfRadioStations = 10; // задаём количество радиостанций по умолчанию 10 (конструктор без параметров)
    }

    public Radio(int amountOfRadioStations) {
        this.amountOfRadioStations = amountOfRadioStations; //задаем желаемое количество радиостанций
    }

    public int getNumberCurrentRadio() {
        return numberCurrentRadio; //вводим метод getter для получения данных о номере радиостанции
    }

    public int getAmountOfRadioStations() {
        return  amountOfRadioStations; //вводим метод getter для получения данных о количестве радиостанций
    }

    public void setNumberCurrentRadio(int newNumberCurrentRadio) { //вводим метод setter чтобы менять данные
        if (newNumberCurrentRadio < 0) {
            return;
        }

        if (newNumberCurrentRadio > amountOfRadioStations - 1) {
            return; //если новый номер радиостанции больше нуля, то количество станций минус 1, т.е. 10-1=9
        }
        numberCurrentRadio = newNumberCurrentRadio;
    }

    public void next() {
            if (numberCurrentRadio == amountOfRadioStations - 1) {
                numberCurrentRadio = 0; // если номер тек радиостанции равен максимальное кол-во станций минус 1 (10-1=9), то текущая станция при нажатии кнопки next становится 0
            } else {
                numberCurrentRadio = numberCurrentRadio + 1; //в остальных случаях обычное переключение станций, т.е. текущий номер при нажтии кнопки некст увеличивается на один
            }
    }

    public void prev() {
        if (numberCurrentRadio == 0) {
            numberCurrentRadio = amountOfRadioStations - 1; // если текущий номер станции равен 0 и нажимаем кнопку prev для переключения назад, то выставляется максимально допустимое значение 9
        } else {
            numberCurrentRadio = numberCurrentRadio - 1; // в противном случае, если текущий номер иной, то при нажатиии кнопки назад, номер станции уменьшается на единицу
        }
    }

    // Громкость радиоприемника - не изменилось

    private int currentVolume;
    private int maxCurrentVolume = 100; //максимально допустимая величина громкости радиоприемника 100

    public int getCurrentVolume() {
        return currentVolume; //вводим метод getter для получения данных о текущем значении громкости радиоприемника радиостанции
    }

    public void setCurrentVolume(int newCurrentVolume) { //вводим метод setter чтобы менять данные о громкости радиоприемника
        if (newCurrentVolume < 0) {
            return;
        }

        if (newCurrentVolume > maxCurrentVolume) {
            return;
        }
        currentVolume = newCurrentVolume;
    }

    public void increaseVolume() { //метод увеличения громкости
        if(currentVolume < maxCurrentVolume) {
            currentVolume = currentVolume + 1; // если текущее значение громкости меньше максимального, то при нажатии (+) значение увеличивается на единицу
        }
    }

    public void reductionVolume() { //метод уменьшения громкости
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1; // если текущее значение громкости ,больше 0, то при нажатиии кнопки (-), значение громкости уменьшается на единицу
        }
    }


}