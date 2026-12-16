// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPresentation;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.PresentationDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PresentationDocumentImpl extends XmlComplexContentImpl implements PresentationDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName PRESENTATION$0;
    
    public PresentationDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPresentation getPresentation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresentation target = null;
            target = (CTPresentation)this.get_store().find_element_user(PresentationDocumentImpl.PRESENTATION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPresentation(final CTPresentation presentation) {
        this.generatedSetterHelperImpl(presentation, PresentationDocumentImpl.PRESENTATION$0, 0, (short)1);
    }
    
    @Override
    public CTPresentation addNewPresentation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresentation target = null;
            target = (CTPresentation)this.get_store().add_element_user(PresentationDocumentImpl.PRESENTATION$0);
            return target;
        }
    }
    
    static {
        PRESENTATION$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "presentation");
    }
}
