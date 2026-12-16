// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.service;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import java.time.Duration;
import org.bukkit.entity.Entity;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.cwcode.tkach.boosters.data.BoosterData;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class PlayerDataService
{
    public long getBoosterTime(final Player player, final BoosterData booster) {
        return (long)NBT.getPersistentData((Entity)player, readableNBT -> Math.max(0L, (long)readableNBT.getOrDefault(getBoosterNbtKey(booster), (Object)0L) - System.currentTimeMillis()));
    }
    
    public void addBoosterTime(final Player player, final BoosterData booster, final Duration duration) {
        final long currentBoosterTime = this.getBoosterTime(player, booster);
        NBT.modifyPersistentData((Entity)player, readWriteNBT -> readWriteNBT.setLong(getBoosterNbtKey(booster), Long.valueOf(System.currentTimeMillis() + currentBoosterTime + duration.toMillis())));
    }
    
    private static String getBoosterNbtKey(final BoosterData booster) {
        return "booster_" + booster.getKey();
    }
}
