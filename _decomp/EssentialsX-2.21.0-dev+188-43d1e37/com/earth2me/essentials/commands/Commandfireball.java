// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.entity.WindCharge;
import org.bukkit.entity.Trident;
import org.bukkit.entity.LingeringPotion;
import org.bukkit.entity.SplashPotion;
import org.bukkit.entity.DragonFireball;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.entity.ThrownExpBottle;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.Egg;
import org.bukkit.entity.WitherSkull;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.LargeFireball;
import org.bukkit.entity.SmallFireball;
import org.bukkit.entity.Fireball;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.projectiles.ProjectileSource;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.FloatUtil;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import org.bukkit.entity.Projectile;
import java.util.Map;

public class Commandfireball extends EssentialsCommand
{
    public static final String FIREBALL_META_KEY = "ess_fireball_proj";
    private static final Map<String, Class<? extends Projectile>> types;
    
    public Commandfireball() {
        super("fireball");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final String type = (args.length > 0 && Commandfireball.types.containsKey(args[0])) ? args[0] : "fireball";
        double speed = 2.0;
        final boolean ride = args.length > 2 && args[2].equalsIgnoreCase("ride") && user.isAuthorized("essentials.fireball.ride");
        if (args.length > 1) {
            try {
                speed = FloatUtil.parseDouble(args[1]);
                speed = Double.max(0.0, Double.min(speed, this.ess.getSettings().getMaxProjectileSpeed()));
            }
            catch (final Exception ex) {}
        }
        if (!user.isAuthorized("essentials.fireball." + type)) {
            throw new TranslatableException("noPerm", new Object[] { "essentials.fireball." + type });
        }
        final Vector direction = user.getBase().getEyeLocation().getDirection().multiply(speed);
        final Projectile projectile = (Projectile)user.getWorld().spawn(user.getBase().getEyeLocation().add(direction.getX(), direction.getY(), direction.getZ()), (Class)Commandfireball.types.get(type));
        projectile.setShooter((ProjectileSource)user.getBase());
        projectile.setVelocity(direction);
        projectile.setMetadata("ess_fireball_proj", (MetadataValue)new FixedMetadataValue((Plugin)this.ess, (Object)true));
        if (ride) {
            projectile.addPassenger((Entity)user.getBase());
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Commandfireball.types.keySet().stream().filter(type -> user.isAuthorized("essentials.fireball." + type)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        if (args.length == 2) {
            return Lists.newArrayList((Object[])new String[] { "1", "2", "3", "4", "5" });
        }
        return Collections.emptyList();
    }
    
    static {
        final ImmutableMap.Builder<String, Class<? extends Projectile>> builder = (ImmutableMap.Builder<String, Class<? extends Projectile>>)ImmutableMap.builder().put((Object)"fireball", (Object)Fireball.class).put((Object)"small", (Object)SmallFireball.class).put((Object)"large", (Object)LargeFireball.class).put((Object)"arrow", (Object)Arrow.class).put((Object)"skull", (Object)WitherSkull.class).put((Object)"egg", (Object)Egg.class).put((Object)"snowball", (Object)Snowball.class).put((Object)"expbottle", (Object)ThrownExpBottle.class);
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_9_R01)) {
            builder.put((Object)"dragon", (Object)DragonFireball.class).put((Object)"splashpotion", (Object)SplashPotion.class).put((Object)"lingeringpotion", (Object)LingeringPotion.class);
        }
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_13_0_R01)) {
            builder.put((Object)"trident", (Object)Trident.class);
        }
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_21_R01)) {
            builder.put((Object)"windcharge", (Object)WindCharge.class);
        }
        types = (Map)builder.build();
    }
}
