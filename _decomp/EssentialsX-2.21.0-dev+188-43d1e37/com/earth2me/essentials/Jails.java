// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.event.player.PlayerJoinEvent;
import com.earth2me.essentials.utils.AdventureUtil;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.IUser;
import java.util.ArrayList;
import java.util.Collection;
import net.ess3.api.TranslatableException;
import org.bukkit.Location;
import org.bukkit.plugin.PluginManager;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import java.util.Iterator;
import java.util.Locale;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import com.earth2me.essentials.config.ConfigurateUtil;
import java.io.File;
import java.util.HashMap;
import com.earth2me.essentials.config.entities.LazyLocation;
import java.util.Map;
import com.earth2me.essentials.config.EssentialsConfiguration;
import net.ess3.api.IEssentials;
import net.ess3.api.IJails;

public class Jails implements IJails
{
    private static boolean enabled;
    private final IEssentials ess;
    private final EssentialsConfiguration config;
    private final Map<String, LazyLocation> jails;
    
    public Jails(final IEssentials ess) {
        this.jails = new HashMap<String, LazyLocation>();
        this.ess = ess;
        this.config = new EssentialsConfiguration(new File(ess.getDataFolder(), "jail.yml"));
        this.reloadConfig();
    }
    
    @Override
    public void reloadConfig() {
        synchronized (this.jails) {
            this.config.load();
            this.jails.clear();
            final CommentedConfigurationNode jailsNode = this.config.getSection("jails");
            for (final Map.Entry<String, CommentedConfigurationNode> entry : ConfigurateUtil.getMap(jailsNode).entrySet()) {
                final CommentedConfigurationNode jailNode = entry.getValue();
                final String worldId = jailNode.node(new Object[] { "world" }).getString();
                if (worldId != null) {
                    if (worldId.isEmpty()) {
                        continue;
                    }
                    this.jails.put(entry.getKey().toLowerCase(Locale.ENGLISH), new LazyLocation(worldId, jailNode.node(new Object[] { "world-name" }).getString(""), jailNode.node(new Object[] { "x" }).getDouble(), jailNode.node(new Object[] { "y" }).getDouble(), jailNode.node(new Object[] { "z" }).getDouble(), jailNode.node(new Object[] { "yaw" }).getFloat(), jailNode.node(new Object[] { "pitch" }).getFloat()));
                }
            }
            this.checkRegister();
        }
    }
    
