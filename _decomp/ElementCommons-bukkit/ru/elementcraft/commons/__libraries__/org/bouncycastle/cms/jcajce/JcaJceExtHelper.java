// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.SymmetricKeyUnwrapper;
import javax.crypto.SecretKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;

interface JcaJceExtHelper extends JcaJceHelper
{
    JceAsymmetricKeyUnwrapper createAsymmetricUnwrapper(final AlgorithmIdentifier p0, final PrivateKey p1);
    
    JceKTSKeyUnwrapper createAsymmetricUnwrapper(final AlgorithmIdentifier p0, final PrivateKey p1, final byte[] p2, final byte[] p3);
    
    SymmetricKeyUnwrapper createSymmetricUnwrapper(final AlgorithmIdentifier p0, final SecretKey p1);
}
