// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbook;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.WorkbookDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class WorkbookDocumentImpl extends XmlComplexContentImpl implements WorkbookDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName WORKBOOK$0;
    
    public WorkbookDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTWorkbook getWorkbook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbook target = null;
            target = (CTWorkbook)this.get_store().find_element_user(WorkbookDocumentImpl.WORKBOOK$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setWorkbook(final CTWorkbook workbook) {
        this.generatedSetterHelperImpl(workbook, WorkbookDocumentImpl.WORKBOOK$0, 0, (short)1);
    }
    
    @Override
    public CTWorkbook addNewWorkbook() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorkbook target = null;
            target = (CTWorkbook)this.get_store().add_element_user(WorkbookDocumentImpl.WORKBOOK$0);
            return target;
        }
    }
    
    static {
        WORKBOOK$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "workbook");
    }
}
