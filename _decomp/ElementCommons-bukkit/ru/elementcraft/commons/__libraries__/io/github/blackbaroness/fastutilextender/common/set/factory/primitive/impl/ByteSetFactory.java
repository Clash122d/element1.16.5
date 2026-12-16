// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.BytePredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes.ByteSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class ByteSetFactory extends PrimitiveSetFactory<Byte, ByteSet, BytePredicate>
{
    @NotNull
    @Override
    public ByteSet create(final int size) {
        return new ByteOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public ByteSet of(@NotNull final Collection<Byte> source) {
        return new ByteOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public ByteSet synchronize(@NotNull final ByteSet list) {
        return ByteSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public ByteSet unmodifiable(@NotNull final ByteSet list) {
        return ByteSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public ByteSet of(final byte... source) {
        return new ByteOpenHashSet(source, 0.25f);
    }
}
