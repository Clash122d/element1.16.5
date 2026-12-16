// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

import java.util.Map;

@Deprecated(since = "6.0", forRemoval = true)
public interface IdentifierGeneratorStrategyProvider
{
    Map<String, Class<?>> getStrategies();
}
