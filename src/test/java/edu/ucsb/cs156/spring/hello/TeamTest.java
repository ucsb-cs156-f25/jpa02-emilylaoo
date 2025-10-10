package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void test_Equals_Same_Object() {
        Team t = new Team("test-team");
        assertEquals(t.equals(t), true);
    }

    @Test
    public void test_Equals_Different_Class() {
        Team t = new Team("test-team");
        String s = "some string";
        assertEquals(t.equals(s), false);
    }

    @Test
    public void test_Diff_Objects_Same_Name_And_Members() { 
        Team t = new Team("test");
        t.addMember("a");
        t.addMember("b");
        t.addMember("c");
        Team t2 = new Team("test");
        t2.addMember("a");
        t2.addMember("b");
        t2.addMember("c");
        assertEquals(t.equals(t2), true);
    }

    @Test
    public void test_Diff_Objects_Diff_Name_AndOr_Members() { 
        Team t = new Team("test");
        t.addMember("a");
        t.addMember("b");
        t.addMember("c");
        Team t2 = new Team("test2");
        t2.addMember("a");
        t2.addMember("b");
        t2.addMember("c");
        Team t3 = new Team("test");
        t3.addMember("d");
        t3.addMember("e");
        t3.addMember("f");
        assertEquals(t.equals(t2), false);
        assertEquals(t.equals(t3), false);
    }

    @Test
    public void test_HashCode() {
        Team t = new Team("test");
        t.addMember("a");
        t.addMember("b");
        t.addMember("c");
        int result = t.hashCode();
        int expectedResult = 3665107;
        assertEquals(expectedResult, result);
    }
   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
