// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.EncapsulatedPKIDataType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.OCSPValuesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class OCSPValuesTypeImpl extends XmlComplexContentImpl implements OCSPValuesType
{
    private static final long serialVersionUID = 1L;
    private static final QName ENCAPSULATEDOCSPVALUE$0;
    
    public OCSPValuesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<EncapsulatedPKIDataType> getEncapsulatedOCSPValueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EncapsulatedOCSPValueList extends AbstractList<EncapsulatedPKIDataType>
            {
                @Override
                public EncapsulatedPKIDataType get(final int i) {
                    return OCSPValuesTypeImpl.this.getEncapsulatedOCSPValueArray(i);
                }
                
                @Override
                public EncapsulatedPKIDataType set(final int i, final EncapsulatedPKIDataType o) {
                    final EncapsulatedPKIDataType old = OCSPValuesTypeImpl.this.getEncapsulatedOCSPValueArray(i);
                    OCSPValuesTypeImpl.this.setEncapsulatedOCSPValueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final EncapsulatedPKIDataType o) {
                    OCSPValuesTypeImpl.this.insertNewEncapsulatedOCSPValue(i).set(o);
                }
                
                @Override
                public EncapsulatedPKIDataType remove(final int i) {
                    final EncapsulatedPKIDataType old = OCSPValuesTypeImpl.this.getEncapsulatedOCSPValueArray(i);
                    OCSPValuesTypeImpl.this.removeEncapsulatedOCSPValue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return OCSPValuesTypeImpl.this.sizeOfEncapsulatedOCSPValueArray();
                }
            }
            return new EncapsulatedOCSPValueList();
        }
    }
    
    @Override
    public EncapsulatedPKIDataType[] getEncapsulatedOCSPValueArray() {
        return this.getXmlObjectArray(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0, new EncapsulatedPKIDataType[0]);
    }
    
    @Override
    public EncapsulatedPKIDataType getEncapsulatedOCSPValueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().find_element_user(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEncapsulatedOCSPValueArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0);
        }
    }
    
    @Override
    public void setEncapsulatedOCSPValueArray(final EncapsulatedPKIDataType[] encapsulatedOCSPValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(encapsulatedOCSPValueArray, OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0);
    }
    
    @Override
    public void setEncapsulatedOCSPValueArray(final int i, final EncapsulatedPKIDataType encapsulatedOCSPValue) {
        this.generatedSetterHelperImpl(encapsulatedOCSPValue, OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0, i, (short)2);
    }
    
    @Override
    public EncapsulatedPKIDataType insertNewEncapsulatedOCSPValue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().insert_element_user(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0, i);
            return target;
        }
    }
    
    @Override
    public EncapsulatedPKIDataType addNewEncapsulatedOCSPValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().add_element_user(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0);
            return target;
        }
    }
    
    @Override
    public void removeEncapsulatedOCSPValue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(OCSPValuesTypeImpl.ENCAPSULATEDOCSPVALUE$0, i);
        }
    }
    
    static {
        ENCAPSULATEDOCSPVALUE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "EncapsulatedOCSPValue");
    }
}
