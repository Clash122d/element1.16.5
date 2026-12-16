// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDashStop;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDashStopList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDashStopListImpl extends XmlComplexContentImpl implements CTDashStopList
{
    private static final long serialVersionUID = 1L;
    private static final QName DS$0;
    
    public CTDashStopListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDashStop> getDsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DsList extends AbstractList<CTDashStop>
            {
                @Override
                public CTDashStop get(final int i) {
                    return CTDashStopListImpl.this.getDsArray(i);
                }
                
                @Override
                public CTDashStop set(final int i, final CTDashStop o) {
                    final CTDashStop old = CTDashStopListImpl.this.getDsArray(i);
                    CTDashStopListImpl.this.setDsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDashStop o) {
                    CTDashStopListImpl.this.insertNewDs(i).set(o);
                }
                
                @Override
                public CTDashStop remove(final int i) {
                    final CTDashStop old = CTDashStopListImpl.this.getDsArray(i);
                    CTDashStopListImpl.this.removeDs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDashStopListImpl.this.sizeOfDsArray();
                }
            }
            return new DsList();
        }
    }
    
    @Override
    public CTDashStop[] getDsArray() {
        return this.getXmlObjectArray(CTDashStopListImpl.DS$0, new CTDashStop[0]);
    }
    
    @Override
    public CTDashStop getDsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDashStop target = null;
            target = (CTDashStop)this.get_store().find_element_user(CTDashStopListImpl.DS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDashStopListImpl.DS$0);
        }
    }
    
    @Override
    public void setDsArray(final CTDashStop[] dsArray) {
        this.check_orphaned();
        this.arraySetterHelper(dsArray, CTDashStopListImpl.DS$0);
    }
    
    @Override
    public void setDsArray(final int i, final CTDashStop ds) {
        this.generatedSetterHelperImpl(ds, CTDashStopListImpl.DS$0, i, (short)2);
    }
    
    @Override
    public CTDashStop insertNewDs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDashStop target = null;
            target = (CTDashStop)this.get_store().insert_element_user(CTDashStopListImpl.DS$0, i);
            return target;
        }
    }
    
    @Override
    public CTDashStop addNewDs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDashStop target = null;
            target = (CTDashStop)this.get_store().add_element_user(CTDashStopListImpl.DS$0);
            return target;
        }
    }
    
    @Override
    public void removeDs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDashStopListImpl.DS$0, i);
        }
    }
    
    static {
        DS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ds");
    }
}
