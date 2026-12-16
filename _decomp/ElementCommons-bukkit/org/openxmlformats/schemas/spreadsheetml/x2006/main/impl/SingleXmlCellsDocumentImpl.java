// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.SingleXmlCellsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SingleXmlCellsDocumentImpl extends XmlComplexContentImpl implements SingleXmlCellsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SINGLEXMLCELLS$0;
    
    public SingleXmlCellsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSingleXmlCells getSingleXmlCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSingleXmlCells target = null;
            target = (CTSingleXmlCells)this.get_store().find_element_user(SingleXmlCellsDocumentImpl.SINGLEXMLCELLS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSingleXmlCells(final CTSingleXmlCells singleXmlCells) {
        this.generatedSetterHelperImpl(singleXmlCells, SingleXmlCellsDocumentImpl.SINGLEXMLCELLS$0, 0, (short)1);
    }
    
    @Override
    public CTSingleXmlCells addNewSingleXmlCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSingleXmlCells target = null;
            target = (CTSingleXmlCells)this.get_store().add_element_user(SingleXmlCellsDocumentImpl.SINGLEXMLCELLS$0);
            return target;
        }
    }
    
    static {
        SINGLEXMLCELLS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "singleXmlCells");
    }
}
