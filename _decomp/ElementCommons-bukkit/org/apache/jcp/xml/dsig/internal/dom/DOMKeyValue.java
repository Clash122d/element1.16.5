// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.security.spec.ECPublicKeySpec;
import javax.xml.crypto.XMLCryptoContext;
import java.util.Arrays;
import java.io.IOException;
import java.security.spec.ECField;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.interfaces.ECPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import org.apache.xml.security.utils.XMLUtils;
import java.math.BigInteger;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Node;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Element;
import java.security.KeyException;
import javax.xml.crypto.dsig.keyinfo.KeyValue;
import java.security.PublicKey;

public abstract class DOMKeyValue<K extends PublicKey> extends DOMStructure implements KeyValue
{
    private static final String XMLDSIG_11_XMLNS = "http://www.w3.org/2009/xmldsig11#";
    private final K publicKey;
    
    public DOMKeyValue(final K key) throws KeyException {
        if (key == null) {
            throw new NullPointerException("key cannot be null");
        }
        this.publicKey = key;
    }
    
    public DOMKeyValue(final Element kvtElem) throws MarshalException {
        this.publicKey = this.unmarshalKeyValue(kvtElem);
    }
    
    static KeyValue unmarshal(final Element kvElem) throws MarshalException {
        final Element kvtElem = DOMUtils.getFirstChildElement(kvElem);
        if (kvtElem == null) {
            throw new MarshalException("KeyValue must contain at least one type");
        }
        final String namespace = kvtElem.getNamespaceURI();
        if ("DSAKeyValue".equals(kvtElem.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
            return new DSA(kvtElem);
        }
        if ("RSAKeyValue".equals(kvtElem.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
            return new RSA(kvtElem);
        }
        if ("ECKeyValue".equals(kvtElem.getLocalName()) && "http://www.w3.org/2009/xmldsig11#".equals(namespace)) {
            return new EC(kvtElem);
        }
        return new Unknown(kvtElem);
    }
    
    @Override
    public PublicKey getPublicKey() throws KeyException {
        if (this.publicKey == null) {
            throw new KeyException("can't convert KeyValue to PublicKey");
        }
        return this.publicKey;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element kvElem = DOMUtils.createElement(ownerDoc, "KeyValue", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        this.marshalPublicKey(kvElem, ownerDoc, dsPrefix, context);
        parent.appendChild(kvElem);
    }
    
    abstract void marshalPublicKey(final Node p0, final Document p1, final String p2, final DOMCryptoContext p3) throws MarshalException;
    
    abstract K unmarshalKeyValue(final Element p0) throws MarshalException;
    
    private static PublicKey generatePublicKey(final KeyFactory kf, final KeySpec keyspec) {
        try {
            return kf.generatePublic(keyspec);
        }
        catch (final InvalidKeySpecException e) {
            return null;
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyValue)) {
            return false;
        }
        try {
            final KeyValue kv = (KeyValue)obj;
            if (this.publicKey == null) {
                if (kv.getPublicKey() != null) {
                    return false;
                }
            }
            else if (!this.publicKey.equals(kv.getPublicKey())) {
                return false;
            }
        }
        catch (final KeyException ke) {
            return false;
        }
        return true;
    }
    
    public static BigInteger decode(final Element elem) throws MarshalException {
        try {
            final String base64str = elem.getFirstChild().getNodeValue();
            return new BigInteger(1, XMLUtils.decode(base64str));
        }
        catch (final Exception ex) {
            throw new MarshalException(ex);
        }
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.publicKey != null) {
            result = 31 * result + this.publicKey.hashCode();
        }
        return result;
    }
    
    private static BigInteger bigInt(final String s) {
        return new BigInteger(s, 16);
    }
    
    static final class RSA extends DOMKeyValue<RSAPublicKey>
    {
        private DOMCryptoBinary modulus;
        private DOMCryptoBinary exponent;
        private KeyFactory rsakf;
        
        RSA(final RSAPublicKey key) throws KeyException {
            super(key);
            final RSAPublicKey rkey = key;
            this.exponent = new DOMCryptoBinary(rkey.getPublicExponent());
            this.modulus = new DOMCryptoBinary(rkey.getModulus());
        }
        
        RSA(final Element elem) throws MarshalException {
            super(elem);
        }
        
        @Override
        void marshalPublicKey(final Node parent, final Document doc, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
            final Element rsaElem = DOMUtils.createElement(doc, "RSAKeyValue", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element modulusElem = DOMUtils.createElement(doc, "Modulus", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element exponentElem = DOMUtils.createElement(doc, "Exponent", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            this.modulus.marshal(modulusElem, dsPrefix, context);
            this.exponent.marshal(exponentElem, dsPrefix, context);
            rsaElem.appendChild(modulusElem);
            rsaElem.appendChild(exponentElem);
            parent.appendChild(rsaElem);
        }
        
        @Override
        RSAPublicKey unmarshalKeyValue(final Element kvtElem) throws MarshalException {
            if (this.rsakf == null) {
                try {
                    this.rsakf = KeyFactory.getInstance("RSA");
                }
                catch (final NoSuchAlgorithmException e) {
                    throw new RuntimeException("unable to create RSA KeyFactory: " + e.getMessage());
                }
            }
            final Element modulusElem = DOMUtils.getFirstChildElement(kvtElem, "Modulus", "http://www.w3.org/2000/09/xmldsig#");
            final BigInteger modulus = DOMKeyValue.decode(modulusElem);
            final Element exponentElem = DOMUtils.getNextSiblingElement(modulusElem, "Exponent", "http://www.w3.org/2000/09/xmldsig#");
            final BigInteger exponent = DOMKeyValue.decode(exponentElem);
            final RSAPublicKeySpec spec = new RSAPublicKeySpec(modulus, exponent);
            return (RSAPublicKey)generatePublicKey(this.rsakf, spec);
        }
    }
    
    static final class DSA extends DOMKeyValue<DSAPublicKey>
    {
        private DOMCryptoBinary p;
        private DOMCryptoBinary q;
        private DOMCryptoBinary g;
        private DOMCryptoBinary y;
        private KeyFactory dsakf;
        
        DSA(final DSAPublicKey key) throws KeyException {
            super(key);
            final DSAPublicKey dkey = key;
            final DSAParams params = dkey.getParams();
            this.p = new DOMCryptoBinary(params.getP());
            this.q = new DOMCryptoBinary(params.getQ());
            this.g = new DOMCryptoBinary(params.getG());
            this.y = new DOMCryptoBinary(dkey.getY());
        }
        
        DSA(final Element elem) throws MarshalException {
            super(elem);
        }
        
        @Override
        void marshalPublicKey(final Node parent, final Document doc, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
            final Element dsaElem = DOMUtils.createElement(doc, "DSAKeyValue", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element pElem = DOMUtils.createElement(doc, "P", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element qElem = DOMUtils.createElement(doc, "Q", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element gElem = DOMUtils.createElement(doc, "G", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            final Element yElem = DOMUtils.createElement(doc, "Y", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            this.p.marshal(pElem, dsPrefix, context);
            this.q.marshal(qElem, dsPrefix, context);
            this.g.marshal(gElem, dsPrefix, context);
            this.y.marshal(yElem, dsPrefix, context);
            dsaElem.appendChild(pElem);
            dsaElem.appendChild(qElem);
            dsaElem.appendChild(gElem);
            dsaElem.appendChild(yElem);
            parent.appendChild(dsaElem);
        }
        
        @Override
        DSAPublicKey unmarshalKeyValue(final Element kvtElem) throws MarshalException {
            if (this.dsakf == null) {
                try {
                    this.dsakf = KeyFactory.getInstance("DSA");
                }
                catch (final NoSuchAlgorithmException e) {
                    throw new RuntimeException("unable to create DSA KeyFactory: " + e.getMessage());
                }
            }
            Element curElem = DOMUtils.getFirstChildElement(kvtElem);
            if (curElem == null) {
                throw new MarshalException("KeyValue must contain at least one type");
            }
            BigInteger p = null;
            BigInteger q = null;
            if ("P".equals(curElem.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(curElem.getNamespaceURI())) {
                p = DOMKeyValue.decode(curElem);
                curElem = DOMUtils.getNextSiblingElement(curElem, "Q", "http://www.w3.org/2000/09/xmldsig#");
                q = DOMKeyValue.decode(curElem);
                curElem = DOMUtils.getNextSiblingElement(curElem);
            }
            BigInteger g = null;
            if (curElem != null && "G".equals(curElem.getLocalName()) && "http://www.w3.org/2000/09/xmldsig#".equals(curElem.getNamespaceURI())) {
                g = DOMKeyValue.decode(curElem);
                curElem = DOMUtils.getNextSiblingElement(curElem, "Y", "http://www.w3.org/2000/09/xmldsig#");
            }
            BigInteger y = null;
            if (curElem != null) {
                y = DOMKeyValue.decode(curElem);
                curElem = DOMUtils.getNextSiblingElement(curElem);
            }
            final DSAPublicKeySpec spec = new DSAPublicKeySpec(y, p, q, g);
            return (DSAPublicKey)generatePublicKey(this.dsakf, spec);
        }
    }
    
    static final class EC extends DOMKeyValue<ECPublicKey>
    {
        private byte[] ecPublicKey;
        private KeyFactory eckf;
        private ECParameterSpec ecParams;
        private static final Curve SECP256R1;
        private static final Curve SECP384R1;
        private static final Curve SECP521R1;
        
        private static Curve initializeCurve(final String name, final String oid, final String sfield, final String a, final String b, final String x, final String y, final String n, final int h) {
            final BigInteger p = bigInt(sfield);
            final ECField field = new ECFieldFp(p);
            final EllipticCurve curve = new EllipticCurve(field, bigInt(a), bigInt(b));
            final ECPoint g = new ECPoint(bigInt(x), bigInt(y));
            return new Curve(name, oid, curve, g, bigInt(n), h);
        }
        
        EC(final ECPublicKey ecKey) throws KeyException {
            super(ecKey);
            final ECPoint ecPoint = ecKey.getW();
            this.ecParams = ecKey.getParams();
            this.ecPublicKey = encodePoint(ecPoint, this.ecParams.getCurve());
        }
        
        EC(final Element dmElem) throws MarshalException {
            super(dmElem);
        }
        
        private static ECPoint decodePoint(final byte[] data, final EllipticCurve curve) throws IOException {
            if (data.length == 0 || data[0] != 4) {
                throw new IOException("Only uncompressed point format supported");
            }
            final int n = (data.length - 1) / 2;
            if (n != curve.getField().getFieldSize() + 7 >> 3) {
                throw new IOException("Point does not match field size");
            }
            final byte[] xb = Arrays.copyOfRange(data, 1, 1 + n);
            final byte[] yb = Arrays.copyOfRange(data, n + 1, n + 1 + n);
            return new ECPoint(new BigInteger(1, xb), new BigInteger(1, yb));
        }
        
        private static byte[] encodePoint(final ECPoint point, final EllipticCurve curve) {
            final int n = curve.getField().getFieldSize() + 7 >> 3;
            final byte[] xb = trimZeroes(point.getAffineX().toByteArray());
            final byte[] yb = trimZeroes(point.getAffineY().toByteArray());
            if (xb.length > n || yb.length > n) {
                throw new RuntimeException("Point coordinates do not match field size");
            }
            final byte[] b = new byte[1 + (n << 1)];
            b[0] = 4;
            System.arraycopy(xb, 0, b, n - xb.length + 1, xb.length);
            System.arraycopy(yb, 0, b, b.length - yb.length, yb.length);
            return b;
        }
        
        private static byte[] trimZeroes(final byte[] b) {
            int i;
            for (i = 0; i < b.length - 1 && b[i] == 0; ++i) {}
            if (i == 0) {
                return b;
            }
            return Arrays.copyOfRange(b, i, b.length);
        }
        
        private static String getCurveOid(final ECParameterSpec params) {
            Curve match;
            if (matchCurve(params, EC.SECP256R1)) {
                match = EC.SECP256R1;
            }
            else if (matchCurve(params, EC.SECP384R1)) {
                match = EC.SECP384R1;
            }
            else {
                if (!matchCurve(params, EC.SECP521R1)) {
                    return null;
                }
                match = EC.SECP521R1;
            }
            return match.getObjectId();
        }
        
        private static boolean matchCurve(final ECParameterSpec params, final Curve curve) {
            final int fieldSize = params.getCurve().getField().getFieldSize();
            return curve.getCurve().getField().getFieldSize() == fieldSize && curve.getCurve().equals(params.getCurve()) && curve.getGenerator().equals(params.getGenerator()) && curve.getOrder().equals(params.getOrder()) && curve.getCofactor() == params.getCofactor();
        }
        
        @Override
        void marshalPublicKey(final Node parent, final Document doc, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
            final String prefix = DOMUtils.getNSPrefix(context, "http://www.w3.org/2009/xmldsig11#");
            final Element ecKeyValueElem = DOMUtils.createElement(doc, "ECKeyValue", "http://www.w3.org/2009/xmldsig11#", prefix);
            final Element namedCurveElem = DOMUtils.createElement(doc, "NamedCurve", "http://www.w3.org/2009/xmldsig11#", prefix);
            final Element publicKeyElem = DOMUtils.createElement(doc, "PublicKey", "http://www.w3.org/2009/xmldsig11#", prefix);
            final String oid = getCurveOid(this.ecParams);
            if (oid == null) {
                throw new MarshalException("Invalid ECParameterSpec");
            }
            DOMUtils.setAttribute(namedCurveElem, "URI", "urn:oid:" + oid);
            final String qname = (prefix == null || prefix.length() == 0) ? "xmlns" : ("xmlns:" + prefix);
            namedCurveElem.setAttributeNS("http://www.w3.org/2000/xmlns/", qname, "http://www.w3.org/2009/xmldsig11#");
            ecKeyValueElem.appendChild(namedCurveElem);
            final String encoded = XMLUtils.encodeToString(this.ecPublicKey);
            publicKeyElem.appendChild(DOMUtils.getOwnerDocument(publicKeyElem).createTextNode(encoded));
            ecKeyValueElem.appendChild(publicKeyElem);
            parent.appendChild(ecKeyValueElem);
        }
        
        @Override
        ECPublicKey unmarshalKeyValue(final Element kvtElem) throws MarshalException {
            if (this.eckf == null) {
                try {
                    this.eckf = KeyFactory.getInstance("EC");
                }
                catch (final NoSuchAlgorithmException e) {
                    throw new RuntimeException("unable to create EC KeyFactory: " + e.getMessage());
                }
            }
            ECParameterSpec ecParams = null;
            Element curElem = DOMUtils.getFirstChildElement(kvtElem);
            if (curElem == null) {
                throw new MarshalException("KeyValue must contain at least one type");
            }
            if ("ECParameters".equals(curElem.getLocalName()) && "http://www.w3.org/2009/xmldsig11#".equals(curElem.getNamespaceURI())) {
                throw new UnsupportedOperationException("ECParameters not supported");
            }
            if (!"NamedCurve".equals(curElem.getLocalName()) || !"http://www.w3.org/2009/xmldsig11#".equals(curElem.getNamespaceURI())) {
                throw new MarshalException("Invalid ECKeyValue");
            }
            final String uri = DOMUtils.getAttributeValue(curElem, "URI");
            if (!uri.startsWith("urn:oid:")) {
                throw new MarshalException("Invalid NamedCurve URI");
            }
            final String oid = uri.substring("urn:oid:".length());
            ecParams = getECParameterSpec(oid);
            if (ecParams == null) {
                throw new MarshalException("Invalid curve OID");
            }
            curElem = DOMUtils.getNextSiblingElement(curElem, "PublicKey", "http://www.w3.org/2009/xmldsig11#");
            ECPoint ecPoint = null;
            try {
                final String content = XMLUtils.getFullTextChildrenFromNode(curElem);
                ecPoint = decodePoint(XMLUtils.decode(content), ecParams.getCurve());
            }
            catch (final IOException ioe) {
                throw new MarshalException("Invalid EC Point", ioe);
            }
            final ECPublicKeySpec spec = new ECPublicKeySpec(ecPoint, ecParams);
            return (ECPublicKey)generatePublicKey(this.eckf, spec);
        }
        
        private static ECParameterSpec getECParameterSpec(final String oid) {
            if (oid.equals(EC.SECP256R1.getObjectId())) {
                return EC.SECP256R1;
            }
            if (oid.equals(EC.SECP384R1.getObjectId())) {
                return EC.SECP384R1;
            }
            if (oid.equals(EC.SECP521R1.getObjectId())) {
                return EC.SECP521R1;
            }
            return null;
        }
        
        static {
            SECP256R1 = initializeCurve("secp256r1 [NIST P-256, X9.62 prime256v1]", "1.2.840.10045.3.1.7", "FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF", "FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC", "5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B", "6B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C296", "4FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5", "FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551", 1);
            SECP384R1 = initializeCurve("secp384r1 [NIST P-384]", "1.3.132.0.34", "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF", "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC", "B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF", "AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB7", "3617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F", "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973", 1);
            SECP521R1 = initializeCurve("secp521r1 [NIST P-521]", "1.3.132.0.35", "01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF", "01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC", "0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00", "00C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66", "011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650", "01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409", 1);
        }
        
        static final class Curve extends ECParameterSpec
        {
            private final String name;
            private final String oid;
            
            Curve(final String name, final String oid, final EllipticCurve curve, final ECPoint g, final BigInteger n, final int h) {
                super(curve, g, n, h);
                this.name = name;
                this.oid = oid;
            }
            
            private String getName() {
                return this.name;
            }
            
            private String getObjectId() {
                return this.oid;
            }
        }
    }
    
    static final class Unknown extends DOMKeyValue<PublicKey>
    {
        private javax.xml.crypto.dom.DOMStructure externalPublicKey;
        
        Unknown(final Element elem) throws MarshalException {
            super(elem);
        }
        
        @Override
        PublicKey unmarshalKeyValue(final Element kvElem) throws MarshalException {
            this.externalPublicKey = new javax.xml.crypto.dom.DOMStructure(kvElem);
            return null;
        }
        
        @Override
        void marshalPublicKey(final Node parent, final Document doc, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
            parent.appendChild(this.externalPublicKey.getNode());
        }
    }
}
