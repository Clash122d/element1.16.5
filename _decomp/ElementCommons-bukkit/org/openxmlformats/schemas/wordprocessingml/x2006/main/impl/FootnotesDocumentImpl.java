// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFootnotes;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.FootnotesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class FootnotesDocumentImpl extends XmlComplexContentImpl implements FootnotesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName FOOTNOTES$0;
    
    public FootnotesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFootnotes getFootnotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFootnotes target = null;
            target = (CTFootnotes)this.get_store().find_element_user(FootnotesDocumentImpl.FOOTNOTES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFootnotes(final CTFootnotes footnotes) {
        this.generatedSetterHelperImpl(footnotes, FootnotesDocumentImpl.FOOTNOTES$0, 0, (short)1);
    }
    
    @Override
    public CTFootnotes addNewFootnotes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFootnotes target = null;
            target = (CTFootnotes)this.get_store().add_element_user(FootnotesDocumentImpl.FOOTNOTES$0);
            return target;
        }
    }
    
    static {
        FOOTNOTES$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnotes");
    }
}
