// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementjmx;

import java.util.function.ToIntFunction;
import org.bukkit.World;
import org.bukkit.Bukkit;

public class Entities implements EntitiesMBean
{
    @Override
    public int getEntities() {
        return Bukkit.getWorlds().stream().mapToInt(World::getEntityCount).sum();
    }
}
