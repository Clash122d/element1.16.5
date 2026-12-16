// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.queue;

import lombok.Generated;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import me.realized.duels.api.event.queue.QueueLeaveEvent;
import me.realized.duels.api.event.queue.QueueJoinEvent;
import org.bukkit.GameMode;
import me.realized.duels.util.inventory.InventoryUtil;
import me.realized.duels.api.event.queue.QueueRemoveEvent;
import java.util.Collections;
import org.bukkit.event.Event;
import me.realized.duels.api.queue.DQueue;
import me.realized.duels.api.event.queue.QueueCreateEvent;
import java.util.concurrent.ThreadLocalRandom;
import org.jetbrains.annotations.NotNull;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.Iterator;
import java.io.Reader;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import java.util.Map;
import org.bukkit.command.CommandSender;
import me.realized.duels.setting.Settings;
import java.util.HashSet;
import me.realized.duels.util.Log;
import me.realized.duels.data.QueueData;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import me.realized.duels.util.json.JsonUtil;
import java.io.InputStream;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.io.FileInputStream;
import me.realized.duels.util.io.FileUtil;
import me.realized.duels.util.gui.AbstractGui;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.compat.Items;
import me.realized.duels.util.gui.Button;
import java.util.Collection;
import me.realized.duels.util.NumberUtil;
import me.realized.duels.data.UserData;
import me.realized.duels.api.kit.Kit;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import me.realized.duels.util.gui.MultiPageGui;
import me.realized.duels.hook.hooks.VaultHook;
import me.realized.duels.hook.hooks.worldguard.WorldGuardHook;
import me.realized.duels.hook.hooks.PvPManagerHook;
import me.realized.duels.hook.hooks.CombatTagPlusHook;
import java.util.List;
import java.io.File;
import me.realized.duels.duel.DuelManager;
import me.realized.duels.spectate.SpectateManagerImpl;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.kit.KitManagerImpl;
import me.realized.duels.data.UserManagerImpl;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import org.bukkit.event.Listener;
import me.realized.duels.api.queue.DQueueManager;
import me.realized.duels.util.Loadable;

public class QueueManager implements Loadable, DQueueManager, Listener
{
    private static final String FILE_NAME = "queues.json";
    private static final String QUEUES_LOADED = "Loaded %s queue(s).";
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final UserManagerImpl userManager;
    private final KitManagerImpl kitManager;
    private final ArenaManagerImpl arenaManager;
    private final SpectateManagerImpl spectateManager;
    private final DuelManager duelManager;
    private final File file;
    private final List<Queue> queues;
    private CombatTagPlusHook combatTagPlus;
    private PvPManagerHook pvpManager;
    private WorldGuardHook worldGuard;
    private VaultHook vault;
    private int queueTask;
    private MultiPageGui<DuelsPlugin> gui;
    
