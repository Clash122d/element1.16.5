// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideLayout;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.SldLayoutDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SldLayoutDocumentImpl extends XmlComplexContentImpl implements SldLayoutDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDLAYOUT$0;
    
    public SldLayoutDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSlideLayout getSldLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideLayout target = null;
            target = (CTSlideLayout)this.get_store().find_element_user(SldLayoutDocumentImpl.SLDLAYOUT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSldLayout(final CTSlideLayout sldLayout) {
        this.generatedSetterHelperImpl(sldLayout, SldLayoutDocumentImpl.SLDLAYOUT$0, 0, (short)1);
    }
    
    @Override
    public CTSlideLayout addNewSldLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideLayout target = null;
            target = (CTSlideLayout)this.get_store().add_element_user(SldLayoutDocumentImpl.SLDLAYOUT$0);
            return target;
        }
    }
    
    static {
        SLDLAYOUT$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldLayout");
    }
}
