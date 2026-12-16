// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.algorithms;

import java.security.spec.AlgorithmParameterSpec;
import java.security.SecureRandom;
import java.security.Key;
import org.apache.xml.security.exceptions.XMLSecurityException;

public interface SignatureAlgorithm
{
    void engineUpdate(final byte[] p0) throws XMLSecurityException;
    
    void engineUpdate(final byte p0) throws XMLSecurityException;
    
    void engineUpdate(final byte[] p0, final int p1, final int p2) throws XMLSecurityException;
    
    void engineInitSign(final Key p0) throws XMLSecurityException;
    
    void engineInitSign(final Key p0, final SecureRandom p1) throws XMLSecurityException;
    
    void engineInitSign(final Key p0, final AlgorithmParameterSpec p1) throws XMLSecurityException;
    
    byte[] engineSign() throws XMLSecurityException;
    
    void engineInitVerify(final Key p0) throws XMLSecurityException;
    
    boolean engineVerify(final byte[] p0) throws XMLSecurityException;
    
    void engineSetParameter(final AlgorithmParameterSpec p0) throws XMLSecurityException;
}
