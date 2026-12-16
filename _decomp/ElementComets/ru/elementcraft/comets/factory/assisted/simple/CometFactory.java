// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.factory.assisted.simple;

import ru.elementcraft.comets.comet.Comet;
import ru.elementcraft.comets.regeneration.RegenerationData;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.configuration.CometConfiguration;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006
                                                   \u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/comets/factory/assisted/simple/CometFactory;", "", "create", "Lru/elementcraft/comets/comet/Comet;", "template", "Lru/elementcraft/comets/configuration/CometConfiguration;", "craterCenter", "Lorg/bukkit/Location;", "regenerationData", "Lru/elementcraft/comets/regeneration/RegenerationData;", "element-comets" })
public interface CometFactory
{
    @NotNull
    Comet create(@NotNull final CometConfiguration template, @NotNull final Location craterCenter, @NotNull final RegenerationData regenerationData);
}
