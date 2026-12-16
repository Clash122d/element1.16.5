// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlide;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.SldDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SldDocumentImpl extends XmlComplexContentImpl implements SldDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SLD$0;
    
    public SldDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSlide getSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlide target = null;
            target = (CTSlide)this.get_store().find_element_user(SldDocumentImpl.SLD$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSld(final CTSlide sld) {
        this.generatedSetterHelperImpl(sld, SldDocumentImpl.SLD$0, 0, (short)1);
    }
    
    @Override
    public CTSlide addNewSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlide target = null;
            target = (CTSlide)this.get_store().add_element_user(SldDocumentImpl.SLD$0);
            return target;
        }
    }
    
    static {
        SLD$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sld");
    }
}
