// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.util;

import org.bukkit.World;
import org.bukkit.entity.Wither;
import net.citizensnpcs.trait.versioned.SnifferTrait;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.EntityDim;
import net.citizensnpcs.trait.versioned.CamelTrait;
import org.bukkit.scoreboard.Team;
import net.citizensnpcs.npc.skin.SkinnableEntity;
import java.util.Collection;
import org.bukkit.entity.FishHook;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.entity.Tameable;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.Inventory;
import net.citizensnpcs.api.command.CommandManager;
import net.citizensnpcs.npc.ai.MCNavigationStrategy;
import org.bukkit.util.Vector;
import net.citizensnpcs.npc.ai.MCTargetStrategy;
import net.citizensnpcs.api.ai.NavigatorParameters;
import org.bukkit.command.BlockCommandSender;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.jnbt.CompoundTag;
import org.bukkit.inventory.ItemStack;
import com.mojang.authlib.GameProfileRepository;
import org.bukkit.Location;
import net.citizensnpcs.api.util.BoundingBox;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.block.Block;
import com.mojang.authlib.GameProfile;
import java.util.List;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.Entity;

public interface NMSBridge
{
    default void activate(final Entity entity) {
    }
    
    boolean addEntityToWorld(final Entity p0, final CreatureSpawnEvent.SpawnReason p1);
    
    void addOrRemoveFromPlayerList(final Entity p0, final boolean p1);
    
    void attack(final LivingEntity p0, final LivingEntity p1);
    
    void cancelMoveDestination(final Entity p0);
    
    default Iterable<Object> createBundlePacket(final List<Object> packets) {
        return packets;
    }
    
    EntityPacketTracker createPacketTracker(final Entity p0, final EntityPacketTracker.PacketAggregator p1);
    
    GameProfile fillProfileProperties(final GameProfile p0, final boolean p1) throws Throwable;
    
    BlockBreaker getBlockBreaker(final Entity p0, final Block p1, final BlockBreaker.BlockBreakerConfiguration p2);
    
    default Object getBossBar(final Entity entity) {
        throw new UnsupportedOperationException();
    }
    
    BoundingBox getBoundingBox(final Entity p0);
    
    BoundingBox getCollisionBox(final Block p0);
    
    Location getDestination(final Entity p0);
    
    GameProfileRepository getGameProfileRepository();
    
    float getHeadYaw(final Entity p0);
    
    double getHeight(final Entity p0);
    
    float getHorizontalMovement(final Entity p0);
    
    CompoundTag getNBT(final ItemStack p0);
    
    NPC getNPC(final Entity p0);
    
    EntityPacketTracker getPacketTracker(final Entity p0);
    
    List<Entity> getPassengers(final Entity p0);
    
    GameProfile getProfile(final Player p0);
    
    GameProfile getProfile(final SkullMeta p0);
    
    String getSound(final String p0) throws CommandException;
    
    Entity getSource(final BlockCommandSender p0);
    
    float getSpeedFor(final NPC p0);
    
    float getStepHeight(final Entity p0);
    
    MCTargetStrategy.TargetNavigator getTargetNavigator(final Entity p0, final Entity p1, final NavigatorParameters p2);
    
    MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity p0, final Iterable<Vector> p1, final NavigatorParameters p2);
    
    MCNavigationStrategy.MCNavigator getTargetNavigator(final Entity p0, final Location p1, final NavigatorParameters p2);
    
    Entity getVehicle(final Entity p0);
    
    float getVerticalMovement(final Entity p0);
    
    double getWidth(final Entity p0);
    
    float getYaw(final Entity p0);
    
    boolean isOnGround(final Entity p0);
    
    boolean isSolid(final Block p0);
    
    boolean isValid(final Entity p0);
    
    void load(final CommandManager p0);
    
    void look(final Entity p0, final Entity p1);
    
    void look(final Entity p0, final float p1, final float p2);
    
    void look(final Entity p0, final Location p1, final boolean p2, final boolean p3);
    
    void mount(final Entity p0, final Entity p1);
    
    default void onPlayerInfoAdd(final Player player, final Object source) {
    }
    
    InventoryView openAnvilInventory(final Player p0, final Inventory p1, final String p2);
    
    void openHorseScreen(final Tameable p0, final Player p1);
    
    void playAnimation(final PlayerAnimation p0, final Player p1, final int p2);
    
    Runnable playerTicker(final Player p0);
    
    void registerEntityClass(final Class<?> p0);
    
    void remove(final Entity p0);
    
    void removeFromServerPlayerList(final Player p0);
    
    void removeFromWorld(final Entity p0);
    
    void removeHookIfNecessary(final NPCRegistry p0, final FishHook p1);
    
    void replaceTrackerEntry(final Entity p0);
    
    void sendPositionUpdate(final Entity p0, final boolean p1, final Float p2, final Float p3, final Float p4);
    
    boolean sendTabListAdd(final Player p0, final Player p1);
    
    void sendTabListRemove(final Player p0, final Collection<? extends SkinnableEntity> p1);
    
    void sendTabListRemove(final Player p0, final Player p1);
    
    void sendTeamPacket(final Player p0, final Team p1, final int p2);
    
    default void setAggressive(final Entity entity, final boolean aggro) {
    }
    
    default void setAllayDancing(final Entity entity, final boolean dancing) {
        throw new UnsupportedOperationException();
    }
    
    void setBodyYaw(final Entity p0, final float p1);
    
    void setBoundingBox(final Entity p0, final BoundingBox p1);
    
    default void setCamelPose(final Entity entity, final CamelTrait.CamelPose pose) {
        throw new UnsupportedOperationException();
    }
    
    void setCustomName(final Entity p0, final Object p1, final String p2);
    
    void setDestination(final Entity p0, final double p1, final double p2, final double p3, final float p4);
    
    void setDimensions(final Entity p0, final EntityDim p1);
    
    void setEndermanAngry(final Enderman p0, final boolean p1);
    
    void setHeadYaw(final Entity p0, final float p1);
    
    void setKnockbackResistance(final LivingEntity p0, final double p1);
    
    void setLocationDirectly(final Entity p0, final Location p1);
    
    default void setLyingDown(final Entity cat, final boolean lying) {
        throw new UnsupportedOperationException();
    }
    
    void setNavigationTarget(final Entity p0, final Entity p1, final float p2);
    
    void setNoGravity(final Entity p0, final boolean p1);
    
    default void setPandaSitting(final Entity entity, final boolean sitting) {
        throw new UnsupportedOperationException();
    }
    
    default void setPeekShulker(final Entity entity, final int peek) {
        throw new UnsupportedOperationException();
    }
    
    default void setPiglinDancing(final Entity entity, final boolean dancing) {
        throw new UnsupportedOperationException();
    }
    
    void setPitch(final Entity p0, final float p1);
    
    default void setPolarBearRearing(final Entity entity, final boolean rearing) {
        throw new UnsupportedOperationException();
    }
    
    void setProfile(final SkullMeta p0, final GameProfile p1);
    
    void setShouldJump(final Entity p0);
    
    void setSitting(final Ocelot p0, final boolean p1);
    
    void setSitting(final Tameable p0, final boolean p1);
    
    void setSneaking(final Entity p0, final boolean p1);
    
    default void setSnifferState(final Entity entity, final SnifferTrait.SnifferState state) {
    }
    
    void setStepHeight(final Entity p0, final float p1);
    
    default void setTeamNameTagVisible(final Team team, final boolean visible) {
        team.setOption(Team.Option.NAME_TAG_VISIBILITY, visible ? Team.OptionStatus.ALWAYS : Team.OptionStatus.NEVER);
    }
    
    void setVerticalMovement(final Entity p0, final double p1);
    
    void setWitherCharged(final Wither p0, final boolean p1);
    
    boolean shouldJump(final Entity p0);
    
    void shutdown();
    
    void sleep(final Player p0, final boolean p1);
    
    void trySwim(final Entity p0);
    
    void trySwim(final Entity p0, final float p1);
    
    void updateInventoryTitle(final Player p0, final InventoryView p1, final String p2);
    
    void updateNavigationWorld(final Entity p0, final World p1);
    
    void updatePathfindingRange(final NPC p0, final float p1);
}
