// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit;

import org.bukkit.entity.Entity;
import com.extendedclip.deluxemenus.libs.adventure.adventure.sound.Sound;

final class BukkitEmitter implements Sound.Emitter
{
    final Entity entity;
    
    BukkitEmitter(final Entity entity) {
        this.entity = entity;
    }
}
