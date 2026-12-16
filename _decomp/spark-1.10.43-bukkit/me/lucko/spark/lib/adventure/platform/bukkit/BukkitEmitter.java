// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.platform.bukkit;

import org.bukkit.entity.Entity;
import me.lucko.spark.lib.adventure.sound.Sound;

final class BukkitEmitter implements Sound.Emitter
{
    final Entity entity;
    
    BukkitEmitter(final Entity entity) {
        this.entity = entity;
    }
}
