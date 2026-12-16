// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.RIPEMD256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.RIPEMD160Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.RIPEMD128Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.GOST3411_2012_512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.GOST3411_2012_256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.GOST3411Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.MD2Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.MD4Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.MD5Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA3Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA512Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA384Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA256Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA224Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.digests.SHA1Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import java.util.HashMap;
import java.util.Map;

public class BcDefaultDigestProvider implements BcDigestProvider
{
    private static final Map lookup;
    public static final BcDigestProvider INSTANCE;
    
    private static Map createTable() {
        final HashMap m = new HashMap();
        m.put(OIWObjectIdentifiers.idSHA1, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA1Digest();
            }
        });
        m.put(NISTObjectIdentifiers.id_sha224, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA224Digest();
            }
        });
        m.put(NISTObjectIdentifiers.id_sha256, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA256Digest();
            }
        });
        m.put(NISTObjectIdentifiers.id_sha384, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA384Digest();
            }
        });
        m.put(NISTObjectIdentifiers.id_sha512, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA512Digest();
            }
        });
        m.put(NISTObjectIdentifiers.id_sha3_224, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA3Digest(224);
            }
        });
        m.put(NISTObjectIdentifiers.id_sha3_256, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA3Digest(256);
            }
        });
        m.put(NISTObjectIdentifiers.id_sha3_384, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA3Digest(384);
            }
        });
        m.put(NISTObjectIdentifiers.id_sha3_512, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new SHA3Digest(512);
            }
        });
        m.put(PKCSObjectIdentifiers.md5, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new MD5Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.md4, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new MD4Digest();
            }
        });
        m.put(PKCSObjectIdentifiers.md2, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new MD2Digest();
            }
        });
        m.put(CryptoProObjectIdentifiers.gostR3411, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new GOST3411Digest();
            }
        });
        m.put(RosstandartObjectIdentifiers.id_tc26_gost_3411_12_256, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new GOST3411_2012_256Digest();
            }
        });
        m.put(RosstandartObjectIdentifiers.id_tc26_gost_3411_12_512, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new GOST3411_2012_512Digest();
            }
        });
        m.put(TeleTrusTObjectIdentifiers.ripemd128, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new RIPEMD128Digest();
            }
        });
        m.put(TeleTrusTObjectIdentifiers.ripemd160, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new RIPEMD160Digest();
            }
        });
        m.put(TeleTrusTObjectIdentifiers.ripemd256, new BcDigestProvider() {
            public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) {
                return new RIPEMD256Digest();
            }
        });
        return Collections.unmodifiableMap((Map<?, ?>)m);
    }
    
    private BcDefaultDigestProvider() {
    }
    
    public ExtendedDigest get(final AlgorithmIdentifier algorithmIdentifier) throws OperatorCreationException {
        final BcDigestProvider bcDigestProvider = BcDefaultDigestProvider.lookup.get(algorithmIdentifier.getAlgorithm());
        if (bcDigestProvider == null) {
            throw new OperatorCreationException("cannot recognise digest");
        }
        return bcDigestProvider.get(algorithmIdentifier);
    }
    
    static {
        lookup = createTable();
        INSTANCE = new BcDefaultDigestProvider();
    }
}
