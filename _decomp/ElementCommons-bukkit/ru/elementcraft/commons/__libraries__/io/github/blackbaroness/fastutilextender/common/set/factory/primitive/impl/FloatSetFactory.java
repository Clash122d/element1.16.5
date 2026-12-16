// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class FloatSetFactory extends PrimitiveSetFactory<Float, FloatSet, FloatPredicate>
{
    @NotNull
    @Override
    public FloatSet create(final int size) {
        return new FloatOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public FloatSet of(@NotNull final Collection<Float> source) {
        return new FloatOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public FloatSet synchronize(@NotNull final FloatSet list) {
        return FloatSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public FloatSet unmodifiable(@NotNull final FloatSet list) {
        return FloatSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public FloatSet of(final float... source) {
        return new FloatOpenHashSet(source, 0.25f);
    }
}
