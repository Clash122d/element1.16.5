// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import java.io.Serializable;

public interface SecondPass extends Serializable
{
    void doSecondPass(final Map<String, PersistentClass> p0) throws MappingException;
}
