// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.command.tool.TraceTool;
import com.sk89q.worldedit.command.tool.DoubleActionTraceTool;
import com.sk89q.worldedit.event.platform.PlayerInputEvent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.command.tool.BrushTool;
import com.sk89q.worldedit.command.tool.DoubleActionBlockTool;
import com.sk89q.worldedit.command.tool.BlockTool;
import com.sk89q.worldedit.event.platform.Interaction;
import com.sk89q.worldedit.session.request.Request;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.event.platform.BlockInteractEvent;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.pattern.PatternTraverser;
import com.sk89q.worldedit.command.tool.Tool;
import com.sk89q.worldedit.event.platform.PlatformUnreadyEvent;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import com.sk89q.worldedit.event.platform.PlatformInitializeEvent;
import com.sk89q.worldedit.event.platform.PlatformsRegisteredEvent;
import com.sk89q.worldedit.event.platform.PlatformReadyEvent;
import com.sk89q.worldedit.util.SideEffect;
import com.sk89q.worldedit.LocalConfiguration;
import com.fastasyncworldedit.core.wrappers.LocationMaskedPlayerWrapper;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.wrappers.WorldWrapper;
import com.sk89q.worldedit.world.World;
import java.util.Collection;
import com.sk89q.worldedit.event.platform.ConfigurationLoadEvent;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.EnumMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;
import java.util.Map;
import java.util.List;
import com.sk89q.worldedit.WorldEdit;
import org.apache.logging.log4j.Logger;

public class PlatformManager
{
    private static final Logger LOGGER;
    private final WorldEdit worldEdit;
    private final PlatformCommandManager platformCommandManager;
    private final List<Platform> platforms;
    private final Map<Capability, Platform> preferences;
    @Nullable
    private String firstSeenVersion;
    private final AtomicBoolean initialized;
    private final AtomicBoolean configured;
    
    public PlatformManager(final WorldEdit worldEdit) {
        this.platforms = new ArrayList<Platform>();
        this.preferences = new EnumMap<Capability, Platform>(Capability.class);
        this.initialized = new AtomicBoolean();
        this.configured = new AtomicBoolean();
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
        this.platformCommandManager = new PlatformCommandManager(worldEdit, this);
        worldEdit.getEventBus().register(this);
    }
    
    public synchronized void register(final Platform platform) {
        Preconditions.checkNotNull((Object)platform);
        PlatformManager.LOGGER.info("Got request to register " + platform.getClass() + " with WorldEdit [" + super.toString());
        this.platforms.add(platform);
        if (this.firstSeenVersion != null) {
            if (!this.firstSeenVersion.equals(platform.getVersion())) {
                PlatformManager.LOGGER.warn("Multiple ports of WorldEdit are installed but they report different versions ({} and {}). If these two versions are truly different, then you may run into unexpected crashes and errors.", (Object)this.firstSeenVersion, (Object)platform.getVersion());
            }
        }
        else {
            this.firstSeenVersion = platform.getVersion();
        }
    }
    
