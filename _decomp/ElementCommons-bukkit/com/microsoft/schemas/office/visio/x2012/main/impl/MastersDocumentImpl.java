// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.MastersType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.MastersDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class MastersDocumentImpl extends XmlComplexContentImpl implements MastersDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName MASTERS$0;
    
    public MastersDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public MastersType getMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MastersType target = null;
            target = (MastersType)this.get_store().find_element_user(MastersDocumentImpl.MASTERS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setMasters(final MastersType masters) {
        this.generatedSetterHelperImpl(masters, MastersDocumentImpl.MASTERS$0, 0, (short)1);
    }
    
    @Override
    public MastersType addNewMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            MastersType target = null;
            target = (MastersType)this.get_store().add_element_user(MastersDocumentImpl.MASTERS$0);
            return target;
        }
    }
    
    static {
        MASTERS$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Masters");
    }
}
