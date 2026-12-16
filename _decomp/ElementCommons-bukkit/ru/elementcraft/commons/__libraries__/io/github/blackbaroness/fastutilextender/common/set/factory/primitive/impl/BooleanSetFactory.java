// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class BooleanSetFactory extends PrimitiveSetFactory<Boolean, BooleanSet, BooleanPredicate>
{
    @NotNull
    @Override
    public BooleanSet create(final int size) {
        return new BooleanOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public BooleanSet of(@NotNull final Collection<Boolean> source) {
        return new BooleanOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public BooleanSet synchronize(@NotNull final BooleanSet list) {
        return BooleanSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public BooleanSet unmodifiable(@NotNull final BooleanSet list) {
        return BooleanSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public BooleanSet of(final boolean... source) {
        return new BooleanOpenHashSet(source, 0.25f);
    }
}