    private void registerListeners() {
        Jails.enabled = true;
        final PluginManager pluginManager = this.ess.getServer().getPluginManager();
        final JailListener blockListener = new JailListener();
        pluginManager.registerEvents((Listener)blockListener, (Plugin)this.ess);
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "Registering Jail listener");
        }
    }
    
    public void resetListener() {
        Jails.enabled = false;
        this.checkRegister();
    }
    
    private void checkRegister() {
        if (!Jails.enabled && this.getCount() > 0) {
            this.registerListeners();
        }
    }
    
    @Override
    public void startTransaction() {
        this.config.startTransaction();
    }
    
    @Override
    public void stopTransaction(final boolean blocking) {
        this.config.stopTransaction(blocking);
    }
    
    @Override
    public Location getJail(String jailName) throws Exception {
        if (jailName == null) {
            throw new TranslatableException("jailNotExist", new Object[0]);
        }
        jailName = jailName.toLowerCase(Locale.ENGLISH);
        synchronized (this.jails) {
            if (!this.jails.containsKey(jailName)) {
                throw new TranslatableException("jailNotExist", new Object[0]);
            }
            final Location location = this.jails.get(jailName).location();
            if (location == null) {
                throw new TranslatableException("jailWorldNotExist", new Object[0]);
            }
            return location;
        }
    }
    
    @Override
    public Collection<String> getList() throws Exception {
        synchronized (this.jails) {
            return new ArrayList<String>(this.jails.keySet());
        }
    }
    
    @Override
    public void removeJail(String jail) throws Exception {
        if (jail == null) {
            return;
        }
        jail = jail.toLowerCase(Locale.ENGLISH);
        synchronized (this.jails) {
            if (this.jails.remove(jail) != null) {
                this.config.getSection("jails").node(new Object[] { jail }).set((Object)null);
                this.config.save();
            }
        }
    }
    
    @Override
    public void sendToJail(final IUser user, final String jailName, final CompletableFuture<Boolean> future) throws Exception {
        if (jailName == null || jailName.isEmpty()) {
            return;
        }
        final String jail = jailName.toLowerCase(Locale.ENGLISH);
        synchronized (this.jails) {
            if (this.jails.containsKey(jail)) {
                if (user.getBase().isOnline()) {
                    user.getAsyncTeleport().now(this.getJail(jail), false, PlayerTeleportEvent.TeleportCause.COMMAND, future);
                    future.thenAccept(success -> user.setJail(jail));
                    return;
                }
                user.setJail(jail);
            }
        }
    }
    
    @Override
    public void setJail(String jailName, final Location loc) throws Exception {
        jailName = jailName.toLowerCase(Locale.ENGLISH);
        synchronized (this.jails) {
            this.jails.put(jailName, LazyLocation.fromLocation(loc));
            this.config.setProperty("jails." + jailName, loc);
            this.config.save();
        }
    }
    
    @Override
    public int getCount() {
        try {
            return this.getList().size();
        }
        catch (final Exception ex) {
            return 0;
        }
    }
    
    static {
        Jails.enabled = false;
    }
    
    private class JailListener implements Listener
    {
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailBlockBreak(final BlockBreakEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (user.isJailed() && !user.isAuthorized("essentials.jail.allow-break")) {
                event.setCancelled(true);
            }
        }
        
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailBlockPlace(final BlockPlaceEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (user.isJailed() && !user.isAuthorized("essentials.jail.allow-place")) {
                event.setCancelled(true);
            }
        }
        
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailBlockDamage(final BlockDamageEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (user.isJailed() && !user.isAuthorized("essentials.jail.allow-block-damage")) {
                event.setCancelled(true);
            }
        }
        
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailEntityDamageByEntity(final EntityDamageByEntityEvent event) {
            if (event.getCause() != EntityDamageEvent.DamageCause.ENTITY_ATTACK || event.getEntity().getType() != EntityType.PLAYER) {
                return;
            }
            final Entity damager = event.getDamager();
            if (damager.getType() == EntityType.PLAYER) {
                if (this.shouldIgnore((Player)damager)) {
                    return;
                }
                final User user = Jails.this.ess.getUser((Player)damager);
                if (user != null && user.isJailed()) {
                    event.setCancelled(true);
                }
            }
        }
        
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailPlayerInteract(final PlayerInteractEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (user.isJailed() && !user.isAuthorized("essentials.jail.allow-interact")) {
                event.setCancelled(true);
            }
        }
        
        @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
        public void onJailPlayerGameModeChange(final PlayerGameModeChangeEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (user.isJailed()) {
                event.setCancelled(true);
            }
        }
        
        @EventHandler(priority = EventPriority.HIGHEST)
        public void onJailPlayerRespawn(final PlayerRespawnEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (!user.isJailed() || user.getJail() == null || user.getJail().isEmpty()) {
                return;
            }
            try {
                event.setRespawnLocation(Jails.this.getJail(user.getJail()));
            }
            catch (final Exception ex) {
                if (Jails.this.ess.getSettings().isDebug()) {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())), ex);
                }
                else {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.HIGH)
        public void onJailPlayerTeleport(final PlayerTeleportEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            if (!user.isJailed() || user.getJail() == null || user.getJail().isEmpty()) {
                return;
            }
            try {
                event.setTo(Jails.this.getJail(user.getJail()));
            }
            catch (final Exception ex) {
                if (Jails.this.ess.getSettings().isDebug()) {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())), ex);
                }
                else {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())));
                }
            }
            user.sendTl("jailMessage", new Object[0]);
        }
        
        @EventHandler(priority = EventPriority.HIGHEST)
        public void onJailPlayerJoin(final PlayerJoinEvent event) {
            if (this.shouldIgnore(event.getPlayer())) {
                return;
            }
            final User user = Jails.this.ess.getUser(event.getPlayer());
            final long currentTime = System.currentTimeMillis();
            user.checkJailTimeout(currentTime);
            if (!user.isJailed() || user.getJail() == null || user.getJail().isEmpty()) {
                return;
            }
            final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
            final Exception ex;
            future.exceptionally(ex -> {
                if (Jails.this.ess.getSettings().isDebug()) {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())), ex);
                }
                else {
                    Jails.this.ess.getLogger().log(Level.INFO, AdventureUtil.miniToLegacy(I18n.tlLiteral("returnPlayerToJailError", user.getName(), ex.getLocalizedMessage())));
                }
                return Boolean.valueOf(false);
            });
            future.thenAccept(success -> user.sendTl("jailMessage", new Object[0]));
            try {
                Jails.this.sendToJail(user, user.getJail(), future);
            }
            catch (final Exception ex) {
                future.completeExceptionally(ex);
            }
        }
        
        private boolean shouldIgnore(final Player base) {
            return base.getUniqueId().version() == 2 || base.hasMetadata("NPC");
        }
    }
}
