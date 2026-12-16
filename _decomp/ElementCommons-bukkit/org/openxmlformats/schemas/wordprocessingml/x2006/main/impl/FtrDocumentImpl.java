// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.FtrDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class FtrDocumentImpl extends XmlComplexContentImpl implements FtrDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName FTR$0;
    
    public FtrDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTHdrFtr getFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtr target = null;
            target = (CTHdrFtr)this.get_store().find_element_user(FtrDocumentImpl.FTR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFtr(final CTHdrFtr ftr) {
        this.generatedSetterHelperImpl(ftr, FtrDocumentImpl.FTR$0, 0, (short)1);
    }
    
    @Override
    public CTHdrFtr addNewFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtr target = null;
            target = (CTHdrFtr)this.get_store().add_element_user(FtrDocumentImpl.FTR$0);
            return target;
        }
    }
    
    static {
        FTR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ftr");
    }
}
