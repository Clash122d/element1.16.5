// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames;

import java.util.Random;

public class VariablesController
{
    private final Random random;
    private final int reward;
    private final int min;
    private final int max;
    private final int cooldown;
    private final int timer;
    private final boolean playerPoints;
    private int game_number;
    private GameStates game_state;
    private int gametimer;
    private int gamecooldown;
    
    public VariablesController(final ChatGames chatGames) {
        this.random = new Random();
        this.min = chatGames.getConfig().getInt("Minimum-Number");
        this.max = chatGames.getConfig().getInt("Maximum-Number");
        this.reward = chatGames.getConfig().getInt("Reward");
        this.cooldown = chatGames.getConfig().getInt("Cooldown");
        this.timer = chatGames.getConfig().getInt("Game-Timer");
        this.playerPoints = chatGames.getConfig().getBoolean("Player-Points");
        this.game_state = GameStates.ENDGAME;
    }
    
    public int getMinimum() {
        return this.min;
    }
    
    public int getMaximum() {
        return this.max;
    }
    
    public int getReward() {
        return this.reward;
    }
    
    public int getRandomNumber(final int max, final int min) {
        return this.random.nextInt(max - min) + min;
    }
    
    public int getGameNumber() {
        return this.game_number;
    }
    
    public void setGameNumber(final int game_number) {
        this.game_number = game_number;
    }
    
    public GameStates getState() {
        return this.game_state;
    }
    
    public void setState(final GameStates game_state) {
        this.game_state = game_state;
    }
    
    public int getCooldown() {
        return this.cooldown;
    }
    
    public int getTimer() {
        return this.timer;
    }
    
    public int getGameCooldown() {
        return this.gamecooldown;
    }
    
    public void setGameCooldown(final int gamecooldown) {
        this.gamecooldown = gamecooldown;
    }
    
    public int getGameTimer() {
        return this.gametimer;
    }
    
    public void setGametimer(final int gametimer) {
        this.gametimer = gametimer;
    }
    
    public boolean isPlayerPoints() {
        return this.playerPoints;
    }
}
