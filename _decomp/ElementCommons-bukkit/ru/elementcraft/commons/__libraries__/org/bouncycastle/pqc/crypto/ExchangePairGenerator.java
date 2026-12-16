// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public interface ExchangePairGenerator
{
    @Deprecated
    ExchangePair GenerateExchange(final AsymmetricKeyParameter p0);
    
    ExchangePair generateExchange(final AsymmetricKeyParameter p0);
}
