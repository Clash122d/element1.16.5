// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMaster;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.SldMasterDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SldMasterDocumentImpl extends XmlComplexContentImpl implements SldMasterDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDMASTER$0;
    
    public SldMasterDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSlideMaster getSldMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMaster target = null;
            target = (CTSlideMaster)this.get_store().find_element_user(SldMasterDocumentImpl.SLDMASTER$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSldMaster(final CTSlideMaster sldMaster) {
        this.generatedSetterHelperImpl(sldMaster, SldMasterDocumentImpl.SLDMASTER$0, 0, (short)1);
    }
    
    @Override
    public CTSlideMaster addNewSldMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMaster target = null;
            target = (CTSlideMaster)this.get_store().add_element_user(SldMasterDocumentImpl.SLDMASTER$0);
            return target;
        }
    }
    
    static {
        SLDMASTER$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldMaster");
    }
}
