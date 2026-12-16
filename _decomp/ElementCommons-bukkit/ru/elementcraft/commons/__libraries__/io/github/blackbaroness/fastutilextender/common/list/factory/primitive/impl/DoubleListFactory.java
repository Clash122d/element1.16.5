// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoublePredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles.DoubleList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class DoubleListFactory extends PrimitiveListFactory<Double, DoubleList, DoublePredicate>
{
    @NotNull
    @Override
    public DoubleList create(final int size) {
        return new DoubleArrayList(size);
    }
    
    @NotNull
    @Override
    public DoubleList of(@NotNull final Collection<Double> source) {
        return new DoubleArrayList(source);
    }
    
    @NotNull
    @Override
    public DoubleList synchronize(@NotNull final DoubleList list) {
        return DoubleLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public DoubleList unmodifiable(@NotNull final DoubleList list) {
        return DoubleLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public DoubleList ofArray(final double... source) {
        return new DoubleArrayList(source);
    }
}
