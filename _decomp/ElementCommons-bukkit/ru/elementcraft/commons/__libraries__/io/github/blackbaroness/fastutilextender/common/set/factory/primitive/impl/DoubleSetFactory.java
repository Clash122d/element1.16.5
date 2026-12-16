// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoublePredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class DoubleSetFactory extends PrimitiveSetFactory<Double, DoubleSet, DoublePredicate>
{
    @NotNull
    @Override
    public DoubleSet create(final int size) {
        return new DoubleOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public DoubleSet of(@NotNull final Collection<Double> source) {
        return new DoubleOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public DoubleSet synchronize(@NotNull final DoubleSet list) {
        return DoubleSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public DoubleSet unmodifiable(@NotNull final DoubleSet list) {
        return DoubleSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public DoubleSet of(final double... source) {
        return new DoubleOpenHashSet(source, 0.25f);
    }
}
