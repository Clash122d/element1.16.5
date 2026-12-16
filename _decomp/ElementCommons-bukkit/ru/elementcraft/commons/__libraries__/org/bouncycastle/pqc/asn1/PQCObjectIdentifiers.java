// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.asn1;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.bc.BCObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface PQCObjectIdentifiers
{
    public static final ASN1ObjectIdentifier rainbow = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.5.3.2");
    public static final ASN1ObjectIdentifier rainbowWithSha1 = PQCObjectIdentifiers.rainbow.branch("1");
    public static final ASN1ObjectIdentifier rainbowWithSha224 = PQCObjectIdentifiers.rainbow.branch("2");
    public static final ASN1ObjectIdentifier rainbowWithSha256 = PQCObjectIdentifiers.rainbow.branch("3");
    public static final ASN1ObjectIdentifier rainbowWithSha384 = PQCObjectIdentifiers.rainbow.branch("4");
    public static final ASN1ObjectIdentifier rainbowWithSha512 = PQCObjectIdentifiers.rainbow.branch("5");
    public static final ASN1ObjectIdentifier gmss = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.3");
    public static final ASN1ObjectIdentifier gmssWithSha1 = PQCObjectIdentifiers.gmss.branch("1");
    public static final ASN1ObjectIdentifier gmssWithSha224 = PQCObjectIdentifiers.gmss.branch("2");
    public static final ASN1ObjectIdentifier gmssWithSha256 = PQCObjectIdentifiers.gmss.branch("3");
    public static final ASN1ObjectIdentifier gmssWithSha384 = PQCObjectIdentifiers.gmss.branch("4");
    public static final ASN1ObjectIdentifier gmssWithSha512 = PQCObjectIdentifiers.gmss.branch("5");
    public static final ASN1ObjectIdentifier mcEliece = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.1");
    public static final ASN1ObjectIdentifier mcElieceCca2 = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2");
    public static final ASN1ObjectIdentifier mcElieceFujisaki = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.1");
    public static final ASN1ObjectIdentifier mcEliecePointcheval = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.2");
    public static final ASN1ObjectIdentifier mcElieceKobara_Imai = new ASN1ObjectIdentifier("1.3.6.1.4.1.8301.3.1.3.4.2.3");
    public static final ASN1ObjectIdentifier sphincs256 = BCObjectIdentifiers.sphincs256;
    public static final ASN1ObjectIdentifier sphincs256_with_BLAKE512 = BCObjectIdentifiers.sphincs256_with_BLAKE512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA512 = BCObjectIdentifiers.sphincs256_with_SHA512;
    public static final ASN1ObjectIdentifier sphincs256_with_SHA3_512 = BCObjectIdentifiers.sphincs256_with_SHA3_512;
    public static final ASN1ObjectIdentifier newHope = BCObjectIdentifiers.newHope;
    public static final ASN1ObjectIdentifier xmss = BCObjectIdentifiers.xmss;
    public static final ASN1ObjectIdentifier xmss_SHA256ph = BCObjectIdentifiers.xmss_SHA256ph;
    public static final ASN1ObjectIdentifier xmss_SHA512ph = BCObjectIdentifiers.xmss_SHA512ph;
    public static final ASN1ObjectIdentifier xmss_SHAKE128ph = BCObjectIdentifiers.xmss_SHAKE128ph;
    public static final ASN1ObjectIdentifier xmss_SHAKE256ph = BCObjectIdentifiers.xmss_SHAKE256ph;
    public static final ASN1ObjectIdentifier xmss_SHA256 = BCObjectIdentifiers.xmss_SHA256;
    public static final ASN1ObjectIdentifier xmss_SHA512 = BCObjectIdentifiers.xmss_SHA512;
    public static final ASN1ObjectIdentifier xmss_SHAKE128 = BCObjectIdentifiers.xmss_SHAKE128;
    public static final ASN1ObjectIdentifier xmss_SHAKE256 = BCObjectIdentifiers.xmss_SHAKE256;
    public static final ASN1ObjectIdentifier xmss_mt = BCObjectIdentifiers.xmss_mt;
    public static final ASN1ObjectIdentifier xmss_mt_SHA256ph = BCObjectIdentifiers.xmss_mt_SHA256ph;
    public static final ASN1ObjectIdentifier xmss_mt_SHA512ph = BCObjectIdentifiers.xmss_mt_SHA512ph;
    public static final ASN1ObjectIdentifier xmss_mt_SHAKE128ph = BCObjectIdentifiers.xmss_mt_SHAKE128ph;
    public static final ASN1ObjectIdentifier xmss_mt_SHAKE256ph = BCObjectIdentifiers.xmss_mt_SHAKE256ph;
    public static final ASN1ObjectIdentifier xmss_mt_SHA256 = BCObjectIdentifiers.xmss_mt_SHA256;
    public static final ASN1ObjectIdentifier xmss_mt_SHA512 = BCObjectIdentifiers.xmss_mt_SHA512;
    public static final ASN1ObjectIdentifier xmss_mt_SHAKE128 = BCObjectIdentifiers.xmss_mt_SHAKE128;
    public static final ASN1ObjectIdentifier xmss_mt_SHAKE256 = BCObjectIdentifiers.xmss_mt_SHAKE256;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_with_SHA256 = PQCObjectIdentifiers.xmss_SHA256ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_with_SHA512 = PQCObjectIdentifiers.xmss_SHA512ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_with_SHAKE128 = PQCObjectIdentifiers.xmss_SHAKE128ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_with_SHAKE256 = PQCObjectIdentifiers.xmss_SHAKE256ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_mt_with_SHA256 = PQCObjectIdentifiers.xmss_mt_SHA256ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_mt_with_SHA512 = PQCObjectIdentifiers.xmss_mt_SHA512ph;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_mt_with_SHAKE128 = PQCObjectIdentifiers.xmss_mt_SHAKE128;
    @Deprecated
    public static final ASN1ObjectIdentifier xmss_mt_with_SHAKE256 = PQCObjectIdentifiers.xmss_mt_SHAKE256;
    public static final ASN1ObjectIdentifier qTESLA = BCObjectIdentifiers.qTESLA;
    public static final ASN1ObjectIdentifier qTESLA_p_I = BCObjectIdentifiers.qTESLA_p_I;
    public static final ASN1ObjectIdentifier qTESLA_p_III = BCObjectIdentifiers.qTESLA_p_III;
}
