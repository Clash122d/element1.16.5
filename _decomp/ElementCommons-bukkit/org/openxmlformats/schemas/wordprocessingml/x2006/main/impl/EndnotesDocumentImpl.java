// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEndnotes;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.EndnotesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class EndnotesDocumentImpl extends XmlComplexContentImpl implements EndnotesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName ENDNOTES$0;
    
    public EndnotesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEndnotes getEndnotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEndnotes target = null;
            target = (CTEndnotes)this.get_store().find_element_user(EndnotesDocumentImpl.ENDNOTES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setEndnotes(final CTEndnotes endnotes) {
        this.generatedSetterHelperImpl(endnotes, EndnotesDocumentImpl.ENDNOTES$0, 0, (short)1);
    }
    
    @Override
    public CTEndnotes addNewEndnotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEndnotes target = null;
            target = (CTEndnotes)this.get_store().add_element_user(EndnotesDocumentImpl.ENDNOTES$0);
            return target;
        }
    }
    
    static {
        ENDNOTES$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnotes");
    }
}
