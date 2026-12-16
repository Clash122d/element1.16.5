// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OriginatorPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KeyAgreeRecipientInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.Gost2814789KeyWrapParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OriginatorIdentifierOrKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RecipientInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public abstract class KeyAgreeRecipientInfoGenerator implements RecipientInfoGenerator
{
    private ASN1ObjectIdentifier keyAgreementOID;
    private ASN1ObjectIdentifier keyEncryptionOID;
    private SubjectPublicKeyInfo originatorKeyInfo;
    
    protected KeyAgreeRecipientInfoGenerator(final ASN1ObjectIdentifier keyAgreementOID, final SubjectPublicKeyInfo originatorKeyInfo, final ASN1ObjectIdentifier keyEncryptionOID) {
        this.originatorKeyInfo = originatorKeyInfo;
        this.keyAgreementOID = keyAgreementOID;
        this.keyEncryptionOID = keyEncryptionOID;
    }
    
    public RecipientInfo generate(final GenericKey genericKey) throws CMSException {
        final OriginatorIdentifierOrKey originatorIdentifierOrKey = new OriginatorIdentifierOrKey(this.createOriginatorPublicKey(this.originatorKeyInfo));
        AlgorithmIdentifier algorithmIdentifier;
        if (CMSUtils.isDES(this.keyEncryptionOID.getId()) || this.keyEncryptionOID.equals(PKCSObjectIdentifiers.id_alg_CMSRC2wrap)) {
            algorithmIdentifier = new AlgorithmIdentifier(this.keyEncryptionOID, DERNull.INSTANCE);
        }
        else if (CMSUtils.isGOST(this.keyAgreementOID)) {
            algorithmIdentifier = new AlgorithmIdentifier(this.keyEncryptionOID, new Gost2814789KeyWrapParameters(CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_A_ParamSet));
        }
        else {
            algorithmIdentifier = new AlgorithmIdentifier(this.keyEncryptionOID);
        }
        final AlgorithmIdentifier algorithmIdentifier2 = new AlgorithmIdentifier(this.keyAgreementOID, algorithmIdentifier);
        final ASN1Sequence generateRecipientEncryptedKeys = this.generateRecipientEncryptedKeys(algorithmIdentifier2, algorithmIdentifier, genericKey);
        final byte[] userKeyingMaterial = this.getUserKeyingMaterial(algorithmIdentifier2);
        if (userKeyingMaterial != null) {
            return new RecipientInfo(new KeyAgreeRecipientInfo(originatorIdentifierOrKey, new DEROctetString(userKeyingMaterial), algorithmIdentifier2, generateRecipientEncryptedKeys));
        }
        return new RecipientInfo(new KeyAgreeRecipientInfo(originatorIdentifierOrKey, null, algorithmIdentifier2, generateRecipientEncryptedKeys));
    }
    
    protected OriginatorPublicKey createOriginatorPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) {
        return new OriginatorPublicKey(new AlgorithmIdentifier(subjectPublicKeyInfo.getAlgorithm().getAlgorithm(), DERNull.INSTANCE), subjectPublicKeyInfo.getPublicKeyData().getBytes());
    }
    
    protected abstract ASN1Sequence generateRecipientEncryptedKeys(final AlgorithmIdentifier p0, final AlgorithmIdentifier p1, final GenericKey p2) throws CMSException;
    
    protected abstract byte[] getUserKeyingMaterial(final AlgorithmIdentifier p0) throws CMSException;
}
