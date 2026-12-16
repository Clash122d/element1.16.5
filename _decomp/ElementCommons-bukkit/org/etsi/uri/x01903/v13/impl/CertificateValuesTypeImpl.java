// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.etsi.uri.x01903.v13.AnyType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.EncapsulatedPKIDataType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CertificateValuesType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CertificateValuesTypeImpl extends XmlComplexContentImpl implements CertificateValuesType
{
    private static final long serialVersionUID = 1L;
    private static final QName ENCAPSULATEDX509CERTIFICATE$0;
    private static final QName OTHERCERTIFICATE$2;
    private static final QName ID$4;
    
    public CertificateValuesTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<EncapsulatedPKIDataType> getEncapsulatedX509CertificateList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EncapsulatedX509CertificateList extends AbstractList<EncapsulatedPKIDataType>
            {
                @Override
                public EncapsulatedPKIDataType get(final int i) {
                    return CertificateValuesTypeImpl.this.getEncapsulatedX509CertificateArray(i);
                }
                
                @Override
                public EncapsulatedPKIDataType set(final int i, final EncapsulatedPKIDataType o) {
                    final EncapsulatedPKIDataType old = CertificateValuesTypeImpl.this.getEncapsulatedX509CertificateArray(i);
                    CertificateValuesTypeImpl.this.setEncapsulatedX509CertificateArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final EncapsulatedPKIDataType o) {
                    CertificateValuesTypeImpl.this.insertNewEncapsulatedX509Certificate(i).set(o);
                }
                
                @Override
                public EncapsulatedPKIDataType remove(final int i) {
                    final EncapsulatedPKIDataType old = CertificateValuesTypeImpl.this.getEncapsulatedX509CertificateArray(i);
                    CertificateValuesTypeImpl.this.removeEncapsulatedX509Certificate(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CertificateValuesTypeImpl.this.sizeOfEncapsulatedX509CertificateArray();
                }
            }
            return new EncapsulatedX509CertificateList();
        }
    }
    
    @Override
    public EncapsulatedPKIDataType[] getEncapsulatedX509CertificateArray() {
        return this.getXmlObjectArray(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0, new EncapsulatedPKIDataType[0]);
    }
    
    @Override
    public EncapsulatedPKIDataType getEncapsulatedX509CertificateArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().find_element_user(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEncapsulatedX509CertificateArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0);
        }
    }
    
    @Override
    public void setEncapsulatedX509CertificateArray(final EncapsulatedPKIDataType[] encapsulatedX509CertificateArray) {
        this.check_orphaned();
        this.arraySetterHelper(encapsulatedX509CertificateArray, CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0);
    }
    
    @Override
    public void setEncapsulatedX509CertificateArray(final int i, final EncapsulatedPKIDataType encapsulatedX509Certificate) {
        this.generatedSetterHelperImpl(encapsulatedX509Certificate, CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0, i, (short)2);
    }
    
    @Override
    public EncapsulatedPKIDataType insertNewEncapsulatedX509Certificate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().insert_element_user(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0, i);
            return target;
        }
    }
    
    @Override
    public EncapsulatedPKIDataType addNewEncapsulatedX509Certificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            EncapsulatedPKIDataType target = null;
            target = (EncapsulatedPKIDataType)this.get_store().add_element_user(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0);
            return target;
        }
    }
    
    @Override
    public void removeEncapsulatedX509Certificate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CertificateValuesTypeImpl.ENCAPSULATEDX509CERTIFICATE$0, i);
        }
    }
    
    @Override
    public List<AnyType> getOtherCertificateList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OtherCertificateList extends AbstractList<AnyType>
            {
                @Override
                public AnyType get(final int i) {
                    return CertificateValuesTypeImpl.this.getOtherCertificateArray(i);
                }
                
                @Override
                public AnyType set(final int i, final AnyType o) {
                    final AnyType old = CertificateValuesTypeImpl.this.getOtherCertificateArray(i);
                    CertificateValuesTypeImpl.this.setOtherCertificateArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final AnyType o) {
                    CertificateValuesTypeImpl.this.insertNewOtherCertificate(i).set(o);
                }
                
                @Override
                public AnyType remove(final int i) {
                    final AnyType old = CertificateValuesTypeImpl.this.getOtherCertificateArray(i);
                    CertificateValuesTypeImpl.this.removeOtherCertificate(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CertificateValuesTypeImpl.this.sizeOfOtherCertificateArray();
                }
            }
            return new OtherCertificateList();
        }
    }
    
    @Override
    public AnyType[] getOtherCertificateArray() {
        return this.getXmlObjectArray(CertificateValuesTypeImpl.OTHERCERTIFICATE$2, new AnyType[0]);
    }
    
    @Override
    public AnyType getOtherCertificateArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().find_element_user(CertificateValuesTypeImpl.OTHERCERTIFICATE$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOtherCertificateArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CertificateValuesTypeImpl.OTHERCERTIFICATE$2);
        }
    }
    
    @Override
    public void setOtherCertificateArray(final AnyType[] otherCertificateArray) {
        this.check_orphaned();
        this.arraySetterHelper(otherCertificateArray, CertificateValuesTypeImpl.OTHERCERTIFICATE$2);
    }
    
    @Override
    public void setOtherCertificateArray(final int i, final AnyType otherCertificate) {
        this.generatedSetterHelperImpl(otherCertificate, CertificateValuesTypeImpl.OTHERCERTIFICATE$2, i, (short)2);
    }
    
    @Override
    public AnyType insertNewOtherCertificate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().insert_element_user(CertificateValuesTypeImpl.OTHERCERTIFICATE$2, i);
            return target;
        }
    }
    
    @Override
    public AnyType addNewOtherCertificate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AnyType target = null;
            target = (AnyType)this.get_store().add_element_user(CertificateValuesTypeImpl.OTHERCERTIFICATE$2);
            return target;
        }
    }
    
    @Override
    public void removeOtherCertificate(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CertificateValuesTypeImpl.OTHERCERTIFICATE$2, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CertificateValuesTypeImpl.ID$4);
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
            target = (XmlID)this.get_store().find_attribute_user(CertificateValuesTypeImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CertificateValuesTypeImpl.ID$4) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CertificateValuesTypeImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CertificateValuesTypeImpl.ID$4);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlID id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlID target = null;
            target = (XmlID)this.get_store().find_attribute_user(CertificateValuesTypeImpl.ID$4);
            if (target == null) {
                target = (XmlID)this.get_store().add_attribute_user(CertificateValuesTypeImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CertificateValuesTypeImpl.ID$4);
        }
    }
    
    static {
        ENCAPSULATEDX509CERTIFICATE$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "EncapsulatedX509Certificate");
        OTHERCERTIFICATE$2 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OtherCertificate");
        ID$4 = new QName("", "Id");
    }
}
