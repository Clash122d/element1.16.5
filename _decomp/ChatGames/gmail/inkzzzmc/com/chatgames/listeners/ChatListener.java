// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames.listeners;

import lombok.Generated;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import gmail.inkzzzmc.com.chatgames.language.Language;
import gmail.inkzzzmc.com.chatgames.GameStates;
import gmail.inkzzzmc.com.chatgames.utils.Utils;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import gmail.inkzzzmc.com.chatgames.VariablesController;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.event.Listener;

public class ChatListener implements Listener
{
    private final Economy economy;
    private final PlayerPointsAPI playerPointsAPI;
    private final VariablesController variablesController;
    
    @EventHandler
    public void onChat(final AsyncPlayerChatEvent e) {
        final Player player = e.getPlayer();
        final String message = ChatColor.stripColor(e.getMessage());
        final Integer number = Utils.getNumber(message.split(" ")[0]);
        if (number != null && this.variablesController.getState().equals(GameStates.INGAME) && number == this.variablesController.getGameNumber()) {
            e.setCancelled(true);
            Bukkit.broadcastMessage(Language.WINNER.getMessage().replace("%player%", player.getName()));
            player.sendMessage(Language.MONEY_REWARD.getMessage().replace("%amount%", String.valueOf(this.variablesController.getReward())));
            this.variablesController.setState(GameStates.ENDGAME);
            if (this.variablesController.isPlayerPoints()) {
                this.playerPointsAPI.give(player.getUniqueId(), this.variablesController.getReward());
            }
            else {
                this.economy.depositPlayer((OfflinePlayer)player, (double)this.variablesController.getReward());
            }
        }
    }
    
    @Generated
    public ChatListener(final Economy economy, final PlayerPointsAPI playerPointsAPI, final VariablesController variablesController) {
        this.economy = economy;
        this.playerPointsAPI = playerPointsAPI;
        this.variablesController = variablesController;
    }
}
