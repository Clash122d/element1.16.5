// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.command.commands;

import java.util.Set;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.queue.Queue;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.Map;
import me.realized.duels.setting.Settings;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.ArrayList;
import java.util.Collection;
import org.bukkit.GameMode;
import me.realized.duels.util.inventory.InventoryUtil;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.hook.hooks.worldguard.WorldGuardHook;
import me.realized.duels.hook.hooks.PvPManagerHook;
import me.realized.duels.hook.hooks.CombatTagPlusHook;
import me.realized.duels.command.BaseCommand;

public class DuelAutoCommand extends BaseCommand
{
    private final CombatTagPlusHook combatTagPlus;
    private final PvPManagerHook pvpManager;
    private final WorldGuardHook worldGuard;
    
    public DuelAutoCommand(final DuelsPlugin plugin) {
        super(plugin, "duelauto", "duelauto", "Start auto duel", "duels.auto", 1, true, new String[0]);
        this.combatTagPlus = this.hookManager.getHook(CombatTagPlusHook.class);
        this.pvpManager = this.hookManager.getHook(PvPManagerHook.class);
        this.worldGuard = this.hookManager.getHook(WorldGuardHook.class);
    }
    
    @Override
    protected void execute(final CommandSender sender, final String label, final String[] args) {
        final Player player = (Player)sender;
        if (this.config.isRequiresClearedInventory() && InventoryUtil.hasItem(player)) {
            this.lang.sendMessage(sender, "ERROR.duel.inventory-not-empty", new Object[0]);
            return;
        }
        if (this.config.isPreventCreativeMode() && player.getGameMode() == GameMode.CREATIVE) {
            this.lang.sendMessage(sender, "ERROR.duel.in-creative-mode", new Object[0]);
            return;
        }
        if ((this.combatTagPlus != null && this.combatTagPlus.isTagged(player)) || (this.pvpManager != null && this.pvpManager.isTagged(player))) {
            this.lang.sendMessage(sender, "ERROR.duel.is-tagged", new Object[0]);
            return;
        }
        if (this.worldGuard != null && this.config.isDuelzoneEnabled()) {
            this.lang.sendMessage(sender, "ERROR.duel.not-in-duelzone", "regions", this.config.getDuelzones());
            return;
        }
        if (this.arenaManager.isInMatch(player)) {
            this.lang.sendMessage(sender, "ERROR.duel.already-in-match.sender", new Object[0]);
            return;
        }
        if (this.spectateManager.isSpectating(player)) {
            this.lang.sendMessage(sender, "ERROR.spectate.already-spectating.sender", new Object[0]);
            return;
        }
        final KitImpl randomKit = this.kitManager.getRandomKit(this.config.getAutoDuelAllowedKits());
        if (randomKit == null) {
            this.lang.sendMessage(sender, "ERROR.kit.not-found", "name", "null");
            return;
        }
        final ArenaImpl randomArena = this.arenaManager.randomArena(randomKit, this.config.getAutoDuelAllowedArenas());
        if (randomArena == null || !randomArena.isAvailable()) {
            this.lang.sendMessage((CommandSender)player, "DUEL.start-failure." + ((randomArena != null) ? "arena-in-use" : "no-arena-available"), new Object[0]);
            return;
        }
        if (this.requestManager.isOnAutoRequest(player.getUniqueId())) {
            this.requestManager.removeAutoRequest(player.getUniqueId());
            this.lang.sendMessage(sender, "DUEL.auto.removed", new Object[0]);
            return;
        }
        final Long cooldown = this.requestManager.getAutoRequestCooldown(player.getUniqueId());
        if (cooldown != null) {
            final long time = System.currentTimeMillis() - cooldown;
            if (time <= this.config.getAutoDuelCooldown()) {
                this.lang.sendMessage(sender, "DUEL.auto.cooldown", "time", "" + (this.config.getAutoDuelCooldown() - time) / 1000L);
                return;
            }
        }
        this.requestManager.addAutoRequestsCooldown(player.getUniqueId());
        this.requestManager.addAutoRequest(player.getUniqueId());
        final Set<UUID> requests = this.requestManager.getAutoRequests();
        if (requests.size() >= 2) {
            final List<UUID> uuids = new ArrayList<UUID>(requests);
            final Player first = Bukkit.getPlayer((UUID)uuids.get(0));
            final Player second = Bukkit.getPlayer((UUID)uuids.get(1));
            this.requestManager.resetAutoRequests();
            final Settings settings = new Settings(this.plugin);
            settings.setKit(randomKit);
            settings.setArena(randomArena);
            final String kit = (settings.getKit() != null) ? settings.getKit().getName() : this.lang.getMessage("GENERAL.not-selected");
            final String arena = (settings.getArena() != null) ? settings.getArena().getName() : this.lang.getMessage("GENERAL.random");
            final double bet = settings.getBet();
            final String itemBetting = settings.isItemBetting() ? this.lang.getMessage("GENERAL.enabled") : this.lang.getMessage("GENERAL.disabled");
            this.lang.sendMessage((CommandSender)first, "COMMAND.duel.request.accept.receiver", "name", second.getName(), "kit", kit, "arena", arena, "bet_amount", bet, "item_betting", itemBetting);
            this.lang.sendMessage((CommandSender)second, "COMMAND.duel.request.accept.sender", "name", first.getName(), "kit", kit, "arena", arena, "bet_amount", bet, "item_betting", itemBetting);
            this.duelManager.startMatch(first, second, settings, null, null);
        }
        else {
            this.lang.sendMessage(Bukkit.getOnlinePlayers(), "DUEL.auto.added", "name", sender.getName());
        }
    }
}
