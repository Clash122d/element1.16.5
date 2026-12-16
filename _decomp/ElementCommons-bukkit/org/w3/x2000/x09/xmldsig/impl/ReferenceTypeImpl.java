// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlID;
import org.w3.x2000.x09.xmldsig.DigestValueType;
import org.apache.xmlbeans.SimpleValue;
import org.w3.x2000.x09.xmldsig.DigestMethodType;
import org.apache.xmlbeans.XmlObject;
import org.w3.x2000.x09.xmldsig.TransformsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.ReferenceType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ReferenceTypeImpl extends XmlComplexContentImpl implements ReferenceType
{
    private static final long serialVersionUID = 1L;
    private static final QName TRANSFORMS$0;
    private static final QName DIGESTMETHOD$2;
    private static final QName DIGESTVALUE$4;
    private static final QName ID$6;
    private static final QName URI$8;
    private static final QName TYPE$10;
    
    public ReferenceTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public TransformsType getTransforms() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TransformsType target = null;
            target = (TransformsType)this.get_store().find_element_user(ReferenceTypeImpl.TRANSFORMS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTransforms() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ReferenceTypeImpl.TRANSFORMS$0) != 0;
        }
    }
    
    @Override
    public void setTransforms(final TransformsType transforms) {
        this.generatedSetterHelperImpl((XmlObject)transforms, ReferenceTypeImpl.TRANSFORMS$0, 0, (short)1);
    }
    
    @Override
    public TransformsType addNewTransforms() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TransformsType target = null;
            target = (TransformsType)this.get_store().add_element_user(ReferenceTypeImpl.TRANSFORMS$0);
            return target;
        }
    }
    
    @Override
    public void unsetTransforms() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ReferenceTypeImpl.TRANSFORMS$0, 0);
        }
    }
    
    @Override
    public DigestMethodType getDigestMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestMethodType target = null;
            target = (DigestMethodType)this.get_store().find_element_user(ReferenceTypeImpl.DIGESTMETHOD$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDigestMethod(final DigestMethodType digestMethod) {
        this.generatedSetterHelperImpl(digestMethod, ReferenceTypeImpl.DIGESTMETHOD$2, 0, (short)1);
    }
    
    @Override
    public DigestMethodType addNewDigestMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestMethodType target = null;
            target = (DigestMethodType)this.get_store().add_element_user(ReferenceTypeImpl.DIGESTMETHOD$2);
            return target;
        }
    }
    
    @Override
    public byte[] getDigestValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ReferenceTypeImpl.DIGESTVALUE$4, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public DigestValueType xgetDigestValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestValueType target = null;
            target = (DigestValueType)this.get_store().find_element_user(ReferenceTypeImpl.DIGESTVALUE$4, 0);
            return target;
        }
    }
    
    @Override
    public void setDigestValue(final byte[] digestValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(ReferenceTypeImpl.DIGESTVALUE$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(ReferenceTypeImpl.DIGESTVALUE$4);
            }
            target.setByteArrayValue(digestValue);
        }
    }
    
    @Override
    public void xsetDigestValue(final DigestValueType digestValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestValueType target = null;
            target = (DigestValueType)this.get_store().find_element_user(ReferenceTypeImpl.DIGESTVALUE$4, 0);
            if (target == null) {
                target = (DigestValueType)this.get_store().add_element_user(ReferenceTypeImpl.DIGESTVALUE$4);
            }
            target.set(digestValue);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.ID$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlID xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(ReferenceTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ReferenceTypeImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ReferenceTypeImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(ReferenceTypeImpl.ID$6);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(ReferenceTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ReferenceTypeImpl.ID$6);
        }
    }
    
    @Override
    public String getURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.URI$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(ReferenceTypeImpl.URI$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ReferenceTypeImpl.URI$8) != null;
        }
    }
    
    @Override
    public void setURI(final String uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.URI$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ReferenceTypeImpl.URI$8);
            }
            target.setStringValue(uri);
        }
    }
    
    @Override
    public void xsetURI(final XmlAnyURI uri) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(ReferenceTypeImpl.URI$8);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(ReferenceTypeImpl.URI$8);
            }
            target.set(uri);
        }
    }
    
    @Override
    public void unsetURI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ReferenceTypeImpl.URI$8);
        }
    }
    
    @Override
    public String getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.TYPE$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlAnyURI xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(ReferenceTypeImpl.TYPE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ReferenceTypeImpl.TYPE$10) != null;
        }
    }
    
    @Override
    public void setType(final String type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ReferenceTypeImpl.TYPE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ReferenceTypeImpl.TYPE$10);
            }
            target.setStringValue(type);
        }
    }
    
    @Override
    public void xsetType(final XmlAnyURI type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlAnyURI target = null;
            target = (XmlAnyURI)this.get_store().find_attribute_user(ReferenceTypeImpl.TYPE$10);
            if (target == null) {
                target = (XmlAnyURI)this.get_store().add_attribute_user(ReferenceTypeImpl.TYPE$10);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ReferenceTypeImpl.TYPE$10);
        }
    }
    
    static {
        TRANSFORMS$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "Transforms");
        DIGESTMETHOD$2 = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethod");
        DIGESTVALUE$4 = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestValue");
        ID$6 = new QName("", "Id");
        URI$8 = new QName("", "URI");
        TYPE$10 = new QName("", "Type");
    }
}
