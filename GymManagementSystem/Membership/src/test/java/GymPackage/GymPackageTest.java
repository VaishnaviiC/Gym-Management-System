package GymPackage;


import org.junit.jupiter.api.Test;

import com.Membership.entity.GymPackage;

import static org.junit.jupiter.api.Assertions.*;

class GymPackageTest {

    @Test
    void testGymPackageBuilderAndFields() {
        GymPackage gymPackage = GymPackage.builder()
                .packageId(1L)
                .name("Premium")
                .price(999.99)
                .durationInDays(90)
                .build();

        assertEquals(1L, gymPackage.getPackageId());
        assertEquals("Premium", gymPackage.getName());
        assertEquals(999.99, gymPackage.getPrice());
        assertEquals(90, gymPackage.getDurationInDays());
    }

    @Test
    void testNoArgsConstructor() {
        GymPackage gymPackage = new GymPackage();
        assertNotNull(gymPackage);
    }

    @Test
    void testAllArgsConstructor() {
        GymPackage gymPackage = new GymPackage(2L, "Annual", 2999.99, 365);
        assertEquals("Annual", gymPackage.getName());
        assertEquals(2999.99, gymPackage.getPrice());
        assertEquals(365, gymPackage.getDurationInDays());
    }
}
