package Week1.DataStructuresAndAlgorithms.FinancialForecasting;

import java.util.HashMap;
import java.util.Map;

public class Main {

    private static Map<Integer, Double> memo = new HashMap<>();

    public static double predictFutureValue(double presentValue, double growthRate, int years) {
        if (years == 0) {
            return presentValue;
        }
        return predictFutureValue(presentValue, growthRate, years - 1) * (1 + growthRate);
    }

    public static double predictFutureValueOptimized(double presentValue, double growthRate, int years) {
        if (years == 0) {
            return presentValue;
        }
        
        if (memo.containsKey(years)) {
            return memo.get(years);
        }

        double result = predictFutureValueOptimized(presentValue, growthRate, years - 1) * (1 + growthRate);
        memo.put(years, result);
        
        return result;
    }

    public static void main(String[] args) {
        double presentValue = 10000.0;
        double annualGrowthRate = 0.05; 
        int forecastYears = 10;

        double predictedValue = predictFutureValue(presentValue, annualGrowthRate, forecastYears);
        System.out.println("Standard Recursion Future Value: " + predictedValue);

        double optimizedValue = predictFutureValueOptimized(presentValue, annualGrowthRate, forecastYears);
        System.out.println("Optimized Recursion Future Value: " + optimizedValue);
    }
}
