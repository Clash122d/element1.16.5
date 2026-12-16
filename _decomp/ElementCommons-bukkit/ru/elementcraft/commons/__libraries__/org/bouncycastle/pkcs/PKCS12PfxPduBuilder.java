// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.MacData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.Pfx;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.AuthenticatedSafe;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSTypedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSProcessableByteArray;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSEncryptedDataGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OutputEncryptor;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DLSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;

public class PKCS12PfxPduBuilder
{
    private ASN1EncodableVector dataVector;
    
    public PKCS12PfxPduBuilder() {
        this.dataVector = new ASN1EncodableVector();
    }
    
    public PKCS12PfxPduBuilder addData(final PKCS12SafeBag pkcs12SafeBag) throws IOException {
        this.dataVector.add(new ContentInfo(PKCSObjectIdentifiers.data, new DEROctetString(new DLSequence(pkcs12SafeBag.toASN1Structure()).getEncoded())));
        return this;
    }
    
    public PKCS12PfxPduBuilder addEncryptedData(final OutputEncryptor outputEncryptor, final PKCS12SafeBag pkcs12SafeBag) throws IOException {
        return this.addEncryptedData(outputEncryptor, new DERSequence(pkcs12SafeBag.toASN1Structure()));
    }
    
    public PKCS12PfxPduBuilder addEncryptedData(final OutputEncryptor outputEncryptor, final PKCS12SafeBag[] array) throws IOException {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        for (int i = 0; i != array.length; ++i) {
            asn1EncodableVector.add(array[i].toASN1Structure());
        }
        return this.addEncryptedData(outputEncryptor, new DLSequence(asn1EncodableVector));
    }
    
    private PKCS12PfxPduBuilder addEncryptedData(final OutputEncryptor outputEncryptor, final ASN1Sequence asn1Sequence) throws IOException {
        final CMSEncryptedDataGenerator cmsEncryptedDataGenerator = new CMSEncryptedDataGenerator();
        try {
            this.dataVector.add(cmsEncryptedDataGenerator.generate(new CMSProcessableByteArray(asn1Sequence.getEncoded()), outputEncryptor).toASN1Structure());
        }
        catch (final CMSException ex) {
            throw new PKCSIOException(ex.getMessage(), ex.getCause());
        }
        return this;
    }
    
    public PKCS12PfxPdu build(final PKCS12MacCalculatorBuilder pkcs12MacCalculatorBuilder, final char[] array) throws PKCSException {
        final AuthenticatedSafe instance = AuthenticatedSafe.getInstance(new DLSequence(this.dataVector));
        byte[] encoded;
        try {
            encoded = instance.getEncoded();
        }
        catch (final IOException ex) {
            throw new PKCSException("unable to encode AuthenticatedSafe: " + ex.getMessage(), ex);
        }
        final ContentInfo contentInfo = new ContentInfo(PKCSObjectIdentifiers.data, new DEROctetString(encoded));
        MacData build = null;
        if (pkcs12MacCalculatorBuilder != null) {
            build = new MacDataGenerator(pkcs12MacCalculatorBuilder).build(array, encoded);
        }
        return new PKCS12PfxPdu(new Pfx(contentInfo, build));
    }
}
