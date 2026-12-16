// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.endo;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECPointMap;

public interface ECEndomorphism
{
    ECPointMap getPointMap();
    
    boolean hasEfficientPointMap();
}
