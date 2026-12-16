// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit;

import org.bukkit.entity.Entity;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;

final class BukkitEmitter implements Sound.Emitter
{
    final Entity entity;
    
    BukkitEmitter(final Entity entity) {
        this.entity = entity;
    }
}
