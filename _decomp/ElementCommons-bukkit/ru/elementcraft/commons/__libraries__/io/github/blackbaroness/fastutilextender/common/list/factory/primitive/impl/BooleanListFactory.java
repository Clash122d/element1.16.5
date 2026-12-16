// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class BooleanListFactory extends PrimitiveListFactory<Boolean, BooleanList, BooleanPredicate>
{
    @NotNull
    @Override
    public BooleanList create(final int size) {
        return new BooleanArrayList(size);
    }
    
    @NotNull
    @Override
    public BooleanList of(@NotNull final Collection<Boolean> source) {
        return new BooleanArrayList(source);
    }
    
    @NotNull
    @Override
    public BooleanList synchronize(@NotNull final BooleanList list) {
        return BooleanLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public BooleanList unmodifiable(@NotNull final BooleanList list) {
        return BooleanLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public BooleanList ofArray(final boolean... source) {
        return new BooleanArrayList(source);
    }
}
