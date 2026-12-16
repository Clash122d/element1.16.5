// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.GenericKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AuthEnvelopedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DLSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.EncryptedContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.BEROctetString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSet;
import java.util.Map;
import java.util.HashMap;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputAEADEncryptor;

public class CMSAuthEnvelopedDataGenerator extends CMSAuthEnvelopedGenerator
{
    private CMSAuthEnvelopedData doGenerate(final CMSTypedData cmsTypedData, final OutputAEADEncryptor outputAEADEncryptor) throws CMSException {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASN1Set set = null;
        try {
            final OutputStream outputStream = outputAEADEncryptor.getOutputStream(byteArrayOutputStream);
            cmsTypedData.write(outputStream);
            if (this.authAttrsGenerator != null) {
                set = new DERSet(this.authAttrsGenerator.getAttributes(new HashMap()).toASN1EncodableVector());
                outputAEADEncryptor.getAADStream().write(set.getEncoded("DER"));
            }
            outputStream.close();
        }
        catch (final IOException ex) {
            throw new CMSException("unable to process authenticated content: " + ex.getMessage(), ex);
        }
        final byte[] byteArray = byteArrayOutputStream.toByteArray();
        final AlgorithmIdentifier algorithmIdentifier = outputAEADEncryptor.getAlgorithmIdentifier();
        final BEROctetString berOctetString = new BEROctetString(byteArray);
        final GenericKey key = outputAEADEncryptor.getKey();
        final Iterator iterator = this.recipientInfoGenerators.iterator();
        while (iterator.hasNext()) {
            asn1EncodableVector.add(((RecipientInfoGenerator)iterator.next()).generate(key));
        }
        final EncryptedContentInfo encryptedContentInfo = new EncryptedContentInfo(cmsTypedData.getContentType(), algorithmIdentifier, berOctetString);
        ASN1Set set2 = null;
        if (this.unauthAttrsGenerator != null) {
            set2 = new DLSet(this.unauthAttrsGenerator.getAttributes(new HashMap()).toASN1EncodableVector());
        }
        return new CMSAuthEnvelopedData(new ContentInfo(CMSObjectIdentifiers.authEnvelopedData, new AuthEnvelopedData(this.originatorInfo, new DERSet(asn1EncodableVector), encryptedContentInfo, set, new DEROctetString(outputAEADEncryptor.getMAC()), set2)));
    }
    
    public CMSAuthEnvelopedData generate(final CMSTypedData cmsTypedData, final OutputAEADEncryptor outputAEADEncryptor) throws CMSException {
        return this.doGenerate(cmsTypedData, outputAEADEncryptor);
    }
}
