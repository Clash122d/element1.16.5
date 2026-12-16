// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.keyvalues;

import java.util.Arrays;
import java.security.spec.InvalidKeySpecException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.ECPublicKeySpec;
import java.io.IOException;
import javax.xml.crypto.MarshalException;
import java.security.PublicKey;
import org.w3c.dom.Text;
import java.security.spec.ECParameterSpec;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.utils.I18n;
import java.security.interfaces.ECPublicKey;
import java.security.Key;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import java.security.spec.ECField;
import java.math.BigInteger;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.ECFieldFp;
import org.apache.xml.security.utils.Signature11ElementProxy;

public class ECKeyValue extends Signature11ElementProxy implements KeyValueContent
{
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
    
    public ECKeyValue(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public ECKeyValue(final Document doc, final Key key) throws IllegalArgumentException {
        super(doc);
        this.addReturnToSelf();
        if (!(key instanceof ECPublicKey)) {
            final Object[] exArgs = { "ECKeyValue", key.getClass().getName() };
            throw new IllegalArgumentException(I18n.translate("KeyValue.IllegalArgument", exArgs));
        }
        final ECParameterSpec ecParams = ((ECPublicKey)key).getParams();
        final String oid = getCurveOid(ecParams);
        if (oid == null) {
            throw new IllegalArgumentException("Invalid ECParameterSpec");
        }
        final Element namedCurveElement = XMLUtils.createElementInSignature11Space(this.getDocument(), "NamedCurve");
        namedCurveElement.setAttributeNS(null, "URI", "urn:oid:" + oid);
        this.appendSelf(namedCurveElement);
        this.addReturnToSelf();
        final ECPoint ecPoint = ((ECPublicKey)key).getW();
        final byte[] secPublicKey = encodePoint(ecPoint, ecParams.getCurve());
        final String encoded = XMLUtils.encodeToString(secPublicKey);
        final Element publicKeyElement = XMLUtils.createElementInSignature11Space(this.getDocument(), "PublicKey");
        final Text text = this.getDocument().createTextNode(encoded);
        publicKeyElement.appendChild(text);
        this.appendSelf(publicKeyElement);
        this.addReturnToSelf();
    }
    
    @Override
    public PublicKey getPublicKey() throws XMLSecurityException {
        try {
            ECParameterSpec ecParams = null;
            Element curElem = getFirstChildElement(this.getElement());
            if (curElem == null) {
                throw new MarshalException("KeyValue must contain at least one type");
            }
            if ("ECParameters".equals(curElem.getLocalName()) && "http://www.w3.org/2009/xmldsig11#".equals(curElem.getNamespaceURI())) {
                throw new UnsupportedOperationException("ECParameters not supported");
            }
            if (!"NamedCurve".equals(curElem.getLocalName()) || !"http://www.w3.org/2009/xmldsig11#".equals(curElem.getNamespaceURI())) {
                throw new MarshalException("Invalid ECKeyValue");
            }
            String uri = null;
            if (curElem.hasAttributeNS(null, "URI")) {
                uri = curElem.getAttributeNS(null, "URI");
            }
            if (uri == null || !uri.startsWith("urn:oid:")) {
                throw new MarshalException("Invalid NamedCurve URI");
            }
            final String oid = uri.substring("urn:oid:".length());
            ecParams = getECParameterSpec(oid);
            if (ecParams == null) {
                throw new MarshalException("Invalid curve OID");
            }
            curElem = getNextSiblingElement(curElem, "PublicKey", "http://www.w3.org/2009/xmldsig11#");
            ECPoint ecPoint = null;
            try {
                final String content = XMLUtils.getFullTextChildrenFromNode(curElem);
                ecPoint = decodePoint(XMLUtils.decode(content), ecParams.getCurve());
            }
            catch (final IOException ioe) {
                throw new MarshalException("Invalid EC Point", ioe);
            }
            final ECPublicKeySpec spec = new ECPublicKeySpec(ecPoint, ecParams);
            return KeyFactory.getInstance("EC").generatePublic(spec);
        }
        catch (final NoSuchAlgorithmException | InvalidKeySpecException | MarshalException ex) {
            throw new XMLSecurityException(ex);
        }
    }
    
    @Override
    public String getBaseLocalName() {
        return "ECKeyValue";
    }
    
    private static Element getFirstChildElement(final Node node) {
        Node child;
        for (child = node.getFirstChild(); child != null && child.getNodeType() != 1; child = child.getNextSibling()) {}
        return (Element)child;
    }
    
    private static Element getNextSiblingElement(final Node node, final String localName, final String namespaceURI) throws MarshalException {
        return verifyElement(getNextSiblingElement(node), localName, namespaceURI);
    }
    
    private static Element getNextSiblingElement(final Node node) {
        Node sibling;
        for (sibling = node.getNextSibling(); sibling != null && sibling.getNodeType() != 1; sibling = sibling.getNextSibling()) {}
        return (Element)sibling;
    }
    
    private static Element verifyElement(final Element elem, final String localName, final String namespaceURI) throws MarshalException {
        if (elem == null) {
            throw new MarshalException("Missing " + localName + " element");
        }
        final String name = elem.getLocalName();
        final String namespace = elem.getNamespaceURI();
        if (!name.equals(localName) || (namespace == null && namespaceURI != null) || (namespace != null && !namespace.equals(namespaceURI))) {
            throw new MarshalException("Invalid element name: " + namespace + ":" + name + ", expected " + namespaceURI + ":" + localName);
        }
        return elem;
    }
    
    private static String getCurveOid(final ECParameterSpec params) {
        Curve match;
        if (matchCurve(params, ECKeyValue.SECP256R1)) {
            match = ECKeyValue.SECP256R1;
        }
        else if (matchCurve(params, ECKeyValue.SECP384R1)) {
            match = ECKeyValue.SECP384R1;
        }
        else {
            if (!matchCurve(params, ECKeyValue.SECP521R1)) {
                return null;
            }
            match = ECKeyValue.SECP521R1;
        }
        return match.getObjectId();
    }
    
    private static boolean matchCurve(final ECParameterSpec params, final Curve curve) {
        final int fieldSize = params.getCurve().getField().getFieldSize();
        return curve.getCurve().getField().getFieldSize() == fieldSize && curve.getCurve().equals(params.getCurve()) && curve.getGenerator().equals(params.getGenerator()) && curve.getOrder().equals(params.getOrder()) && curve.getCofactor() == params.getCofactor();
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
    
    private static ECParameterSpec getECParameterSpec(final String oid) {
        if (oid.equals(ECKeyValue.SECP256R1.getObjectId())) {
            return ECKeyValue.SECP256R1;
        }
        if (oid.equals(ECKeyValue.SECP384R1.getObjectId())) {
            return ECKeyValue.SECP384R1;
        }
        if (oid.equals(ECKeyValue.SECP521R1.getObjectId())) {
            return ECKeyValue.SECP521R1;
        }
        return null;
    }
    
    private static BigInteger bigInt(final String s) {
        return new BigInteger(s, 16);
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
