// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import java.util.function.Function;
import net.citizensnpcs.api.util.BoundingBox;
import com.google.common.reflect.TypeToken;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.event.SpawnReason;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.entity.Player;
import java.util.UUID;
import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.inventory.ItemStack;
import java.util.function.Supplier;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.ai.speech.SpeechController;
import net.citizensnpcs.api.ai.GoalController;
import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.astar.Agent;

public interface NPC extends Agent, Cloneable
{
    void addRunnable(final Runnable p0);
    
    void addTrait(final Class<? extends Trait> p0);
    
    void addTrait(final Trait p0);
    
    NPC clone();
    
    NPC copy();
    
    MetadataStore data();
    
    boolean despawn();
    
    boolean despawn(final DespawnReason p0);
    
    void destroy();
    
    void destroy(final CommandSender p0);
    
    void faceLocation(final Location p0);
    
    BlockBreaker getBlockBreaker(final Block p0, final BlockBreaker.BlockBreakerConfiguration p1);
    
    GoalController getDefaultGoalController();
    
    SpeechController getDefaultSpeechController();
    
    Entity getEntity();
    
    String getFullName();
    
    int getId();
    
    Supplier<ItemStack> getItemProvider();
    
    String getName();
    
    Navigator getNavigator();
    
     <T extends Trait> T getOrAddTrait(final Class<T> p0);
    
    NPCRegistry getOwningRegistry();
    
    String getRawName();
    
    Location getStoredLocation();
    
    @Deprecated
     <T extends Trait> T getTrait(final Class<T> p0);
    
     <T extends Trait> T getTraitNullable(final Class<T> p0);
    
    Iterable<Trait> getTraits();
    
    UUID getUniqueId();
    
    boolean hasTrait(final Class<? extends Trait> p0);
    
    boolean isFlyable();
    
    boolean isHiddenFrom(final Player p0);
    
    boolean isProtected();
    
    boolean isPushableByFluids();
    
    boolean isSpawned();
    
    boolean isUpdating(final NPCUpdate p0);
    
    void load(final DataKey p0);
    
    void removeTrait(final Class<? extends Trait> p0);
    
    boolean requiresNameHologram();
    
    void save(final DataKey p0);
    
    void scheduleUpdate(final NPCUpdate p0);
    
    void setAlwaysUseNameHologram(final boolean p0);
    
    void setBukkitEntityType(final EntityType p0);
    
    void setFlyable(final boolean p0);
    
    void setItemProvider(final Supplier<ItemStack> p0);
    
    void setMoveDestination(final Location p0);
    
    void setName(final String p0);
    
    void setProtected(final boolean p0);
    
    void setUseMinecraftAI(final boolean p0);
    
    boolean spawn(final Location p0);
    
    boolean spawn(final Location p0, final SpawnReason p1);
    
    void teleport(final Location p0, final PlayerTeleportEvent.TeleportCause p1);
    
    void updateCustomName();
    
    boolean useMinecraftAI();
    
