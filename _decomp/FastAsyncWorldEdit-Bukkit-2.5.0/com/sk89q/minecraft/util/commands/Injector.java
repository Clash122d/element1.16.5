// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.lang.reflect.InvocationTargetException;

public interface Injector
{
    Object getInstance(final Class<?> cls) throws InvocationTargetException, IllegalAccessException, InstantiationException;
}
