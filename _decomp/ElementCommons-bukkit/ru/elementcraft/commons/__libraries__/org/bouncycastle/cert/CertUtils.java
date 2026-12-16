// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert;

import java.util.ArrayList;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extension;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERNull;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Properties;
import java.text.ParseException;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1GeneralizedTime;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.ExtensionsGenerator;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.CertificateList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AttributeCertificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.TBSCertList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AttributeCertificateInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.TBSCertificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentSigner;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.util.List;
import java.util.Set;

class CertUtils
{
    private static Set EMPTY_SET;
    private static List EMPTY_LIST;
    
    static ASN1Primitive parseNonEmptyASN1(final byte[] array) throws IOException {
        final ASN1Primitive fromByteArray = ASN1Primitive.fromByteArray(array);
        if (fromByteArray == null) {
            throw new IOException("no content found");
        }
        return fromByteArray;
    }
    
    static X509CertificateHolder generateFullCert(final ContentSigner contentSigner, final TBSCertificate tbsCertificate) {
        try {
            return new X509CertificateHolder(generateStructure(tbsCertificate, contentSigner.getAlgorithmIdentifier(), generateSig(contentSigner, tbsCertificate)));
        }
        catch (final IOException ex) {
            throw new IllegalStateException("cannot produce certificate signature");
        }
    }
    
    static X509AttributeCertificateHolder generateFullAttrCert(final ContentSigner contentSigner, final AttributeCertificateInfo attributeCertificateInfo) {
        try {
            return new X509AttributeCertificateHolder(generateAttrStructure(attributeCertificateInfo, contentSigner.getAlgorithmIdentifier(), generateSig(contentSigner, attributeCertificateInfo)));
        }
        catch (final IOException ex) {
            throw new IllegalStateException("cannot produce attribute certificate signature");
        }
    }
    
    static X509CRLHolder generateFullCRL(final ContentSigner contentSigner, final TBSCertList list) {
        try {
            return new X509CRLHolder(generateCRLStructure(list, contentSigner.getAlgorithmIdentifier(), generateSig(contentSigner, list)));
        }
        catch (final IOException ex) {
            throw new IllegalStateException("cannot produce certificate signature");
        }
    }
    
    private static byte[] generateSig(final ContentSigner contentSigner, final ASN1Object asn1Object) throws IOException {
        final OutputStream outputStream = contentSigner.getOutputStream();
        asn1Object.encodeTo(outputStream, "DER");
        outputStream.close();
        return contentSigner.getSignature();
    }
    
    private static Certificate generateStructure(final TBSCertificate tbsCertificate, final AlgorithmIdentifier algorithmIdentifier, final byte[] array) {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(tbsCertificate);
        asn1EncodableVector.add(algorithmIdentifier);
        asn1EncodableVector.add(new DERBitString(array));
        return Certificate.getInstance(new DERSequence(asn1EncodableVector));
    }
    
    private static AttributeCertificate generateAttrStructure(final AttributeCertificateInfo attributeCertificateInfo, final AlgorithmIdentifier algorithmIdentifier, final byte[] array) {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(attributeCertificateInfo);
        asn1EncodableVector.add(algorithmIdentifier);
        asn1EncodableVector.add(new DERBitString(array));
        return AttributeCertificate.getInstance(new DERSequence(asn1EncodableVector));
    }
    
    private static CertificateList generateCRLStructure(final TBSCertList list, final AlgorithmIdentifier algorithmIdentifier, final byte[] array) {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(list);
        asn1EncodableVector.add(algorithmIdentifier);
        asn1EncodableVector.add(new DERBitString(array));
        return CertificateList.getInstance(new DERSequence(asn1EncodableVector));
    }
    
    static Set getCriticalExtensionOIDs(final Extensions extensions) {
        if (extensions == null) {
            return CertUtils.EMPTY_SET;
        }
        return Collections.unmodifiableSet((Set<?>)new HashSet<Object>(Arrays.asList(extensions.getCriticalExtensionOIDs())));
    }
    
    static Set getNonCriticalExtensionOIDs(final Extensions extensions) {
        if (extensions == null) {
            return CertUtils.EMPTY_SET;
        }
        return Collections.unmodifiableSet((Set<?>)new HashSet<Object>(Arrays.asList(extensions.getNonCriticalExtensionOIDs())));
    }
    
    static List getExtensionOIDs(final Extensions extensions) {
        if (extensions == null) {
            return CertUtils.EMPTY_LIST;
        }
        return Collections.unmodifiableList((List<?>)Arrays.asList((T[])extensions.getExtensionOIDs()));
    }
    
