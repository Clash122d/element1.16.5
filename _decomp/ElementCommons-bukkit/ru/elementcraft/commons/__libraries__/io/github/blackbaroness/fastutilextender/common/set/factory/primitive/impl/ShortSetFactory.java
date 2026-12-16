// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class ShortSetFactory extends PrimitiveSetFactory<Short, ShortSet, ShortPredicate>
{
    @NotNull
    @Override
    public ShortSet create(final int size) {
        return new ShortOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public ShortSet of(@NotNull final Collection<Short> source) {
        return new ShortOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public ShortSet synchronize(@NotNull final ShortSet list) {
        return ShortSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public ShortSet unmodifiable(@NotNull final ShortSet list) {
        return ShortSets.unmodifiable(list);
    }
}
