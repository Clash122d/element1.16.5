// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import org.bukkit.Location;
import net.ess3.provider.SpawnerBlockProvider;
import org.bukkit.block.CreatureSpawner;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.utils.NumberUtil;
import java.util.Locale;
import net.ess3.api.TranslatableException;
import org.bukkit.entity.LivingEntity;
import com.earth2me.essentials.utils.LocationUtil;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.Mob;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import org.bukkit.Material;

public class Commandspawner extends EssentialsCommand
{
    private static final Material MOB_SPAWNER;
    
    public Commandspawner() {
        super("spawner");
    }
    
    @Override
    protected void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 1 || args[0].length() < 2) {
            throw new NotEnoughArgumentsException(user.playerTl("mobsAvailable", StringUtil.joinList(Mob.getMobList())));
        }
        final Location target = LocationUtil.getTarget((LivingEntity)user.getBase());
        if (target.getBlock().getType() != Commandspawner.MOB_SPAWNER) {
            throw new TranslatableException("mobSpawnTarget", new Object[0]);
        }
        final String name = args[0];
        int delay = 0;
        final Mob mob = Mob.fromName(name);
        if (mob == null) {
            throw new TranslatableException("invalidMob", new Object[0]);
        }
        if (this.ess.getSettings().getProtectPreventSpawn(mob.getType().toString().toLowerCase(Locale.ENGLISH))) {
            throw new TranslatableException("disabledToSpawnMob", new Object[0]);
        }
        if (!user.isAuthorized("essentials.spawner." + mob.name.toLowerCase(Locale.ENGLISH))) {
            throw new TranslatableException("noPermToSpawnMob", new Object[0]);
        }
        if (args.length > 1 && NumberUtil.isInt(args[1]) && user.isAuthorized("essentials.spawner.delay")) {
            delay = Integer.parseInt(args[1]);
        }
        final Trade charge = new Trade("spawner-" + mob.name.toLowerCase(Locale.ENGLISH), this.ess);
        charge.isAffordableFor(user);
        try {
            final CreatureSpawner spawner = (CreatureSpawner)target.getBlock().getState();
            spawner.setSpawnedType(mob.getType());
            if (delay > 0) {
                final SpawnerBlockProvider spawnerBlockProvider = this.ess.provider(SpawnerBlockProvider.class);
                spawnerBlockProvider.setMinSpawnDelay(spawner, 1);
                spawnerBlockProvider.setMaxSpawnDelay(spawner, Integer.MAX_VALUE);
                spawnerBlockProvider.setMinSpawnDelay(spawner, delay);
                spawnerBlockProvider.setMaxSpawnDelay(spawner, delay);
            }
            spawner.setDelay(delay);
            spawner.update();
        }
        catch (final Throwable ex) {
            throw new TranslatableException(ex, "mobSpawnError", new Object[0]);
        }
        charge.charge(user);
        user.sendTl("setSpawner", mob.name);
    }
    
    static {
        MOB_SPAWNER = EnumUtil.getMaterial("SPAWNER", "MOB_SPAWNER");
    }
}
