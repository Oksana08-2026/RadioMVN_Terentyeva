package ru.netology.services;

public class Radio {

    private int numberCurrentRadio;
    private int maxNumberCurrentRadio = 9; //максимально допустимый номер радиостанции

    public int getNumberCurrentRadio() {
        return numberCurrentRadio; //вводим метод getter для получения данных о номере радиостанции
    }

    public void setNumberCurrentRadio(int newNumberCurrentRadio) { //вводим метод setter чтобы менять данные
        if (newNumberCurrentRadio < 0) {
            return;
        }

        if (newNumberCurrentRadio > maxNumberCurrentRadio) {
            return;
        }
        numberCurrentRadio = newNumberCurrentRadio;
    }

    public void next() {
        if(numberCurrentRadio == maxNumberCurrentRadio) {
            numberCurrentRadio = 0; //после достижения номера станции 9 при нажатии кнопки next следующая 0
        } else {
            numberCurrentRadio = numberCurrentRadio + 1; //в остальных случаях обычное переключение станций
        }
    }

    public void prev() {
        if (numberCurrentRadio == 0) {
            numberCurrentRadio = maxNumberCurrentRadio; // если текущий номер станции равен 0 и нажимаем кнопку prev для переключения назад, то выставляется максимально допустимое значение 9
        } else {
            numberCurrentRadio = numberCurrentRadio - 1; // в противном случае, если текущий номер иной, то при нажатиии кнопки назад, номер станции уменьшается на единицу
        }
    }

    // Громкость радиоприемника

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
