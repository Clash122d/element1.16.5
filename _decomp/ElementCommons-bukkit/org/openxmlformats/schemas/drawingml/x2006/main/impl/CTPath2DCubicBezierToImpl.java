// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DCubicBezierTo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPath2DCubicBezierToImpl extends XmlComplexContentImpl implements CTPath2DCubicBezierTo
{
    private static final long serialVersionUID = 1L;
    private static final QName PT$0;
    
    public CTPath2DCubicBezierToImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTAdjPoint2D> getPtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PtList extends AbstractList<CTAdjPoint2D>
            {
                @Override
                public CTAdjPoint2D get(final int i) {
                    return CTPath2DCubicBezierToImpl.this.getPtArray(i);
                }
                
                @Override
                public CTAdjPoint2D set(final int i, final CTAdjPoint2D o) {
                    final CTAdjPoint2D old = CTPath2DCubicBezierToImpl.this.getPtArray(i);
                    CTPath2DCubicBezierToImpl.this.setPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAdjPoint2D o) {
                    CTPath2DCubicBezierToImpl.this.insertNewPt(i).set(o);
                }
                
                @Override
                public CTAdjPoint2D remove(final int i) {
                    final CTAdjPoint2D old = CTPath2DCubicBezierToImpl.this.getPtArray(i);
                    CTPath2DCubicBezierToImpl.this.removePt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DCubicBezierToImpl.this.sizeOfPtArray();
                }
            }
            return new PtList();
        }
    }
    
    @Override
    public CTAdjPoint2D[] getPtArray() {
        return this.getXmlObjectArray(CTPath2DCubicBezierToImpl.PT$0, new CTAdjPoint2D[0]);
    }
    
    @Override
    public CTAdjPoint2D getPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().find_element_user(CTPath2DCubicBezierToImpl.PT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DCubicBezierToImpl.PT$0);
        }
    }
    
    @Override
    public void setPtArray(final CTAdjPoint2D[] ptArray) {
        this.check_orphaned();
        this.arraySetterHelper(ptArray, CTPath2DCubicBezierToImpl.PT$0);
    }
    
    @Override
    public void setPtArray(final int i, final CTAdjPoint2D pt) {
        this.generatedSetterHelperImpl(pt, CTPath2DCubicBezierToImpl.PT$0, i, (short)2);
    }
    
    @Override
    public CTAdjPoint2D insertNewPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().insert_element_user(CTPath2DCubicBezierToImpl.PT$0, i);
            return target;
        }
    }
    
    @Override
    public CTAdjPoint2D addNewPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().add_element_user(CTPath2DCubicBezierToImpl.PT$0);
            return target;
        }
    }
    
    @Override
    public void removePt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DCubicBezierToImpl.PT$0, i);
        }
    }
    
    static {
        PT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pt");
    }
}
