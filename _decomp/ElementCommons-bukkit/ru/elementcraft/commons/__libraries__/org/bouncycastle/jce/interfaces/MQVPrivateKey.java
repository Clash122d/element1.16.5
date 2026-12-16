// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.interfaces;

import java.security.PublicKey;
import java.security.PrivateKey;

public interface MQVPrivateKey extends PrivateKey
{
    PrivateKey getStaticPrivateKey();
    
    PrivateKey getEphemeralPrivateKey();
    
    PublicKey getEphemeralPublicKey();
}
