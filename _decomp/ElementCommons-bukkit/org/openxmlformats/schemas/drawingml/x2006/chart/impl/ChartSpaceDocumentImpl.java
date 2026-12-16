// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChartSpace;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.ChartSpaceDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ChartSpaceDocumentImpl extends XmlComplexContentImpl implements ChartSpaceDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName CHARTSPACE$0;
    
    public ChartSpaceDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTChartSpace getChartSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartSpace target = null;
            target = (CTChartSpace)this.get_store().find_element_user(ChartSpaceDocumentImpl.CHARTSPACE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setChartSpace(final CTChartSpace chartSpace) {
        this.generatedSetterHelperImpl(chartSpace, ChartSpaceDocumentImpl.CHARTSPACE$0, 0, (short)1);
    }
    
    @Override
    public CTChartSpace addNewChartSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartSpace target = null;
            target = (CTChartSpace)this.get_store().add_element_user(ChartSpaceDocumentImpl.CHARTSPACE$0);
            return target;
        }
    }
    
    static {
        CHARTSPACE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "chartSpace");
    }
}
