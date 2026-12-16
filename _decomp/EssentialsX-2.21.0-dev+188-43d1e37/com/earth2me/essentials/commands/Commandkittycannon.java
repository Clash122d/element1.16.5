// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import org.bukkit.Location;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Tameable;
import com.earth2me.essentials.utils.RegistryUtil;
import com.earth2me.essentials.Mob;
import org.bukkit.entity.Ocelot;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import java.util.Random;

public class Commandkittycannon extends EssentialsCommand
{
    private static final Random random;
    
    public Commandkittycannon() {
        super("kittycannon");
    }
    
    private static Ocelot spawnOcelot(final Server server, final User user) throws Mob.MobException {
        final Ocelot ocelot = (Ocelot)Mob.OCELOT.spawn(user.getWorld(), server, user.getBase().getEyeLocation());
        final Object[] values = RegistryUtil.values(Ocelot.Type.class);
        final int i = Commandkittycannon.random.nextInt(values.length);
        ocelot.setCatType((Ocelot.Type)values[i]);
        ((Tameable)ocelot).setTamed(true);
        ocelot.setBaby();
        ocelot.setVelocity(user.getBase().getEyeLocation().getDirection().multiply(2));
        return ocelot;
    }
    
    private static Entity spawnCat(final Server server, final User user) throws Mob.MobException {
        final Cat cat = (Cat)Mob.CAT.spawn(user.getWorld(), server, user.getBase().getEyeLocation());
        final Object[] values = RegistryUtil.values(Cat.Type.class);
        final int i = Commandkittycannon.random.nextInt(values.length);
        cat.setCatType((Cat.Type)values[i]);
        cat.setTamed(true);
        cat.setBaby();
        cat.setVelocity(user.getBase().getEyeLocation().getDirection().multiply(2));
        return (Entity)cat;
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final Entity ocelot = (Entity)((Mob.CAT.getType() == null) ? spawnOcelot(server, user) : spawnCat(server, user));
        this.ess.scheduleSyncDelayedTask(() -> {
            final Location loc = ocelot.getLocation();
            ocelot.remove();
            loc.getWorld().createExplosion(loc, 0.0f);
        }, 20L);
    }
    
    static {
        random = new Random();
    }
}
