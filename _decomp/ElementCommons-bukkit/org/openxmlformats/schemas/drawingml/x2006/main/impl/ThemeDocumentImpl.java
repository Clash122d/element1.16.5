// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeStyleSheet;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.ThemeDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ThemeDocumentImpl extends XmlComplexContentImpl implements ThemeDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName THEME$0;
    
    public ThemeDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeStyleSheet getTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeStyleSheet target = null;
            target = (CTOfficeStyleSheet)this.get_store().find_element_user(ThemeDocumentImpl.THEME$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTheme(final CTOfficeStyleSheet theme) {
        this.generatedSetterHelperImpl(theme, ThemeDocumentImpl.THEME$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeStyleSheet addNewTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeStyleSheet target = null;
            target = (CTOfficeStyleSheet)this.get_store().add_element_user(ThemeDocumentImpl.THEME$0);
            return target;
        }
    }
    
    static {
        THEME$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "theme");
    }
}
