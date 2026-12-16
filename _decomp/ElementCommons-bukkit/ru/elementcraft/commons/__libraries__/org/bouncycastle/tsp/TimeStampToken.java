// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.IssuerSerial;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerInformationVerifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509AttributeCertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CRLHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Store;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AttributeTable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerId;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.Attribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSTypedData;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ess.ESSCertIDv2;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ess.SigningCertificateV2;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ess.ESSCertID;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ess.SigningCertificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.tsp.TSTInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.SignerInformation;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;

public class TimeStampToken
{
    CMSSignedData tsToken;
    SignerInformation tsaSignerInfo;
    Date genTime;
    TimeStampTokenInfo tstInfo;
    CertID certID;
    
    public TimeStampToken(final ContentInfo contentInfo) throws TSPException, IOException {
        this(getSignedData(contentInfo));
    }
    
    private static CMSSignedData getSignedData(final ContentInfo contentInfo) throws TSPException {
        try {
            return new CMSSignedData(contentInfo);
        }
        catch (final CMSException ex) {
            throw new TSPException("TSP parsing error: " + ex.getMessage(), ex.getCause());
        }
    }
    
    public TimeStampToken(final CMSSignedData tsToken) throws TSPException, IOException {
        this.tsToken = tsToken;
        if (!this.tsToken.getSignedContentTypeOID().equals(PKCSObjectIdentifiers.id_ct_TSTInfo.getId())) {
            throw new TSPValidationException("ContentInfo object not for a time stamp.");
        }
        final Collection<SignerInformation> signers = this.tsToken.getSignerInfos().getSigners();
        if (signers.size() != 1) {
            throw new IllegalArgumentException("Time-stamp token signed by " + signers.size() + " signers, but it must contain just the TSA signature.");
        }
        this.tsaSignerInfo = signers.iterator().next();
        try {
            final CMSTypedData signedContent = this.tsToken.getSignedContent();
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            signedContent.write(byteArrayOutputStream);
            this.tstInfo = new TimeStampTokenInfo(TSTInfo.getInstance(ASN1Primitive.fromByteArray(byteArrayOutputStream.toByteArray())));
            final Attribute value = this.tsaSignerInfo.getSignedAttributes().get(PKCSObjectIdentifiers.id_aa_signingCertificate);
            if (value != null) {
                this.certID = new CertID(ESSCertID.getInstance(SigningCertificate.getInstance(value.getAttrValues().getObjectAt(0)).getCerts()[0]));
            }
            else {
                final Attribute value2 = this.tsaSignerInfo.getSignedAttributes().get(PKCSObjectIdentifiers.id_aa_signingCertificateV2);
                if (value2 == null) {
                    throw new TSPValidationException("no signing certificate attribute found, time stamp invalid.");
                }
                this.certID = new CertID(ESSCertIDv2.getInstance(SigningCertificateV2.getInstance(value2.getAttrValues().getObjectAt(0)).getCerts()[0]));
            }
        }
        catch (final CMSException ex) {
            throw new TSPException(ex.getMessage(), ex.getUnderlyingException());
        }
    }
    
    public TimeStampTokenInfo getTimeStampInfo() {
        return this.tstInfo;
    }
    
    public SignerId getSID() {
        return this.tsaSignerInfo.getSID();
    }
    
    public AttributeTable getSignedAttributes() {
        return this.tsaSignerInfo.getSignedAttributes();
    }
    
    public AttributeTable getUnsignedAttributes() {
        return this.tsaSignerInfo.getUnsignedAttributes();
    }
    
    public Store<X509CertificateHolder> getCertificates() {
        return this.tsToken.getCertificates();
    }
    
    public Store<X509CRLHolder> getCRLs() {
        return this.tsToken.getCRLs();
    }
    
    public Store<X509AttributeCertificateHolder> getAttributeCertificates() {
        return this.tsToken.getAttributeCertificates();
    }
    
