// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.World;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.GameMode;
import net.citizensnpcs.api.CitizensAPI;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.entity.EntityType;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import net.citizensnpcs.util.Util;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.NPCLookCloseChangeTargetEvent;
import com.google.common.collect.Sets;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import com.google.common.collect.Maps;
import net.citizensnpcs.Settings;
import org.bukkit.Location;
import java.util.UUID;
import java.util.Map;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("lookclose")
public class LookClose extends Trait implements Toggleable
{
    @Persist("disablewhilenavigating")
    private boolean disableWhileNavigating;
    @Persist("enabled")
    private boolean enabled;
    @Persist
    private boolean enableRandomLook;
    @Persist("headonly")
    private boolean headOnly;
    @Persist("linkedbody")
    private boolean linkedBody;
    private Player lookingAt;
    @Persist("perplayer")
    private boolean perPlayer;
    @Persist
    private int randomLookDelay;
    @Persist
    private float[] randomPitchRange;
    @Persist
    private boolean randomSwitchTargets;
    @Persist
    private float[] randomYawRange;
    private double range;
    @Persist("realisticlooking")
    private boolean realisticLooking;
    private final Map<UUID, RotationTrait.PacketRotationSession> sessions;
    private int t;
    @Persist("targetnpcs")
    private boolean targetNPCs;
    private static final Location CACHE_LOCATION;
    private static final Location NPC_LOCATION;
    private static final Location PLAYER_LOCATION;
    
    public LookClose() {
        super("lookclose");
        this.disableWhileNavigating = Settings.Setting.DISABLE_LOOKCLOSE_WHILE_NAVIGATING.asBoolean();
        this.enabled = Settings.Setting.DEFAULT_LOOK_CLOSE.asBoolean();
        this.enableRandomLook = Settings.Setting.DEFAULT_RANDOM_LOOK_CLOSE.asBoolean();
        this.randomLookDelay = Settings.Setting.DEFAULT_RANDOM_LOOK_DELAY.asTicks();
        this.randomPitchRange = new float[] { 0.0f, 0.0f };
        this.randomYawRange = new float[] { 0.0f, 360.0f };
        this.range = Settings.Setting.DEFAULT_LOOK_CLOSE_RANGE.asDouble();
        this.realisticLooking = Settings.Setting.DEFAULT_REALISTIC_LOOKING.asBoolean();
        this.sessions = Maps.newHashMapWithExpectedSize(4);
    }
    
    private boolean canSee(final Player player) {
        return player != null && player.isValid() && (!this.realisticLooking || !(this.npc.getEntity() instanceof LivingEntity) || ((LivingEntity)this.npc.getEntity()).hasLineOfSight((Entity)player));
    }
    
    public boolean canSeeTarget() {
        return this.canSee(this.lookingAt);
    }
    
    public boolean disableWhileNavigating() {
        return this.disableWhileNavigating;
    }
    
