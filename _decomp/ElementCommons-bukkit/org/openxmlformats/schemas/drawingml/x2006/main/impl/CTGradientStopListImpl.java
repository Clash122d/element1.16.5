// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStop;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStopList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGradientStopListImpl extends XmlComplexContentImpl implements CTGradientStopList
{
    private static final long serialVersionUID = 1L;
    private static final QName GS$0;
    
    public CTGradientStopListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTGradientStop> getGsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GsList extends AbstractList<CTGradientStop>
            {
                @Override
                public CTGradientStop get(final int i) {
                    return CTGradientStopListImpl.this.getGsArray(i);
                }
                
                @Override
                public CTGradientStop set(final int i, final CTGradientStop o) {
                    final CTGradientStop old = CTGradientStopListImpl.this.getGsArray(i);
                    CTGradientStopListImpl.this.setGsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGradientStop o) {
                    CTGradientStopListImpl.this.insertNewGs(i).set(o);
                }
                
                @Override
                public CTGradientStop remove(final int i) {
                    final CTGradientStop old = CTGradientStopListImpl.this.getGsArray(i);
                    CTGradientStopListImpl.this.removeGs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGradientStopListImpl.this.sizeOfGsArray();
                }
            }
            return new GsList();
        }
    }
    
    @Override
    public CTGradientStop[] getGsArray() {
        return this.getXmlObjectArray(CTGradientStopListImpl.GS$0, new CTGradientStop[0]);
    }
    
    @Override
    public CTGradientStop getGsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientStop target = null;
            target = (CTGradientStop)this.get_store().find_element_user(CTGradientStopListImpl.GS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGradientStopListImpl.GS$0);
        }
    }
    
    @Override
    public void setGsArray(final CTGradientStop[] gsArray) {
        this.check_orphaned();
        this.arraySetterHelper(gsArray, CTGradientStopListImpl.GS$0);
    }
    
    @Override
    public void setGsArray(final int i, final CTGradientStop gs) {
        this.generatedSetterHelperImpl(gs, CTGradientStopListImpl.GS$0, i, (short)2);
    }
    
    @Override
    public CTGradientStop insertNewGs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientStop target = null;
            target = (CTGradientStop)this.get_store().insert_element_user(CTGradientStopListImpl.GS$0, i);
            return target;
        }
    }
    
    @Override
    public CTGradientStop addNewGs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientStop target = null;
            target = (CTGradientStop)this.get_store().add_element_user(CTGradientStopListImpl.GS$0);
            return target;
        }
    }
    
    @Override
    public void removeGs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGradientStopListImpl.GS$0, i);
        }
    }
    
    static {
        GS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gs");
    }
}