    public void validate(final SignerInformationVerifier signerInformationVerifier) throws TSPException, TSPValidationException {
        if (!signerInformationVerifier.hasAssociatedCertificate()) {
            throw new IllegalArgumentException("verifier provider needs an associated certificate");
        }
        try {
            final X509CertificateHolder associatedCertificate = signerInformationVerifier.getAssociatedCertificate();
            final DigestCalculator digestCalculator = signerInformationVerifier.getDigestCalculator(this.certID.getHashAlgorithm());
            final OutputStream outputStream = digestCalculator.getOutputStream();
            outputStream.write(associatedCertificate.getEncoded());
            outputStream.close();
            if (!Arrays.constantTimeAreEqual(this.certID.getCertHash(), digestCalculator.getDigest())) {
                throw new TSPValidationException("certificate hash does not match certID hash.");
            }
            if (this.certID.getIssuerSerial() != null) {
                final IssuerAndSerialNumber issuerAndSerialNumber = new IssuerAndSerialNumber(associatedCertificate.toASN1Structure());
                if (!this.certID.getIssuerSerial().getSerial().equals(issuerAndSerialNumber.getSerialNumber())) {
                    throw new TSPValidationException("certificate serial number does not match certID for signature.");
                }
                final GeneralName[] names = this.certID.getIssuerSerial().getIssuer().getNames();
                boolean b = false;
                for (int i = 0; i != names.length; ++i) {
                    if (names[i].getTagNo() == 4 && X500Name.getInstance(names[i].getName()).equals(X500Name.getInstance(issuerAndSerialNumber.getName()))) {
                        b = true;
                        break;
                    }
                }
                if (!b) {
                    throw new TSPValidationException("certificate name does not match certID for signature. ");
                }
            }
            TSPUtil.validateCertificate(associatedCertificate);
            if (!associatedCertificate.isValidOn(this.tstInfo.getGenTime())) {
                throw new TSPValidationException("certificate not valid when time stamp created.");
            }
            if (!this.tsaSignerInfo.verify(signerInformationVerifier)) {
                throw new TSPValidationException("signature not created by certificate.");
            }
        }
        catch (final CMSException obj) {
            if (obj.getUnderlyingException() != null) {
                throw new TSPException(obj.getMessage(), obj.getUnderlyingException());
            }
            throw new TSPException("CMS exception: " + obj, obj);
        }
        catch (final IOException obj2) {
            throw new TSPException("problem processing certificate: " + obj2, obj2);
        }
        catch (final OperatorCreationException ex) {
            throw new TSPException("unable to create digest: " + ex.getMessage(), ex);
        }
    }
    
    public boolean isSignatureValid(final SignerInformationVerifier signerInformationVerifier) throws TSPException {
        try {
            return this.tsaSignerInfo.verify(signerInformationVerifier);
        }
        catch (final CMSException obj) {
            if (obj.getUnderlyingException() != null) {
                throw new TSPException(obj.getMessage(), obj.getUnderlyingException());
            }
            throw new TSPException("CMS exception: " + obj, obj);
        }
    }
    
    public CMSSignedData toCMSSignedData() {
        return this.tsToken;
    }
    
    public byte[] getEncoded() throws IOException {
        return this.tsToken.getEncoded("DL");
    }
    
    public byte[] getEncoded(final String s) throws IOException {
        return this.tsToken.getEncoded(s);
    }
    
    private class CertID
    {
        private ESSCertID certID;
        private ESSCertIDv2 certIDv2;
        
        CertID(final ESSCertID certID) {
            this.certID = certID;
            this.certIDv2 = null;
        }
        
        CertID(final ESSCertIDv2 certIDv2) {
            this.certIDv2 = certIDv2;
            this.certID = null;
        }
        
        public AlgorithmIdentifier getHashAlgorithm() {
            if (this.certID != null) {
                return new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1);
            }
            return this.certIDv2.getHashAlgorithm();
        }
        
        public byte[] getCertHash() {
            if (this.certID != null) {
                return this.certID.getCertHash();
            }
            return this.certIDv2.getCertHash();
        }
        
        public IssuerSerial getIssuerSerial() {
            if (this.certID != null) {
                return this.certID.getIssuerSerial();
            }
            return this.certIDv2.getIssuerSerial();
        }
    }
}
