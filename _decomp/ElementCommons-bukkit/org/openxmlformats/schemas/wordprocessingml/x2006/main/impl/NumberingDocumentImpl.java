// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumbering;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.NumberingDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class NumberingDocumentImpl extends XmlComplexContentImpl implements NumberingDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMBERING$0;
    
    public NumberingDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNumbering getNumbering() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumbering target = null;
            target = (CTNumbering)this.get_store().find_element_user(NumberingDocumentImpl.NUMBERING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNumbering(final CTNumbering numbering) {
        this.generatedSetterHelperImpl(numbering, NumberingDocumentImpl.NUMBERING$0, 0, (short)1);
    }
    
    @Override
    public CTNumbering addNewNumbering() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumbering target = null;
            target = (CTNumbering)this.get_store().add_element_user(NumberingDocumentImpl.NUMBERING$0);
            return target;
        }
    }
    
    static {
        NUMBERING$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numbering");
    }
}
