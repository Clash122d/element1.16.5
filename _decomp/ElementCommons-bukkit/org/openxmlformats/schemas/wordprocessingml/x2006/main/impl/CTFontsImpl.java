// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTheme;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHint;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontsImpl extends XmlComplexContentImpl implements CTFonts
{
    private static final long serialVersionUID = 1L;
    private static final QName HINT$0;
    private static final QName ASCII$2;
    private static final QName HANSI$4;
    private static final QName EASTASIA$6;
    private static final QName CS$8;
    private static final QName ASCIITHEME$10;
    private static final QName HANSITHEME$12;
    private static final QName EASTASIATHEME$14;
    private static final QName CSTHEME$16;
    
    public CTFontsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STHint.Enum getHint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HINT$0);
            if (target == null) {
                return null;
            }
            return (STHint.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STHint xgetHint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHint target = null;
            target = (STHint)this.get_store().find_attribute_user(CTFontsImpl.HINT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetHint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.HINT$0) != null;
        }
    }
    
    @Override
    public void setHint(final STHint.Enum hint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HINT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.HINT$0);
            }
            target.setEnumValue((StringEnumAbstractBase)hint);
        }
    }
    
    @Override
    public void xsetHint(final STHint hint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHint target = null;
            target = (STHint)this.get_store().find_attribute_user(CTFontsImpl.HINT$0);
            if (target == null) {
                target = (STHint)this.get_store().add_attribute_user(CTFontsImpl.HINT$0);
            }
            target.set((XmlObject)hint);
        }
    }
    
    @Override
    public void unsetHint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.HINT$0);
        }
    }
    
    @Override
    public String getAscii() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.ASCII$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetAscii() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.ASCII$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetAscii() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.ASCII$2) != null;
        }
    }
    
    @Override
    public void setAscii(final String ascii) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.ASCII$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.ASCII$2);
            }
            target.setStringValue(ascii);
        }
    }
    
    @Override
    public void xsetAscii(final STString ascii) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.ASCII$2);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTFontsImpl.ASCII$2);
            }
            target.set(ascii);
        }
    }
    
    @Override
    public void unsetAscii() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.ASCII$2);
        }
    }
    
    @Override
    public String getHAnsi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HANSI$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetHAnsi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.HANSI$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetHAnsi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.HANSI$4) != null;
        }
    }
    
    @Override
    public void setHAnsi(final String hAnsi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HANSI$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.HANSI$4);
            }
            target.setStringValue(hAnsi);
        }
    }
    
    @Override
    public void xsetHAnsi(final STString hAnsi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.HANSI$4);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTFontsImpl.HANSI$4);
            }
            target.set(hAnsi);
        }
    }
    
    @Override
    public void unsetHAnsi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.HANSI$4);
        }
    }
    
    @Override
    public String getEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.EASTASIA$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.EASTASIA$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.EASTASIA$6) != null;
        }
    }
    
    @Override
    public void setEastAsia(final String eastAsia) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.EASTASIA$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.EASTASIA$6);
            }
            target.setStringValue(eastAsia);
        }
    }
    
    @Override
    public void xsetEastAsia(final STString eastAsia) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.EASTASIA$6);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTFontsImpl.EASTASIA$6);
            }
            target.set(eastAsia);
        }
    }
    
    @Override
    public void unsetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.EASTASIA$6);
        }
    }
    
    @Override
    public String getCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.CS$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.CS$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.CS$8) != null;
        }
    }
    
    @Override
    public void setCs(final String cs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.CS$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.CS$8);
            }
            target.setStringValue(cs);
        }
    }
    
    @Override
    public void xsetCs(final STString cs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTFontsImpl.CS$8);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTFontsImpl.CS$8);
            }
            target.set(cs);
        }
    }
    
    @Override
    public void unsetCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.CS$8);
        }
    }
    
    @Override
    public STTheme.Enum getAsciiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.ASCIITHEME$10);
            if (target == null) {
                return null;
            }
            return (STTheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTheme xgetAsciiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.ASCIITHEME$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetAsciiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.ASCIITHEME$10) != null;
        }
    }
    
    @Override
    public void setAsciiTheme(final STTheme.Enum asciiTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.ASCIITHEME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.ASCIITHEME$10);
            }
            target.setEnumValue(asciiTheme);
        }
    }
    
    @Override
    public void xsetAsciiTheme(final STTheme asciiTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.ASCIITHEME$10);
            if (target == null) {
                target = (STTheme)this.get_store().add_attribute_user(CTFontsImpl.ASCIITHEME$10);
            }
            target.set(asciiTheme);
        }
    }
    
    @Override
    public void unsetAsciiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.ASCIITHEME$10);
        }
    }
    
    @Override
    public STTheme.Enum getHAnsiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HANSITHEME$12);
            if (target == null) {
                return null;
            }
            return (STTheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTheme xgetHAnsiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.HANSITHEME$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetHAnsiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.HANSITHEME$12) != null;
        }
    }
    
    @Override
    public void setHAnsiTheme(final STTheme.Enum hAnsiTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.HANSITHEME$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.HANSITHEME$12);
            }
            target.setEnumValue(hAnsiTheme);
        }
    }
    
    @Override
    public void xsetHAnsiTheme(final STTheme hAnsiTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.HANSITHEME$12);
            if (target == null) {
                target = (STTheme)this.get_store().add_attribute_user(CTFontsImpl.HANSITHEME$12);
            }
            target.set(hAnsiTheme);
        }
    }
    
    @Override
    public void unsetHAnsiTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.HANSITHEME$12);
        }
    }
    
    @Override
    public STTheme.Enum getEastAsiaTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            if (target == null) {
                return null;
            }
            return (STTheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTheme xgetEastAsiaTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetEastAsiaTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.EASTASIATHEME$14) != null;
        }
    }
    
    @Override
    public void setEastAsiaTheme(final STTheme.Enum eastAsiaTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            }
            target.setEnumValue(eastAsiaTheme);
        }
    }
    
    @Override
    public void xsetEastAsiaTheme(final STTheme eastAsiaTheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            if (target == null) {
                target = (STTheme)this.get_store().add_attribute_user(CTFontsImpl.EASTASIATHEME$14);
            }
            target.set(eastAsiaTheme);
        }
    }
    
    @Override
    public void unsetEastAsiaTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.EASTASIATHEME$14);
        }
    }
    
    @Override
    public STTheme.Enum getCstheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.CSTHEME$16);
            if (target == null) {
                return null;
            }
            return (STTheme.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTheme xgetCstheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.CSTHEME$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetCstheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFontsImpl.CSTHEME$16) != null;
        }
    }
    
    @Override
    public void setCstheme(final STTheme.Enum cstheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontsImpl.CSTHEME$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontsImpl.CSTHEME$16);
            }
            target.setEnumValue(cstheme);
        }
    }
    
    @Override
    public void xsetCstheme(final STTheme cstheme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTheme target = null;
            target = (STTheme)this.get_store().find_attribute_user(CTFontsImpl.CSTHEME$16);
            if (target == null) {
                target = (STTheme)this.get_store().add_attribute_user(CTFontsImpl.CSTHEME$16);
            }
            target.set(cstheme);
        }
    }
    
    @Override
    public void unsetCstheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFontsImpl.CSTHEME$16);
        }
    }
    
    static {
        HINT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hint");
        ASCII$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ascii");
        HANSI$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hAnsi");
        EASTASIA$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsia");
        CS$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cs");
        ASCIITHEME$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "asciiTheme");
        HANSITHEME$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hAnsiTheme");
        EASTASIATHEME$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsiaTheme");
        CSTHEME$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cstheme");
    }
}
