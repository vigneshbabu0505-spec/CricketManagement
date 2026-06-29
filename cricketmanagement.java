public class cricketmanagement{
    public static void main(String[] args) {
        player obj1 = new player(18, 18, "Vicky", "Batsman", 1200, 5);
        player obj2 = new player(25, 4, "Aadhi", "Batsman", 1600, 2);
        coach obj3 = new coach(45, 7, "Dhoni", "Coach", 2400, 45, 15);

        Team csk = new Team("CSK", obj3);
        csk.addPlayer(obj1);
        csk.addPlayer(obj2);

        player mi1 = new player(33, 45, "Rohit", "Batsman", 5000, 1);
        player mi2 = new player(32, 93, "Bumrah", "Bowler", 200, 150);
        coach miCoach = new coach(50, 10, "Sachin", "Coach", 18000, 10, 20);

        Team mi = new Team("MI", miCoach);
        mi.addPlayer(mi1);
        mi.addPlayer(mi2);

        csk.showTeamStatistics();
        mi.showTeamStatistics();

        MatchFormat t20 = new T20Format();
        t20.displayFormatRules();
        Match tournamentMatch = new Match(csk, mi, t20);
        tournamentMatch.conductToss();

        tournamentMatch.updateScores(185, 182); 
        tournamentMatch.announceWinner();

        PaymentMethod upi = new UPIPayment("vicky@okaxis");
        TicketBooking.bookTicket("Vicky Kumar", 2, upi);

        PaymentMethod card = new CardPayment("1234567890123456");
        TicketBooking.bookTicket("Aadhi", 1, card);
    }
}

