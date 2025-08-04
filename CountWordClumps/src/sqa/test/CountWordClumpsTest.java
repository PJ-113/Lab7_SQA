// phongwirun juntafong 663380391-2 sec.2
package sqa.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import sqa.main.CountWordClumps;

public class CountWordClumpsTest {

    
    static Stream<Arguments> provideTestCases() {
        return Stream.of(
            Arguments.of(null, 0),                         
            Arguments.of(new int[] {}, 0),               
            Arguments.of(new int[] {1}, 0),               
            Arguments.of(new int[] {1, 2}, 0),            
            Arguments.of(new int[] {1, 1}, 1),           
            Arguments.of(new int[] {1, 1, 1}, 1),         
            Arguments.of(new int[] {1, 2, 1}, 1),         
            Arguments.of(new int[] {1, 2, 2, 3}, 1),      
            Arguments.of(new int[] {1, 1, 2, 2, 3}, 2)    
        );
    }

    @ParameterizedTest(name = "TC{index}: countClumps({0}) = {1}")
    @MethodSource("provideTestCases")
    void testCountClumps(int[] input, int expected) {
        int actual = CountWordClumps.countClumps(input);
        assertEquals(expected, actual);
    }
}
