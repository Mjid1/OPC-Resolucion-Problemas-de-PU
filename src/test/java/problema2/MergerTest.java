package problema2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MergerTest {

    private Merger merger;

    @BeforeEach
    void setUp() {
        merger = new Merger();
    }

    // ---- Casos válidos ----

    @Test
    void mergingTwoEmptyListsGivesAnEmptyList() {
        assertEquals(Collections.emptyList(),
                merger.mergeSorted(Collections.emptyList(), Collections.emptyList()));
    }

    @Test
    void mergingWithAnEmptyFirstListGivesTheSecond() {
        List<Integer> list2 = Arrays.asList(1, 4, 7);

        assertEquals(Arrays.asList(1, 4, 7), merger.mergeSorted(Collections.emptyList(), list2));
    }

    @Test
    void mergingWithAnEmptySecondListGivesTheFirst() {
        List<Integer> list1 = Arrays.asList(2, 3, 9);

        assertEquals(Arrays.asList(2, 3, 9), merger.mergeSorted(list1, Collections.emptyList()));
    }

    @Test
    void firstListEntirelyBeforeTheSecond() {
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6),
                merger.mergeSorted(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6)));
    }

    @Test
    void secondListEntirelyBeforeTheFirst() {
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6),
                merger.mergeSorted(Arrays.asList(4, 5, 6), Arrays.asList(1, 2, 3)));
    }

    @Test
    void interleavedListsAreMergedInOrder() {
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7),
                merger.mergeSorted(Arrays.asList(1, 3, 5, 7), Arrays.asList(2, 4, 6)));
    }

    @Test
    void listsOfDifferentLengths() {
        assertEquals(Arrays.asList(1, 2, 10, 20, 30, 40),
                merger.mergeSorted(Arrays.asList(2), Arrays.asList(1, 10, 20, 30, 40)));
    }

    @Test
    void commonElementsAppearOnlyOnce() {
        assertEquals(Arrays.asList(1, 2, 3, 5, 8),
                merger.mergeSorted(Arrays.asList(1, 3, 5, 8), Arrays.asList(2, 3, 5)));
    }

    @Test
    void identicalListsGiveTheSameList() {
        assertEquals(Arrays.asList(1, 2, 3),
                merger.mergeSorted(Arrays.asList(1, 2, 3), Arrays.asList(1, 2, 3)));
    }

    @Test
    void singleCommonElement() {
        assertEquals(Arrays.asList(7), merger.mergeSorted(Arrays.asList(7), Arrays.asList(7)));
    }

    @Test
    void negativeNumbersAndZero() {
        assertEquals(Arrays.asList(-10, -5, -1, 0, 3),
                merger.mergeSorted(Arrays.asList(-10, -1, 0), Arrays.asList(-5, 0, 3)));
    }

    @Test
    void extremeIntegerValues() {
        assertEquals(Arrays.asList(Integer.MIN_VALUE, 0, Integer.MAX_VALUE),
                merger.mergeSorted(Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE),
                        Arrays.asList(0, Integer.MAX_VALUE)));
    }

    @Test
    void inputListsAreNotModified() {
        List<Integer> list1 = Arrays.asList(1, 3, 5);
        List<Integer> list2 = Arrays.asList(2, 3, 4);

        List<Integer> result = merger.mergeSorted(list1, list2);
        result.set(0, 100);

        assertEquals(Arrays.asList(1, 3, 5), list1);
        assertEquals(Arrays.asList(2, 3, 4), list2);
    }

    // ---- Precondición no cumplida: IllegalArgumentException ----

    @Test
    void unsortedFirstListThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 5, 3), Arrays.asList(2, 4)));
    }

    @Test
    void unsortedSecondListThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 3), Arrays.asList(4, 2)));
    }

    @Test
    void decreasingListThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(3, 2, 1), Collections.emptyList()));
    }

    @Test
    void repeatedElementsInFirstListThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 2, 2, 3), Arrays.asList(4)));
    }

    @Test
    void repeatedElementsInSecondListThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(4), Arrays.asList(1, 1)));
    }

    @Test
    void invalidListThrowsEvenIfTheOtherIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Collections.emptyList(), Arrays.asList(5, 5)));
    }

    @Test
    void unsortedOnlyAtTheEndThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 2, 3, 4, 0), Arrays.asList(1)));
    }

    @Test
    void nullListsThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(null, Arrays.asList(1)));
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1), null));
    }

    @Test
    void nullElementThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, null, 3), Arrays.asList(2)));
    }
}