    public void findNewTarget() {
        if (this.perPlayer) {
            this.lookingAt = null;
            final RotationTrait rotationTrait = this.npc.getOrAddTrait(RotationTrait.class);
            final Set<UUID> seen = Sets.newHashSet();
            for (final Player player : this.getNearbyPlayers()) {
                RotationTrait.PacketRotationSession session = this.sessions.get(player.getUniqueId());
                if (session == null) {
                    this.sessions.put(player.getUniqueId(), session = rotationTrait.createPacketSession(rotationTrait.getGlobalParameters().clone().linkedBody(this.linkedBody).headOnly(this.headOnly).uuidFilter(player.getUniqueId()).persist(true)));
                }
                session.getSession().rotateToFace((Entity)player);
                seen.add(player.getUniqueId());
            }
            final Iterator<Map.Entry<UUID, RotationTrait.PacketRotationSession>> iterator = this.sessions.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<UUID, RotationTrait.PacketRotationSession> entry = iterator.next();
                if (!seen.contains(entry.getKey())) {
                    entry.getValue().end();
                    iterator.remove();
                }
            }
            return;
        }
        if (this.sessions.size() > 0) {
            for (final RotationTrait.PacketRotationSession session2 : this.sessions.values()) {
                session2.end();
            }
            this.sessions.clear();
        }
        if (this.lookingAt != null && !this.isValid(this.lookingAt)) {
            final NPCLookCloseChangeTargetEvent event = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.getNewTarget() != null && this.isValid(event.getNewTarget())) {
                this.lookingAt = event.getNewTarget();
            }
            else {
                this.lookingAt = null;
            }
        }
        final Player old = this.lookingAt;
        if (this.lookingAt != null) {
            if (this.randomSwitchTargets && this.t <= 0) {
                final List<Player> options = this.getNearbyPlayers();
                if (options.size() > 0) {
                    this.lookingAt = options.get(Util.getFastRandom().nextInt(options.size()));
                    this.t = this.randomLookDelay;
                }
            }
        }
        else {
            double min = this.range;
            for (final Player player2 : this.getNearbyPlayers()) {
                final double dist = player2.getLocation(LookClose.CACHE_LOCATION).distance(LookClose.NPC_LOCATION);
                if (dist > min) {
                    continue;
                }
                min = dist;
                this.lookingAt = player2;
            }
        }
        if (old != this.lookingAt) {
            final NPCLookCloseChangeTargetEvent event2 = new NPCLookCloseChangeTargetEvent(this.npc, old, this.lookingAt);
            Bukkit.getPluginManager().callEvent((Event)event2);
            if (this.lookingAt != event2.getNewTarget() && event2.getNewTarget() != null && !this.isValid(event2.getNewTarget())) {
                return;
            }
            this.lookingAt = event2.getNewTarget();
        }
    }
    
    private List<Player> getNearbyPlayers() {
        final List<Player> options = Lists.newArrayList();
        final Iterable<Player> nearby = (Iterable<Player>)(this.targetNPCs ? this.npc.getEntity().getNearbyEntities(this.range, this.range, this.range).stream().filter(e -> e.getType() == EntityType.PLAYER && e.getWorld() == LookClose.NPC_LOCATION.getWorld()).map(e -> (Player)e).collect(Collectors.toList()) : CitizensAPI.getLocationLookup().getNearbyPlayers(LookClose.NPC_LOCATION, this.range));
        for (final Player player : nearby) {
            if (player != this.lookingAt) {
                if (!this.targetNPCs && CitizensAPI.getNPCRegistry().getNPC((Entity)player) != null) {
                    continue;
                }
                if (player.getLocation().getWorld() != LookClose.NPC_LOCATION.getWorld()) {
                    continue;
                }
                if (this.isInvisible(player)) {
                    continue;
                }
                options.add(player);
            }
        }
        return options;
    }
    
    public int getRandomLookDelay() {
        return this.randomLookDelay;
    }
    
    public float[] getRandomLookPitchRange() {
        return this.randomPitchRange;
    }
    
    public float[] getRandomLookYawRange() {
        return this.randomYawRange;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public Player getTarget() {
        return this.lookingAt;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean isHeadOnly() {
        return this.headOnly;
    }
    
    private boolean isInvisible(final Player player) {
        return player.getGameMode() == GameMode.SPECTATOR || player.hasPotionEffect(PotionEffectType.INVISIBILITY) || this.isPluginVanished(player) || !this.canSee(player);
    }
    
    private boolean isPluginVanished(final Player player) {
        for (final MetadataValue meta : player.getMetadata("vanished")) {
            if (meta.asBoolean()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isRandomLook() {
        return this.enableRandomLook;
    }
    
    private boolean isValid(final Player entity) {
        return entity.isOnline() && entity.isValid() && entity.getWorld() == this.npc.getEntity().getWorld() && entity.getLocation(LookClose.PLAYER_LOCATION).distanceSquared(LookClose.NPC_LOCATION) < this.range * this.range && !this.isInvisible(entity);
    }
    
    @Override
    public void load(final DataKey key) {
        this.range = key.getDouble("range");
    }
    
    public void lookClose(final boolean lookClose) {
        this.enabled = lookClose;
    }
    
    @Override
    public void onDespawn() {
        final NPCLookCloseChangeTargetEvent event = new NPCLookCloseChangeTargetEvent(this.npc, this.lookingAt, null);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.getNewTarget() != null && this.isValid(event.getNewTarget())) {
            this.lookingAt = event.getNewTarget();
        }
        else {
            this.lookingAt = null;
        }
    }
    
    private void randomLook() {
        final float pitch = isEqual(this.randomPitchRange) ? this.randomPitchRange[0] : Util.getFastRandom().doubles(this.randomPitchRange[0], this.randomPitchRange[1]).iterator().next().floatValue();
        final float yaw = isEqual(this.randomYawRange) ? this.randomYawRange[0] : Util.getFastRandom().doubles(this.randomYawRange[0], this.randomYawRange[1]).iterator().next().floatValue();
        this.npc.getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToHave(yaw, pitch);
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned()) {
            this.lookingAt = null;
            return;
        }
        if (this.enableRandomLook && !this.npc.getNavigator().isNavigating() && this.lookingAt == null && this.t <= 0) {
            this.randomLook();
            this.t = this.randomLookDelay;
        }
        --this.t;
        if (!this.enabled) {
            this.lookingAt = null;
            return;
        }
        if (this.npc.getNavigator().isNavigating() && this.disableWhileNavigating()) {
            this.lookingAt = null;
            return;
        }
        this.npc.getEntity().getLocation(LookClose.NPC_LOCATION);
        this.findNewTarget();
        if (this.npc.getNavigator().isNavigating()) {
            this.npc.getNavigator().setPaused(this.lookingAt != null);
        }
        if (this.lookingAt == null) {
            return;
        }
        final RotationTrait rot = this.npc.getOrAddTrait(RotationTrait.class);
        rot.getGlobalParameters().headOnly(this.headOnly);
        rot.getGlobalParameters().linkedBody(this.linkedBody);
        rot.getPhysicalSession().rotateToFace((Entity)this.lookingAt);
        if (this.npc.getEntity().getType().name().equals("SHULKER")) {
            final boolean wasSilent = this.npc.getEntity().isSilent();
            this.npc.getEntity().setSilent(true);
            NMS.setPeekShulker(this.npc.getEntity(), 100 - 4 * (int)Math.floor(this.npc.getStoredLocation().distanceSquared(this.lookingAt.getLocation(LookClose.PLAYER_LOCATION))));
            this.npc.getEntity().setSilent(wasSilent);
        }
    }
    
    @Override
    public void save(final DataKey key) {
        key.setDouble("range", this.range);
    }
    
    public void setDisableWhileNavigating(final boolean set) {
        this.disableWhileNavigating = set;
    }
    
    public void setHeadOnly(final boolean headOnly) {
        this.headOnly = headOnly;
    }
    
    public void setLinkedBody(final boolean linkedBody) {
        this.linkedBody = linkedBody;
    }
    
    public void setPerPlayer(final boolean perPlayer) {
        this.perPlayer = perPlayer;
    }
    
    public void setRandomLook(final boolean enableRandomLook) {
        this.enableRandomLook = enableRandomLook;
    }
    
    public void setRandomLookDelay(final int delay) {
        this.randomLookDelay = delay;
    }
    
    public void setRandomLookPitchRange(final float min, final float max) {
        this.randomPitchRange = new float[] { min, max };
    }
    
    public void setRandomLookYawRange(final float min, final float max) {
        this.randomYawRange = new float[] { min, max };
    }
    
    public void setRandomlySwitchTargets(final boolean randomSwitchTargets) {
        this.randomSwitchTargets = randomSwitchTargets;
    }
    
    public void setRange(final double d) {
        this.range = d;
    }
    
    public void setRealisticLooking(final boolean realistic) {
        this.realisticLooking = realistic;
    }
    
    public void setTargetNPCs(final boolean target) {
        this.targetNPCs = target;
    }
    
    public boolean targetNPCs() {
        return this.targetNPCs;
    }
    
    @Override
    public boolean toggle() {
        return this.enabled = !this.enabled;
    }
    
    @Override
    public String toString() {
        return "LookClose{" + this.enabled + "}";
    }
    
    public boolean useRealisticLooking() {
        return this.realisticLooking;
    }
    
    private static boolean isEqual(final float[] array) {
        return Math.abs(array[0] - array[1]) < 0.001;
    }
    
    static {
        CACHE_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        NPC_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
        PLAYER_LOCATION = new Location((World)null, 0.0, 0.0, 0.0);
    }
}
