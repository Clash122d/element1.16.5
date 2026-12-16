// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color.NoteColor;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color.ParticleColor;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.texture.ItemTexture;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color.RegularColor;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.SculkChargeData;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ShriekData;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.VibrationData;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color.DustData;
import org.bukkit.Location;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.texture.BlockTexture;
import org.bukkit.Material;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ParticleData;

public final class ParticlePacket
{
    private final ParticleEffect particle;
    private final float offsetX;
    private final float offsetY;
    private final float offsetZ;
    private final float speed;
    private final int amount;
    private final ParticleData particleData;
    
    public ParticlePacket(final ParticleEffect particle, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount, final ParticleData particleData) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
        this.speed = speed;
        this.amount = amount;
        if (ReflectionUtils.MINECRAFT_VERSION > 17.0) {
            if (particle == ParticleEffect.BARRIER) {
                this.particle = ParticleEffect.BLOCK_MARKER;
                (this.particleData = new BlockTexture(Material.BARRIER)).setEffect(ParticleEffect.BLOCK_MARKER);
                return;
            }
            if (particle == ParticleEffect.LIGHT) {
                this.particle = ParticleEffect.BLOCK_MARKER;
                (this.particleData = new BlockTexture(Material.LIGHT)).setEffect(ParticleEffect.BLOCK_MARKER);
                return;
            }
        }
        this.particle = particle;
        this.particleData = particleData;
    }
    
    public ParticlePacket(final ParticleEffect particle, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount) {
        this(particle, offsetX, offsetY, offsetZ, speed, amount, null);
    }
    
    public ParticleEffect getParticle() {
        return this.particle;
    }
    
    public float getOffsetX() {
        return this.offsetX;
    }
    
    public float getOffsetY() {
        return this.offsetY;
    }
    
    public float getOffsetZ() {
        return this.offsetZ;
    }
    
    public float getSpeed() {
        return this.speed;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public ParticleData getParticleData() {
        return this.particleData;
    }
    
    public Object createPacket(final Location location) {
        try {
            final ParticleEffect effect = this.getParticle();
            final ParticleData data = this.getParticleData();
            final double version = ReflectionUtils.MINECRAFT_VERSION;
            if (effect == null || effect.getFieldName().equals("NONE")) {
                return null;
            }
            if (data != null) {
                if (data.getEffect() != effect) {
                    return null;
                }
                final Object nmsData = data.toNMSData();
                if (nmsData == null) {
                    return null;
                }
                if ((data instanceof DustData && version >= 13.0) || (data instanceof VibrationData && version >= 17.0) || (data instanceof ShriekData && version >= 19.0) || (data instanceof SculkChargeData && version >= 19.0) || (data instanceof RegularColor && version >= 17.0 && effect.hasProperty(PropertyType.DUST))) {
                    return this.createGenericParticlePacket(location, nmsData);
                }
                if ((data instanceof BlockTexture && effect.hasProperty(PropertyType.REQUIRES_BLOCK)) || (data instanceof ItemTexture && effect.hasProperty(PropertyType.REQUIRES_ITEM))) {
                    return this.createTexturedParticlePacket(location, nmsData);
                }
                if (data instanceof ParticleColor && effect.hasProperty(PropertyType.COLORABLE)) {
                    return this.createColoredParticlePacket(location, nmsData);
                }
                return null;
            }
            else if (!effect.hasProperty(PropertyType.REQUIRES_BLOCK) && !effect.hasProperty(PropertyType.REQUIRES_ITEM)) {
                return this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]);
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    private Object createGenericParticlePacket(final Location location, final Object param) {
        return this.createPacket(param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]);
    }
    
    private Object createTexturedParticlePacket(final Location location, final Object param) {
        final ParticleEffect effect = this.getParticle();
        final double version = ReflectionUtils.MINECRAFT_VERSION;
        return this.createPacket((version < 13.0) ? effect.getNMSObject() : param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), (version < 13.0) ? ((int[])param) : new int[0]);
    }
    
    private Object createColoredParticlePacket(final Location location, final Object param) {
        final ParticleEffect effect = this.getParticle();
        final ParticleData data = this.getParticleData();
        if (data instanceof NoteColor && effect.equals(ParticleEffect.NOTE)) {
            return this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), ((NoteColor)data).getRed(), 0.0f, 0.0f, this.getSpeed(), this.getAmount(), new int[0]);
        }
        if (!(data instanceof RegularColor)) {
            return null;
        }
        final RegularColor color = (RegularColor)data;
        if (ReflectionUtils.MINECRAFT_VERSION < 13.0 || !effect.equals(ParticleEffect.REDSTONE)) {
            return this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), (effect.equals(ParticleEffect.REDSTONE) && color.getRed() == 0.0f) ? Float.MIN_NORMAL : color.getRed(), color.getGreen(), color.getBlue(), 1.0f, 0, new int[0]);
        }
        return this.createPacket(param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]);
    }
    
    private Object createPacket(final Object param, final float locationX, final float locationY, final float locationZ, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int amount, final int[] data) {
        final Constructor packetConstructor = ParticleConstants.PACKET_PLAY_OUT_WORLD_PARTICLES_CONSTRUCTOR;
        try {
            if (ReflectionUtils.MINECRAFT_VERSION < 13.0) {
                return packetConstructor.newInstance(param, true, locationX, locationY, locationZ, offsetX, offsetY, offsetZ, speed, amount, data);
            }
            if (ReflectionUtils.MINECRAFT_VERSION < 15.0) {
                return packetConstructor.newInstance(param, true, locationX, locationY, locationZ, offsetX, offsetY, offsetZ, speed, amount);
            }
            return packetConstructor.newInstance(param, true, locationX, locationY, locationZ, offsetX, offsetY, offsetZ, speed, amount);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
