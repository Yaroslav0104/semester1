package semester1.practice08;

public class Gamer {
    private String nickname;
    private int hoursPlayed;

    public Gamer(String nickname, int hoursPlayed) {
        this.nickname = nickname;
        this.hoursPlayed = hoursPlayed;
    }

    @Override
    public String toString() {
        return "Gamer{nickname='" + nickname + "', hours=" + hoursPlayed + "}";
    }
}

class ProEsportsPlayer extends Gamer {
    private String teamName;
    private double prizeMoneyUSD;
    private int tournamentsWon;

    public ProEsportsPlayer(String nickname, int hoursPlayed, String teamName, double prizeMoneyUSD, int tournamentsWon) {
        super(nickname, hoursPlayed);
        this.teamName = teamName;
        this.prizeMoneyUSD = prizeMoneyUSD;
        this.tournamentsWon = tournamentsWon;
    }

    public double getAveragePrizePerWin() {
        return (tournamentsWon == 0) ? 0.0 : prizeMoneyUSD / tournamentsWon;
    }

    @Override
    public String toString() {
        return String.format("ProEsportsPlayer{%s, team='%s', prize=$%.2f, avgPerWin=$%.2f}",
                super.toString(), teamName, prizeMoneyUSD, getAveragePrizePerWin());
    }
}

