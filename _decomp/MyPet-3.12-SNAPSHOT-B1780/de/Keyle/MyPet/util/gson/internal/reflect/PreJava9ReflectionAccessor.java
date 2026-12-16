// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.gson.internal.reflect;

import java.lang.reflect.AccessibleObject;

final class PreJava9ReflectionAccessor extends ReflectionAccessor
{
    @Override
    public void makeAccessible(final AccessibleObject ao) {
        ao.setAccessible(true);
    }
}
