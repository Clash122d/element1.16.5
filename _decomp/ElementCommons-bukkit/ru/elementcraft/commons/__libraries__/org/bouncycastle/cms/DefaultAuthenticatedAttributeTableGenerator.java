// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSAlgorithmProtection;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.Attribute;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSAttributes;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AttributeTable;
import java.util.Hashtable;

public class DefaultAuthenticatedAttributeTableGenerator implements CMSAttributeTableGenerator
{
    private final Hashtable table;
    
    public DefaultAuthenticatedAttributeTableGenerator() {
        this.table = new Hashtable();
    }
    
    public DefaultAuthenticatedAttributeTableGenerator(final AttributeTable attributeTable) {
        if (attributeTable != null) {
            this.table = attributeTable.toHashtable();
        }
        else {
            this.table = new Hashtable();
        }
    }
    
    protected Hashtable createStandardAttributeTable(final Map map) {
        final Hashtable hashtable = new Hashtable();
        final Enumeration keys = this.table.keys();
        while (keys.hasMoreElements()) {
            final Object nextElement = keys.nextElement();
            hashtable.put(nextElement, this.table.get(nextElement));
        }
        if (!hashtable.containsKey(CMSAttributes.contentType)) {
            final Attribute value = new Attribute(CMSAttributes.contentType, new DERSet(ASN1ObjectIdentifier.getInstance(map.get("contentType"))));
            hashtable.put(value.getAttrType(), value);
        }
        if (!hashtable.containsKey(CMSAttributes.messageDigest)) {
            final Attribute value2 = new Attribute(CMSAttributes.messageDigest, new DERSet(new DEROctetString(map.get("digest"))));
            hashtable.put(value2.getAttrType(), value2);
        }
        if (!hashtable.contains(CMSAttributes.cmsAlgorithmProtect)) {
            final Attribute value3 = new Attribute(CMSAttributes.cmsAlgorithmProtect, new DERSet(new CMSAlgorithmProtection(map.get("digestAlgID"), 2, map.get("macAlgID"))));
            hashtable.put(value3.getAttrType(), value3);
        }
        return hashtable;
    }
    
    public AttributeTable getAttributes(final Map map) {
        return new AttributeTable(this.createStandardAttributeTable(map));
    }
}
