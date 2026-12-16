// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs.LongList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class LongListFactory extends PrimitiveListFactory<Long, LongList, LongPredicate>
{
    @NotNull
    @Override
    public LongList create(final int size) {
        return new LongArrayList(size);
    }
    
    @NotNull
    @Override
    public LongList of(@NotNull final Collection<Long> source) {
        return new LongArrayList(source);
    }
    
    @NotNull
    @Override
    public LongList synchronize(@NotNull final LongList list) {
        return LongLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public LongList unmodifiable(@NotNull final LongList list) {
        return LongLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public LongList ofArray(final long... source) {
        return new LongArrayList(source);
    }
}
