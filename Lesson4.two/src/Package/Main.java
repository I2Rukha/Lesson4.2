package Package;

import java.time.LocalDateTime;

/*
 * Продолжаю свой путь становлением
 * Java-Developer'ом и становлением
 * IT'шником
 * Сегодня уже прохожу модуль:
 * "Объекты и классы. Часть 1. Методы и классы"
 * 
 */

public class Main {
	
	/*
	 * Задание 1.
	 * Создайте метод, который будет выводить в консоль текущую дату и текущее время
	 */

	// Моё решение
	public static void PRINT_CURRENT_DATE_TIME () { // Создаем метод и заполняем его необходимыми данными для последующего вывода в консоль
		
		System.out.println("Дата и время:" + "\n" + LocalDateTime.now());
	}
	
	/*
	 *  Задание 2. Создайте метод, вызывающий сам себя
	 */
	
	// Моё решение
	public static int i = 0; // Создаем переменную, которую будем итерировать
	public static int max = 10; // Проверка на максимальное значение для переменной "i"
	
	public static void ITERATE () { // Создаем метод, который бдует вызывать сам себя
		
		if (i < max) {
			i = i + 1;
			System.out.println(i);
			ITERATE();
		}
		
	}
	
	public static void main (String args[]) {
		
		PRINT_CURRENT_DATE_TIME();
		System.out.println();
		ITERATE();
		
	}

}
