// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTStylesheet;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.StyleSheetDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class StyleSheetDocumentImpl extends XmlComplexContentImpl implements StyleSheetDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName STYLESHEET$0;
    
    public StyleSheetDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStylesheet getStyleSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStylesheet target = null;
            target = (CTStylesheet)this.get_store().find_element_user(StyleSheetDocumentImpl.STYLESHEET$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setStyleSheet(final CTStylesheet styleSheet) {
        this.generatedSetterHelperImpl(styleSheet, StyleSheetDocumentImpl.STYLESHEET$0, 0, (short)1);
    }
    
    @Override
    public CTStylesheet addNewStyleSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStylesheet target = null;
            target = (CTStylesheet)this.get_store().add_element_user(StyleSheetDocumentImpl.STYLESHEET$0);
            return target;
        }
    }
    
    static {
        STYLESHEET$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "styleSheet");
    }
}
