// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;

interface SignatureCreator
{
    Signature createSignature(final String p0) throws NoSuchAlgorithmException, NoSuchProviderException;
}
