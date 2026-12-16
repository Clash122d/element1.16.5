// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.etsi.uri.x01903.v13.OCSPRefType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.OCSPRefsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class OCSPRefsTypeImpl extends XmlComplexContentImpl implements OCSPRefsType
{
    private static final long serialVersionUID = 1L;
    private static final QName OCSPREF$0;
    
    public OCSPRefsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<OCSPRefType> getOCSPRefList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OCSPRefList extends AbstractList<OCSPRefType>
            {
                @Override
                public OCSPRefType get(final int i) {
                    return OCSPRefsTypeImpl.this.getOCSPRefArray(i);
                }
                
                @Override
                public OCSPRefType set(final int i, final OCSPRefType o) {
                    final OCSPRefType old = OCSPRefsTypeImpl.this.getOCSPRefArray(i);
                    OCSPRefsTypeImpl.this.setOCSPRefArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final OCSPRefType o) {
                    OCSPRefsTypeImpl.this.insertNewOCSPRef(i).set(o);
                }
                
                @Override
                public OCSPRefType remove(final int i) {
                    final OCSPRefType old = OCSPRefsTypeImpl.this.getOCSPRefArray(i);
                    OCSPRefsTypeImpl.this.removeOCSPRef(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return OCSPRefsTypeImpl.this.sizeOfOCSPRefArray();
                }
            }
            return new OCSPRefList();
        }
    }
    
    @Override
    public OCSPRefType[] getOCSPRefArray() {
        return this.getXmlObjectArray(OCSPRefsTypeImpl.OCSPREF$0, new OCSPRefType[0]);
    }
    
    @Override
    public OCSPRefType getOCSPRefArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPRefType target = null;
            target = (OCSPRefType)this.get_store().find_element_user(OCSPRefsTypeImpl.OCSPREF$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOCSPRefArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(OCSPRefsTypeImpl.OCSPREF$0);
        }
    }
    
    @Override
    public void setOCSPRefArray(final OCSPRefType[] ocspRefArray) {
        this.check_orphaned();
        this.arraySetterHelper(ocspRefArray, OCSPRefsTypeImpl.OCSPREF$0);
    }
    
    @Override
    public void setOCSPRefArray(final int i, final OCSPRefType ocspRef) {
        this.generatedSetterHelperImpl(ocspRef, OCSPRefsTypeImpl.OCSPREF$0, i, (short)2);
    }
    
    @Override
    public OCSPRefType insertNewOCSPRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPRefType target = null;
            target = (OCSPRefType)this.get_store().insert_element_user(OCSPRefsTypeImpl.OCSPREF$0, i);
            return target;
        }
    }
    
    @Override
    public OCSPRefType addNewOCSPRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            OCSPRefType target = null;
            target = (OCSPRefType)this.get_store().add_element_user(OCSPRefsTypeImpl.OCSPREF$0);
            return target;
        }
    }
    
    @Override
    public void removeOCSPRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(OCSPRefsTypeImpl.OCSPREF$0, i);
        }
    }
    
    static {
        OCSPREF$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "OCSPRef");
    }
}
