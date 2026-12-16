// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs.bc;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.DESParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.ParametersWithIV;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Mac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.io.MacOutputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.macs.HMac;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.KeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.PBEParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.Digest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.generators.PKCS12ParametersGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ExtendedDigest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.BlockCipherPadding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.BlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PKCS7Padding;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.modes.CBCBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.RC2Engine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.engines.DESedeEngine;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.Set;
import java.util.Map;

class PKCS12PBEUtils
{
    private static Map keySizes;
    private static Set noIvAlgs;
    private static Set desAlgs;
    
    static int getKeySize(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return PKCS12PBEUtils.keySizes.get(asn1ObjectIdentifier);
    }
    
    static boolean hasNoIv(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return PKCS12PBEUtils.noIvAlgs.contains(asn1ObjectIdentifier);
    }
    
    static boolean isDesAlg(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return PKCS12PBEUtils.desAlgs.contains(asn1ObjectIdentifier);
    }
    
    static PaddedBufferedBlockCipher getEngine(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        BlockCipher blockCipher;
        if (asn1ObjectIdentifier.equals(PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC) || asn1ObjectIdentifier.equals(PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC)) {
            blockCipher = new DESedeEngine();
        }
        else {
            if (!asn1ObjectIdentifier.equals(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC2_CBC) && !asn1ObjectIdentifier.equals(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC)) {
                throw new IllegalStateException("unknown algorithm");
            }
            blockCipher = new RC2Engine();
        }
        return new PaddedBufferedBlockCipher(new CBCBlockCipher(blockCipher), new PKCS7Padding());
    }
    
    static MacCalculator createMacCalculator(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ExtendedDigest extendedDigest, final PKCS12PBEParams pkcs12PBEParams, final char[] array) {
        final PKCS12ParametersGenerator pkcs12ParametersGenerator = new PKCS12ParametersGenerator(extendedDigest);
        pkcs12ParametersGenerator.init(PBEParametersGenerator.PKCS12PasswordToBytes(array), pkcs12PBEParams.getIV(), pkcs12PBEParams.getIterations().intValue());
        final KeyParameter keyParameter = (KeyParameter)pkcs12ParametersGenerator.generateDerivedMacParameters(extendedDigest.getDigestSize() * 8);
        final HMac hMac = new HMac(extendedDigest);
        hMac.init(keyParameter);
        return new MacCalculator() {
            public AlgorithmIdentifier getAlgorithmIdentifier() {
                return new AlgorithmIdentifier(asn1ObjectIdentifier, pkcs12PBEParams);
            }
            
            public OutputStream getOutputStream() {
                return new MacOutputStream(hMac);
            }
            
            public byte[] getMac() {
                final byte[] array = new byte[hMac.getMacSize()];
                hMac.doFinal(array, 0);
                return array;
            }
            
            public GenericKey getKey() {
                return new GenericKey(this.getAlgorithmIdentifier(), PBEParametersGenerator.PKCS12PasswordToBytes(array));
            }
        };
    }
    
    static CipherParameters createCipherParameters(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ExtendedDigest extendedDigest, final int n, final PKCS12PBEParams pkcs12PBEParams, final char[] array) {
        final PKCS12ParametersGenerator pkcs12ParametersGenerator = new PKCS12ParametersGenerator(extendedDigest);
        pkcs12ParametersGenerator.init(PBEParametersGenerator.PKCS12PasswordToBytes(array), pkcs12PBEParams.getIV(), pkcs12PBEParams.getIterations().intValue());
        CipherParameters cipherParameters;
        if (hasNoIv(asn1ObjectIdentifier)) {
            cipherParameters = pkcs12ParametersGenerator.generateDerivedParameters(getKeySize(asn1ObjectIdentifier));
        }
        else {
            cipherParameters = pkcs12ParametersGenerator.generateDerivedParameters(getKeySize(asn1ObjectIdentifier), n * 8);
            if (isDesAlg(asn1ObjectIdentifier)) {
                DESParameters.setOddParity(((KeyParameter)((ParametersWithIV)cipherParameters).getParameters()).getKey());
            }
        }
        return cipherParameters;
    }
    
    static {
        PKCS12PBEUtils.keySizes = new HashMap();
        PKCS12PBEUtils.noIvAlgs = new HashSet();
        PKCS12PBEUtils.desAlgs = new HashSet();
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, Integers.valueOf(128));
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4, Integers.valueOf(40));
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, Integers.valueOf(192));
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC, Integers.valueOf(128));
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC2_CBC, Integers.valueOf(128));
        PKCS12PBEUtils.keySizes.put(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC, Integers.valueOf(40));
        PKCS12PBEUtils.noIvAlgs.add(PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4);
        PKCS12PBEUtils.noIvAlgs.add(PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC4);
        PKCS12PBEUtils.desAlgs.add(PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC);
        PKCS12PBEUtils.desAlgs.add(PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC);
    }
}
