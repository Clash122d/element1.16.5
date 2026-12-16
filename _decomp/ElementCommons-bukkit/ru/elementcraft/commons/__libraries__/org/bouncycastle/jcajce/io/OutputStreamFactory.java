// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io;

import javax.crypto.Mac;
import java.security.MessageDigest;
import java.io.OutputStream;
import java.security.Signature;

public class OutputStreamFactory
{
    public static OutputStream createStream(final Signature signature) {
        return new SignatureUpdatingOutputStream(signature);
    }
    
    public static OutputStream createStream(final MessageDigest messageDigest) {
        return new DigestUpdatingOutputStream(messageDigest);
    }
    
    public static OutputStream createStream(final Mac mac) {
        return new MacUpdatingOutputStream(mac);
    }
}
