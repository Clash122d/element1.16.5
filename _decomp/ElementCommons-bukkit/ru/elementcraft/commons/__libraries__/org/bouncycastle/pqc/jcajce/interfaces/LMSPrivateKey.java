// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PrivateKey;

public interface LMSPrivateKey extends LMSKey, PrivateKey
{
    long getIndex();
    
    long getUsagesRemaining();
    
    LMSPrivateKey extractKeyShard(final int p0);
}
