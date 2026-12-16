// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.npc;

import java.util.UUID;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import javax.annotation.Nullable;
import net.citizensnpcs.trait.LookClose;
import me.lucko.helper.metadata.MetadataMap;
import net.citizensnpcs.api.trait.TraitInfo;
import net.citizensnpcs.api.trait.Trait;
import org.bukkit.entity.EntityType;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerTeleportEvent;
import me.lucko.helper.metadata.TransientValue;
import me.lucko.helper.metadata.ExpiringValue;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.metadata.Metadata;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;
import me.lucko.helper.Schedulers;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerFishEvent;
import me.lucko.helper.terminable.TerminableConsumer;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCLeftClickEvent;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.event.NPCClickEvent;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import me.lucko.helper.Events;
import org.bukkit.event.server.PluginEnableEvent;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import net.citizensnpcs.api.npc.NPCRegistry;
import me.lucko.helper.metadata.MetadataKey;

public class CitizensNpcFactory implements NpcFactory
{
    private static final MetadataKey<Boolean> RECENT_NPC_CLICK_KEY;
    private NPCRegistry npcRegistry;
    private final CompositeTerminable registry;
    
    public CitizensNpcFactory() {
        this.registry = CompositeTerminable.create();
        Events.subscribe(PluginEnableEvent.class).filter(e -> e.getPlugin().getName().equals("Citizens")).expireAfter(1L).handler(e -> this.init());
    }
    
    private void init() {
        this.npcRegistry = CitizensAPI.createNamedNPCRegistry("helper", (NPCDataStore)new MemoryNPCDataStore());
        registerTrait();
        Events.merge((Class<Event>)NPCClickEvent.class, NPCRightClickEvent.class, NPCLeftClickEvent.class).handler(e -> this.handleClick(e.getNPC(), e.getClicker())).bindWith(this.registry);
        Events.subscribe(PlayerFishEvent.class).filter(e -> e.getCaught() != null).filter(e -> this.isHelperNpc(e.getCaught())).handler(e -> e.setCancelled(true)).bindWith(this.registry);
        Events.subscribe(EntityDamageByEntityEvent.class).filter(e -> this.isHelperNpc(e.getEntity())).handler(e -> e.setCancelled(true)).bindWith(this.registry);
        Schedulers.sync().runRepeating(this::tickNpcs, 10L, 10L).bindWith(this.registry);
    }
    
    private boolean isHelperNpc(final Entity entity) {
        final NPC npc = this.npcRegistry.getNPC(entity);
        return npc != null && npc.hasTrait((Class)ClickableTrait.class);
    }
    
    private void handleClick(final NPC npc, final Player clicker) {
        if (npc.hasTrait((Class)ClickableTrait.class)) {
            if (this.processMetadata(clicker)) {
                return;
            }
            ((ClickableTrait)npc.getTrait((Class)ClickableTrait.class)).onClick(clicker);
        }
    }
    
    private boolean processMetadata(final Player p) {
        return !Metadata.provideForPlayer(p).putIfAbsent(CitizensNpcFactory.RECENT_NPC_CLICK_KEY, ExpiringValue.of(true, 100L, TimeUnit.MILLISECONDS));
    }
    
    private void tickNpcs() {
        for (final NPC npc : this.npcRegistry) {
            if (npc.isSpawned()) {
                if (!npc.hasTrait((Class)ClickableTrait.class)) {
                    continue;
                }
                final Npc helperNpc = ((ClickableTrait)npc.getTrait((Class)ClickableTrait.class)).npc;
                final Location loc = npc.getEntity().getLocation();
                if (loc.getBlockX() != helperNpc.getInitialSpawn().getBlockX() || loc.getBlockZ() != helperNpc.getInitialSpawn().getBlockZ()) {
                    npc.teleport(helperNpc.getInitialSpawn().clone(), PlayerTeleportEvent.TeleportCause.PLUGIN);
                }
                for (final Entity entity : npc.getStoredLocation().getWorld().getNearbyEntities(npc.getStoredLocation(), 1.0, 1.0, 1.0)) {
                    if (entity instanceof Player) {
                        if (this.npcRegistry.isNPC(entity)) {
                            continue;
                        }
                        final Player p = (Player)entity;
                        if (p.getGameMode() == GameMode.CREATIVE) {
                            continue;
                        }
                        if (p.getGameMode() == GameMode.SPECTATOR) {
                            continue;
                        }
                        if (npc.getEntity().getLocation().distance(p.getLocation()) >= 3.5) {
                            continue;
                        }
                        p.setVelocity(p.getLocation().getDirection().multiply(-0.5).setY(0.4));
                    }
                }
            }
        }
    }
    
    @Nonnull
    @Override
    public CitizensNpc spawnNpc(@Nonnull final Location location, @Nonnull final String nametag, @Nonnull final String skinPlayer) {
        return this.spawnNpc(location.clone(), nametag, npc -> npc.setSkin(skinPlayer));
    }
    
