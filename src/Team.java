public class Team {
    private Player player;

    public Team(Player player) {
        this.player = player;
    }

    public void showPlayer() {
        System.out.println(player.getName());
    }
}
