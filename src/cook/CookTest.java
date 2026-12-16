package cook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;
import org.junit.jupiter.api.Test;

//javac -d out -cp "lib/*" src/cook/*.java
//java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp "out;lib/mockito-core-5.25.0.jar;lib/byte-buddy-1.18.17.jar;lib/byte-buddy-agent-1.18.17.jar" --select-class cook.CookTest
class CookTest {
    void testAdd(){
        Cook cook = new Cook();
        int val = cook.add(3, 4);
        assertEquals(7, val);
    }

    void testManualChooseGrade(){
        Cook cook = new Cook();
        int val = cook.chooseYourGrade();
        assertEquals(3, val);
    }

    @Test
    void testAutoChooseGrade(){
        Cook cook = spy(new Cook());
        doReturn("3").when(cook).getInput();
        int val = cook.chooseYourGrade();
        assertEquals(3, val);
    }
}
