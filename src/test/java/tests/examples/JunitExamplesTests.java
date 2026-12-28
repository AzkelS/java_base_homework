package tests.examples;

import org.junit.jupiter.api.*;

public class JunitExamplesTests {

    @AfterAll
    static void stopped() {
        System.out.println("tests stopped");
    }

    @BeforeAll
    static void startup() {
        System.out.println("tests startup");
    }

    @BeforeEach
    void startBrowser() {
        System.out.println("- browser has started");
    }

    @AfterEach
    void closeBrowser() {
        System.out.println("- browser has closed");
    }

    @Test
    void firstTest() {
        System.out.println("- - firstTest");
    }

    @Test
    void secondTest() {
        System.out.println("- - secondTest");
    }
}
