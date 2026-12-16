// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command;

import lombok.Generated;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import me.realized.duels.menu.DuelsMenuPage;
import me.realized.duels.menu.RatingInventorySession;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.realized.duels.repository.DuelsRepository;
import org.bukkit.command.CommandExecutor;

public class RatingCommandExecutor implements CommandExecutor
{
    private final DuelsRepository duelsRepository;
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (sender instanceof final Player player) {
            final RatingInventorySession ratingInventorySession = new RatingInventorySession(this.duelsRepository.getCachedDuelEntityByUUID(player.getUniqueId()));
            Menu.open((PluginPage)DuelsMenuPage.RATING_MAIN, player, (InventorySession)ratingInventorySession);
            return true;
        }
        return true;
    }
    
    @Generated
    public RatingCommandExecutor(final DuelsRepository duelsRepository) {
        this.duelsRepository = duelsRepository;
    }
}
