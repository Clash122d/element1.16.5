// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class LongSetFactory extends PrimitiveSetFactory<Long, LongSet, LongPredicate>
{
    @NotNull
    @Override
    public LongSet create(final int size) {
        return new LongOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public LongSet of(@NotNull final Collection<Long> source) {
        return new LongOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public LongSet synchronize(@NotNull final LongSet list) {
        return LongSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public LongSet unmodifiable(@NotNull final LongSet list) {
        return LongSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public LongSet of(final long... source) {
        return new LongOpenHashSet(source, 0.25f);
    }
}
