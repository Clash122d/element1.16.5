// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public enum UnsupportedEnhancementStrategy
{
    SKIP, 
    FAIL, 
    @Deprecated
    LEGACY;
}
