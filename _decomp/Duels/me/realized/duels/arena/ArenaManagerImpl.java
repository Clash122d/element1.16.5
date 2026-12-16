// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.arena;

import org.bukkit.event.EventPriority;
import com.projectkorra.projectkorra.CanBendResult;
import me.realized.duels.hook.hooks.custom.ProjectKorraHook;
import com.projectkorra.projectkorra.event.AbilityCanBendCheckEvent;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.event.AbilityEndEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import me.realized.duels.setting.MatchOption;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.stream.Stream;
import lombok.Generated;
import java.util.function.Function;
import java.util.concurrent.ThreadLocalRandom;
import me.realized.duels.kit.KitImpl;
import me.realized.duels.queue.Queue;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Set;
import me.realized.duels.api.event.arena.ArenaRemoveEvent;
import org.bukkit.event.Event;
import me.realized.duels.api.event.arena.ArenaCreateEvent;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import me.realized.duels.api.arena.Arena;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.io.Reader;
import me.realized.duels.util.Log;
import me.realized.duels.util.StringUtil;
import me.realized.duels.data.ArenaData;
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
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import me.realized.duels.util.gui.MultiPageGui;
import java.util.List;
import java.io.File;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.api.arena.ArenaManager;
import me.realized.duels.util.Loadable;

public class ArenaManagerImpl implements Loadable, ArenaManager
{
    private static final String FILE_NAME = "arenas.json";
    private static final String ERROR_NOT_ALPHANUMERIC = "Could not load arena %s: Name is not alphanumeric.";
    private static final String ARENAS_LOADED = "Loaded %s arena(s).";
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final File file;
    private final List<ArenaImpl> arenas;
    private MultiPageGui<DuelsPlugin> gui;
    
    public ArenaManagerImpl(final DuelsPlugin plugin) {
        this.arenas = new ArrayList<ArenaImpl>();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.file = new File(plugin.getDataFolder(), "arenas.json");
        Bukkit.getPluginManager().registerEvents((Listener)new ArenaListener(), (Plugin)plugin);
    }
    
