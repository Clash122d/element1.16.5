// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis;

import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.SerializingInstantiatorStrategy;

public class ObjenesisSerializer extends ObjenesisBase
{
    public ObjenesisSerializer() {
        super(new SerializingInstantiatorStrategy());
    }
    
    public ObjenesisSerializer(final boolean useCache) {
        super(new SerializingInstantiatorStrategy(), useCache);
    }
}
