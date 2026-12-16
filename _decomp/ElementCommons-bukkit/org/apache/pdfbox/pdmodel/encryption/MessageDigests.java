// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;

final class MessageDigests
{
    private MessageDigests() {
    }
    
    static MessageDigest getMD5() {
        try {
            return MessageDigest.getInstance("MD5");
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
    static MessageDigest getSHA1() {
        try {
            return MessageDigest.getInstance("SHA-1");
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
    static MessageDigest getSHA256() {
        try {
            return MessageDigest.getInstance("SHA-256");
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
