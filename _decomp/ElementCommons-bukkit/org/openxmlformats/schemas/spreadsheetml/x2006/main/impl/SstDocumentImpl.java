// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSst;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.SstDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SstDocumentImpl extends XmlComplexContentImpl implements SstDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SST$0;
    
    public SstDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSst getSst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSst target = null;
            target = (CTSst)this.get_store().find_element_user(SstDocumentImpl.SST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSst(final CTSst sst) {
        this.generatedSetterHelperImpl(sst, SstDocumentImpl.SST$0, 0, (short)1);
    }
    
    @Override
    public CTSst addNewSst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSst target = null;
            target = (CTSst)this.get_store().add_element_user(SstDocumentImpl.SST$0);
            return target;
        }
    }
    
    static {
        SST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sst");
    }
}
