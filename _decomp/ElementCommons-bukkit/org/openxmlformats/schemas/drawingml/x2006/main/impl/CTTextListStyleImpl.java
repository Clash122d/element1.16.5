// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextListStyleImpl extends XmlComplexContentImpl implements CTTextListStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName DEFPPR$0;
    private static final QName LVL1PPR$2;
    private static final QName LVL2PPR$4;
    private static final QName LVL3PPR$6;
    private static final QName LVL4PPR$8;
    private static final QName LVL5PPR$10;
    private static final QName LVL6PPR$12;
    private static final QName LVL7PPR$14;
    private static final QName LVL8PPR$16;
    private static final QName LVL9PPR$18;
    private static final QName EXTLST$20;
    
    public CTTextListStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextParagraphProperties getDefPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.DEFPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.DEFPPR$0) != 0;
        }
    }
    
    @Override
    public void setDefPPr(final CTTextParagraphProperties defPPr) {
        this.generatedSetterHelperImpl(defPPr, CTTextListStyleImpl.DEFPPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewDefPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.DEFPPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetDefPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.DEFPPR$0, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl1PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL1PPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl1PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL1PPR$2) != 0;
        }
    }
    
    @Override
    public void setLvl1PPr(final CTTextParagraphProperties lvl1PPr) {
        this.generatedSetterHelperImpl(lvl1PPr, CTTextListStyleImpl.LVL1PPR$2, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl1PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL1PPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetLvl1PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL1PPR$2, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl2PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL2PPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl2PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL2PPR$4) != 0;
        }
    }
    
    @Override
    public void setLvl2PPr(final CTTextParagraphProperties lvl2PPr) {
        this.generatedSetterHelperImpl(lvl2PPr, CTTextListStyleImpl.LVL2PPR$4, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl2PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL2PPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetLvl2PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL2PPR$4, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl3PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL3PPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl3PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL3PPR$6) != 0;
        }
    }
    
    @Override
    public void setLvl3PPr(final CTTextParagraphProperties lvl3PPr) {
        this.generatedSetterHelperImpl(lvl3PPr, CTTextListStyleImpl.LVL3PPR$6, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl3PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL3PPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetLvl3PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL3PPR$6, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl4PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL4PPR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl4PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL4PPR$8) != 0;
        }
    }
    
    @Override
    public void setLvl4PPr(final CTTextParagraphProperties lvl4PPr) {
        this.generatedSetterHelperImpl(lvl4PPr, CTTextListStyleImpl.LVL4PPR$8, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl4PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL4PPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetLvl4PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL4PPR$8, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl5PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL5PPR$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl5PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL5PPR$10) != 0;
        }
    }
    
    @Override
    public void setLvl5PPr(final CTTextParagraphProperties lvl5PPr) {
        this.generatedSetterHelperImpl(lvl5PPr, CTTextListStyleImpl.LVL5PPR$10, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl5PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL5PPR$10);
            return target;
        }
    }
    
    @Override
    public void unsetLvl5PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL5PPR$10, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl6PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL6PPR$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl6PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL6PPR$12) != 0;
        }
    }
    
    @Override
    public void setLvl6PPr(final CTTextParagraphProperties lvl6PPr) {
        this.generatedSetterHelperImpl(lvl6PPr, CTTextListStyleImpl.LVL6PPR$12, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl6PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL6PPR$12);
            return target;
        }
    }
    
    @Override
    public void unsetLvl6PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL6PPR$12, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl7PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL7PPR$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl7PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL7PPR$14) != 0;
        }
    }
    
    @Override
    public void setLvl7PPr(final CTTextParagraphProperties lvl7PPr) {
        this.generatedSetterHelperImpl(lvl7PPr, CTTextListStyleImpl.LVL7PPR$14, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl7PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL7PPR$14);
            return target;
        }
    }
    
    @Override
    public void unsetLvl7PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL7PPR$14, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl8PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL8PPR$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl8PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL8PPR$16) != 0;
        }
    }
    
    @Override
    public void setLvl8PPr(final CTTextParagraphProperties lvl8PPr) {
        this.generatedSetterHelperImpl(lvl8PPr, CTTextListStyleImpl.LVL8PPR$16, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl8PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL8PPR$16);
            return target;
        }
    }
    
    @Override
    public void unsetLvl8PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL8PPR$16, 0);
        }
    }
    
    @Override
    public CTTextParagraphProperties getLvl9PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().find_element_user(CTTextListStyleImpl.LVL9PPR$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLvl9PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTextListStyleImpl.LVL9PPR$18) != 0;
        }
    }
    
    @Override
    public void setLvl9PPr(final CTTextParagraphProperties lvl9PPr) {
        this.generatedSetterHelperImpl(lvl9PPr, CTTextListStyleImpl.LVL9PPR$18, 0, (short)1);
    }
    
    @Override
    public CTTextParagraphProperties addNewLvl9PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextParagraphProperties target = null;
            target = (CTTextParagraphProperties)this.get_store().add_element_user(CTTextListStyleImpl.LVL9PPR$18);
            return target;
        }
    }
    
    @Override
    public void unsetLvl9PPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.LVL9PPR$18, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTextListStyleImpl.EXTLST$20, 0);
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
            return this.get_store().count_elements(CTTextListStyleImpl.EXTLST$20) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTextListStyleImpl.EXTLST$20, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTextListStyleImpl.EXTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTextListStyleImpl.EXTLST$20, 0);
        }
    }
    
    static {
        DEFPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "defPPr");
        LVL1PPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl1pPr");
        LVL2PPR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl2pPr");
        LVL3PPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl3pPr");
        LVL4PPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl4pPr");
        LVL5PPR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl5pPr");
        LVL6PPR$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl6pPr");
        LVL7PPR$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl7pPr");
        LVL8PPR$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl8pPr");
        LVL9PPR$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lvl9pPr");
        EXTLST$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
