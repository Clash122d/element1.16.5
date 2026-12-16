// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.util;

public interface IFactoryThrowing<T, E extends Throwable>
{
    T create() throws E, Throwable;
}
