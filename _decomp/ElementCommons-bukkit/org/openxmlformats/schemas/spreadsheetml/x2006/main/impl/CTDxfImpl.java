// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellAlignment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDxfImpl extends XmlComplexContentImpl implements CTDxf
{
    private static final long serialVersionUID = 1L;
    private static final QName FONT$0;
    private static final QName NUMFMT$2;
    private static final QName FILL$4;
    private static final QName ALIGNMENT$6;
    private static final QName BORDER$8;
    private static final QName PROTECTION$10;
    private static final QName EXTLST$12;
    
    public CTDxfImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFont getFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFont target = null;
            target = (CTFont)this.get_store().find_element_user(CTDxfImpl.FONT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.FONT$0) != 0;
        }
    }
    
    @Override
    public void setFont(final CTFont font) {
        this.generatedSetterHelperImpl(font, CTDxfImpl.FONT$0, 0, (short)1);
    }
    
    @Override
    public CTFont addNewFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFont target = null;
            target = (CTFont)this.get_store().add_element_user(CTDxfImpl.FONT$0);
            return target;
        }
    }
    
    @Override
    public void unsetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.FONT$0, 0);
        }
    }
    
    @Override
    public CTNumFmt getNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().find_element_user(CTDxfImpl.NUMFMT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.NUMFMT$2) != 0;
        }
    }
    
    @Override
    public void setNumFmt(final CTNumFmt numFmt) {
        this.generatedSetterHelperImpl(numFmt, CTDxfImpl.NUMFMT$2, 0, (short)1);
    }
    
    @Override
    public CTNumFmt addNewNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumFmt target = null;
            target = (CTNumFmt)this.get_store().add_element_user(CTDxfImpl.NUMFMT$2);
            return target;
        }
    }
    
    @Override
    public void unsetNumFmt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.NUMFMT$2, 0);
        }
    }
    
    @Override
    public CTFill getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().find_element_user(CTDxfImpl.FILL$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.FILL$4) != 0;
        }
    }
    
    @Override
    public void setFill(final CTFill fill) {
        this.generatedSetterHelperImpl(fill, CTDxfImpl.FILL$4, 0, (short)1);
    }
    
    @Override
    public CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().add_element_user(CTDxfImpl.FILL$4);
            return target;
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.FILL$4, 0);
        }
    }
    
    @Override
    public CTCellAlignment getAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellAlignment target = null;
            target = (CTCellAlignment)this.get_store().find_element_user(CTDxfImpl.ALIGNMENT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.ALIGNMENT$6) != 0;
        }
    }
    
    @Override
    public void setAlignment(final CTCellAlignment alignment) {
        this.generatedSetterHelperImpl(alignment, CTDxfImpl.ALIGNMENT$6, 0, (short)1);
    }
    
    @Override
    public CTCellAlignment addNewAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellAlignment target = null;
            target = (CTCellAlignment)this.get_store().add_element_user(CTDxfImpl.ALIGNMENT$6);
            return target;
        }
    }
    
    @Override
    public void unsetAlignment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.ALIGNMENT$6, 0);
        }
    }
    
    @Override
    public CTBorder getBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTDxfImpl.BORDER$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.BORDER$8) != 0;
        }
    }
    
    @Override
    public void setBorder(final CTBorder border) {
        this.generatedSetterHelperImpl(border, CTDxfImpl.BORDER$8, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTDxfImpl.BORDER$8);
            return target;
        }
    }
    
    @Override
    public void unsetBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.BORDER$8, 0);
        }
    }
    
    @Override
    public CTCellProtection getProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellProtection target = null;
            target = (CTCellProtection)this.get_store().find_element_user(CTDxfImpl.PROTECTION$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfImpl.PROTECTION$10) != 0;
        }
    }
    
    @Override
    public void setProtection(final CTCellProtection protection) {
        this.generatedSetterHelperImpl(protection, CTDxfImpl.PROTECTION$10, 0, (short)1);
    }
    
    @Override
    public CTCellProtection addNewProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellProtection target = null;
            target = (CTCellProtection)this.get_store().add_element_user(CTDxfImpl.PROTECTION$10);
            return target;
        }
    }
    
    @Override
    public void unsetProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.PROTECTION$10, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTDxfImpl.EXTLST$12, 0);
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
            return this.get_store().count_elements(CTDxfImpl.EXTLST$12) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTDxfImpl.EXTLST$12, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTDxfImpl.EXTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfImpl.EXTLST$12, 0);
        }
    }
    
    static {
        FONT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "font");
        NUMFMT$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "numFmt");
        FILL$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fill");
        ALIGNMENT$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "alignment");
        BORDER$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "border");
        PROTECTION$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "protection");
        EXTLST$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
