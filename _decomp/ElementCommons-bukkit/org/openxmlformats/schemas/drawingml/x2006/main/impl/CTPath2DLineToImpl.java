// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DLineTo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPath2DLineToImpl extends XmlComplexContentImpl implements CTPath2DLineTo
{
    private static final long serialVersionUID = 1L;
    private static final QName PT$0;
    
    public CTPath2DLineToImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAdjPoint2D getPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().find_element_user(CTPath2DLineToImpl.PT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPt(final CTAdjPoint2D pt) {
        this.generatedSetterHelperImpl(pt, CTPath2DLineToImpl.PT$0, 0, (short)1);
    }
    
    @Override
    public CTAdjPoint2D addNewPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().add_element_user(CTPath2DLineToImpl.PT$0);
            return target;
        }
    }
    
    static {
        PT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pt");
    }
}
