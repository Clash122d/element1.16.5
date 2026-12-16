// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;

@FunctionalInterface
interface XTypeConstruction<K, V>
{
    V createInstance(final K p0, final TypeEnvironment p1);
}
