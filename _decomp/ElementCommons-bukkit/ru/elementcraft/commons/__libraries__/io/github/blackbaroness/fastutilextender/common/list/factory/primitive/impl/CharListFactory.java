// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars.CharList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class CharListFactory extends PrimitiveListFactory<Character, CharList, CharPredicate>
{
    @NotNull
    @Override
    public CharList create(final int size) {
        return new CharArrayList(size);
    }
    
    @NotNull
    @Override
    public CharList of(@NotNull final Collection<Character> source) {
        return new CharArrayList(source);
    }
    
    @NotNull
    @Override
    public CharList synchronize(@NotNull final CharList list) {
        return CharLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public CharList unmodifiable(@NotNull final CharList list) {
        return CharLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public CharList ofArray(final char... source) {
        return new CharArrayList(source);
    }
}
