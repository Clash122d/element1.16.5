// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTChartsheet;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.ChartsheetDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ChartsheetDocumentImpl extends XmlComplexContentImpl implements ChartsheetDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName CHARTSHEET$0;
    
    public ChartsheetDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTChartsheet getChartsheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheet target = null;
            target = (CTChartsheet)this.get_store().find_element_user(ChartsheetDocumentImpl.CHARTSHEET$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setChartsheet(final CTChartsheet chartsheet) {
        this.generatedSetterHelperImpl(chartsheet, ChartsheetDocumentImpl.CHARTSHEET$0, 0, (short)1);
    }
    
    @Override
    public CTChartsheet addNewChartsheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTChartsheet target = null;
            target = (CTChartsheet)this.get_store().add_element_user(ChartsheetDocumentImpl.CHARTSHEET$0);
            return target;
        }
    }
    
    static {
        CHARTSHEET$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "chartsheet");
    }
}
