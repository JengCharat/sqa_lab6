package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.TVPlan;
import main.TVPlan.TVPackage;

public class TVPlanTest_LEDT {

    @ParameterizedTest
    @CsvSource({
       "TC001, STANDARD, false, false, false, 150", "TC002, STANDARD, false, false, true, 100",
			"TC003, STANDARD, false, true, false, 250", "TC004, STANDARD, false, true, true, 200",
			"TC005, STANDARD, true, false, false, 250", "TC006, STANDARD, true, false, true, 200",
			"TC007, STANDARD, true, true, false, 350", "TC008, STANDARD, true, true, true, 300",

			"TC009, PREMIUM, false, false, false, 350", "TC010, PREMIUM, false, false, true, 300",
			"TC011, PREMIUM, false, true, false, 450", "TC012, PREMIUM, false, true, true, 400",
			"TC013, PREMIUM, true, false, false, 450", "TC014, PREMIUM, true, false, true, 400",
			"TC015, PREMIUM, true, true, false, 550", "TC016, PREMIUM, true, true, true, 500",

			"TC017, FAMILY, false, false, false, 450", "TC018, FAMILY, false, false, true, 400",
			"TC019, FAMILY, false, true, false, 550", "TC020, FAMILY, false, true, true, 500",
			"TC021, FAMILY, true, false, false, 550", "TC022, FAMILY, true, false, true, 500",
			"TC023, FAMILY, true, true, false, 650", "TC024, FAMILY, true, true, true, 600",

			"TC025, Standard + Premium, false, false, false, ERROR",
			"TC026, Standard + Family, false, false, false, ERROR",
			"TC027, Premium + Family, false, false, false, ERROR",
			"TC028, Standard + Premium + Family, false, false, false, ERROR",    })
    void testPricePerMonth_LimitedEntry(String tcId, TVPackage pkg, boolean offline, boolean live, boolean discount, double expected) {
        TVPlan plan = new TVPlan(offline, live, discount);
        double actual = plan.pricePerMonth(pkg);
        assertEquals(expected, actual);
    }
}
