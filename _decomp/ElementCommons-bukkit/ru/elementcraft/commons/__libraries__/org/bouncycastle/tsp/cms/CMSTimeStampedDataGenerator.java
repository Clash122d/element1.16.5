// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.Evidence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampTokenEvidence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERIA5String;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampAndCRL;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.BEROctetString;
import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.TimeStampToken;

public class CMSTimeStampedDataGenerator extends CMSTimeStampedGenerator
{
    public CMSTimeStampedData generate(final TimeStampToken timeStampToken) throws CMSException {
        return this.generate(timeStampToken, (InputStream)null);
    }
    
    public CMSTimeStampedData generate(final TimeStampToken timeStampToken, final byte[] buf) throws CMSException {
        return this.generate(timeStampToken, new ByteArrayInputStream(buf));
    }
    
    public CMSTimeStampedData generate(final TimeStampToken timeStampToken, final InputStream inputStream) throws CMSException {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (inputStream != null) {
            try {
                Streams.pipeAll(inputStream, byteArrayOutputStream);
            }
            catch (final IOException ex) {
                throw new CMSException("exception encapsulating content: " + ex.getMessage(), ex);
            }
        }
        ASN1OctetString asn1OctetString = null;
        if (byteArrayOutputStream.size() != 0) {
            asn1OctetString = new BEROctetString(byteArrayOutputStream.toByteArray());
        }
        final TimeStampAndCRL timeStampAndCRL = new TimeStampAndCRL(timeStampToken.toCMSSignedData().toASN1Structure());
        DERIA5String deria5String = null;
        if (this.dataUri != null) {
            deria5String = new DERIA5String(this.dataUri.toString());
        }
        return new CMSTimeStampedData(new ContentInfo(CMSObjectIdentifiers.timestampedData, new TimeStampedData(deria5String, this.metaData, asn1OctetString, new Evidence(new TimeStampTokenEvidence(timeStampAndCRL)))));
    }
}
