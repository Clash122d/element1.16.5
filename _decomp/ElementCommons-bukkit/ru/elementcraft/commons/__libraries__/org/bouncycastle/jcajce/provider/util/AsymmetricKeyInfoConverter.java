// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.util;

import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.io.IOException;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;

public interface AsymmetricKeyInfoConverter
{
    PrivateKey generatePrivate(final PrivateKeyInfo p0) throws IOException;
    
    PublicKey generatePublic(final SubjectPublicKeyInfo p0) throws IOException;
}
