// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\b" }, d2 = { "Lxyz/jpenilla/announcerplus/config/SelfSavable;", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "", "saveTo", "", "node", "(Lorg/spongepowered/configurate/ConfigurationNode;)V", "AnnouncerPlus" })
public interface SelfSavable<N extends ConfigurationNode>
{
    void saveTo(@NotNull final N p0);
}
