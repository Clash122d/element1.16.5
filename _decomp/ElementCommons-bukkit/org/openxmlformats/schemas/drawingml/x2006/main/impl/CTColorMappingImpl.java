// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STColorSchemeIndex;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorMappingImpl extends XmlComplexContentImpl implements CTColorMapping
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName BG1$2;
    private static final QName TX1$4;
    private static final QName BG2$6;
    private static final QName TX2$8;
    private static final QName ACCENT1$10;
    private static final QName ACCENT2$12;
    private static final QName ACCENT3$14;
    private static final QName ACCENT4$16;
    private static final QName ACCENT5$18;
    private static final QName ACCENT6$20;
    private static final QName HLINK$22;
    private static final QName FOLHLINK$24;
    
    public CTColorMappingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTColorMappingImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTColorMappingImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTColorMappingImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTColorMappingImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorMappingImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getBg1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.BG1$2);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetBg1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.BG1$2);
            return target;
        }
    }
    
    @Override
    public void setBg1(final STColorSchemeIndex.Enum bg1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.BG1$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.BG1$2);
            }
            target.setEnumValue(bg1);
        }
    }
    
    @Override
    public void xsetBg1(final STColorSchemeIndex bg1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.BG1$2);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.BG1$2);
            }
            target.set(bg1);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getTx1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.TX1$4);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetTx1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.TX1$4);
            return target;
        }
    }
    
    @Override
    public void setTx1(final STColorSchemeIndex.Enum tx1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.TX1$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.TX1$4);
            }
            target.setEnumValue(tx1);
        }
    }
    
    @Override
    public void xsetTx1(final STColorSchemeIndex tx1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.TX1$4);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.TX1$4);
            }
            target.set(tx1);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getBg2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.BG2$6);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetBg2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.BG2$6);
            return target;
        }
    }
    
    @Override
    public void setBg2(final STColorSchemeIndex.Enum bg2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.BG2$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.BG2$6);
            }
            target.setEnumValue(bg2);
        }
    }
    
    @Override
    public void xsetBg2(final STColorSchemeIndex bg2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.BG2$6);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.BG2$6);
            }
            target.set(bg2);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getTx2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.TX2$8);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetTx2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.TX2$8);
            return target;
        }
    }
    
    @Override
    public void setTx2(final STColorSchemeIndex.Enum tx2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.TX2$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.TX2$8);
            }
            target.setEnumValue(tx2);
        }
    }
    
    @Override
    public void xsetTx2(final STColorSchemeIndex tx2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.TX2$8);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.TX2$8);
            }
            target.set(tx2);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT1$10);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT1$10);
            return target;
        }
    }
    
    @Override
    public void setAccent1(final STColorSchemeIndex.Enum accent1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT1$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT1$10);
            }
            target.setEnumValue(accent1);
        }
    }
    
    @Override
    public void xsetAccent1(final STColorSchemeIndex accent1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT1$10);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT1$10);
            }
            target.set(accent1);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT2$12);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT2$12);
            return target;
        }
    }
    
    @Override
    public void setAccent2(final STColorSchemeIndex.Enum accent2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT2$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT2$12);
            }
            target.setEnumValue(accent2);
        }
    }
    
    @Override
    public void xsetAccent2(final STColorSchemeIndex accent2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT2$12);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT2$12);
            }
            target.set(accent2);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT3$14);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT3$14);
            return target;
        }
    }
    
    @Override
    public void setAccent3(final STColorSchemeIndex.Enum accent3) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT3$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT3$14);
            }
            target.setEnumValue(accent3);
        }
    }
    
    @Override
    public void xsetAccent3(final STColorSchemeIndex accent3) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT3$14);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT3$14);
            }
            target.set(accent3);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT4$16);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent4() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT4$16);
            return target;
        }
    }
    
    @Override
    public void setAccent4(final STColorSchemeIndex.Enum accent4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT4$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT4$16);
            }
            target.setEnumValue(accent4);
        }
    }
    
    @Override
    public void xsetAccent4(final STColorSchemeIndex accent4) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT4$16);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT4$16);
            }
            target.set(accent4);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent5() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT5$18);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent5() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT5$18);
            return target;
        }
    }
    
    @Override
    public void setAccent5(final STColorSchemeIndex.Enum accent5) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT5$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT5$18);
            }
            target.setEnumValue(accent5);
        }
    }
    
    @Override
    public void xsetAccent5(final STColorSchemeIndex accent5) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT5$18);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT5$18);
            }
            target.set(accent5);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getAccent6() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT6$20);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetAccent6() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT6$20);
            return target;
        }
    }
    
    @Override
    public void setAccent6(final STColorSchemeIndex.Enum accent6) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT6$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT6$20);
            }
            target.setEnumValue(accent6);
        }
    }
    
    @Override
    public void xsetAccent6(final STColorSchemeIndex accent6) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.ACCENT6$20);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.ACCENT6$20);
            }
            target.set(accent6);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.HLINK$22);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.HLINK$22);
            return target;
        }
    }
    
    @Override
    public void setHlink(final STColorSchemeIndex.Enum hlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.HLINK$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.HLINK$22);
            }
            target.setEnumValue(hlink);
        }
    }
    
    @Override
    public void xsetHlink(final STColorSchemeIndex hlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.HLINK$22);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.HLINK$22);
            }
            target.set(hlink);
        }
    }
    
    @Override
    public STColorSchemeIndex.Enum getFolHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            if (target == null) {
                return null;
            }
            return (STColorSchemeIndex.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STColorSchemeIndex xgetFolHlink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            return target;
        }
    }
    
    @Override
    public void setFolHlink(final STColorSchemeIndex.Enum folHlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            }
            target.setEnumValue(folHlink);
        }
    }
    
    @Override
    public void xsetFolHlink(final STColorSchemeIndex folHlink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorSchemeIndex target = null;
            target = (STColorSchemeIndex)this.get_store().find_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            if (target == null) {
                target = (STColorSchemeIndex)this.get_store().add_attribute_user(CTColorMappingImpl.FOLHLINK$24);
            }
            target.set(folHlink);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        BG1$2 = new QName("", "bg1");
        TX1$4 = new QName("", "tx1");
        BG2$6 = new QName("", "bg2");
        TX2$8 = new QName("", "tx2");
        ACCENT1$10 = new QName("", "accent1");
        ACCENT2$12 = new QName("", "accent2");
        ACCENT3$14 = new QName("", "accent3");
        ACCENT4$16 = new QName("", "accent4");
        ACCENT5$18 = new QName("", "accent5");
        ACCENT6$20 = new QName("", "accent6");
        HLINK$22 = new QName("", "hlink");
        FOLHLINK$24 = new QName("", "folHlink");
    }
}
