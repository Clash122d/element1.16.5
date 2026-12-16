// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.vml.CTH;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTHandles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHandlesImpl extends XmlComplexContentImpl implements CTHandles
{
    private static final long serialVersionUID = 1L;
    private static final QName H$0;
    
    public CTHandlesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTH> getHList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HList extends AbstractList<CTH>
            {
                @Override
                public CTH get(final int i) {
                    return CTHandlesImpl.this.getHArray(i);
                }
                
                @Override
                public CTH set(final int i, final CTH o) {
                    final CTH old = CTHandlesImpl.this.getHArray(i);
                    CTHandlesImpl.this.setHArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTH o) {
                    CTHandlesImpl.this.insertNewH(i).set(o);
                }
                
                @Override
                public CTH remove(final int i) {
                    final CTH old = CTHandlesImpl.this.getHArray(i);
                    CTHandlesImpl.this.removeH(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTHandlesImpl.this.sizeOfHArray();
                }
            }
            return new HList();
        }
    }
    
    @Override
    public CTH[] getHArray() {
        return this.getXmlObjectArray(CTHandlesImpl.H$0, new CTH[0]);
    }
    
    @Override
    public CTH getHArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTH target = null;
            target = (CTH)this.get_store().find_element_user(CTHandlesImpl.H$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHandlesImpl.H$0);
        }
    }
    
    @Override
    public void setHArray(final CTH[] hArray) {
        this.check_orphaned();
        this.arraySetterHelper(hArray, CTHandlesImpl.H$0);
    }
    
    @Override
    public void setHArray(final int i, final CTH h) {
        this.generatedSetterHelperImpl(h, CTHandlesImpl.H$0, i, (short)2);
    }
    
    @Override
    public CTH insertNewH(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTH target = null;
            target = (CTH)this.get_store().insert_element_user(CTHandlesImpl.H$0, i);
            return target;
        }
    }
    
    @Override
    public CTH addNewH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTH target = null;
            target = (CTH)this.get_store().add_element_user(CTHandlesImpl.H$0);
            return target;
        }
    }
    
    @Override
    public void removeH(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHandlesImpl.H$0, i);
        }
    }
    
    static {
        H$0 = new QName("urn:schemas-microsoft-com:vml", "h");
    }
}
