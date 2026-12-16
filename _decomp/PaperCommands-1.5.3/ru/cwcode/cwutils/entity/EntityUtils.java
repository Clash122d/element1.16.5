// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.entity;

import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.LivingEntity;

public class EntityUtils
{
    public static Component getCustomName(@Nullable final LivingEntity entity, final Component defaultName) {
        return (entity == null || entity.customName() == null) ? defaultName : entity.customName();
    }
}
