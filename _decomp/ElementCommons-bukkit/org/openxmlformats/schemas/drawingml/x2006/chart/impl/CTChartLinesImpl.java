// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartLines;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTChartLinesImpl extends XmlComplexContentImpl implements CTChartLines
{
    private static final long serialVersionUID = 1L;
    private static final QName SPPR$0;
    
    public CTChartLinesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTChartLinesImpl.SPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTChartLinesImpl.SPPR$0) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTChartLinesImpl.SPPR$0, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTChartLinesImpl.SPPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTChartLinesImpl.SPPR$0, 0);
        }
    }
    
    static {
        SPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
    }
}
