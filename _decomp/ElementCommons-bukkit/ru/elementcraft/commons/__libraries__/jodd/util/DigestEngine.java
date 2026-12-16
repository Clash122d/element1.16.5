// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.jodd.io.IOUtil;
import java.security.DigestInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.io.IOException;
import java.io.File;
import java.nio.charset.StandardCharsets;

public interface DigestEngine
{
    default DigestEngine md2() {
        return new JavaDigestEngine("MD2");
    }
    
    default DigestEngine md5() {
        return new JavaDigestEngine("MD5");
    }
    
    default DigestEngine sha1() {
        return new JavaDigestEngine("SHA-1");
    }
    
    default DigestEngine sha256() {
        return new JavaDigestEngine("SHA-256");
    }
    
    default DigestEngine sha384() {
        return new JavaDigestEngine("SHA-384");
    }
    
    default DigestEngine sha512() {
        return new JavaDigestEngine("SHA-512");
    }
    
    byte[] digest(final byte[] p0);
    
    default byte[] digest(final String input) {
        return this.digest(input.getBytes(StandardCharsets.UTF_8));
    }
    
    byte[] digest(final File p0) throws IOException;
    
    default String digestString(final byte[] byteArray) {
        return StringUtil.toHexString(this.digest(byteArray));
    }
    
    default String digestString(final String input) {
        return StringUtil.toHexString(this.digest(input));
    }
    
    default String digestString(final File file) throws IOException {
        return StringUtil.toHexString(this.digest(file));
    }
    
    public static class JavaDigestEngine implements DigestEngine
    {
        private final MessageDigest messageDigest;
        
        JavaDigestEngine(final String algorithm) {
            try {
                this.messageDigest = MessageDigest.getInstance(algorithm);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public byte[] digest(final byte[] byteArray) {
            this.messageDigest.update(byteArray);
            return this.messageDigest.digest();
        }
        
        @Override
        public byte[] digest(final File file) throws IOException {
            FileInputStream fis = null;
            BufferedInputStream bis = null;
            DigestInputStream dis = null;
            try {
                fis = new FileInputStream(file);
                bis = new BufferedInputStream(fis);
                dis = new DigestInputStream(bis, this.messageDigest);
                while (dis.read() != -1) {}
            }
            finally {
                IOUtil.close(dis);
                IOUtil.close(bis);
                IOUtil.close(fis);
            }
            return this.messageDigest.digest();
        }
    }
}
