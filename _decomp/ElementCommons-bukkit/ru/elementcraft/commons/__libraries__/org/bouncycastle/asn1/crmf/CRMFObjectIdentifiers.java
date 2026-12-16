// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface CRMFObjectIdentifiers
{
    public static final ASN1ObjectIdentifier id_pkix = new ASN1ObjectIdentifier("1.3.6.1.5.5.7");
    public static final ASN1ObjectIdentifier id_pkip = CRMFObjectIdentifiers.id_pkix.branch("5");
    public static final ASN1ObjectIdentifier id_regCtrl = CRMFObjectIdentifiers.id_pkip.branch("1");
    public static final ASN1ObjectIdentifier id_regCtrl_regToken = CRMFObjectIdentifiers.id_regCtrl.branch("1");
    public static final ASN1ObjectIdentifier id_regCtrl_authenticator = CRMFObjectIdentifiers.id_regCtrl.branch("2");
    public static final ASN1ObjectIdentifier id_regCtrl_pkiPublicationInfo = CRMFObjectIdentifiers.id_regCtrl.branch("3");
    public static final ASN1ObjectIdentifier id_regCtrl_pkiArchiveOptions = CRMFObjectIdentifiers.id_regCtrl.branch("4");
    public static final ASN1ObjectIdentifier id_ct_encKeyWithID = PKCSObjectIdentifiers.id_ct.branch("21");
    public static final ASN1ObjectIdentifier id_alg = CRMFObjectIdentifiers.id_pkix.branch("6");
    public static final ASN1ObjectIdentifier id_dh_sig_hmac_sha1 = CRMFObjectIdentifiers.id_alg.branch("3");
    public static final ASN1ObjectIdentifier id_alg_dh_pop = CRMFObjectIdentifiers.id_alg.branch("4");
}