    @Override
    public void handleLoad() throws IOException {
        (this.gui = new MultiPageGui<DuelsPlugin>(this.plugin, this.lang.getMessage("GUI.arena-selector.title"), this.config.getArenaSelectorRows(), this.arenas)).setSpaceFiller(Items.from(this.config.getArenaSelectorFillerType(), this.config.getArenaSelectorFillerData()));
        this.gui.setPrevButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.previous-page.name")).build());
        this.gui.setNextButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.next-page.name")).build());
        this.gui.setEmptyIndicator(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.empty.name")).build());
        this.plugin.getGuiListener().addGui(this.gui);
        if (FileUtil.checkNonEmpty(this.file, true)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.file), Charsets.UTF_8)) {
                final List<ArenaData> data = (List<ArenaData>)JsonUtil.getObjectMapper().readValue(reader, (TypeReference)new TypeReference<List<ArenaData>>() {});
                if (data != null) {
                    for (final ArenaData arenaData : data) {
                        if (!StringUtil.isAlphanumeric(arenaData.getName())) {
                            Log.warn(this, String.format("Could not load arena %s: Name is not alphanumeric.", arenaData.getName()));
                        }
                        else {
                            this.arenas.add(arenaData.toArena(this.plugin));
                        }
                    }
                }
            }
        }
        Log.info(this, String.format("Loaded %s arena(s).", this.arenas.size()));
        this.gui.calculatePages();
    }
    
    @Override
    public void handleUnload() {
        if (this.gui != null) {
            this.plugin.getGuiListener().removeGui(this.gui);
        }
        this.arenas.clear();
    }
    
    void saveArenas() {
        final List<ArenaData> data = new ArrayList<ArenaData>();
        for (final ArenaImpl arena : this.arenas) {
            data.add(new ArenaData(arena));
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
    public ArenaImpl get(@NotNull final String name) {
        Objects.requireNonNull(name, "name");
        return this.arenas.stream().filter(arena -> arena.getName().equals(name)).findFirst().orElse(null);
    }
    
    @Nullable
    @Override
    public ArenaImpl get(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.arenas.stream().filter(arena -> arena.has(player)).findFirst().orElse(null);
    }
    
    @Override
    public boolean isInMatch(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        return this.get(player) != null;
    }
    
    @NotNull
    @Override
    public List<Arena> getArenas() {
        return Collections.unmodifiableList((List<? extends Arena>)this.arenas);
    }
    
    public boolean create(final CommandSender source, final String name) {
        if (this.get(name) != null) {
            return false;
        }
        final ArenaImpl arena = new ArenaImpl(this.plugin, name);
        this.arenas.add(arena);
        this.saveArenas();
        final ArenaCreateEvent event = new ArenaCreateEvent(source, arena);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.gui.calculatePages();
        return true;
    }
    
    public boolean remove(final CommandSender source, final ArenaImpl arena) {
        if (this.arenas.remove(arena)) {
            arena.setRemoved(true);
            this.saveArenas();
            final ArenaRemoveEvent event = new ArenaRemoveEvent(source, arena);
            Bukkit.getPluginManager().callEvent((Event)event);
            this.gui.calculatePages();
            return true;
        }
        return false;
    }
    
    public List<ArenaImpl> getArenasImpl() {
        return this.arenas;
    }
    
    public Set<Player> getPlayers() {
        return this.arenas.stream().flatMap(arena -> arena.getPlayers().stream()).collect((Collector<? super Object, ?, Set<Player>>)Collectors.toSet());
    }
    
    public long getPlayersInMatch(final Queue queue) {
        return this.arenas.stream().filter(arena -> arena.isUsed() && arena.getMatch().isFromQueue() && arena.getMatch().getSource().equals(queue)).count() * 2L;
    }
    
    public boolean isSelectable(@Nullable final KitImpl kit, @NotNull final ArenaImpl arena) {
        if (!arena.isAvailable()) {
            return false;
        }
        if (arena.isBoundless()) {
            return kit == null || !kit.isArenaSpecific();
        }
        return arena.isBound(kit);
    }
    
    public ArenaImpl randomArena(final KitImpl kit) {
        return this.randomArena(kit, null);
    }
    
    public ArenaImpl randomArena(final KitImpl kit, final Collection<String> limit) {
        final List<ArenaImpl> available = this.arenas.stream().filter(arena -> {
            if (limit == null) {
                return this.isSelectable(kit, arena);
            }
            else {
                return this.isSelectable(kit, arena) && limit.contains(arena.getName());
            }
        }).toList();
        return available.isEmpty() ? null : available.get(ThreadLocalRandom.current().nextInt(available.size()));
    }
    
    public List<String> getNames() {
        return this.arenas.stream().map((Function<? super Object, ?>)ArenaImpl::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public void clearBinds(final KitImpl kit) {
        this.arenas.stream().filter(arena -> arena.isBound(kit)).forEach(arena -> arena.bind(kit));
    }
    
    @Generated
    public MultiPageGui<DuelsPlugin> getGui() {
        return this.gui;
    }
    
    private class ArenaListener implements Listener
    {
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerInteractEvent event) {
            if (!event.hasBlock() || !ArenaManagerImpl.this.config.isPreventInteract()) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(event.getPlayer());
            if (arena == null || !arena.isCounting()) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final EntityDamageEvent event) {
            if (!ArenaManagerImpl.this.config.isPreventPvp() || !(event.getEntity() instanceof Player)) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get((Player)event.getEntity());
            if (arena == null || !arena.isCounting()) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final ProjectileLaunchEvent event) {
            if (!ArenaManagerImpl.this.config.isPreventLaunchProjectile()) {
                return;
            }
            final ProjectileSource shooter = event.getEntity().getShooter();
            if (!(shooter instanceof Player)) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get((Player)shooter);
            if (arena == null || !arena.isCounting()) {
                return;
            }
            event.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void on(final PlayerMoveEvent event) {
            if (!ArenaManagerImpl.this.config.isPreventMovement()) {
                return;
            }
            final Location from = event.getFrom();
            final Location to = event.getTo();
            if (from.getBlockX() == to.getBlockX() && from.getBlockY() == to.getBlockY() && from.getBlockZ() == to.getBlockZ()) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(event.getPlayer());
            if (arena == null || !arena.isCounting()) {
                return;
            }
            event.setTo(event.getFrom());
        }
        
        @EventHandler(ignoreCancelled = true)
        public void onAbilityDamageEvent(final AbilityDamageEntityEvent e) {
            if (!(e.getEntity() instanceof Player)) {
                return;
            }
            final Player damager = e.getSource();
            if (damager == null) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(damager);
            if (arena == null) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (match.getMatchOption() != MatchOption.DOUBLE_ABILITY_DAMAGE) {
                return;
            }
            e.setDamage(e.getDamage() * 2.0);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void onPlayerCooldownChangeEvent(final PlayerCooldownChangeEvent e) {
            if (e.getResult() != PlayerCooldownChangeEvent.Result.ADDED) {
                return;
            }
            final Player player = e.getPlayer();
            if (player == null) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(player);
            if (arena == null) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (match.getMatchOption() != MatchOption.FIXED_ABILITY_COOLDOWN) {
                return;
            }
            e.setCooldown(20000L);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void onAbilityStartEvent(final AbilityStartEvent e) {
            final Ability ability = e.getAbility();
            if (ability == null) {
                return;
            }
            final Player player = ability.getPlayer();
            if (player == null) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(player);
            if (arena == null) {
                return;
            }
            if (arena.isCounting()) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (match.getMatchOption() != MatchOption.VOID_MAGIC) {
                return;
            }
            e.setCancelled(true);
        }
        
        @EventHandler(ignoreCancelled = true)
        public void onAbilityEndEvent(final AbilityEndEvent e) {
            final Ability ability = e.getAbility();
            if (ability == null) {
                return;
            }
            if (ability instanceof PassiveAbility) {
                return;
            }
            final Player player = ability.getPlayer();
            if (player == null) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(player);
            if (arena == null) {
                return;
            }
            if (arena.isCounting()) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            if (match.getMatchOption() != MatchOption.LIMITED_ABILITIES) {
                return;
            }
            match.getPlayerUsedAbilities(player.getUniqueId()).add(ability.getName());
        }
        
        @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
        public void onAbilityCanBendCheckEvent(final AbilityCanBendCheckEvent e) {
            final Ability ability = e.getAbility();
            if (ability == null) {
                return;
            }
            final Player player = e.getPlayer();
            if (player == null) {
                return;
            }
            final ArenaImpl arena = ArenaManagerImpl.this.get(player);
            if (arena == null) {
                return;
            }
            if (arena.isCounting()) {
                return;
            }
            final MatchImpl match = arena.getMatch();
            if (match == null) {
                return;
            }
            final MatchOption matchOption = match.getMatchOption();
            if (matchOption == MatchOption.LIMITED_ABILITIES) {
                if (ability instanceof PassiveAbility) {
                    return;
                }
                if (!match.getPlayerUsedAbilities(player.getUniqueId()).contains(ability.getName())) {
                    return;
                }
                e.setResult((CanBendResult)ProjectKorraHook.DuelsCanBendType.DUELS);
            }
            else if (matchOption == MatchOption.VOID_MAGIC) {
                e.setResult((CanBendResult)ProjectKorraHook.DuelsCanBendType.DUELS);
            }
        }
    }
}
