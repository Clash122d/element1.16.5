// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import javax.crypto.IllegalBlockSizeException;
import javax.crypto.BadPaddingException;
import java.security.InvalidKeyException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RecipientIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.TBSCertificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.KeyTransRecipientInfo;
import java.security.AlgorithmParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OriginatorInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.EnvelopedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.EncryptedContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.RecipientInfo;
import java.security.Key;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.Cipher;
import java.security.AlgorithmParameterGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.cos.COSBase;
import javax.crypto.SecretKey;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientId;
import java.util.Iterator;
import java.util.Collection;
import java.security.cert.X509Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.KeyStoreException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.KeyTransRecipientId;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.Recipient;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.jcajce.JceKeyTransEnvelopedRecipient;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.RecipientInformation;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSEnvelopedData;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;

public final class PublicKeySecurityHandler extends SecurityHandler
{
    public static final String FILTER = "Adobe.PubSec";
    private static final String SUBFILTER4 = "adbe.pkcs7.s4";
    private static final String SUBFILTER5 = "adbe.pkcs7.s5";
    
    public PublicKeySecurityHandler() {
    }
    
    public PublicKeySecurityHandler(final PublicKeyProtectionPolicy publicKeyProtectionPolicy) {
        this.setProtectionPolicy(publicKeyProtectionPolicy);
        this.setKeyLength(publicKeyProtectionPolicy.getEncryptionKeyLength());
    }
    
