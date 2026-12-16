// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.PKIArchiveOptions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncryptedKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.EnvelopedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSTypedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientInfoGenerator;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.CRMFObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.EncKeyWithID;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSProcessableByteArray;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSEnvelopedDataGenerator;

public class PKIArchiveControlBuilder
{
    private CMSEnvelopedDataGenerator envGen;
    private CMSProcessableByteArray keyContent;
    
    public PKIArchiveControlBuilder(final PrivateKeyInfo privateKeyInfo, final GeneralName generalName) {
        final EncKeyWithID encKeyWithID = new EncKeyWithID(privateKeyInfo, generalName);
        try {
            this.keyContent = new CMSProcessableByteArray(CRMFObjectIdentifiers.id_ct_encKeyWithID, encKeyWithID.getEncoded());
        }
        catch (final IOException ex) {
            throw new IllegalStateException("unable to encode key and general name info");
        }
        this.envGen = new CMSEnvelopedDataGenerator();
    }
    
    public PKIArchiveControlBuilder addRecipientGenerator(final RecipientInfoGenerator recipientInfoGenerator) {
        this.envGen.addRecipientInfoGenerator(recipientInfoGenerator);
        return this;
    }
    
    public PKIArchiveControl build(final OutputEncryptor outputEncryptor) throws CMSException {
        return new PKIArchiveControl(new PKIArchiveOptions(new EncryptedKey(EnvelopedData.getInstance(this.envGen.generate(this.keyContent, outputEncryptor).toASN1Structure().getContent()))));
    }
}
