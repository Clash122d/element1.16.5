// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBackground;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocumentBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDocumentBaseImpl extends XmlComplexContentImpl implements CTDocumentBase
{
    private static final long serialVersionUID = 1L;
    private static final QName BACKGROUND$0;
    
    public CTDocumentBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBackground getBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackground target = null;
            target = (CTBackground)this.get_store().find_element_user(CTDocumentBaseImpl.BACKGROUND$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDocumentBaseImpl.BACKGROUND$0) != 0;
        }
    }
    
    @Override
    public void setBackground(final CTBackground background) {
        this.generatedSetterHelperImpl(background, CTDocumentBaseImpl.BACKGROUND$0, 0, (short)1);
    }
    
    @Override
    public CTBackground addNewBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBackground target = null;
            target = (CTBackground)this.get_store().add_element_user(CTDocumentBaseImpl.BACKGROUND$0);
            return target;
        }
    }
    
    @Override
    public void unsetBackground() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDocumentBaseImpl.BACKGROUND$0, 0);
        }
    }
    
    static {
        BACKGROUND$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "background");
    }
}
