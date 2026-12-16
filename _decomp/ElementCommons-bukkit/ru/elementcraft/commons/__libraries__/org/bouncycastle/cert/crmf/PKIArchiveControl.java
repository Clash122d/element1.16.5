// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.CRMFObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.EnvelopedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSEnvelopedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncryptedKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.PKIArchiveOptions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class PKIArchiveControl implements Control
{
    public static final int encryptedPrivKey = 0;
    public static final int keyGenParameters = 1;
    public static final int archiveRemGenPrivKey = 2;
    private static final ASN1ObjectIdentifier type;
    private final PKIArchiveOptions pkiArchiveOptions;
    
    public PKIArchiveControl(final PKIArchiveOptions pkiArchiveOptions) {
        this.pkiArchiveOptions = pkiArchiveOptions;
    }
    
    public ASN1ObjectIdentifier getType() {
        return PKIArchiveControl.type;
    }
    
    public ASN1Encodable getValue() {
        return this.pkiArchiveOptions;
    }
    
    public int getArchiveType() {
        return this.pkiArchiveOptions.getType();
    }
    
    public boolean isEnvelopedData() {
        return !EncryptedKey.getInstance(this.pkiArchiveOptions.getValue()).isEncryptedValue();
    }
    
    public CMSEnvelopedData getEnvelopedData() throws CRMFException {
        try {
            return new CMSEnvelopedData(new ContentInfo(CMSObjectIdentifiers.envelopedData, EnvelopedData.getInstance(EncryptedKey.getInstance(this.pkiArchiveOptions.getValue()).getValue())));
        }
        catch (final CMSException ex) {
            throw new CRMFException("CMS parsing error: " + ex.getMessage(), ex.getCause());
        }
        catch (final Exception ex2) {
            throw new CRMFException("CRMF parsing error: " + ex2.getMessage(), ex2);
        }
    }
    
    static {
        type = CRMFObjectIdentifiers.id_regCtrl_pkiArchiveOptions;
    }
}
