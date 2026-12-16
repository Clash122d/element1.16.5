// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.CRLRefType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.CRLRefsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CRLRefsTypeImpl extends XmlComplexContentImpl implements CRLRefsType
{
    private static final long serialVersionUID = 1L;
    private static final QName CRLREF$0;
    
    public CRLRefsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CRLRefType> getCRLRefList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CRLRefList extends AbstractList<CRLRefType>
            {
                @Override
                public CRLRefType get(final int i) {
                    return CRLRefsTypeImpl.this.getCRLRefArray(i);
                }
                
                @Override
                public CRLRefType set(final int i, final CRLRefType o) {
                    final CRLRefType old = CRLRefsTypeImpl.this.getCRLRefArray(i);
                    CRLRefsTypeImpl.this.setCRLRefArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CRLRefType o) {
                    CRLRefsTypeImpl.this.insertNewCRLRef(i).set(o);
                }
                
                @Override
                public CRLRefType remove(final int i) {
                    final CRLRefType old = CRLRefsTypeImpl.this.getCRLRefArray(i);
                    CRLRefsTypeImpl.this.removeCRLRef(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CRLRefsTypeImpl.this.sizeOfCRLRefArray();
                }
            }
            return new CRLRefList();
        }
    }
    
    @Override
    public CRLRefType[] getCRLRefArray() {
        return this.getXmlObjectArray(CRLRefsTypeImpl.CRLREF$0, new CRLRefType[0]);
    }
    
    @Override
    public CRLRefType getCRLRefArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLRefType target = null;
            target = (CRLRefType)this.get_store().find_element_user(CRLRefsTypeImpl.CRLREF$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCRLRefArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CRLRefsTypeImpl.CRLREF$0);
        }
    }
    
    @Override
    public void setCRLRefArray(final CRLRefType[] crlRefArray) {
        this.check_orphaned();
        this.arraySetterHelper(crlRefArray, CRLRefsTypeImpl.CRLREF$0);
    }
    
    @Override
    public void setCRLRefArray(final int i, final CRLRefType crlRef) {
        this.generatedSetterHelperImpl(crlRef, CRLRefsTypeImpl.CRLREF$0, i, (short)2);
    }
    
    @Override
    public CRLRefType insertNewCRLRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLRefType target = null;
            target = (CRLRefType)this.get_store().insert_element_user(CRLRefsTypeImpl.CRLREF$0, i);
            return target;
        }
    }
    
    @Override
    public CRLRefType addNewCRLRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CRLRefType target = null;
            target = (CRLRefType)this.get_store().add_element_user(CRLRefsTypeImpl.CRLREF$0);
            return target;
        }
    }
    
    @Override
    public void removeCRLRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CRLRefsTypeImpl.CRLREF$0, i);
        }
    }
    
    static {
        CRLREF$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "CRLRef");
    }
}
