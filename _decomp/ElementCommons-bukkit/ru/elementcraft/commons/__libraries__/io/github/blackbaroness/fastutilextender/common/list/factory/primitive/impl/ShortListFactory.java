// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts.ShortList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class ShortListFactory extends PrimitiveListFactory<Short, ShortList, ShortPredicate>
{
    @NotNull
    @Override
    public ShortList create(final int size) {
        return new ShortArrayList(size);
    }
    
    @NotNull
    @Override
    public ShortList of(@NotNull final Collection<Short> source) {
        return new ShortArrayList(source);
    }
    
    @NotNull
    @Override
    public ShortList synchronize(@NotNull final ShortList list) {
        return ShortLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public ShortList unmodifiable(@NotNull final ShortList list) {
        return ShortLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public ShortList ofArray(final short... source) {
        return new ShortArrayList(source);
    }
}
