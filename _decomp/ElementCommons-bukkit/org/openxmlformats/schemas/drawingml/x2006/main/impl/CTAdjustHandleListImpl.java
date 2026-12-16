// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjustHandleList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAdjustHandleListImpl extends XmlComplexContentImpl implements CTAdjustHandleList
{
    private static final long serialVersionUID = 1L;
    private static final QName AHXY$0;
    private static final QName AHPOLAR$2;
    
    public CTAdjustHandleListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTXYAdjustHandle> getAhXYList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AhXYList extends AbstractList<CTXYAdjustHandle>
            {
                @Override
                public CTXYAdjustHandle get(final int i) {
                    return CTAdjustHandleListImpl.this.getAhXYArray(i);
                }
                
                @Override
                public CTXYAdjustHandle set(final int i, final CTXYAdjustHandle o) {
                    final CTXYAdjustHandle old = CTAdjustHandleListImpl.this.getAhXYArray(i);
                    CTAdjustHandleListImpl.this.setAhXYArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTXYAdjustHandle o) {
                    CTAdjustHandleListImpl.this.insertNewAhXY(i).set(o);
                }
                
                @Override
                public CTXYAdjustHandle remove(final int i) {
                    final CTXYAdjustHandle old = CTAdjustHandleListImpl.this.getAhXYArray(i);
                    CTAdjustHandleListImpl.this.removeAhXY(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAdjustHandleListImpl.this.sizeOfAhXYArray();
                }
            }
            return new AhXYList();
        }
    }
    
    @Override
    public CTXYAdjustHandle[] getAhXYArray() {
        return this.getXmlObjectArray(CTAdjustHandleListImpl.AHXY$0, new CTXYAdjustHandle[0]);
    }
    
    @Override
    public CTXYAdjustHandle getAhXYArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXYAdjustHandle target = null;
            target = (CTXYAdjustHandle)this.get_store().find_element_user(CTAdjustHandleListImpl.AHXY$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAhXYArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAdjustHandleListImpl.AHXY$0);
        }
    }
    
    @Override
    public void setAhXYArray(final CTXYAdjustHandle[] ahXYArray) {
        this.check_orphaned();
        this.arraySetterHelper(ahXYArray, CTAdjustHandleListImpl.AHXY$0);
    }
    
    @Override
    public void setAhXYArray(final int i, final CTXYAdjustHandle ahXY) {
        this.generatedSetterHelperImpl(ahXY, CTAdjustHandleListImpl.AHXY$0, i, (short)2);
    }
    
    @Override
    public CTXYAdjustHandle insertNewAhXY(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXYAdjustHandle target = null;
            target = (CTXYAdjustHandle)this.get_store().insert_element_user(CTAdjustHandleListImpl.AHXY$0, i);
            return target;
        }
    }
    
    @Override
    public CTXYAdjustHandle addNewAhXY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXYAdjustHandle target = null;
            target = (CTXYAdjustHandle)this.get_store().add_element_user(CTAdjustHandleListImpl.AHXY$0);
            return target;
        }
    }
    
    @Override
    public void removeAhXY(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAdjustHandleListImpl.AHXY$0, i);
        }
    }
    
    @Override
    public List<CTPolarAdjustHandle> getAhPolarList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AhPolarList extends AbstractList<CTPolarAdjustHandle>
            {
                @Override
                public CTPolarAdjustHandle get(final int i) {
                    return CTAdjustHandleListImpl.this.getAhPolarArray(i);
                }
                
                @Override
                public CTPolarAdjustHandle set(final int i, final CTPolarAdjustHandle o) {
                    final CTPolarAdjustHandle old = CTAdjustHandleListImpl.this.getAhPolarArray(i);
                    CTAdjustHandleListImpl.this.setAhPolarArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPolarAdjustHandle o) {
                    CTAdjustHandleListImpl.this.insertNewAhPolar(i).set(o);
                }
                
                @Override
                public CTPolarAdjustHandle remove(final int i) {
                    final CTPolarAdjustHandle old = CTAdjustHandleListImpl.this.getAhPolarArray(i);
                    CTAdjustHandleListImpl.this.removeAhPolar(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAdjustHandleListImpl.this.sizeOfAhPolarArray();
                }
            }
            return new AhPolarList();
        }
    }
    
    @Override
    public CTPolarAdjustHandle[] getAhPolarArray() {
        return this.getXmlObjectArray(CTAdjustHandleListImpl.AHPOLAR$2, new CTPolarAdjustHandle[0]);
    }
    
    @Override
    public CTPolarAdjustHandle getAhPolarArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolarAdjustHandle target = null;
            target = (CTPolarAdjustHandle)this.get_store().find_element_user(CTAdjustHandleListImpl.AHPOLAR$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAhPolarArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAdjustHandleListImpl.AHPOLAR$2);
        }
    }
    
    @Override
    public void setAhPolarArray(final CTPolarAdjustHandle[] ahPolarArray) {
        this.check_orphaned();
        this.arraySetterHelper(ahPolarArray, CTAdjustHandleListImpl.AHPOLAR$2);
    }
    
    @Override
    public void setAhPolarArray(final int i, final CTPolarAdjustHandle ahPolar) {
        this.generatedSetterHelperImpl(ahPolar, CTAdjustHandleListImpl.AHPOLAR$2, i, (short)2);
    }
    
    @Override
    public CTPolarAdjustHandle insertNewAhPolar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolarAdjustHandle target = null;
            target = (CTPolarAdjustHandle)this.get_store().insert_element_user(CTAdjustHandleListImpl.AHPOLAR$2, i);
            return target;
        }
    }
    
    @Override
    public CTPolarAdjustHandle addNewAhPolar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolarAdjustHandle target = null;
            target = (CTPolarAdjustHandle)this.get_store().add_element_user(CTAdjustHandleListImpl.AHPOLAR$2);
            return target;
        }
    }
    
    @Override
    public void removeAhPolar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAdjustHandleListImpl.AHPOLAR$2, i);
        }
    }
    
    static {
        AHXY$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ahXY");
        AHPOLAR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ahPolar");
    }
}
