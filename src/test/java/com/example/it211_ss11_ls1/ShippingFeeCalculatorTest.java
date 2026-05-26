package com.example.it211_ss11_ls1;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void calculateFee_WhenWeightLessThanOrEqualOneAndDistanceLessThanTen_ReturnBaseFee() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 5.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        assertThat(result).isEqualTo(50000);
    }

    @Test
    void calculateFee_WhenWeightIntegerGreaterThanOneAndDistanceBetweenTenAndFifty_ReturnCorrectFee() {
        // Given
        double weightKg = 3.0;
        double distanceKm = 20.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        // 1kg đầu: 50000
        // 2kg tiếp theo: 2 * 10000 = 20000
        // 20km: 20 * 5000 = 100000
        assertThat(result).isEqualTo(170000);
    }

    @Test
    void calculateFee_WhenWeightIsDecimalAndDistanceGreaterThanFifty_ReturnCorrectFee() {
        // Given
        double weightKg = 1.5;
        double distanceKm = 60.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        // 1kg đầu: 50000
        // 0.5kg lẻ làm tròn lên thành 1kg: 10000
        // 60km: 60 * 4000 = 240000
        assertThat(result).isEqualTo(300000);
    }

    @Test
    void calculateFee_WhenWeightIsTwoPointThreeAndDistanceGreaterThanFifty_ReturnCorrectFee() {
        // Given
        double weightKg = 2.3;
        double distanceKm = 50.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        // 1kg đầu: 50000
        // 1.3kg tiếp theo làm tròn lên thành 2kg: 20000
        // 50km: 50 * 4000 = 200000
        assertThat(result).isEqualTo(270000);
    }

    @Test
    void calculateFee_WhenDistanceExactlyTen_ReturnFiveThousandPerKm() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 10.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        // 50000 + 10 * 5000
        assertThat(result).isEqualTo(100000);
    }

    @Test
    void calculateFee_WhenDistanceExactlyFifty_ReturnFourThousandPerKm() {
        // Given
        double weightKg = 1.0;
        double distanceKm = 50.0;

        // When
        double result = calculator.calculateFee(weightKg, distanceKm);

        // Then
        // 50000 + 50 * 4000
        assertThat(result).isEqualTo(250000);
    }

    @Test
    void calculateFee_WhenWeightOrDistanceInvalid_ThrowIllegalArgumentException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(1, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}