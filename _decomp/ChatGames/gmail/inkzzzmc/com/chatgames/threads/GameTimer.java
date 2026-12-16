// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames.threads;

import lombok.Generated;
import org.bukkit.Bukkit;
import gmail.inkzzzmc.com.chatgames.language.Language;
import gmail.inkzzzmc.com.chatgames.GameStates;
import gmail.inkzzzmc.com.chatgames.VariablesController;
import org.bukkit.scheduler.BukkitRunnable;

public class GameTimer extends BukkitRunnable
{
    private final VariablesController controller;
    
    public void run() {
        if (this.controller.getState().equals(GameStates.COOLDOWN)) {
            this.controller.setGameCooldown(this.controller.getGameCooldown() - 1);
            if (this.controller.getGameCooldown() <= 0) {
                final int first = this.controller.getRandomNumber(this.controller.getMaximum(), this.controller.getMinimum());
                final int second = this.controller.getRandomNumber(this.controller.getMaximum(), this.controller.getMinimum());
                final int last = first + second;
                this.controller.setGameNumber(last);
                this.controller.setGametimer(this.controller.getTimer());
                this.controller.setState(GameStates.INGAME);
                Bukkit.broadcastMessage(Language.NEW_GAME.getMessage().replace((CharSequence)"%sum%", first + " + " + second));
            }
        }
        if (this.controller.getState().equals(GameStates.INGAME)) {
            this.controller.setGametimer(this.controller.getGameTimer() - 1);
            if (this.controller.getGameTimer() <= 0) {
                Bukkit.broadcastMessage(Language.FORCE_END.getMessage().replace("%number%", String.valueOf(this.controller.getGameNumber())));
                this.controller.setState(GameStates.ENDGAME);
            }
        }
        if (this.controller.getState().equals(GameStates.ENDGAME)) {
            this.controller.setGameCooldown(this.controller.getCooldown());
            this.controller.setState(GameStates.COOLDOWN);
        }
    }
    
    @Generated
    public GameTimer(final VariablesController controller) {
        this.controller = controller;
    }
}