    @Override
    public void prepareForDecryption(final PDEncryption encryption, final COSArray documentIDArray, final DecryptionMaterial decryptionMaterial) throws IOException {
        if (!(decryptionMaterial instanceof PublicKeyDecryptionMaterial)) {
            throw new IOException("Provided decryption material is not compatible with the document - did you pass a null keyStore?");
        }
        this.setDecryptMetadata(encryption.isEncryptMetaData());
        final PDCryptFilterDictionary defaultCryptFilterDictionary = encryption.getDefaultCryptFilterDictionary();
        if (defaultCryptFilterDictionary != null && defaultCryptFilterDictionary.getLength() != 0) {
            this.setKeyLength(defaultCryptFilterDictionary.getLength());
        }
        else if (encryption.getLength() != 0) {
            this.setKeyLength(encryption.getLength());
        }
        final PublicKeyDecryptionMaterial material = (PublicKeyDecryptionMaterial)decryptionMaterial;
        try {
            boolean foundRecipient = false;
            final X509Certificate certificate = material.getCertificate();
            X509CertificateHolder materialCert = null;
            if (certificate != null) {
                materialCert = new X509CertificateHolder(certificate.getEncoded());
            }
            byte[] envelopedData = null;
            COSArray array = encryption.getCOSObject().getCOSArray(COSName.RECIPIENTS);
            if (array == null && defaultCryptFilterDictionary != null) {
                array = defaultCryptFilterDictionary.getCOSObject().getCOSArray(COSName.RECIPIENTS);
            }
            if (array == null) {
                throw new IOException("/Recipients entry is missing in encryption dictionary");
            }
            final byte[][] recipientFieldsBytes = new byte[array.size()][];
            int recipientFieldsLength = 0;
            final StringBuilder extraInfo = new StringBuilder();
            for (int i = 0; i < array.size(); ++i) {
                final COSString recipientFieldString = (COSString)array.getObject(i);
                final byte[] recipientBytes = recipientFieldString.getBytes();
                final CMSEnvelopedData data = new CMSEnvelopedData(recipientBytes);
                final Collection<RecipientInformation> recipCertificatesIt = data.getRecipientInfos().getRecipients();
                int j = 0;
                for (final RecipientInformation ri : recipCertificatesIt) {
                    final RecipientId rid = ri.getRID();
                    if (!foundRecipient && rid.match(materialCert)) {
                        foundRecipient = true;
                        final PrivateKey privateKey = (PrivateKey)material.getPrivateKey();
                        envelopedData = ri.getContent(new JceKeyTransEnvelopedRecipient(privateKey));
                        break;
                    }
                    ++j;
                    if (certificate == null) {
                        continue;
                    }
                    extraInfo.append('\n');
                    extraInfo.append(j);
                    extraInfo.append(": ");
                    if (!(rid instanceof KeyTransRecipientId)) {
                        continue;
                    }
                    this.appendCertInfo(extraInfo, (KeyTransRecipientId)rid, certificate, materialCert);
                }
                recipientFieldsBytes[i] = recipientBytes;
                recipientFieldsLength += recipientBytes.length;
            }
            if (!foundRecipient || envelopedData == null) {
                throw new IOException("The certificate matches none of " + array.size() + " recipient entries" + extraInfo.toString());
            }
            if (envelopedData.length != 24) {
                throw new IOException("The enveloped data does not contain 24 bytes");
            }
            final byte[] accessBytes = new byte[4];
            System.arraycopy(envelopedData, 20, accessBytes, 0, 4);
            final AccessPermission currentAccessPermission = new AccessPermission(accessBytes);
            currentAccessPermission.setReadOnly();
            this.setCurrentAccessPermission(currentAccessPermission);
            final byte[] sha1Input = new byte[recipientFieldsLength + 20];
            System.arraycopy(envelopedData, 0, sha1Input, 0, 20);
            int sha1InputOffset = 20;
            for (final byte[] recipientFieldsByte : recipientFieldsBytes) {
                System.arraycopy(recipientFieldsByte, 0, sha1Input, sha1InputOffset, recipientFieldsByte.length);
                sha1InputOffset += recipientFieldsByte.length;
            }
            byte[] mdResult;
            if (encryption.getVersion() == 4 || encryption.getVersion() == 5) {
                if (encryption.getVersion() == 4) {
                    mdResult = MessageDigests.getSHA1().digest(sha1Input);
                }
                else {
                    mdResult = MessageDigests.getSHA256().digest(sha1Input);
                }
                if (defaultCryptFilterDictionary != null) {
                    final COSName cryptFilterMethod = defaultCryptFilterDictionary.getCryptFilterMethod();
                    this.setAES(COSName.AESV2.equals(cryptFilterMethod) || COSName.AESV3.equals(cryptFilterMethod));
                }
            }
            else {
                mdResult = MessageDigests.getSHA1().digest(sha1Input);
            }
            this.setEncryptionKey(new byte[this.getKeyLength() / 8]);
            System.arraycopy(mdResult, 0, this.getEncryptionKey(), 0, this.getKeyLength() / 8);
        }
        catch (final CMSException e) {
            throw new IOException(e);
        }
        catch (final KeyStoreException e2) {
            throw new IOException(e2);
        }
        catch (final CertificateEncodingException e3) {
            throw new IOException(e3);
        }
    }
    
    private void appendCertInfo(final StringBuilder extraInfo, final KeyTransRecipientId ktRid, final X509Certificate certificate, final X509CertificateHolder materialCert) {
        final BigInteger ridSerialNumber = ktRid.getSerialNumber();
        if (ridSerialNumber != null) {
            String certSerial = "unknown";
            final BigInteger certSerialNumber = certificate.getSerialNumber();
            if (certSerialNumber != null) {
                certSerial = certSerialNumber.toString(16);
            }
            extraInfo.append("serial-#: rid ");
            extraInfo.append(ridSerialNumber.toString(16));
            extraInfo.append(" vs. cert ");
            extraInfo.append(certSerial);
            extraInfo.append(" issuer: rid '");
            extraInfo.append(ktRid.getIssuer());
            extraInfo.append("' vs. cert '");
            extraInfo.append((materialCert == null) ? "null" : materialCert.getIssuer());
            extraInfo.append("' ");
        }
    }
    
