import java.util.*;
import java.util.stream.Collectors;

public class TDFFinishers {
    List<Cyclist> cyclists;

    public TDFFinishers(List<Cyclist> cyclists) {
        this.cyclists = cyclists;
    }

    public Set<String> getTeams() {
        Set<String> teams = new HashSet<>();
        for (Cyclist cyclist : cyclists) {
            teams.add(cyclist.getTeam());
        }
        return teams;
    }

    public Map<String,Set<String>> getTeamsWithMembers() {
        Map<String,Set<String>> map = new HashMap<>();
        for(Cyclist cyclist: cyclists) {
            String team = cyclist.getTeam();
            map.putIfAbsent(team, new HashSet<>());
            map.get(team).add(cyclist.getName());
        }
        return map;
    }

    public Set<String> getTeamMembers(String team) {
        return cyclists.stream()
                .filter(c -> team.equals(c.getTeam()))
                .map(Cyclist::getName)
                .collect(Collectors.toSet());
    }
}
