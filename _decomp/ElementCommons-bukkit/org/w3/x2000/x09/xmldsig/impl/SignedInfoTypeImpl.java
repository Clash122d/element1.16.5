// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import org.w3.x2000.x09.xmldsig.ReferenceType;
import java.util.List;
import org.w3.x2000.x09.xmldsig.SignatureMethodType;
import org.apache.xmlbeans.XmlObject;
import org.w3.x2000.x09.xmldsig.CanonicalizationMethodType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.SignedInfoType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignedInfoTypeImpl extends XmlComplexContentImpl implements SignedInfoType
{
    private static final long serialVersionUID = 1L;
    private static final QName CANONICALIZATIONMETHOD$0;
    private static final QName SIGNATUREMETHOD$2;
    private static final QName REFERENCE$4;
    private static final QName ID$6;
    
    public SignedInfoTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CanonicalizationMethodType getCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CanonicalizationMethodType target = null;
            target = (CanonicalizationMethodType)this.get_store().find_element_user(SignedInfoTypeImpl.CANONICALIZATIONMETHOD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCanonicalizationMethod(final CanonicalizationMethodType canonicalizationMethod) {
        this.generatedSetterHelperImpl(canonicalizationMethod, SignedInfoTypeImpl.CANONICALIZATIONMETHOD$0, 0, (short)1);
    }
    
    @Override
    public CanonicalizationMethodType addNewCanonicalizationMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CanonicalizationMethodType target = null;
            target = (CanonicalizationMethodType)this.get_store().add_element_user(SignedInfoTypeImpl.CANONICALIZATIONMETHOD$0);
            return target;
        }
    }
    
    @Override
    public SignatureMethodType getSignatureMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureMethodType target = null;
            target = (SignatureMethodType)this.get_store().find_element_user(SignedInfoTypeImpl.SIGNATUREMETHOD$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSignatureMethod(final SignatureMethodType signatureMethod) {
        this.generatedSetterHelperImpl((XmlObject)signatureMethod, SignedInfoTypeImpl.SIGNATUREMETHOD$2, 0, (short)1);
    }
    
    @Override
    public SignatureMethodType addNewSignatureMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureMethodType target = null;
            target = (SignatureMethodType)this.get_store().add_element_user(SignedInfoTypeImpl.SIGNATUREMETHOD$2);
            return target;
        }
    }
    
    @Override
    public List<ReferenceType> getReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ReferenceList extends AbstractList<ReferenceType>
            {
                @Override
                public ReferenceType get(final int i) {
                    return SignedInfoTypeImpl.this.getReferenceArray(i);
                }
                
                @Override
                public ReferenceType set(final int i, final ReferenceType o) {
                    final ReferenceType old = SignedInfoTypeImpl.this.getReferenceArray(i);
                    SignedInfoTypeImpl.this.setReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final ReferenceType o) {
                    SignedInfoTypeImpl.this.insertNewReference(i).set(o);
                }
                
                @Override
                public ReferenceType remove(final int i) {
                    final ReferenceType old = SignedInfoTypeImpl.this.getReferenceArray(i);
                    SignedInfoTypeImpl.this.removeReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SignedInfoTypeImpl.this.sizeOfReferenceArray();
                }
            }
            return new ReferenceList();
        }
    }
    
    @Override
    public ReferenceType[] getReferenceArray() {
        return this.getXmlObjectArray(SignedInfoTypeImpl.REFERENCE$4, new ReferenceType[0]);
    }
    
    @Override
    public ReferenceType getReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceType target = null;
            target = (ReferenceType)this.get_store().find_element_user(SignedInfoTypeImpl.REFERENCE$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignedInfoTypeImpl.REFERENCE$4);
        }
    }
    
    @Override
    public void setReferenceArray(final ReferenceType[] referenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(referenceArray, SignedInfoTypeImpl.REFERENCE$4);
    }
    
    @Override
    public void setReferenceArray(final int i, final ReferenceType reference) {
        this.generatedSetterHelperImpl(reference, SignedInfoTypeImpl.REFERENCE$4, i, (short)2);
    }
    
    @Override
    public ReferenceType insertNewReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceType target = null;
            target = (ReferenceType)this.get_store().insert_element_user(SignedInfoTypeImpl.REFERENCE$4, i);
            return target;
        }
    }
    
    @Override
    public ReferenceType addNewReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ReferenceType target = null;
            target = (ReferenceType)this.get_store().add_element_user(SignedInfoTypeImpl.REFERENCE$4);
            return target;
        }
    }
    
    @Override
    public void removeReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignedInfoTypeImpl.REFERENCE$4, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedInfoTypeImpl.ID$6);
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
            target = (XmlID)this.get_store().find_attribute_user(SignedInfoTypeImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SignedInfoTypeImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignedInfoTypeImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SignedInfoTypeImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(SignedInfoTypeImpl.ID$6);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(SignedInfoTypeImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SignedInfoTypeImpl.ID$6);
        }
    }
    
    static {
        CANONICALIZATIONMETHOD$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethod");
        SIGNATUREMETHOD$2 = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureMethod");
        REFERENCE$4 = new QName("http://www.w3.org/2000/09/xmldsig#", "Reference");
        ID$6 = new QName("", "Id");
    }
}
