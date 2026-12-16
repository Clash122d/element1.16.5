// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.CertIDType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CertIDListType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CertIDListTypeImpl extends XmlComplexContentImpl implements CertIDListType
{
    private static final long serialVersionUID = 1L;
    private static final QName CERT$0;
    
    public CertIDListTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CertIDType> getCertList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CertList extends AbstractList<CertIDType>
            {
                @Override
                public CertIDType get(final int i) {
                    return CertIDListTypeImpl.this.getCertArray(i);
                }
                
                @Override
                public CertIDType set(final int i, final CertIDType o) {
                    final CertIDType old = CertIDListTypeImpl.this.getCertArray(i);
                    CertIDListTypeImpl.this.setCertArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CertIDType o) {
                    CertIDListTypeImpl.this.insertNewCert(i).set(o);
                }
                
                @Override
                public CertIDType remove(final int i) {
                    final CertIDType old = CertIDListTypeImpl.this.getCertArray(i);
                    CertIDListTypeImpl.this.removeCert(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CertIDListTypeImpl.this.sizeOfCertArray();
                }
            }
            return new CertList();
        }
    }
    
    @Override
    public CertIDType[] getCertArray() {
        return this.getXmlObjectArray(CertIDListTypeImpl.CERT$0, new CertIDType[0]);
    }
    
    @Override
    public CertIDType getCertArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDType target = null;
            target = (CertIDType)this.get_store().find_element_user(CertIDListTypeImpl.CERT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCertArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CertIDListTypeImpl.CERT$0);
        }
    }
    
    @Override
    public void setCertArray(final CertIDType[] certArray) {
        this.check_orphaned();
        this.arraySetterHelper(certArray, CertIDListTypeImpl.CERT$0);
    }
    
    @Override
    public void setCertArray(final int i, final CertIDType cert) {
        this.generatedSetterHelperImpl(cert, CertIDListTypeImpl.CERT$0, i, (short)2);
    }
    
    @Override
    public CertIDType insertNewCert(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDType target = null;
            target = (CertIDType)this.get_store().insert_element_user(CertIDListTypeImpl.CERT$0, i);
            return target;
        }
    }
    
    @Override
    public CertIDType addNewCert() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CertIDType target = null;
            target = (CertIDType)this.get_store().add_element_user(CertIDListTypeImpl.CERT$0);
            return target;
        }
    }
    
    @Override
    public void removeCert(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CertIDListTypeImpl.CERT$0, i);
        }
    }
    
    static {
        CERT$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "Cert");
    }
}
