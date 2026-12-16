// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.io.IOException;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.PrivateKey;
import java.security.Key;
import javax.crypto.Cipher;
import java.security.spec.KeySpec;
import java.security.KeyFactory;

class RsaOaep
{
    static byte[] decrypt(final String privateKey, final byte[] secret) throws Exception {
        String pkcs8Pem = privateKey;
        pkcs8Pem = pkcs8Pem.replace("-----BEGIN RSA PRIVATE KEY-----", "");
        pkcs8Pem = pkcs8Pem.replace("-----END RSA PRIVATE KEY-----", "");
        pkcs8Pem = pkcs8Pem.replaceAll("\\s+", "");
        final byte[] pkcs8EncodedBytes = Base64.decode(pkcs8Pem, 0);
        final KeyFactory kf = KeyFactory.getInstance("RSA");
        final PrivateKey privKey = kf.generatePrivate(getRSAKeySpec(pkcs8EncodedBytes));
        final Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
        cipher.init(2, privKey);
        return cipher.doFinal(secret);
    }
    
    private static RSAPrivateCrtKeySpec getRSAKeySpec(final byte[] keyBytes) throws IOException {
        DerParser parser = new DerParser(keyBytes);
        final Asn1Object sequence = parser.read();
        if (sequence.getType() != 16) {
            throw new IOException("Invalid DER: not a sequence");
        }
        parser = sequence.getParser();
        parser.read();
        final BigInteger modulus = parser.read().getInteger();
        final BigInteger publicExp = parser.read().getInteger();
        final BigInteger privateExp = parser.read().getInteger();
        final BigInteger prime1 = parser.read().getInteger();
        final BigInteger prime2 = parser.read().getInteger();
        final BigInteger exp1 = parser.read().getInteger();
        final BigInteger exp2 = parser.read().getInteger();
        final BigInteger crtCoef = parser.read().getInteger();
        final RSAPrivateCrtKeySpec keySpec = new RSAPrivateCrtKeySpec(modulus, publicExp, privateExp, prime1, prime2, exp1, exp2, crtCoef);
        return keySpec;
    }
    
    private static class DerParser
    {
        public static final int UNIVERSAL = 0;
        public static final int APPLICATION = 64;
        public static final int CONTEXT = 128;
        public static final int PRIVATE = 192;
        public static final int CONSTRUCTED = 32;
        public static final int ANY = 0;
        public static final int BOOLEAN = 1;
        public static final int INTEGER = 2;
        public static final int BIT_STRING = 3;
        public static final int OCTET_STRING = 4;
        public static final int NULL = 5;
        public static final int OBJECT_IDENTIFIER = 6;
        public static final int REAL = 9;
        public static final int ENUMERATED = 10;
        public static final int RELATIVE_OID = 13;
        public static final int SEQUENCE = 16;
        public static final int SET = 17;
        public static final int NUMERIC_STRING = 18;
        public static final int PRINTABLE_STRING = 19;
        public static final int T61_STRING = 20;
        public static final int VIDEOTEX_STRING = 21;
        public static final int IA5_STRING = 22;
        public static final int GRAPHIC_STRING = 25;
        public static final int ISO646_STRING = 26;
        public static final int GENERAL_STRING = 27;
        public static final int UTF8_STRING = 12;
        public static final int UNIVERSAL_STRING = 28;
        public static final int BMP_STRING = 30;
        public static final int UTC_TIME = 23;
        public static final int GENERALIZED_TIME = 24;
        protected InputStream in;
        
        public DerParser(final InputStream in) throws IOException {
            this.in = in;
        }
        
        public DerParser(final byte[] bytes) throws IOException {
            this(new ByteArrayInputStream(bytes));
        }
        
        public Asn1Object read() throws IOException {
            final int tag = this.in.read();
            if (tag == -1) {
                throw new IOException("Invalid DER: stream too short, missing tag");
            }
            final int length = this.getLength();
            final byte[] value = new byte[length];
            final int n = this.in.read(value);
            if (n < length) {
                throw new IOException("Invalid DER: stream too short, missing value");
            }
            final Asn1Object o = new Asn1Object(tag, length, value);
            return o;
        }
        
        private int getLength() throws IOException {
            final int i = this.in.read();
            if (i == -1) {
                throw new IOException("Invalid DER: length missing");
            }
            if ((i & 0xFFFFFF80) == 0x0) {
                return i;
            }
            final int num = i & 0x7F;
            if (i >= 255 || num > 4) {
                throw new IOException("Invalid DER: length field too big (" + i + ")");
            }
            final byte[] bytes = new byte[num];
            final int n = this.in.read(bytes);
            if (n < num) {
                throw new IOException("Invalid DER: length too short");
            }
            return new BigInteger(1, bytes).intValue();
        }
    }
    
    private static class Asn1Object
    {
        protected final int type;
        protected final int length;
        protected final byte[] value;
        protected final int tag;
        
        public Asn1Object(final int tag, final int length, final byte[] value) {
            this.tag = tag;
            this.type = (tag & 0x1F);
            this.length = length;
            this.value = value;
        }
        
        public int getType() {
            return this.type;
        }
        
        public int getLength() {
            return this.length;
        }
        
        public byte[] getValue() {
            return this.value;
        }
        
        public boolean isConstructed() {
            return (this.tag & 0x20) == 0x20;
        }
        
        public DerParser getParser() throws IOException {
            if (!this.isConstructed()) {
                throw new IOException("Invalid DER: can't parse primitive entity");
            }
            return new DerParser(this.value);
        }
        
        public BigInteger getInteger() throws IOException {
            if (this.type != 2) {
                throw new IOException("Invalid DER: object is not integer");
            }
            return new BigInteger(this.value);
        }
    }
}
