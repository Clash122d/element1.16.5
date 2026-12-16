// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorScheme;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorSchemeImpl extends XmlComplexContentImpl implements CTColorScheme
{
    private static final long serialVersionUID = 1L;
    private static final QName DK1$0;
    private static final QName LT1$2;
    private static final QName DK2$4;
    private static final QName LT2$6;
    private static final QName ACCENT1$8;
    private static final QName ACCENT2$10;
    private static final QName ACCENT3$12;
    private static final QName ACCENT4$14;
    private static final QName ACCENT5$16;
    private static final QName ACCENT6$18;
    private static final QName HLINK$20;
    private static final QName FOLHLINK$22;
    private static final QName EXTLST$24;
    private static final QName NAME$26;
    
    public CTColorSchemeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTColor getDk1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.DK1$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDk1(final CTColor dk1) {
        this.generatedSetterHelperImpl(dk1, CTColorSchemeImpl.DK1$0, 0, (short)1);
    }
    
    @Override
    public CTColor addNewDk1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.DK1$0);
            return target;
        }
    }
    
    @Override
    public CTColor getLt1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.LT1$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLt1(final CTColor lt1) {
        this.generatedSetterHelperImpl(lt1, CTColorSchemeImpl.LT1$2, 0, (short)1);
    }
    
    @Override
    public CTColor addNewLt1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.LT1$2);
            return target;
        }
    }
    
    @Override
    public CTColor getDk2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.DK2$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setDk2(final CTColor dk2) {
        this.generatedSetterHelperImpl(dk2, CTColorSchemeImpl.DK2$4, 0, (short)1);
    }
    
    @Override
    public CTColor addNewDk2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.DK2$4);
            return target;
        }
    }
    
    @Override
    public CTColor getLt2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.LT2$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLt2(final CTColor lt2) {
        this.generatedSetterHelperImpl(lt2, CTColorSchemeImpl.LT2$6, 0, (short)1);
    }
    
    @Override
    public CTColor addNewLt2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.LT2$6);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT1$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent1(final CTColor accent1) {
        this.generatedSetterHelperImpl(accent1, CTColorSchemeImpl.ACCENT1$8, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT1$8);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT2$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent2(final CTColor accent2) {
        this.generatedSetterHelperImpl(accent2, CTColorSchemeImpl.ACCENT2$10, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT2$10);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT3$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent3(final CTColor accent3) {
        this.generatedSetterHelperImpl(accent3, CTColorSchemeImpl.ACCENT3$12, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT3$12);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT4$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent4(final CTColor accent4) {
        this.generatedSetterHelperImpl(accent4, CTColorSchemeImpl.ACCENT4$14, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT4$14);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent5() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT5$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent5(final CTColor accent5) {
        this.generatedSetterHelperImpl(accent5, CTColorSchemeImpl.ACCENT5$16, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent5() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT5$16);
            return target;
        }
    }
    
    @Override
    public CTColor getAccent6() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.ACCENT6$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAccent6(final CTColor accent6) {
        this.generatedSetterHelperImpl(accent6, CTColorSchemeImpl.ACCENT6$18, 0, (short)1);
    }
    
    @Override
    public CTColor addNewAccent6() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.ACCENT6$18);
            return target;
        }
    }
    
    @Override
    public CTColor getHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.HLINK$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setHlink(final CTColor hlink) {
        this.generatedSetterHelperImpl(hlink, CTColorSchemeImpl.HLINK$20, 0, (short)1);
    }
    
    @Override
    public CTColor addNewHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.HLINK$20);
            return target;
        }
    }
    
    @Override
    public CTColor getFolHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorSchemeImpl.FOLHLINK$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFolHlink(final CTColor folHlink) {
        this.generatedSetterHelperImpl(folHlink, CTColorSchemeImpl.FOLHLINK$22, 0, (short)1);
    }
    
    @Override
    public CTColor addNewFolHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorSchemeImpl.FOLHLINK$22);
            return target;
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTColorSchemeImpl.EXTLST$24, 0);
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
            return this.get_store().count_elements(CTColorSchemeImpl.EXTLST$24) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTColorSchemeImpl.EXTLST$24, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTColorSchemeImpl.EXTLST$24);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorSchemeImpl.EXTLST$24, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorSchemeImpl.NAME$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTColorSchemeImpl.NAME$26);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorSchemeImpl.NAME$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorSchemeImpl.NAME$26);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTColorSchemeImpl.NAME$26);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTColorSchemeImpl.NAME$26);
            }
            target.set(name);
        }
    }
    
    static {
        DK1$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "dk1");
        LT1$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lt1");
        DK2$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "dk2");
        LT2$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lt2");
        ACCENT1$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent1");
        ACCENT2$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent2");
        ACCENT3$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent3");
        ACCENT4$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent4");
        ACCENT5$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent5");
        ACCENT6$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "accent6");
        HLINK$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hlink");
        FOLHLINK$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "folHlink");
        EXTLST$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        NAME$26 = new QName("", "name");
    }
}
