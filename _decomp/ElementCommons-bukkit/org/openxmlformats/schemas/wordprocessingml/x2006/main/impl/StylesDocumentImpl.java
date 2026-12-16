// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTStyles;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.StylesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class StylesDocumentImpl extends XmlComplexContentImpl implements StylesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName STYLES$0;
    
    public StylesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStyles getStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyles target = null;
            target = (CTStyles)this.get_store().find_element_user(StylesDocumentImpl.STYLES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setStyles(final CTStyles styles) {
        this.generatedSetterHelperImpl(styles, StylesDocumentImpl.STYLES$0, 0, (short)1);
    }
    
    @Override
    public CTStyles addNewStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyles target = null;
            target = (CTStyles)this.get_store().add_element_user(StylesDocumentImpl.STYLES$0);
            return target;
        }
    }
    
    static {
        STYLES$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "styles");
    }
}
