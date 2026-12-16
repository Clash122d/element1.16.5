// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrix;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontScheme;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorScheme;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBaseStyles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBaseStylesImpl extends XmlComplexContentImpl implements CTBaseStyles
{
    private static final long serialVersionUID = 1L;
    private static final QName CLRSCHEME$0;
    private static final QName FONTSCHEME$2;
    private static final QName FMTSCHEME$4;
    private static final QName EXTLST$6;
    
    public CTBaseStylesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTColorScheme getClrScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorScheme target = null;
            target = (CTColorScheme)this.get_store().find_element_user(CTBaseStylesImpl.CLRSCHEME$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setClrScheme(final CTColorScheme clrScheme) {
        this.generatedSetterHelperImpl(clrScheme, CTBaseStylesImpl.CLRSCHEME$0, 0, (short)1);
    }
    
    @Override
    public CTColorScheme addNewClrScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorScheme target = null;
            target = (CTColorScheme)this.get_store().add_element_user(CTBaseStylesImpl.CLRSCHEME$0);
            return target;
        }
    }
    
    @Override
    public CTFontScheme getFontScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().find_element_user(CTBaseStylesImpl.FONTSCHEME$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFontScheme(final CTFontScheme fontScheme) {
        this.generatedSetterHelperImpl(fontScheme, CTBaseStylesImpl.FONTSCHEME$2, 0, (short)1);
    }
    
    @Override
    public CTFontScheme addNewFontScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().add_element_user(CTBaseStylesImpl.FONTSCHEME$2);
            return target;
        }
    }
    
    @Override
    public CTStyleMatrix getFmtScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrix target = null;
            target = (CTStyleMatrix)this.get_store().find_element_user(CTBaseStylesImpl.FMTSCHEME$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFmtScheme(final CTStyleMatrix fmtScheme) {
        this.generatedSetterHelperImpl(fmtScheme, CTBaseStylesImpl.FMTSCHEME$4, 0, (short)1);
    }
    
    @Override
    public CTStyleMatrix addNewFmtScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStyleMatrix target = null;
            target = (CTStyleMatrix)this.get_store().add_element_user(CTBaseStylesImpl.FMTSCHEME$4);
            return target;
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTBaseStylesImpl.EXTLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBaseStylesImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBaseStylesImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTBaseStylesImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBaseStylesImpl.EXTLST$6, 0);
        }
    }
    
    static {
        CLRSCHEME$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrScheme");
        FONTSCHEME$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fontScheme");
        FMTSCHEME$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fmtScheme");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