    @Override
    public void prepareDocumentForEncryption(final PDDocument doc) throws IOException {
        try {
            PDEncryption dictionary = doc.getEncryption();
            if (dictionary == null) {
                dictionary = new PDEncryption();
            }
            dictionary.setFilter("Adobe.PubSec");
            dictionary.setLength(this.getKeyLength());
            final int version = this.computeVersionNumber();
            dictionary.setVersion(version);
            dictionary.removeV45filters();
            final byte[] seed = new byte[20];
            KeyGenerator key;
            try {
                key = KeyGenerator.getInstance("AES");
            }
            catch (final NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
            key.init(192, new SecureRandom());
            final SecretKey sk = key.generateKey();
            System.arraycopy(sk.getEncoded(), 0, seed, 0, 20);
            final byte[][] recipientsFields = this.computeRecipientsField(seed);
            int shaInputLength = seed.length;
            for (final byte[] field : recipientsFields) {
                shaInputLength += field.length;
            }
            final byte[] shaInput = new byte[shaInputLength];
            System.arraycopy(seed, 0, shaInput, 0, 20);
            int shaInputOffset = 20;
            for (final byte[] recipientsField : recipientsFields) {
                System.arraycopy(recipientsField, 0, shaInput, shaInputOffset, recipientsField.length);
                shaInputOffset += recipientsField.length;
            }
            byte[] mdResult = null;
            switch (version) {
                case 4: {
                    dictionary.setSubFilter("adbe.pkcs7.s5");
                    mdResult = MessageDigests.getSHA1().digest(shaInput);
                    this.prepareEncryptionDictAES(dictionary, COSName.AESV2, recipientsFields);
                    break;
                }
                case 5: {
                    dictionary.setSubFilter("adbe.pkcs7.s5");
                    mdResult = MessageDigests.getSHA256().digest(shaInput);
                    this.prepareEncryptionDictAES(dictionary, COSName.AESV3, recipientsFields);
                    break;
                }
                default: {
                    dictionary.setSubFilter("adbe.pkcs7.s4");
                    mdResult = MessageDigests.getSHA1().digest(shaInput);
                    dictionary.setRecipients(recipientsFields);
                    break;
                }
            }
            this.setEncryptionKey(new byte[this.getKeyLength() / 8]);
            System.arraycopy(mdResult, 0, this.getEncryptionKey(), 0, this.getKeyLength() / 8);
            doc.setEncryptionDictionary(dictionary);
            doc.getDocument().setEncryptionDictionary(dictionary.getCOSObject());
        }
        catch (final GeneralSecurityException e2) {
            throw new IOException(e2);
        }
    }
    
    private void prepareEncryptionDictAES(final PDEncryption encryptionDictionary, final COSName aesVName, final byte[][] recipients) {
        final PDCryptFilterDictionary cryptFilterDictionary = new PDCryptFilterDictionary();
        cryptFilterDictionary.setCryptFilterMethod(aesVName);
        cryptFilterDictionary.setLength(this.getKeyLength());
        final COSArray array = new COSArray();
        for (final byte[] recipient : recipients) {
            array.add(new COSString(recipient));
        }
        cryptFilterDictionary.getCOSObject().setItem(COSName.RECIPIENTS, array);
        array.setDirect(true);
        encryptionDictionary.setDefaultCryptFilterDictionary(cryptFilterDictionary);
        encryptionDictionary.setStreamFilterName(COSName.DEFAULT_CRYPT_FILTER);
        encryptionDictionary.setStringFilterName(COSName.DEFAULT_CRYPT_FILTER);
        cryptFilterDictionary.getCOSObject().setDirect(true);
        this.setAES(true);
    }
    
    private byte[][] computeRecipientsField(final byte[] seed) throws GeneralSecurityException, IOException {
        final PublicKeyProtectionPolicy protectionPolicy = (PublicKeyProtectionPolicy)this.getProtectionPolicy();
        final byte[][] recipientsField = new byte[protectionPolicy.getNumberOfRecipients()][];
        final Iterator<PublicKeyRecipient> it = protectionPolicy.getRecipientsIterator();
        int i = 0;
        while (it.hasNext()) {
            final PublicKeyRecipient recipient = it.next();
            final X509Certificate certificate = recipient.getX509();
            final int permission = recipient.getPermission().getPermissionBytesForPublicKey();
            final byte[] pkcs7input = new byte[24];
            final byte one = (byte)permission;
            final byte two = (byte)(permission >>> 8);
            final byte three = (byte)(permission >>> 16);
            final byte four = (byte)(permission >>> 24);
            System.arraycopy(seed, 0, pkcs7input, 0, 20);
            pkcs7input[20] = four;
            pkcs7input[21] = three;
            pkcs7input[22] = two;
            pkcs7input[23] = one;
            final ASN1Primitive obj = this.createDERForRecipient(pkcs7input, certificate);
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            obj.encodeTo(baos, "DER");
            recipientsField[i] = baos.toByteArray();
            ++i;
        }
        return recipientsField;
    }
    
    private ASN1Primitive createDERForRecipient(final byte[] in, final X509Certificate cert) throws IOException, GeneralSecurityException {
        final String algorithm = PKCSObjectIdentifiers.RC2_CBC.getId();
        AlgorithmParameterGenerator apg;
        KeyGenerator keygen;
        Cipher cipher;
        try {
            apg = AlgorithmParameterGenerator.getInstance(algorithm, SecurityProvider.getProvider());
            keygen = KeyGenerator.getInstance(algorithm, SecurityProvider.getProvider());
            cipher = Cipher.getInstance(algorithm, SecurityProvider.getProvider());
        }
        catch (final NoSuchAlgorithmException e) {
            throw new IOException("Could not find a suitable javax.crypto provider for algorithm " + algorithm + "; possible reason: using an unsigned .jar file", e);
        }
        catch (final NoSuchPaddingException e2) {
            throw new RuntimeException("Could not find a suitable javax.crypto provider", e2);
        }
        final AlgorithmParameters parameters = apg.generateParameters();
        final ASN1InputStream input = new ASN1InputStream(parameters.getEncoded("ASN.1"));
        final ASN1Primitive object = input.readObject();
        input.close();
        keygen.init(128);
        final SecretKey secretkey = keygen.generateKey();
        cipher.init(1, secretkey, parameters);
        final byte[] bytes = cipher.doFinal(in);
        final KeyTransRecipientInfo recipientInfo = this.computeRecipientInfo(cert, secretkey.getEncoded());
        final DERSet set = new DERSet(new RecipientInfo(recipientInfo));
        final AlgorithmIdentifier algorithmId = new AlgorithmIdentifier(new ASN1ObjectIdentifier(algorithm), object);
        final EncryptedContentInfo encryptedInfo = new EncryptedContentInfo(PKCSObjectIdentifiers.data, algorithmId, new DEROctetString(bytes));
        final EnvelopedData enveloped = new EnvelopedData(null, set, encryptedInfo, (ASN1Set)null);
        final ContentInfo contentInfo = new ContentInfo(PKCSObjectIdentifiers.envelopedData, enveloped);
        return contentInfo.toASN1Primitive();
    }
    
    private KeyTransRecipientInfo computeRecipientInfo(final X509Certificate x509certificate, final byte[] abyte0) throws IOException, CertificateEncodingException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
        final ASN1InputStream input = new ASN1InputStream(x509certificate.getTBSCertificate());
        final TBSCertificate certificate = TBSCertificate.getInstance(input.readObject());
        input.close();
        final AlgorithmIdentifier algorithmId = certificate.getSubjectPublicKeyInfo().getAlgorithm();
        final IssuerAndSerialNumber serial = new IssuerAndSerialNumber(certificate.getIssuer(), certificate.getSerialNumber().getValue());
        Cipher cipher;
        try {
            cipher = Cipher.getInstance(algorithmId.getAlgorithm().getId(), SecurityProvider.getProvider());
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException("Could not find a suitable javax.crypto provider", e);
        }
        catch (final NoSuchPaddingException e2) {
            throw new RuntimeException("Could not find a suitable javax.crypto provider", e2);
        }
        cipher.init(1, x509certificate.getPublicKey());
        final DEROctetString octets = new DEROctetString(cipher.doFinal(abyte0));
        final RecipientIdentifier recipientId = new RecipientIdentifier(serial);
        return new KeyTransRecipientInfo(recipientId, algorithmId, octets);
    }
}
