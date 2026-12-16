// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import java.security.AccessController;
import org.slf4j.LoggerFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.AlgorithmParameterSpec;
import org.slf4j.Logger;

public final class XMLCipherUtil
{
    private static final Logger LOG;
    private static final boolean gcmUseIvParameterSpec;
    
    public static AlgorithmParameterSpec constructBlockCipherParameters(final String algorithm, final byte[] iv) {
        if ("http://www.w3.org/2009/xmlenc11#aes128-gcm".equals(algorithm) || "http://www.w3.org/2009/xmlenc11#aes192-gcm".equals(algorithm) || "http://www.w3.org/2009/xmlenc11#aes256-gcm".equals(algorithm)) {
            return constructBlockCipherParametersForGCMAlgorithm(algorithm, iv);
        }
        XMLCipherUtil.LOG.debug("Saw non-AES-GCM mode block cipher, returning IvParameterSpec: {}", (Object)algorithm);
        return new IvParameterSpec(iv);
    }
    
    public static AlgorithmParameterSpec constructBlockCipherParameters(final boolean gcmAlgorithm, final byte[] iv) {
        if (gcmAlgorithm) {
            return constructBlockCipherParametersForGCMAlgorithm("AES/GCM/NoPadding", iv);
        }
        XMLCipherUtil.LOG.debug("Saw non-AES-GCM mode block cipher, returning IvParameterSpec");
        return new IvParameterSpec(iv);
    }
    
    private static AlgorithmParameterSpec constructBlockCipherParametersForGCMAlgorithm(final String algorithm, final byte[] iv) {
        if (XMLCipherUtil.gcmUseIvParameterSpec) {
            XMLCipherUtil.LOG.debug("Saw AES-GCM block cipher, using IvParameterSpec due to system property override: {}", (Object)algorithm);
            return new IvParameterSpec(iv);
        }
        XMLCipherUtil.LOG.debug("Saw AES-GCM block cipher, attempting to create GCMParameterSpec: {}", (Object)algorithm);
        final GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
        XMLCipherUtil.LOG.debug("Successfully created GCMParameterSpec");
        return gcmSpec;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLCipherUtil.class);
        gcmUseIvParameterSpec = AccessController.doPrivileged(() -> Boolean.getBoolean("org.apache.xml.security.cipher.gcm.useIvParameterSpec"));
    }
}
