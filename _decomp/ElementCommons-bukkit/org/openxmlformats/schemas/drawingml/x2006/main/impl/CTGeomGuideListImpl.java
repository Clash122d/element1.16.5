// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuide;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuideList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGeomGuideListImpl extends XmlComplexContentImpl implements CTGeomGuideList
{
    private static final long serialVersionUID = 1L;
    private static final QName GD$0;
    
    public CTGeomGuideListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTGeomGuide> getGdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GdList extends AbstractList<CTGeomGuide>
            {
                @Override
                public CTGeomGuide get(final int i) {
                    return CTGeomGuideListImpl.this.getGdArray(i);
                }
                
                @Override
                public CTGeomGuide set(final int i, final CTGeomGuide o) {
                    final CTGeomGuide old = CTGeomGuideListImpl.this.getGdArray(i);
                    CTGeomGuideListImpl.this.setGdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGeomGuide o) {
                    CTGeomGuideListImpl.this.insertNewGd(i).set(o);
                }
                
                @Override
                public CTGeomGuide remove(final int i) {
                    final CTGeomGuide old = CTGeomGuideListImpl.this.getGdArray(i);
                    CTGeomGuideListImpl.this.removeGd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGeomGuideListImpl.this.sizeOfGdArray();
                }
            }
            return new GdList();
        }
    }
    
    @Override
    public CTGeomGuide[] getGdArray() {
        return this.getXmlObjectArray(CTGeomGuideListImpl.GD$0, new CTGeomGuide[0]);
    }
    
    @Override
    public CTGeomGuide getGdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuide target = null;
            target = (CTGeomGuide)this.get_store().find_element_user(CTGeomGuideListImpl.GD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGeomGuideListImpl.GD$0);
        }
    }
    
    @Override
    public void setGdArray(final CTGeomGuide[] gdArray) {
        this.check_orphaned();
        this.arraySetterHelper(gdArray, CTGeomGuideListImpl.GD$0);
    }
    
    @Override
    public void setGdArray(final int i, final CTGeomGuide gd) {
        this.generatedSetterHelperImpl(gd, CTGeomGuideListImpl.GD$0, i, (short)2);
    }
    
    @Override
    public CTGeomGuide insertNewGd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuide target = null;
            target = (CTGeomGuide)this.get_store().insert_element_user(CTGeomGuideListImpl.GD$0, i);
            return target;
        }
    }
    
    @Override
    public CTGeomGuide addNewGd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuide target = null;
            target = (CTGeomGuide)this.get_store().add_element_user(CTGeomGuideListImpl.GD$0);
            return target;
        }
    }
    
    @Override
    public void removeGd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGeomGuideListImpl.GD$0, i);
        }
    }
    
    static {
        GD$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gd");
    }
}
