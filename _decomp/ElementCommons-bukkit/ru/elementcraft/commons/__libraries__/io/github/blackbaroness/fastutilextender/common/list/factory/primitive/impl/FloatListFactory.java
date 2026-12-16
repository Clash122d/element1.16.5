// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.impl;

import java.util.List;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatLists;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatArrayList;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatPredicate;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatList;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive.PrimitiveListFactory;

public class FloatListFactory extends PrimitiveListFactory<Float, FloatList, FloatPredicate>
{
    @NotNull
    @Override
    public FloatList create(final int size) {
        return new FloatArrayList(size);
    }
    
    @NotNull
    @Override
    public FloatList of(@NotNull final Collection<Float> source) {
        return new FloatArrayList(source);
    }
    
    @NotNull
    @Override
    public FloatList synchronize(@NotNull final FloatList list) {
        return FloatLists.synchronize(list);
    }
    
    @NotNull
    @Override
    public FloatList unmodifiable(@NotNull final FloatList list) {
        return FloatLists.unmodifiable(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public FloatList ofArray(final float... source) {
        return new FloatArrayList(source);
    }
}
