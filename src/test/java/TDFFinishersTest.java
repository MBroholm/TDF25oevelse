import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TDFFinishersTest {

    TDFFinishers finishers;

    @BeforeAll
    void loadData() throws Exception {
        try (TDFFileReader reader = new TDFFileReader("src/main/resources/tdffinishers2025.csv")) {
            finishers = new TDFFinishers(reader.readFile());
        }
        assertNotNull(finishers, "Parsed object should not be null");
    }

    @Test
    void shouldGetTeams() {
        Set<String> teams = finishers.getTeams();
        assertNotNull(teams, "teams should not be null");
        assertFalse(teams.isEmpty(), "teams should not be empty");
    }

    @Test
    void shouldGet23teams() {
        Set<String> teams = finishers.getTeams();
        assertEquals(23, teams.size());
    }

    @Test
    void shouldGetTeamsWithMembers() {
        Map<String,Set<String>> map = finishers.getTeamsWithMembers();
        assertNotNull(map, "should not be null");
        assertFalse(map.isEmpty(), "should not be empty");
    }

    @Test
    void shouldGet23teamsWithMembers() {
        Map<String,Set<String>> map = finishers.getTeamsWithMembers();
        assertEquals(23, map.size(), "Should have 23 keys");
        for(String key: map.keySet()) {
            assertNotNull(map.get(key), "members should not be null");
            assertFalse(map.get(key).isEmpty(), "members should not be empty");
        }
    }

    @Test
    void shouldGetTeamMembers() {
        String team = "TEAM VISMA | LEASE A BIKE";
        String[] expectedMembers = {
                "EDOARDO AFFINI",
                "JONAS VINGEGAARD HANSEN",
                "MATTEO JORGENSON",
                "SEPP KUSS",
                "SIMON PHILIP YATES",
                "TIESJ BENOOT",
                "VICTOR CAMPENAERTS",
                "WOUT VAN AERT"
        };

        Set<String> members = finishers.getTeamMembers(team);
        assertNotNull(members, "should not be null");
        assertFalse(members.isEmpty(), "should not be empty");
        assertEquals(expectedMembers.length,members.size(), "should have 8 members");
        for(String member : expectedMembers) {
            assertTrue(members.contains(member), "set should contain member: " + member);
        }
    }


}