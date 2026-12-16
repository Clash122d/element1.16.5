// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class IntSetFactory extends PrimitiveSetFactory<Integer, IntSet, IntPredicate>
{
    @NotNull
    @Override
    public IntSet create(final int size) {
        return new IntOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public IntSet of(@NotNull final Collection<Integer> source) {
        return new IntOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public IntSet synchronize(@NotNull final IntSet list) {
        return IntSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public IntSet unmodifiable(@NotNull final IntSet list) {
        return IntSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public IntSet of(final int... source) {
        return new IntOpenHashSet(source, 0.25f);
    }
}
