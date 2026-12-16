// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTEmbeddedFontDataId;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmbeddedFontListEntry;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEmbeddedFontListEntryImpl extends XmlComplexContentImpl implements CTEmbeddedFontListEntry
{
    private static final long serialVersionUID = 1L;
    private static final QName FONT$0;
    private static final QName REGULAR$2;
    private static final QName BOLD$4;
    private static final QName ITALIC$6;
    private static final QName BOLDITALIC$8;
    
    public CTEmbeddedFontListEntryImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextFont getFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTEmbeddedFontListEntryImpl.FONT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFont(final CTTextFont font) {
        this.generatedSetterHelperImpl(font, CTEmbeddedFontListEntryImpl.FONT$0, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTEmbeddedFontListEntryImpl.FONT$0);
            return target;
        }
    }
    
    @Override
    public CTEmbeddedFontDataId getRegular() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().find_element_user(CTEmbeddedFontListEntryImpl.REGULAR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRegular() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEmbeddedFontListEntryImpl.REGULAR$2) != 0;
        }
    }
    
    @Override
    public void setRegular(final CTEmbeddedFontDataId regular) {
        this.generatedSetterHelperImpl(regular, CTEmbeddedFontListEntryImpl.REGULAR$2, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedFontDataId addNewRegular() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().add_element_user(CTEmbeddedFontListEntryImpl.REGULAR$2);
            return target;
        }
    }
    
    @Override
    public void unsetRegular() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEmbeddedFontListEntryImpl.REGULAR$2, 0);
        }
    }
    
    @Override
    public CTEmbeddedFontDataId getBold() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().find_element_user(CTEmbeddedFontListEntryImpl.BOLD$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBold() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEmbeddedFontListEntryImpl.BOLD$4) != 0;
        }
    }
    
    @Override
    public void setBold(final CTEmbeddedFontDataId bold) {
        this.generatedSetterHelperImpl(bold, CTEmbeddedFontListEntryImpl.BOLD$4, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedFontDataId addNewBold() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().add_element_user(CTEmbeddedFontListEntryImpl.BOLD$4);
            return target;
        }
    }
    
    @Override
    public void unsetBold() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEmbeddedFontListEntryImpl.BOLD$4, 0);
        }
    }
    
    @Override
    public CTEmbeddedFontDataId getItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().find_element_user(CTEmbeddedFontListEntryImpl.ITALIC$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEmbeddedFontListEntryImpl.ITALIC$6) != 0;
        }
    }
    
    @Override
    public void setItalic(final CTEmbeddedFontDataId italic) {
        this.generatedSetterHelperImpl(italic, CTEmbeddedFontListEntryImpl.ITALIC$6, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedFontDataId addNewItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().add_element_user(CTEmbeddedFontListEntryImpl.ITALIC$6);
            return target;
        }
    }
    
    @Override
    public void unsetItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEmbeddedFontListEntryImpl.ITALIC$6, 0);
        }
    }
    
    @Override
    public CTEmbeddedFontDataId getBoldItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().find_element_user(CTEmbeddedFontListEntryImpl.BOLDITALIC$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBoldItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEmbeddedFontListEntryImpl.BOLDITALIC$8) != 0;
        }
    }
    
    @Override
    public void setBoldItalic(final CTEmbeddedFontDataId boldItalic) {
        this.generatedSetterHelperImpl(boldItalic, CTEmbeddedFontListEntryImpl.BOLDITALIC$8, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedFontDataId addNewBoldItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontDataId target = null;
            target = (CTEmbeddedFontDataId)this.get_store().add_element_user(CTEmbeddedFontListEntryImpl.BOLDITALIC$8);
            return target;
        }
    }
    
    @Override
    public void unsetBoldItalic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEmbeddedFontListEntryImpl.BOLDITALIC$8, 0);
        }
    }
    
    static {
        FONT$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "font");
        REGULAR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "regular");
        BOLD$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bold");
        ITALIC$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "italic");
        BOLDITALIC$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "boldItalic");
    }
}