    public synchronized boolean unregister(final Platform platform) {
        Preconditions.checkNotNull((Object)platform);
        final boolean removed = this.platforms.remove(platform);
        if (removed) {
            PlatformManager.LOGGER.info("Unregistering " + platform.getClass().getCanonicalName() + " from WorldEdit");
            boolean choosePreferred = false;
            final Iterator<Map.Entry<Capability, Platform>> it = this.preferences.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<Capability, Platform> entry = it.next();
                if (entry.getValue().equals(platform)) {
                    entry.getKey().uninitialize(this, entry.getValue());
                    it.remove();
                    choosePreferred = true;
                }
            }
            if (choosePreferred) {
                this.choosePreferred();
            }
        }
        return removed;
    }
    
    public synchronized Platform queryCapability(final Capability capability) throws NoCapablePlatformException {
        final Platform platform = this.preferences.get(Preconditions.checkNotNull((Object)capability));
        if (platform != null) {
            return platform;
        }
        if (this.preferences.isEmpty()) {
            throw new NoCapablePlatformException("Not all platforms have been registered yet! Please wait until FastAsyncWorldEdit is initialized.");
        }
        throw new NoCapablePlatformException("No platform was found supporting " + capability.name());
    }
    
    private synchronized void choosePreferred() {
        for (final Capability capability : Capability.values()) {
            final Platform preferred = this.findMostPreferred(capability);
            if (preferred != null) {
                final Platform oldPreferred = this.preferences.put(capability, preferred);
                if (preferred != oldPreferred) {
                    if (oldPreferred != null) {
                        capability.uninitialize(this, oldPreferred);
                    }
                    capability.initialize(this, preferred);
                }
            }
        }
        if (this.preferences.containsKey(Capability.CONFIGURATION) && this.configured.compareAndSet(false, true)) {
            this.worldEdit.getEventBus().post(new ConfigurationLoadEvent(this.queryCapability(Capability.CONFIGURATION).getConfiguration()));
        }
    }
    
    @Nullable
    private synchronized Platform findMostPreferred(final Capability capability) {
        Platform preferred = null;
        Preference highest = null;
        for (final Platform platform : this.platforms) {
            final Preference preference = platform.getCapabilities().get(capability);
            if (preference != null && (highest == null || preference.isPreferredOver(highest))) {
                preferred = platform;
                highest = preference;
            }
        }
        return preferred;
    }
    
    public synchronized List<Platform> getPlatforms() {
        return new ArrayList<Platform>(this.platforms);
    }
    
    public World getWorldForEditing(World base) {
        Preconditions.checkNotNull((Object)base);
        base = WorldWrapper.unwrap(base);
        final World match = this.queryCapability(Capability.WORLD_EDITING).matchWorld(base);
        return (match != null) ? match : base;
    }
    
    public <T extends Actor> T createProxyActor(final T base) {
        Preconditions.checkNotNull((Object)base);
        if (!(base instanceof Player)) {
            return base;
        }
        final Player player = (Player)base;
        Player permActor = this.queryCapability(Capability.PERMISSIONS).matchPlayer(player);
        if (permActor == null) {
            permActor = player;
        }
        Player cuiActor = this.queryCapability(Capability.WORLDEDIT_CUI).matchPlayer(player);
        if (cuiActor == null) {
            cuiActor = player;
        }
        if (player == permActor && player == cuiActor) {
            return this.proxyFawe((T)player);
        }
        return this.proxyFawe((T)new PlayerProxy(player, permActor, cuiActor, this.getWorldForEditing(player.getWorld())));
    }
    
    private <T extends Player> T proxyFawe(final T player) {
        return (T)new LocationMaskedPlayerWrapper(player, player.getLocation(), true);
    }
    
    public PlatformCommandManager getPlatformCommandManager() {
        return this.platformCommandManager;
    }
    
    public LocalConfiguration getConfiguration() {
        return this.queryCapability(Capability.CONFIGURATION).getConfiguration();
    }
    
    public Collection<SideEffect> getSupportedSideEffects() {
        return this.queryCapability(Capability.WORLD_EDITING).getSupportedSideEffects();
    }
    
    @Deprecated
    public void handlePlatformReady(final PlatformReadyEvent event) {
        this.handlePlatformsRegistered(new PlatformsRegisteredEvent());
    }
    
    @Subscribe
    public void handlePlatformsRegistered(final PlatformsRegisteredEvent event) {
        this.choosePreferred();
        if (this.initialized.compareAndSet(false, true)) {
            this.worldEdit.getEventBus().post(new PlatformInitializeEvent());
        }
    }
    
    @Subscribe
    public void handleNewPlatformReady(final PlatformReadyEvent event) {
        this.preferences.forEach((cap, platform) -> cap.ready(this, platform));
    }
    
    @Subscribe
    public void handleNewPlatformUnready(final PlatformUnreadyEvent event) {
        this.preferences.forEach((cap, platform) -> cap.unready(this, platform));
    }
    
    private <T extends Tool> T reset(final T tool) {
        new PatternTraverser(tool).reset(null);
        return tool;
    }
    
    @Subscribe
    public void handleBlockInteract(final BlockInteractEvent event) {
        final Actor actor = this.createProxyActor(event.getCause());
        final Location location = event.getLocation();
        if (!(actor instanceof Player)) {
            return;
        }
        final Player player = (Player)actor;
        final LocalSession session = this.worldEdit.getSessionManager().get(actor);
        Request.reset();
        Request.request().setSession(session);
        Request.request().setWorld(player.getWorld());
        try {
            if (event.getType() == Interaction.HIT) {
                if (session.hasSuperPickAxe() && player.isHoldingPickAxe()) {
                    final BlockTool superPickaxe = session.getSuperPickaxe();
                    if (superPickaxe != null && superPickaxe.canUse(player)) {
                        player.runAction(() -> this.reset(superPickaxe).actPrimary(this.queryCapability(Capability.WORLD_EDITING), this.getConfiguration(), player, session, location, event.getFace()), false, true);
                        event.setCancelled(true);
                        return;
                    }
                }
                final Tool tool = session.getTool(player);
                if (tool instanceof DoubleActionBlockTool && tool.canUse(player)) {
                    player.runAction(() -> this.reset(tool).actSecondary(this.queryCapability(Capability.WORLD_EDITING), this.getConfiguration(), player, session, location, event.getFace()), false, true);
                    event.setCancelled(true);
                }
            }
            else if (event.getType() == Interaction.OPEN) {
                final Tool tool = session.getTool(player);
                if (tool instanceof BlockTool && tool.canUse(player) && player.checkAction()) {
                    player.runAction(() -> {
                        BlockTool blockTool = (BlockTool)tool;
                        if (!(tool instanceof BrushTool)) {
                            blockTool = this.reset(blockTool);
                        }
                        blockTool.actPrimary(this.queryCapability(Capability.WORLD_EDITING), this.getConfiguration(), player, session, location, event.getFace());
                        return;
                    }, false, true);
                    event.setCancelled(true);
                }
            }
        }
        catch (final Throwable e) {
            this.handleThrowable(e, actor);
        }
        finally {
            Request.reset();
        }
    }
    
    public void handleThrowable(final Throwable e, final Actor actor) {
        final FaweException faweException = FaweException.get(e);
        if (faweException != null) {
            actor.print(Caption.of("fawe.cancel.reason", faweException.getComponent()));
        }
        else {
            actor.print(Caption.of("worldedit.command.error.report", new Object[0]));
            actor.print(TextComponent.of(e.getClass().getName() + ": " + e.getMessage()));
            e.printStackTrace();
        }
    }
    
    @Subscribe
    public void handlePlayerInput(final PlayerInputEvent event) {
        final Player player = this.createProxyActor(event.getPlayer());
        final LocalSession session = this.worldEdit.getSessionManager().get(player);
        try {
            switch (event.getInputType()) {
                case PRIMARY: {
                    final Tool tool = session.getTool(player);
                    if (tool instanceof DoubleActionTraceTool && tool.canUse(player)) {
                        player.runAsyncIfFree(() -> this.reset(tool).actSecondary(this.queryCapability(Capability.WORLD_EDITING), this.getConfiguration(), player, session));
                        event.setCancelled(true);
                        return;
                    }
                    break;
                }
                case SECONDARY: {
                    final Tool tool = session.getTool(player);
                    if (tool instanceof TraceTool && tool.canUse(player)) {
                        player.runAction(() -> this.reset(tool).actPrimary(this.queryCapability(Capability.WORLD_EDITING), this.getConfiguration(), player, session), false, true);
                        event.setCancelled(true);
                        return;
                    }
                    break;
                }
            }
        }
        catch (final Throwable e) {
            final FaweException faweException = FaweException.get(e);
            if (faweException != null) {
                player.print(Caption.of("fawe.cancel.reason", faweException.getComponent()));
            }
            else {
                player.print(Caption.of("worldedit.command.error.report", new Object[0]));
                player.print(TextComponent.of(e.getClass().getName() + ": " + e.getMessage()));
                e.printStackTrace();
            }
        }
        finally {
            Request.reset();
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
