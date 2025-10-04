package ru.netology.service.StatsService;

public class StatsService {
    public long calculateSumAll(long[] sales) {
        long sum = 0; // Переменная для подсчета суммы
        for (long sale : sales) {
            sum = sum + sale;
        }
        return sum;
    }

    public int calculateAverageSum(long[] sales) {
        long averageSum = 0; // Средняя сумма
        long sum = 0; // Промежуточная сумма
        for (long sale : sales) {
            sum = sum + sale;
            averageSum = sum / 12;
        }
        return (int) averageSum;
    }

    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                maxMonth = i; // запомним его как минимальный
            }
        }

        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minAverage(long[] sales) {
        int minAverage = calculateAverageSum(sales); // количество месяцев, в которых продажи были ниже среднего
        int count = 0;
        for (long sale : sales) {
            if (sale < minAverage) {
                count++;
            }
        }
        return count;
    }

    public int maxAverage(long[] sales) {
        int minAverage = calculateAverageSum(sales); // количество месяцев, в которых продажи были выше среднего
        int count = 0;
        for (long sale : sales) {
            if (sale > minAverage) {
                count++;
            }
        }
        return count;
    }
}
