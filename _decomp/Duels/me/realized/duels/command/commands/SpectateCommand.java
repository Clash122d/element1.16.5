// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands;

import me.realized.duels.arena.MatchImpl;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.api.spectate.SpectateManager;
import me.realized.duels.spectate.SpectatorImpl;
import org.bukkit.Bukkit;
import me.realized.duels.util.inventory.InventoryUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.command.BaseCommand;

public class SpectateCommand extends BaseCommand
{
    public SpectateCommand(final DuelsPlugin plugin) {
        super(plugin, "spectate", "duels.spectate", true);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        final SpectatorImpl spectator = this.spectateManager.get(player);
        if (spectator != null) {
            this.spectateManager.stopSpectating(player);
            this.lang.sendMessage((CommandSender)player, "COMMAND.spectate.stop-spectate", "name", spectator.getTargetName());
            return;
        }
        if (args.length == 0) {
            this.lang.sendMessage(sender, "COMMAND.spectate.usage", "command", label);
            return;
        }
        if (this.config.isSpecRequiresClearedInventory() && InventoryUtil.hasItem(player)) {
            this.lang.sendMessage(sender, "ERROR.duel.inventory-not-empty", new Object[0]);
            return;
        }
        if (player.isInsideVehicle()) {
            this.lang.sendMessage(sender, "ERROR.spectate.sitting", new Object[0]);
            return;
        }
        final Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            this.lang.sendMessage(sender, "ERROR.player.not-found", "name", args[0]);
            return;
        }
        final SpectateManager.Result result = this.spectateManager.startSpectating(player, target);
        switch (result) {
            case IN_MATCH: {
                this.lang.sendMessage((CommandSender)player, "ERROR.spectate.already-spectating.sender", new Object[0]);
                break;
            }
            case IN_QUEUE: {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.already-in-queue", new Object[0]);
                break;
            }
            case ALREADY_SPECTATING: {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.already-in-match.sender", new Object[0]);
                break;
            }
            case TARGET_NOT_IN_MATCH: {
                this.lang.sendMessage((CommandSender)player, "ERROR.spectate.not-in-match", "name", target.getName());
                break;
            }
            case SUCCESS: {
                final ArenaImpl arena = this.arenaManager.get(target);
                if (arena == null || arena.getMatch() == null) {
                    return;
                }
                final MatchImpl match = arena.getMatch();
                final String kit = (match.getKit() != null) ? match.getKit().getName() : this.lang.getMessage("GENERAL.none");
                this.lang.sendMessage((CommandSender)player, "COMMAND.spectate.start-spectate", "name", target.getName(), "opponent", arena.getOpponent(target).getName(), "kit", kit, "arena", arena.getName(), "bet_amount", match.getBet());
                break;
            }
        }
    }
}