    public QueueManager(final DuelsPlugin plugin) {
        this.queues = new ArrayList<Queue>();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.userManager = plugin.getUserManager();
        this.kitManager = plugin.getKitManager();
        this.arenaManager = plugin.getArenaManager();
        this.spectateManager = plugin.getSpectateManager();
        this.duelManager = plugin.getDuelManager();
        this.file = new File(plugin.getDataFolder(), "queues.json");
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)plugin);
    }
    
    private boolean canFight(final Kit kit, final UserData first, final UserData second) {
        if (kit == null || !this.config.isRatingEnabled()) {
            return true;
        }
        if (first != null && second != null) {
            final int firstRating = first.getRating();
            final int secondRating = second.getRating();
            final int kFactor = this.config.getKFactor();
            return NumberUtil.getChange(kFactor, firstRating, secondRating) != 0 && NumberUtil.getChange(kFactor, secondRating, firstRating) != 0;
        }
        return false;
    }
    
    @Override
    public void handleLoad() throws IOException {
        (this.gui = new MultiPageGui<DuelsPlugin>(this.plugin, this.lang.getMessage("GUI.queues.title"), this.config.getQueuesRows(), this.queues)).setSpaceFiller(Items.from(this.config.getQueuesFillerType(), this.config.getQueuesFillerData()));
        this.gui.setPrevButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.queues.buttons.previous-page.name")).build());
        this.gui.setNextButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.queues.buttons.next-page.name")).build());
        this.gui.setEmptyIndicator(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.queues.buttons.empty.name")).build());
        this.plugin.getGuiListener().addGui(this.gui);
        if (FileUtil.checkNonEmpty(this.file, true)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.file), Charsets.UTF_8)) {
                final List<QueueData> data = (List<QueueData>)JsonUtil.getObjectMapper().readValue(reader, (TypeReference)new TypeReference<List<QueueData>>() {});
                if (data != null) {
                    data.forEach(queueData -> {
                        final Queue queue = queueData.toQueue(this.plugin);
                        if (queue != null && !this.queues.contains(queue)) {
                            this.queues.add(queue);
                        }
                        return;
                    });
                }
            }
        }
        Log.info(this, String.format("Loaded %s queue(s).", this.queues.size()));
        this.gui.calculatePages();
        this.combatTagPlus = this.plugin.getHookManager().getHook(CombatTagPlusHook.class);
        this.pvpManager = this.plugin.getHookManager().getHook(PvPManagerHook.class);
        this.worldGuard = this.plugin.getHookManager().getHook(WorldGuardHook.class);
        this.vault = this.plugin.getHookManager().getHook(VaultHook.class);
        this.queueTask = this.plugin.doSyncRepeat(() -> {
            boolean update = false;
            this.queues.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Queue queue2 = iterator.next();
                final Set<QueueEntry> remove = new HashSet<QueueEntry>();
                queue2.getPlayers().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final QueueEntry current = iterator2.next();
                    if (remove.contains(current)) {
                        continue;
                    }
                    else {
                        final Player player = current.getPlayer();
                        queue2.getPlayers().iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            final QueueEntry opponent = iterator3.next();
                            final Player other = opponent.getPlayer();
                            if (!current.equals(opponent) && !remove.contains(opponent)) {
                                if (!this.canFight(queue2.getKit(), this.userManager.get(player), this.userManager.get(other))) {
                                    continue;
                                }
                                else {
                                    remove.add(current);
                                    remove.add(opponent);
                                    final Settings setting = new Settings(this.plugin);
                                    if (queue2.getKit() != null) {
                                        setting.setKit(this.kitManager.get(queue2.getKit().getName()));
                                    }
                                    else {
                                        setting.setOwnInventory(true);
                                    }
                                    setting.setBet(queue2.getBet());
                                    setting.getCache().put(player.getUniqueId(), current.getInfo());
                                    setting.getCache().put(other.getUniqueId(), opponent.getInfo());
                                    final String kit = (queue2.getKit() != null) ? queue2.getKit().getName() : this.lang.getMessage("GENERAL.none");
                                    this.lang.sendMessage((CommandSender)player, "QUEUE.found-opponent", "name", other.getName(), "kit", kit, "bet_amount", queue2.getBet());
                                    this.lang.sendMessage((CommandSender)other, "QUEUE.found-opponent", "name", player.getName(), "kit", kit, "bet_amount", queue2.getBet());
                                    this.duelManager.startMatch(player, other, setting, null, queue2);
                                    break;
                                }
                            }
                        }
                    }
                }
                if (queue2.removeAll(remove) && !update) {
                    update = true;
                }
            }
            if (update) {
                this.gui.calculatePages();
            }
        }, 20L, 40L).getTaskId();
    }
    
    @Override
    public void handleUnload() {
        this.plugin.cancelTask(this.queueTask);
        if (this.gui != null) {
            this.plugin.getGuiListener().removeGui(this.gui);
        }
        this.queues.clear();
    }
    
    private void saveQueues() {
        final List<QueueData> data = new ArrayList<QueueData>();
        for (final Queue queue : this.queues) {
            data.add(new QueueData(queue));
        }
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(this.file), Charsets.UTF_8)) {
            JsonUtil.getObjectWriter().writeValue(writer, (Object)data);
            writer.flush();
        }
        catch (final IOException ex) {
            Log.error(this, ex.getMessage(), ex);
        }
    }
    
    @Nullable
    @Override
    public Queue get(@Nullable final Kit kit, final int bet) {
        return this.queues.stream().filter(queue -> Objects.equals(kit, queue.getKit()) && queue.getBet() == bet).findFirst().orElse(null);
    }
    
    @Nullable
    @Override
    public Queue get(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.queues.stream().filter(queue -> queue.isInQueue(player)).findFirst().orElse(null);
    }
    
    @Nullable
    public Queue randomQueue() {
        return this.queues.isEmpty() ? null : this.queues.get(ThreadLocalRandom.current().nextInt(this.queues.size()));
    }
    
    @Nullable
    @Override
    public Queue create(@Nullable final CommandSender source, @Nullable final Kit kit, final int bet) {
        final Queue queue = new Queue(this.plugin, kit, bet);
        if (this.queues.contains(queue)) {
            return null;
        }
        this.queues.add(queue);
        this.saveQueues();
        final QueueCreateEvent event = new QueueCreateEvent(source, queue);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.gui.calculatePages();
        return queue;
    }
    
    @Nullable
    @Override
    public Queue create(@Nullable final Kit kit, final int bet) {
        return this.create((CommandSender)null, kit, bet);
    }
    
    @Nullable
    @Override
    public Queue remove(@Nullable final CommandSender source, @Nullable final Kit kit, final int bet) {
        return this.remove(source, this.get(kit, bet));
    }
    
    @Nullable
    @Override
    public Queue remove(@Nullable final Kit kit, final int bet) {
        return this.remove((CommandSender)null, kit, bet);
    }
    
    @NotNull
    @Override
    public List<DQueue> getQueues() {
        return Collections.unmodifiableList((List<? extends DQueue>)this.queues);
    }
    
    @Override
    public boolean isInQueue(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.queues.stream().anyMatch(queue -> queue.isInQueue(player));
    }
    
    @Override
    public boolean addToQueue(@NotNull final Player player, @NotNull final DQueue queue) {
        Objects.requireNonNull(player, "player");
        Objects.requireNonNull(queue, "queue");
        return this.queue(player, (Queue)queue);
    }
    
    @Nullable
    @Override
    public DQueue removeFromQueue(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.remove(player);
    }
    
    public Queue remove(final CommandSender source, final Queue queue) {
        if (queue == null || !this.queues.remove(queue)) {
            return null;
        }
        this.saveQueues();
        queue.getPlayers().forEach(entry -> this.lang.sendMessage((CommandSender)entry.getPlayer(), "QUEUE.remove", new Object[0]));
        queue.getPlayers().clear();
        queue.setRemoved(true);
        final QueueRemoveEvent event = new QueueRemoveEvent(source, queue);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.gui.calculatePages();
        return queue;
    }
    
    public boolean queue(final Player player, final Queue queue) {
        final Queue found = this.get(player);
        if (found != null) {
            if (found.equals(queue)) {
                queue.removePlayer(player);
                this.lang.sendMessage((CommandSender)player, "QUEUE.remove", new Object[0]);
                return false;
            }
            this.lang.sendMessage((CommandSender)player, "ERROR.queue.already-in", new Object[0]);
            return false;
        }
        else {
            if (this.spectateManager.isSpectating(player)) {
                this.lang.sendMessage((CommandSender)player, "ERROR.spectate.already-spectating.sender", new Object[0]);
                return false;
            }
            if (this.arenaManager.isInMatch(player)) {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.already-in-match.sender", new Object[0]);
                return false;
            }
            if (this.config.isRequiresClearedInventory() && InventoryUtil.hasItem(player)) {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.inventory-not-empty", new Object[0]);
                return false;
            }
            if (this.config.isPreventCreativeMode() && player.getGameMode() == GameMode.CREATIVE) {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.in-creative-mode", new Object[0]);
                return false;
            }
            if ((this.combatTagPlus != null && this.combatTagPlus.isTagged(player)) || (this.pvpManager != null && this.pvpManager.isTagged(player))) {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.is-tagged", new Object[0]);
                return false;
            }
            String duelzone = null;
            if (this.worldGuard != null && this.config.isDuelzoneEnabled() && (duelzone = this.worldGuard.findDuelZone(player)) == null) {
                this.lang.sendMessage((CommandSender)player, "ERROR.duel.not-in-duelzone", "regions", this.config.getDuelzones());
                return false;
            }
            if (queue.getBet() > 0 && this.vault != null && !this.vault.has(queue.getBet(), player)) {
                this.lang.sendMessage((CommandSender)player, "ERROR.queue.not-enough-money", "bet_amount", queue.getBet());
                return false;
            }
            final QueueJoinEvent event = new QueueJoinEvent(player, queue);
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return false;
            }
            queue.addPlayer(new QueueEntry(player, player.getLocation().clone(), duelzone));
            final String kit = (queue.getKit() != null) ? queue.getKit().getName() : this.lang.getMessage("GENERAL.none");
            this.lang.sendMessage((CommandSender)player, "QUEUE.add", "kit", kit, "bet_amount", queue.getBet());
            return true;
        }
    }
    
    public Queue remove(final Player player) {
        for (final Queue queue : this.queues) {
            if (queue.removePlayer(player)) {
                final QueueLeaveEvent event = new QueueLeaveEvent(player, queue);
                Bukkit.getPluginManager().callEvent((Event)event);
                this.lang.sendMessage((CommandSender)player, "QUEUE.remove", new Object[0]);
                return queue;
            }
        }
        return null;
    }
    
    @EventHandler
    public void on(final PlayerQuitEvent event) {
        this.remove(event.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void on(final PlayerCommandPreprocessEvent event) {
        final String command = event.getMessage().substring(1).split(" ")[0].toLowerCase();
        if (!this.isInQueue(event.getPlayer()) || !this.config.getQueueBlacklistedCommands().contains(command)) {
            return;
        }
        event.setCancelled(true);
        this.lang.sendMessage((CommandSender)event.getPlayer(), "QUEUE.prevent.command", "command", event.getMessage());
    }
    
    @Generated
    public MultiPageGui<DuelsPlugin> getGui() {
        return this.gui;
    }
}
