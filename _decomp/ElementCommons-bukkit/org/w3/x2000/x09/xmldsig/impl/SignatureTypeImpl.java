// 
// Decompiled by Procyon v0.6.0
// 

package org.w3.x2000.x09.xmldsig.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import org.w3.x2000.x09.xmldsig.ObjectType;
import java.util.List;
import org.w3.x2000.x09.xmldsig.KeyInfoType;
import org.w3.x2000.x09.xmldsig.SignatureValueType;
import org.apache.xmlbeans.XmlObject;
import org.w3.x2000.x09.xmldsig.SignedInfoType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.w3.x2000.x09.xmldsig.SignatureType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SignatureTypeImpl extends XmlComplexContentImpl implements SignatureType
{
    private static final long serialVersionUID = 1L;
    private static final QName SIGNEDINFO$0;
    private static final QName SIGNATUREVALUE$2;
    private static final QName KEYINFO$4;
    private static final QName OBJECT$6;
    private static final QName ID$8;
    
    public SignatureTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public SignedInfoType getSignedInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedInfoType target = null;
            target = (SignedInfoType)this.get_store().find_element_user(SignatureTypeImpl.SIGNEDINFO$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSignedInfo(final SignedInfoType signedInfo) {
        this.generatedSetterHelperImpl(signedInfo, SignatureTypeImpl.SIGNEDINFO$0, 0, (short)1);
    }
    
    @Override
    public SignedInfoType addNewSignedInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignedInfoType target = null;
            target = (SignedInfoType)this.get_store().add_element_user(SignatureTypeImpl.SIGNEDINFO$0);
            return target;
        }
    }
    
    @Override
    public SignatureValueType getSignatureValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureValueType target = null;
            target = (SignatureValueType)this.get_store().find_element_user(SignatureTypeImpl.SIGNATUREVALUE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSignatureValue(final SignatureValueType signatureValue) {
        this.generatedSetterHelperImpl((XmlObject)signatureValue, SignatureTypeImpl.SIGNATUREVALUE$2, 0, (short)1);
    }
    
    @Override
    public SignatureValueType addNewSignatureValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SignatureValueType target = null;
            target = (SignatureValueType)this.get_store().add_element_user(SignatureTypeImpl.SIGNATUREVALUE$2);
            return target;
        }
    }
    
    @Override
    public KeyInfoType getKeyInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            KeyInfoType target = null;
            target = (KeyInfoType)this.get_store().find_element_user(SignatureTypeImpl.KEYINFO$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKeyInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignatureTypeImpl.KEYINFO$4) != 0;
        }
    }
    
    @Override
    public void setKeyInfo(final KeyInfoType keyInfo) {
        this.generatedSetterHelperImpl((XmlObject)keyInfo, SignatureTypeImpl.KEYINFO$4, 0, (short)1);
    }
    
    @Override
    public KeyInfoType addNewKeyInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            KeyInfoType target = null;
            target = (KeyInfoType)this.get_store().add_element_user(SignatureTypeImpl.KEYINFO$4);
            return target;
        }
    }
    
    @Override
    public void unsetKeyInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignatureTypeImpl.KEYINFO$4, 0);
        }
    }
    
    @Override
    public List<ObjectType> getObjectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ObjectList extends AbstractList<ObjectType>
            {
                @Override
                public ObjectType get(final int i) {
                    return SignatureTypeImpl.this.getObjectArray(i);
                }
                
                @Override
                public ObjectType set(final int i, final ObjectType o) {
                    final ObjectType old = SignatureTypeImpl.this.getObjectArray(i);
                    SignatureTypeImpl.this.setObjectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final ObjectType o) {
                    SignatureTypeImpl.this.insertNewObject(i).set(o);
                }
                
                @Override
                public ObjectType remove(final int i) {
                    final ObjectType old = SignatureTypeImpl.this.getObjectArray(i);
                    SignatureTypeImpl.this.removeObject(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SignatureTypeImpl.this.sizeOfObjectArray();
                }
            }
            return new ObjectList();
        }
    }
    
    @Override
    public ObjectType[] getObjectArray() {
        return this.getXmlObjectArray(SignatureTypeImpl.OBJECT$6, new ObjectType[0]);
    }
    
    @Override
    public ObjectType getObjectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ObjectType target = null;
            target = (ObjectType)this.get_store().find_element_user(SignatureTypeImpl.OBJECT$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfObjectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SignatureTypeImpl.OBJECT$6);
        }
    }
    
    @Override
    public void setObjectArray(final ObjectType[] objectArray) {
        this.check_orphaned();
        this.arraySetterHelper(objectArray, SignatureTypeImpl.OBJECT$6);
    }
    
    @Override
    public void setObjectArray(final int i, final ObjectType object) {
        this.generatedSetterHelperImpl(object, SignatureTypeImpl.OBJECT$6, i, (short)2);
    }
    
    @Override
    public ObjectType insertNewObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ObjectType target = null;
            target = (ObjectType)this.get_store().insert_element_user(SignatureTypeImpl.OBJECT$6, i);
            return target;
        }
    }
    
    @Override
    public ObjectType addNewObject() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ObjectType target = null;
            target = (ObjectType)this.get_store().add_element_user(SignatureTypeImpl.OBJECT$6);
            return target;
        }
    }
    
    @Override
    public void removeObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SignatureTypeImpl.OBJECT$6, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignatureTypeImpl.ID$8);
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
            target = (XmlID)this.get_store().find_attribute_user(SignatureTypeImpl.ID$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SignatureTypeImpl.ID$8) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SignatureTypeImpl.ID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SignatureTypeImpl.ID$8);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(SignatureTypeImpl.ID$8);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(SignatureTypeImpl.ID$8);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SignatureTypeImpl.ID$8);
        }
    }
    
    static {
        SIGNEDINFO$0 = new QName("http://www.w3.org/2000/09/xmldsig#", "SignedInfo");
        SIGNATUREVALUE$2 = new QName("http://www.w3.org/2000/09/xmldsig#", "SignatureValue");
        KEYINFO$4 = new QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo");
        OBJECT$6 = new QName("http://www.w3.org/2000/09/xmldsig#", "Object");
        ID$8 = new QName("", "Id");
    }
}
