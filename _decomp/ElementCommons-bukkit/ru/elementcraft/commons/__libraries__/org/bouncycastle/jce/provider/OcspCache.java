// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.provider;

import java.util.Collections;
import java.util.WeakHashMap;
import java.io.InputStream;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Signature;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1GeneralizedTime;
import java.io.IOException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.ResponseBytes;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.Streams;
import java.net.HttpURLConnection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.OCSPRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.TBSRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.OCSPObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Request;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import java.net.MalformedURLException;
import java.security.cert.CertPathValidatorException;
import java.text.ParseException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.SingleResponse;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.ResponseData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import java.security.cert.Extension;
import java.util.List;
import java.security.cert.X509Certificate;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.OCSPResponse;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.CertID;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Map;

class OcspCache
{
    private static final int DEFAULT_TIMEOUT = 15000;
    private static final int DEFAULT_MAX_RESPONSE_SIZE = 32768;
    private static Map<URI, WeakReference<Map<CertID, OCSPResponse>>> cache;
    
    static OCSPResponse getOcspResponse(final CertID certID, final PKIXCertRevocationCheckerParameters pkixCertRevocationCheckerParameters, final URI uri, final X509Certificate x509Certificate, final List<Extension> list, final JcaJceHelper jcaJceHelper) throws CertPathValidatorException {
        Map<K, OCSPResponse> map = null;
        final WeakReference weakReference = OcspCache.cache.get(uri);
        if (weakReference != null) {
            map = (Map)weakReference.get();
        }
        if (map != null) {
            OCSPResponse ocspResponse = map.get(certID);
            if (ocspResponse != null) {
                final ASN1Sequence responses = ResponseData.getInstance(BasicOCSPResponse.getInstance(ASN1OctetString.getInstance(ocspResponse.getResponseBytes().getResponse()).getOctets()).getTbsResponseData()).getResponses();
                for (int i = 0; i != responses.size(); ++i) {
                    final SingleResponse instance = SingleResponse.getInstance(responses.getObjectAt(i));
                    if (certID.equals(instance.getCertID())) {
                        final ASN1GeneralizedTime nextUpdate = instance.getNextUpdate();
                        try {
                            if (nextUpdate != null && pkixCertRevocationCheckerParameters.getValidDate().after(nextUpdate.getDate())) {
                                map.remove(certID);
                                ocspResponse = null;
                            }
                        }
                        catch (final ParseException ex) {
                            map.remove(certID);
                            ocspResponse = null;
                        }
                    }
                }
                if (ocspResponse != null) {
                    return ocspResponse;
                }
            }
        }
        URL url;
        try {
            url = uri.toURL();
        }
        catch (final MalformedURLException cause) {
            throw new CertPathValidatorException("configuration error: " + cause.getMessage(), cause, pkixCertRevocationCheckerParameters.getCertPath(), pkixCertRevocationCheckerParameters.getIndex());
        }
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        asn1EncodableVector.add(new Request(certID, null));
        final ASN1EncodableVector asn1EncodableVector2 = new ASN1EncodableVector();
        byte[] array = null;
        for (int j = 0; j != list.size(); ++j) {
            final Extension extension = list.get(j);
            final byte[] value = extension.getValue();
            if (OCSPObjectIdentifiers.id_pkix_ocsp_nonce.getId().equals(extension.getId())) {
                array = value;
            }
            asn1EncodableVector2.add(new ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extension(new ASN1ObjectIdentifier(extension.getId()), extension.isCritical(), value));
        }
        final TBSRequest tbsRequest = new TBSRequest(null, new DERSequence(asn1EncodableVector), Extensions.getInstance(new DERSequence(asn1EncodableVector2)));
        final Signature signature = null;
        try {
            final byte[] encoded = new OCSPRequest(tbsRequest, signature).getEncoded();
            final HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-type", "application/ocsp-request");
            httpURLConnection.setRequestProperty("Content-length", String.valueOf(encoded.length));
            final OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(encoded);
            outputStream.flush();
            final InputStream inputStream = httpURLConnection.getInputStream();
            int contentLength = httpURLConnection.getContentLength();
            if (contentLength < 0) {
                contentLength = 32768;
            }
            final OCSPResponse instance2 = OCSPResponse.getInstance(Streams.readAllLimited(inputStream, contentLength));
            if (0 != instance2.getResponseStatus().getIntValue()) {
                throw new CertPathValidatorException("OCSP responder failed: " + instance2.getResponseStatus().getValue(), null, pkixCertRevocationCheckerParameters.getCertPath(), pkixCertRevocationCheckerParameters.getIndex());
            }
            boolean validatedOcspResponse = false;
            final ResponseBytes instance3 = ResponseBytes.getInstance(instance2.getResponseBytes());
            if (instance3.getResponseType().equals(OCSPObjectIdentifiers.id_pkix_ocsp_basic)) {
                validatedOcspResponse = ProvOcspRevocationChecker.validatedOcspResponse(BasicOCSPResponse.getInstance(instance3.getResponse().getOctets()), pkixCertRevocationCheckerParameters, array, x509Certificate, jcaJceHelper);
            }
            if (!validatedOcspResponse) {
                throw new CertPathValidatorException("OCSP response failed to validate", null, pkixCertRevocationCheckerParameters.getCertPath(), pkixCertRevocationCheckerParameters.getIndex());
            }
            final WeakReference weakReference2 = OcspCache.cache.get(uri);
            if (weakReference2 != null) {
                ((Map)weakReference2.get()).put(certID, instance2);
            }
            else {
                final HashMap referent = new HashMap();
                referent.put(certID, instance2);
                OcspCache.cache.put(uri, new WeakReference<Map<CertID, OCSPResponse>>(referent));
            }
            return instance2;
        }
        catch (final IOException cause2) {
            throw new CertPathValidatorException("configuration error: " + cause2.getMessage(), cause2, pkixCertRevocationCheckerParameters.getCertPath(), pkixCertRevocationCheckerParameters.getIndex());
        }
    }
    
    static {
        OcspCache.cache = Collections.synchronizedMap(new WeakHashMap<URI, WeakReference<Map<CertID, OCSPResponse>>>());
    }
}
