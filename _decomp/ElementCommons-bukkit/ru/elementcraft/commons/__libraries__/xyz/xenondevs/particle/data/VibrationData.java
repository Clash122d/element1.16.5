// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data;

import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleConstants;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import java.util.Objects;
import org.bukkit.entity.Entity;
import org.bukkit.Location;

public final class VibrationData extends ParticleData
{
    private final Location start;
    private final Location blockDestination;
    private final Entity entitydestination;
    private final int ticks;
    
    public VibrationData(final Location start, final Location destination, final int ticks) {
        this.start = Objects.requireNonNull(start);
        this.blockDestination = Objects.requireNonNull(destination);
        this.entitydestination = null;
        this.ticks = ticks;
    }
    
    public VibrationData(final Location destination, final int ticks) {
        this.start = null;
        this.blockDestination = Objects.requireNonNull(destination);
        this.entitydestination = null;
        this.ticks = ticks;
    }
    
    public VibrationData(final Location start, final Entity destination, final int ticks) {
        this.start = Objects.requireNonNull(start);
        this.entitydestination = Objects.requireNonNull(destination);
        this.blockDestination = null;
        this.ticks = ticks;
    }
    
    public VibrationData(final Entity destination, final int ticks) {
        this.start = null;
        this.entitydestination = Objects.requireNonNull(destination);
        this.blockDestination = null;
        this.ticks = ticks;
    }
    
    public Location getStart() {
        return this.start;
    }
    
    public Location getBlockDestination() {
        return this.blockDestination;
    }
    
    public Entity getEntityDestination() {
        return this.entitydestination;
    }
    
    public int getTicks() {
        return this.ticks;
    }
    
    @Override
    public Object toNMSData() {
        if (ReflectionUtils.MINECRAFT_VERSION < 17.0 || this.getEffect() != ParticleEffect.VIBRATION) {
            return null;
        }
        final boolean isBlockDest = this.blockDestination != null;
        final Object start = ReflectionUtils.createBlockPosition(this.getStart());
        try {
            if (ReflectionUtils.MINECRAFT_VERSION < 19.0) {
                Object source;
                if (isBlockDest) {
                    final Object dest = ReflectionUtils.createBlockPosition(this.getBlockDestination());
                    source = ParticleConstants.BLOCK_POSITION_SOURCE_CONSTRUCTOR.newInstance(dest);
                }
                else {
                    source = ParticleConstants.ENTITY_POSITION_SOURCE_CONSTRUCTOR.newInstance(this.getEntityDestination().getEntityId());
                }
                final Object path = ParticleConstants.VIBRATION_PATH_CONSTRUCTOR.newInstance(start, source, this.getTicks());
                return ParticleConstants.PARTICLE_PARAM_VIBRATION_CONSTRUCTOR.newInstance(path);
            }
            Object source;
            if (isBlockDest) {
                final Object dest = ReflectionUtils.createBlockPosition(this.getBlockDestination());
                source = ParticleConstants.BLOCK_POSITION_SOURCE_CONSTRUCTOR.newInstance(dest);
            }
            else {
                source = ParticleConstants.ENTITY_POSITION_SOURCE_CONSTRUCTOR.newInstance(ReflectionUtils.getEntityHandle(this.getEntityDestination()), 0.0f);
            }
            return ParticleConstants.PARTICLE_PARAM_VIBRATION_CONSTRUCTOR.newInstance(source, this.getTicks());
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
