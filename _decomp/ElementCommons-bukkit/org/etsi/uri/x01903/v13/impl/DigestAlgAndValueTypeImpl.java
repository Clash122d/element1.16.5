// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.w3.x2000.x09.xmldsig.DigestValueType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.w3.x2000.x09.xmldsig.DigestMethodType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.DigestAlgAndValueType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class DigestAlgAndValueTypeImpl extends XmlComplexContentImpl implements DigestAlgAndValueType
{
    private static final long serialVersionUID = 1L;
    private static final QName DIGESTMETHOD$0;
    private static final QName DIGESTVALUE$2;
    
    public DigestAlgAndValueTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public DigestMethodType getDigestMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestMethodType target = null;
            target = (DigestMethodType)this.get_store().find_element_user(DigestAlgAndValueTypeImpl.DIGESTMETHOD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDigestMethod(final DigestMethodType digestMethod) {
        this.generatedSetterHelperImpl(digestMethod, DigestAlgAndValueTypeImpl.DIGESTMETHOD$0, 0, (short)1);
    }
    
    @Override
    public DigestMethodType addNewDigestMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestMethodType target = null;
            target = (DigestMethodType)this.get_store().add_element_user(DigestAlgAndValueTypeImpl.DIGESTMETHOD$0);
            return target;
        }
    }
    
    @Override
    public byte[] getDigestValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2, 0);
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
            target = (DigestValueType)this.get_store().find_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2, 0);
            return target;
        }
    }
    
    @Override
    public void setDigestValue(final byte[] digestValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2);
            }
            target.setByteArrayValue(digestValue);
        }
    }
    
    @Override
    public void xsetDigestValue(final DigestValueType digestValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DigestValueType target = null;
            target = (DigestValueType)this.get_store().find_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2, 0);
            if (target == null) {
                target = (DigestValueType)this.get_store().add_element_user(DigestAlgAndValueTypeImpl.DIGESTVALUE$2);
            }
            target.set(digestValue);
        }
    }
    
    static {
        DIGESTMETHOD$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethod");
        DIGESTVALUE$2 = new QName("http://www.w3.org/2000/09/xmldsig#", "DigestValue");
    }
}
