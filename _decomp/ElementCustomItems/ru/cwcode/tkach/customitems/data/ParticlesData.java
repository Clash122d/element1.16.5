// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data;

import lombok.Generated;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.utils.ParticleUtils;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Color;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import org.bukkit.plugin.java.JavaPlugin;

public class ParticlesData
{
    private static JavaPlugin plugin;
    ParticleEffect particle;
    Color color;
    int amount;
    double dX;
    double dY;
    double dZ;
    double range;
    double density;
    double viewDistance;
    
    public ParticlesData() {
        this.particle = ParticleEffect.REDSTONE;
        this.color = Color.RED;
        this.amount = 0;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.range = 5.0;
        this.density = 0.25;
        this.viewDistance = 50.0;
    }
    
    public void playParticleWave(final Location center) {
        final Location location = center.clone().add(this.dX, this.dY, this.dZ);
        final Collection<Player> particleViewers = location.getNearbyPlayers(this.getViewDistance());
        for (double r = 0.0; r < this.range; r += this.getDensity()) {
            final double radius = r;
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)ParticlesData.plugin, () -> {
                final ParticleBuilder builder = new ParticleBuilder(this.getParticle()).setAmount(this.getAmount()).setColor(new java.awt.Color(this.getColor().getRed(), this.getColor().getGreen(), this.getColor().getBlue()));
                final List<Object> packets = new ArrayList<Object>();
                final double circumference = 6.283185307179586 * radius;
                final int particleCount = (int)Math.floor(circumference / this.getDensity());
                for (double deg = 0.0; deg < 360.0; deg += 360.0 / particleCount) {
                    final double radians = Math.toRadians(deg);
                    builder.setLocation(location.clone().add(Math.sin(radians) * radius, 0.0, Math.cos(radians) * radius));
                    packets.add(builder.toPacket());
                }
                ParticleUtils.sendBulk((Collection)packets, particleViewers);
                return;
            }, (long)(int)r);
        }
    }
    
    @Generated
    public ParticleEffect getParticle() {
        return this.particle;
    }
    
    @Generated
    public Color getColor() {
        return this.color;
    }
    
    @Generated
    public int getAmount() {
        return this.amount;
    }
    
    @Generated
    public double getDX() {
        return this.dX;
    }
    
    @Generated
    public double getDY() {
        return this.dY;
    }
    
    @Generated
    public double getDZ() {
        return this.dZ;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getDensity() {
        return this.density;
    }
    
    @Generated
    public double getViewDistance() {
        return this.viewDistance;
    }
}
