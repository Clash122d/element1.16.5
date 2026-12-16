// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.interfaces;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public interface GOST3410Params
{
    String getPublicKeyParamSetOID();
    
    String getDigestParamSetOID();
    
    String getEncryptionParamSetOID();
    
    GOST3410PublicKeyParameterSetSpec getPublicKeyParameters();
}