    static void addExtension(final ExtensionsGenerator extensionsGenerator, final ASN1ObjectIdentifier asn1ObjectIdentifier, final boolean b, final ASN1Encodable asn1Encodable) throws CertIOException {
        try {
            extensionsGenerator.addExtension(asn1ObjectIdentifier, b, asn1Encodable);
        }
        catch (final IOException ex) {
            throw new CertIOException("cannot encode extension: " + ex.getMessage(), ex);
        }
    }
    
    static DERBitString booleanToBitString(final boolean[] array) {
        final byte[] array2 = new byte[(array.length + 7) / 8];
        for (int i = 0; i != array.length; ++i) {
            final byte[] array3 = array2;
            final int n = i / 8;
            array3[n] |= (byte)(array[i] ? (1 << 7 - i % 8) : 0);
        }
        final int n2 = array.length % 8;
        if (n2 == 0) {
            return new DERBitString(array2);
        }
        return new DERBitString(array2, 8 - n2);
    }
    
    static boolean[] bitStringToBoolean(final DERBitString derBitString) {
        if (derBitString != null) {
            final byte[] bytes = derBitString.getBytes();
            final boolean[] array = new boolean[bytes.length * 8 - derBitString.getPadBits()];
            for (int i = 0; i != array.length; ++i) {
                array[i] = ((bytes[i / 8] & 128 >>> i % 8) != 0x0);
            }
            return array;
        }
        return null;
    }
    
    static Date recoverDate(final ASN1GeneralizedTime asn1GeneralizedTime) {
        try {
            return asn1GeneralizedTime.getDate();
        }
        catch (final ParseException ex) {
            throw new IllegalStateException("unable to recover date: " + ex.getMessage());
        }
    }
    
    static boolean isAlgIdEqual(final AlgorithmIdentifier algorithmIdentifier, final AlgorithmIdentifier algorithmIdentifier2) {
        if (!algorithmIdentifier.getAlgorithm().equals(algorithmIdentifier2.getAlgorithm())) {
            return false;
        }
        if (Properties.isOverrideSet("ru.elementcraft.commons.__libraries__.org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            if (algorithmIdentifier.getParameters() == null) {
                return algorithmIdentifier2.getParameters() == null || algorithmIdentifier2.getParameters().equals(DERNull.INSTANCE);
            }
            if (algorithmIdentifier2.getParameters() == null) {
                return algorithmIdentifier.getParameters() == null || algorithmIdentifier.getParameters().equals(DERNull.INSTANCE);
            }
        }
        if (algorithmIdentifier.getParameters() != null) {
            return algorithmIdentifier.getParameters().equals(algorithmIdentifier2.getParameters());
        }
        return algorithmIdentifier2.getParameters() == null || algorithmIdentifier2.getParameters().equals(algorithmIdentifier.getParameters());
    }
    
    static ExtensionsGenerator doReplaceExtension(ExtensionsGenerator extensionsGenerator, final Extension extension) {
        boolean b = false;
        final Extensions generate = extensionsGenerator.generate();
        extensionsGenerator = new ExtensionsGenerator();
        final Enumeration oids = generate.oids();
        while (oids.hasMoreElements()) {
            final ASN1ObjectIdentifier asn1ObjectIdentifier = oids.nextElement();
            if (asn1ObjectIdentifier.equals(extension.getExtnId())) {
                b = true;
                extensionsGenerator.addExtension(extension);
            }
            else {
                extensionsGenerator.addExtension(generate.getExtension(asn1ObjectIdentifier));
            }
        }
        if (!b) {
            throw new IllegalArgumentException("replace - original extension (OID = " + extension.getExtnId() + ") not found");
        }
        return extensionsGenerator;
    }
    
    static ExtensionsGenerator doRemoveExtension(ExtensionsGenerator extensionsGenerator, final ASN1ObjectIdentifier obj) {
        boolean b = false;
        final Extensions generate = extensionsGenerator.generate();
        extensionsGenerator = new ExtensionsGenerator();
        final Enumeration oids = generate.oids();
        while (oids.hasMoreElements()) {
            final ASN1ObjectIdentifier asn1ObjectIdentifier = oids.nextElement();
            if (asn1ObjectIdentifier.equals(obj)) {
                b = true;
            }
            else {
                extensionsGenerator.addExtension(generate.getExtension(asn1ObjectIdentifier));
            }
        }
        if (!b) {
            throw new IllegalArgumentException("remove - extension (OID = " + obj + ") not found");
        }
        return extensionsGenerator;
    }
    
    static {
        CertUtils.EMPTY_SET = Collections.unmodifiableSet((Set<?>)new HashSet<Object>());
        CertUtils.EMPTY_LIST = Collections.unmodifiableList((List<?>)new ArrayList<Object>());
    }
}