    @Nonnull
    @Override
    public CitizensNpc spawnNpc(@Nonnull final Location location, @Nonnull final String nametag, @Nonnull final String skinTextures, @Nonnull final String skinSignature) {
        return this.spawnNpc(location.clone(), nametag, npc -> npc.setSkin(skinTextures, skinSignature));
    }
    
    private CitizensNpc spawnNpc(final Location location, final String nametag, final Consumer<Npc> skin) {
        Objects.requireNonNull(this.npcRegistry, "npcRegistry");
        final NPC npc = this.npcRegistry.createNPC(EntityType.PLAYER, nametag);
        final ClickableTrait trait = new ClickableTrait();
        npc.addTrait((Trait)trait);
        final CitizensNpc helperNpc = new NpcImpl(npc, trait, location.clone());
        trait.npc = helperNpc;
        skin.accept(helperNpc);
        npc.spawn(location);
        return helperNpc;
    }
    
    @Override
    public void close() {
        if (this.npcRegistry != null) {
            this.npcRegistry.deregisterAll();
        }
        this.registry.closeAndReportException();
    }
    
    private static void registerTrait() {
        if (CitizensAPI.getTraitFactory().getTrait((Class)ClickableTrait.class) == null) {
            try {
                CitizensAPI.getTraitFactory().registerTrait(TraitInfo.create((Class)ClickableTrait.class));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    static {
        RECENT_NPC_CLICK_KEY = MetadataKey.createBooleanKey("helper-recent-npc-click");
    }
    
    private static final class ClickableTrait extends Trait
    {
        private final MetadataMap meta;
        private Consumer<Player> clickCallback;
        private Npc npc;
        
        public ClickableTrait() {
            super("helper_clickable");
            this.meta = MetadataMap.create();
            this.clickCallback = null;
            this.npc = null;
        }
        
        public void onSpawn() {
            super.onSpawn();
            this.ensureLook((LookClose)this.getNPC().getTrait((Class)LookClose.class));
        }
        
        private void ensureLook(final LookClose lookTraitInstance) {
            if (lookTraitInstance.toggle()) {
                return;
            }
            lookTraitInstance.toggle();
        }
        
        private void onClick(final Player player) {
            if (this.clickCallback != null) {
                this.clickCallback.accept(player);
            }
        }
    }
    
    private static final class NpcImpl implements CitizensNpc
    {
        private final NPC npc;
        private final ClickableTrait trait;
        private final Location initialSpawn;
        
        private NpcImpl(final NPC npc, final ClickableTrait trait, final Location initialSpawn) {
            this.npc = npc;
            this.trait = trait;
            this.initialSpawn = initialSpawn;
        }
        
        @Override
        public void setClickCallback(@Nullable final Consumer<Player> clickCallback) {
            this.trait.clickCallback = clickCallback;
        }
        
        @Nonnull
        @Override
        public MetadataMap getMeta() {
            return this.trait.meta;
        }
        
        @Deprecated
        @Override
        public void setSkin(@Nonnull final String skinPlayer) {
            try {
                this.npc.data().set("player-skin-name", (Object)skinPlayer);
                this.npc.data().set("player-skin-use-latest-skin", (Object)true);
                if (this.npc instanceof SkinnableEntity) {
                    ((SkinnableEntity)this.npc).getSkinTracker().notifySkinChange(true);
                }
                if (this.npc.getEntity() instanceof SkinnableEntity) {
                    ((SkinnableEntity)this.npc.getEntity()).getSkinTracker().notifySkinChange(true);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        
        @Override
        public void setSkin(@Nonnull final String textures, @Nonnull final String signature) {
            try {
                this.npc.data().set("player-skin-textures", (Object)textures);
                this.npc.data().set("player-skin-signature", (Object)signature);
                this.npc.data().set("cached-skin-uuid-name", (Object)"null");
                this.npc.data().set("player-skin-name", (Object)"null");
                this.npc.data().set("cached-skin-uuid", (Object)UUID.randomUUID().toString());
                this.npc.data().set("player-skin-use-latest-skin", (Object)false);
                if (this.npc instanceof SkinnableEntity) {
                    ((SkinnableEntity)this.npc).getSkinTracker().notifySkinChange(true);
                }
                if (this.npc.getEntity() instanceof SkinnableEntity) {
                    ((SkinnableEntity)this.npc.getEntity()).getSkinTracker().notifySkinChange(true);
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        
        @Override
        public void setName(@Nonnull final String name) {
            this.npc.setName(name);
        }
        
        @Override
        public void setShowNametag(final boolean show) {
            this.npc.data().set("nameplate-visible", (Object)show);
        }
        
        @Nonnull
        @Override
        public Location getInitialSpawn() {
            return this.initialSpawn;
        }
        
        @Nonnull
        @Override
        public NPC getNpc() {
            return this.npc;
        }
    }
}
