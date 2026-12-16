// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis;

import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.StdInstantiatorStrategy;

public class ObjenesisStd extends ObjenesisBase
{
    public ObjenesisStd() {
        super(new StdInstantiatorStrategy());
    }
    
    public ObjenesisStd(final boolean useCache) {
        super(new StdInstantiatorStrategy(), useCache);
    }
}
