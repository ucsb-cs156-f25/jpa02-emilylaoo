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
        assertEquals(true, t.equals(t));
    }

    @Test
    public void test_Equals_Different_Class() {
        Team t = new Team("test-team");
        String s = "some string";
        assertEquals(false, t.equals(s));
    }

    @Test
    public void test_Diff_Objects_Same_Name_And_Members() { 
        Team t = new Team("test", ["a", "b", "c"]);
        Team t2 = new Team("test", ["a", "b", "c"]);
        assertEquals(true, t.equals(t2));
    }

    @Test
    public void test_Diff_Objects_Diff_Name_AndOr_Members() { 
        Team t = new Team("test", ["a", "b", "c"]);
        Team t2 = new Team("test2", ["a", "b", "c"]);
        Team t3 = new Team("test", ["d", "e", "f"]);
        assertEquals(false, t.equals(t2));
        assertEquals(false, t.equals(t3));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
