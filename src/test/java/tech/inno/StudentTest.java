package tech.inno;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import tech.inno.mock.СheckGradeMock;

    class StudentTest {

        @BeforeAll
        static void setUp() {
            СheckGradeMock.startServer();
        }

        @AfterAll
        static void tearDown() {
            СheckGradeMock.stopServer();
        }

        @RepeatedTest(value = 4, name = "Проверка добавления валидных оценок")
        public void validGradesNotException(RepetitionInfo repetitionInfo) {
            Student student = new Student("Vasia");
            int num = repetitionInfo.getCurrentRepetition() + 1;
            student.addGrade(num);
        }

        @Test
        void noValidGradesException() {
            Student student = new Student("Vasia");
            assertThrows(IllegalArgumentException.class, () -> student.addGrade(1));
            assertThrows(IllegalArgumentException.class, () -> student.addGrade(6));
            assertThrows(IllegalArgumentException.class, () -> student.addGrade(-3));
            assertThrows(IllegalArgumentException.class, () -> student.addGrade(753));
            assertThrows(IllegalArgumentException.class, () -> student.addGrade(0));
            System.out.println("отладка 1");
        }
    }