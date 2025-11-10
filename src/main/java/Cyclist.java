public class Cyclist {
    private String name;
    private String team;
    private int rank;

    public Cyclist(String name, String team, int rank) {
        this.name = name;
        this.team = team;
        this.rank = rank;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
}
