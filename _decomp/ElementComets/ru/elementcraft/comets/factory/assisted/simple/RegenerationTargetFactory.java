// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.factory.assisted.simple;

import ru.elementcraft.comets.regeneration.RegenerationTarget;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.commons.paper.area.Area;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.world.wrapper.BlockInformation;
import java.util.Collection;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010	\u001a\u00020\bH&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006
                                                   \u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/comets/factory/assisted/simple/RegenerationTargetFactory;", "", "create", "Lru/elementcraft/comets/regeneration/RegenerationTarget;", "blocks", "", "Lru/elementcraft/commons/paper/world/wrapper/BlockInformation;", "regenerationArea", "Lru/elementcraft/commons/paper/area/Area;", "nonPlayerArea", "element-comets" })
public interface RegenerationTargetFactory
{
    @NotNull
    RegenerationTarget create(@NotNull final Collection<BlockInformation> blocks, @Assisted("regenerationArea") @NotNull final Area regenerationArea, @Assisted("nonPlayerArea") @NotNull final Area nonPlayerArea);
}
