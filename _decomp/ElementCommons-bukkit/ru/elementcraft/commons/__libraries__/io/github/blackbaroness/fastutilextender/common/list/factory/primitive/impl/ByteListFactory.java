// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.BytePredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class ByteListFactory extends PrimitiveListFactory<Byte, ByteList, BytePredicate>
{
    @NotNull
    @Override
    public ByteList create(final int size) {
        return new ByteArrayList(size);
    }
    
    @NotNull
    @Override
    public ByteList of(@NotNull final Collection<Byte> source) {
        return new ByteArrayList(source);
    }
    
    @NotNull
    @Override
    public ByteList synchronize(@NotNull final ByteList list) {
        return ByteLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public ByteList unmodifiable(@NotNull final ByteList list) {
        return ByteLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public ByteList ofArray(final byte... source) {
        return new ByteArrayList(source);
    }
}
