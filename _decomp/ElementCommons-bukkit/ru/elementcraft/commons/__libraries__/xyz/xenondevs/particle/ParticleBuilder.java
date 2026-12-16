// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle;

import org.bukkit.Bukkit;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.Arrays;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ReflectionUtils;
import java.util.Objects;
import org.bukkit.World;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.color.RegularColor;
import java.awt.Color;
import org.bukkit.util.Vector;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.data.ParticleData;
import org.bukkit.Location;

public class ParticleBuilder
{
    private final ParticleEffect particle;
    private Location location;
    private float offsetX;
    private float offsetY;
    private float offsetZ;
    private float speed;
    private int amount;
    private ParticleData particleData;
    
    public ParticleBuilder(final ParticleEffect particle, final Location location) {
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.offsetZ = 0.0f;
        this.speed = 1.0f;
        this.amount = 0;
        this.particleData = null;
        this.particle = particle;
        this.location = location;
    }
    
    public ParticleBuilder(final ParticleEffect particle) {
        this.offsetX = 0.0f;
        this.offsetY = 0.0f;
        this.offsetZ = 0.0f;
        this.speed = 1.0f;
        this.amount = 0;
        this.particleData = null;
        this.particle = particle;
        this.location = null;
    }
    
    public ParticleEffect getParticle() {
        return this.particle;
    }
    
    public ParticleBuilder setLocation(final Location location) {
        this.location = location;
        return this;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public ParticleBuilder setOffsetX(final float offsetX) {
        this.offsetX = offsetX;
        return this;
    }
    
    public float getOffsetX() {
        return this.offsetX;
    }
    
    public ParticleBuilder setOffsetY(final float offsetY) {
        this.offsetY = offsetY;
        return this;
    }
    
    public ParticleBuilder setOffset(final float offsetX, final float offsetY, final float offsetZ) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
        return this;
    }
    
    public float getOffsetY() {
        return this.offsetY;
    }
    
    public ParticleBuilder setOffset(final Vector offset) {
        this.offsetX = (float)offset.getX();
        this.offsetY = (float)offset.getY();
        this.offsetZ = (float)offset.getZ();
        return this;
    }
    
    public ParticleBuilder setOffsetZ(final float offsetZ) {
        this.offsetZ = offsetZ;
        return this;
    }
    
    public float getOffsetZ() {
        return this.offsetZ;
    }
    
    public ParticleBuilder setSpeed(final float speed) {
        this.speed = speed;
        return this;
    }
    
    public float getSpeed() {
        return this.speed;
    }
    
    public ParticleBuilder setAmount(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public ParticleBuilder setParticleData(final ParticleData particleData) {
        this.particleData = particleData;
        return this;
    }
    
    public ParticleData getParticleData() {
        return this.particleData;
    }
    
    public ParticleBuilder setColor(final Color color) {
        if (this.particle.hasProperty(PropertyType.COLORABLE)) {
            this.particleData = new RegularColor(color);
        }
        return this;
    }
    
    public Object toPacket() {
        if (this.location == null) {
            throw new IllegalStateException("Missing location of particle.");
        }
        if (this.particleData != null) {
            this.particleData.setEffect(this.particle);
        }
        final ParticlePacket packet = new ParticlePacket(this.particle, this.offsetX, this.offsetY, this.offsetZ, this.speed, this.amount, this.particleData);
        return packet.createPacket(this.location);
    }
    
    public void display() {
        final Object packet = this.toPacket();
        Objects.requireNonNull(this.location.getWorld()).getPlayers().forEach(p -> ReflectionUtils.sendPacket(p, packet));
    }
    
    public void display(final Player... players) {
        this.display(Arrays.asList(players));
    }
    
    public void display(final Predicate<Player> filter) {
        final Object packet = this.toPacket();
        Bukkit.getOnlinePlayers().stream().filter(p -> filter.test(p) && p.getWorld().equals(this.location.getWorld())).forEach(p -> ReflectionUtils.sendPacket(p, packet));
    }
    
    public void display(final Collection<? extends Player> players) {
        final Object packet = this.toPacket();
        players.stream().filter(p -> p.getWorld().equals(this.location.getWorld())).forEach(p -> ReflectionUtils.sendPacket(p, packet));
    }
}
