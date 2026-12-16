// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.TblStyleLstDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class TblStyleLstDocumentImpl extends XmlComplexContentImpl implements TblStyleLstDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLSTYLELST$0;
    
    public TblStyleLstDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableStyleList getTblStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleList target = null;
            target = (CTTableStyleList)this.get_store().find_element_user(TblStyleLstDocumentImpl.TBLSTYLELST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTblStyleLst(final CTTableStyleList tblStyleLst) {
        this.generatedSetterHelperImpl(tblStyleLst, TblStyleLstDocumentImpl.TBLSTYLELST$0, 0, (short)1);
    }
    
    @Override
    public CTTableStyleList addNewTblStyleLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleList target = null;
            target = (CTTableStyleList)this.get_store().add_element_user(TblStyleLstDocumentImpl.TBLSTYLELST$0);
            return target;
        }
    }
    
    static {
        TBLSTYLELST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblStyleLst");
    }
}
