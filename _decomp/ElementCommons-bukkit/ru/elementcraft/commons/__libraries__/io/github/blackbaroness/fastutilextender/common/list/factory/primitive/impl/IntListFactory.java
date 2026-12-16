// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class IntListFactory extends PrimitiveListFactory<Integer, IntList, IntPredicate>
{
    @NotNull
    @Override
    public IntList create(final int size) {
        return new IntArrayList(size);
    }
    
    @NotNull
    @Override
    public IntList of(@NotNull final Collection<Integer> source) {
        return new IntArrayList(source);
    }
    
    @NotNull
    @Override
    public IntList synchronize(@NotNull final IntList list) {
        return IntLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public IntList unmodifiable(@NotNull final IntList list) {
        return IntLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public IntList ofArray(final int... source) {
        return new IntArrayList(source);
    }
}
