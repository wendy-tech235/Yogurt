import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.Test;

//javac -d out -cp "lib/*" src/App.java src/AppTest.java src/data/*.java src/model/*.java
//java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp "out;lib/mockito-core-5.25.0.jar;lib/byte-buddy-1.18.17.jar;lib/byte-buddy-agent-1.18.17.jar" --select-class AppTest
class AppTest {

    //a valid number on the first try is returned right away
    @Test
    void testReadNumberValid() {
        App app = spy(new App());
        doReturn("3").when(app).getInput();
        int val = app.readNumber("Choose an option", 0, 6);
        assertEquals(3, val);
        verify(app, times(1)).getInput();
    }

    //the smallest and largest allowed numbers both count as valid
    @Test
    void testReadNumberBoundaries() {
        App app = spy(new App());
        doReturn("0").when(app).getInput();
        assertEquals(0, app.readNumber("Choose an option", 0, 6));

        doReturn("6").when(app).getInput();
        assertEquals(6, app.readNumber("Choose an option", 0, 6));
    }

    //text that is not a number makes it ask again until a valid number is typed
    @Test
    void testReadNumberNotANumber() {
        App app = spy(new App());
        doReturn("abc", "", "2").when(app).getInput();
        int val = app.readNumber("Choose an option", 0, 6);
        assertEquals(2, val);
        verify(app, times(3)).getInput();
    }

    //numbers outside min-max make it ask again until a valid number is typed
    @Test
    void testReadNumberOutOfRange() {
        App app = spy(new App());
        doReturn("-1", "7", "100", "5").when(app).getInput();
        int val = app.readNumber("Choose an option", 0, 6);
        assertEquals(5, val);
        verify(app, times(4)).getInput();
    }
}