    public enum Metadata
    {
        ACTIVATION_RANGE("activation-range", (Class<?>)Integer.class), 
        AGGRESSIVE("entity-aggressive", (Class<?>)Boolean.class), 
        ALWAYS_USE_NAME_HOLOGRAM("always-use-name-hologram", (Class<?>)Boolean.class), 
        AMBIENT_SOUND("ambient-sound", (Class<?>)String.class), 
        BOUNDING_BOX_FUNCTION("bounding-box-function", (TypeToken<?>)new TypeToken<Supplier<BoundingBox>>() {}), 
        COLLIDABLE("collidable", (Class<?>)Boolean.class), 
        DAMAGE_OTHERS("damage-others", (Class<?>)Boolean.class), 
        DEATH_SOUND("death-sound", (Class<?>)String.class), 
        DEFAULT_PROTECTED("protected", (Class<?>)Boolean.class), 
        DISABLE_DEFAULT_STUCK_ACTION("disable-default-stuck-action", (Class<?>)Boolean.class), 
        DROPS_ITEMS("drops-items", (Class<?>)Boolean.class), 
        FLUID_PUSHABLE("fluid-pushable", (Class<?>)Boolean.class), 
        FLYABLE("flyable", (Class<?>)Boolean.class), 
        FORCE_PACKET_UPDATE("force-packet-update", (Class<?>)Boolean.class), 
        GLOWING("glowing", (Class<?>)Boolean.class), 
        HOLOGRAM_LINE_SUPPLIER("hologram-line-supplier", (TypeToken<?>)new TypeToken<Function<Player, String>>() {}), 
        HURT_SOUND("hurt-sound", (Class<?>)String.class), 
        ITEM_AMOUNT("item-type-amount", (Class<?>)Integer.class), 
        ITEM_DATA("item-type-data", (Class<?>)Byte.class), 
        ITEM_ID("item-type-id", (Class<?>)String.class), 
        KEEP_CHUNK_LOADED("keep-chunk-loaded", (Class<?>)Boolean.class), 
        LEASH_PROTECTED("protected-leash", (Class<?>)Boolean.class), 
        MINECART_ITEM("minecart-item-name", (Class<?>)String.class), 
        MINECART_ITEM_DATA("minecart-item-data", (Class<?>)Byte.class), 
        MINECART_OFFSET("minecart-item-offset", (Class<?>)Integer.class), 
        NAMEPLATE_VISIBLE("nameplate-visible", (Class<?>)Boolean.class), 
        PACKET_UPDATE_DELAY("packet-update-delay", (Class<?>)Integer.class), 
        PATHFINDER_FALL_DISTANCE("pathfinder-fall-distance", (Class<?>)Double.class), 
        PATHFINDER_OPEN_DOORS("pathfinder-open-doors", (Class<?>)Boolean.class), 
        PICKUP_ITEMS("pickup-items", (Class<?>)Boolean.class), 
        REMOVE_FROM_PLAYERLIST("removefromplayerlist", (Class<?>)Boolean.class), 
        RESET_PITCH_ON_TICK("reset-pitch-on-tick", (Class<?>)Boolean.class), 
        RESPAWN_DELAY("respawn-delay", (Class<?>)Integer.class), 
        SCOREBOARD_FAKE_TEAM_NAME("fake-scoreboard-team-name", (Class<?>)String.class), 
        SHOULD_SAVE("should-save", (Class<?>)Boolean.class), 
        SILENT("silent-sounds", (Class<?>)Boolean.class), 
        SNEAKING("citizens-sneaking", (Class<?>)Boolean.class), 
        SPAWN_NODAMAGE_TICKS("spawn-nodamage-ticks", (Class<?>)Integer.class), 
        SWIMMING("swim", (Class<?>)Boolean.class), 
        TARGETABLE("protected-target", (Class<?>)Boolean.class), 
        TRACKING_RANGE("tracking-distance", (Class<?>)Integer.class), 
        USE_MINECRAFT_AI("minecraft-ai", (Class<?>)Boolean.class), 
        USING_HELD_ITEM("using-held-item", (Class<?>)Boolean.class), 
        USING_OFFHAND_ITEM("using-offhand-item", (Class<?>)Boolean.class), 
        VILLAGER_BLOCK_TRADES("villager-trades", (Class<?>)Boolean.class), 
        WATER_SPEED_MODIFIER("water-speed-modifier", (Class<?>)Double.class);
        
        private final String key;
        private final TypeToken<?> type;
        
        private Metadata(final String key, final Class<?> type) {
            this(key, (TypeToken<?>)TypeToken.of((Class)type));
        }
        
        private Metadata(final String key, final TypeToken<?> type) {
            this.key = key;
            this.type = type;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public TypeToken<?> getType() {
            return this.type;
        }
        
        public static Metadata byKey(final String name) {
            for (final Metadata v : values()) {
                if (v.key.equals(name)) {
                    return v;
                }
            }
            return null;
        }
        
        public static Metadata byName(final String name) {
            try {
                return valueOf(name);
            }
            catch (final IllegalArgumentException iae) {
                return null;
            }
        }
    }
    
    public enum NPCUpdate
    {
        PACKET;
    }
}
