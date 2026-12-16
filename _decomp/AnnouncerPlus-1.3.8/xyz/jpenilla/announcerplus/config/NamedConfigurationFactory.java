// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004J\u001f\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\t¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/config/NamedConfigurationFactory;", "C", "N", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "", "loadFrom", "node", "configName", "", "(Lorg/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)Ljava/lang/Object;", "AnnouncerPlus" })
public interface NamedConfigurationFactory<C, N extends ConfigurationNode>
{
    C loadFrom(@NotNull final N p0, @Nullable final String p1);
}
