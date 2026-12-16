// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

import java.math.BigInteger;

public interface BasicAgreement
{
    void init(final CipherParameters p0);
    
    int getFieldSize();
    
    BigInteger calculateAgreement(final CipherParameters p0);
}
