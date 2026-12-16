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
import org.etsi.uri.x01903.v13.CRLValuesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CRLValuesTypeImpl extends XmlComplexContentImpl implements CRLValuesType
{
    private static final long serialVersionUID = 1L;
    private static final QName ENCAPSULATEDCRLVALUE$0;
    
    public CRLValuesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<EncapsulatedPKIDataType> getEncapsulatedCRLValueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EncapsulatedCRLValueList extends AbstractList<EncapsulatedPKIDataType>
            {
                @Override
                public EncapsulatedPKIDataType get(final int i) {
                    return CRLValuesTypeImpl.this.getEncapsulatedCRLValueArray(i);
                }
                
                @Override
                public EncapsulatedPKIDataType set(final int i, final EncapsulatedPKIDataType o) {
                    final EncapsulatedPKIDataType old = CRLValuesTypeImpl.this.getEncapsulatedCRLValueArray(i);
                    CRLValuesTypeImpl.this.setEncapsulatedCRLValueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final EncapsulatedPKIDataType o) {
                    CRLValuesTypeImpl.this.insertNewEncapsulatedCRLValue(i).set(o);
                }
                
                @Override
                public EncapsulatedPKIDataType remove(final int i) {
                    final EncapsulatedPKIDataType old = CRLValuesTypeImpl.this.getEncapsulatedCRLValueArray(i);
                    CRLValuesTypeImpl.this.removeEncapsulatedCRLValue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CRLValuesTypeImpl.this.sizeOfEncapsulatedCRLValueArray();
                }
            }
            return new EncapsulatedCRLValueList();
        }
    }
    
    @Override
    public EncapsulatedPKIDataType[] getEncapsulatedCRLValueArray() {
        return this.getXmlObjectArray(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0, new EncapsulatedPKIDataType[0]);
    }
    
    @Override
    public EncapsulatedPKIDataType getEncapsulatedCRLValueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().find_element_user(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEncapsulatedCRLValueArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0);
        }
    }
    
    @Override
    public void setEncapsulatedCRLValueArray(final EncapsulatedPKIDataType[] encapsulatedCRLValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(encapsulatedCRLValueArray, CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0);
    }
    
    @Override
    public void setEncapsulatedCRLValueArray(final int i, final EncapsulatedPKIDataType encapsulatedCRLValue) {
        this.generatedSetterHelperImpl(encapsulatedCRLValue, CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0, i, (short)2);
    }
    
    @Override
    public EncapsulatedPKIDataType insertNewEncapsulatedCRLValue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().insert_element_user(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0, i);
            return target;
        }
    }
    
    @Override
    public EncapsulatedPKIDataType addNewEncapsulatedCRLValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().add_element_user(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0);
            return target;
        }
    }
    
    @Override
    public void removeEncapsulatedCRLValue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CRLValuesTypeImpl.ENCAPSULATEDCRLVALUE$0, i);
        }
    }
    
    static {
        ENCAPSULATEDCRLVALUE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "EncapsulatedCRLValue");
    }
}
