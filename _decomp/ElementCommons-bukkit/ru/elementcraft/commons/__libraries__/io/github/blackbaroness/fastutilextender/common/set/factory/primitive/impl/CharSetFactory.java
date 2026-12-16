// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.impl;

import java.util.Set;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharSets;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharOpenHashSet;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharSet;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive.PrimitiveSetFactory;

public class CharSetFactory extends PrimitiveSetFactory<Character, CharSet, CharPredicate>
{
    @NotNull
    @Override
    public CharSet create(final int size) {
        return new CharOpenHashSet(size, 0.25f);
    }
    
    @NotNull
    @Override
    public CharSet of(@NotNull final Collection<Character> source) {
        return new CharOpenHashSet(source, 0.25f);
    }
    
    @NotNull
    @Override
    public CharSet synchronize(@NotNull final CharSet list) {
        return CharSets.synchronize(list);
    }
    
    @NotNull
    @Override
    public CharSet unmodifiable(@NotNull final CharSet list) {
        return CharSets.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public CharSet of(final char... source) {
        return new CharOpenHashSet(source, 0.25f);
    }
}
