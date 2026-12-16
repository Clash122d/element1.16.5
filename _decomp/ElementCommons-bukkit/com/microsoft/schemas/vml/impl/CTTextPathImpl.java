// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTTextPath;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextPathImpl extends XmlComplexContentImpl implements CTTextPath
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName STYLE$2;
    private static final QName ON$4;
    private static final QName FITSHAPE$6;
    private static final QName FITPATH$8;
    private static final QName TRIM$10;
    private static final QName XSCALE$12;
    private static final QName STRING$14;
    
    public CTTextPathImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.ID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.ID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextPathImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.ID$0);
        }
    }
    
    @Override
    public String getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.STYLE$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.STYLE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.STYLE$2) != null;
        }
    }
    
    @Override
    public void setStyle(final String style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.STYLE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.STYLE$2);
            }
            target.setStringValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlString style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.STYLE$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextPathImpl.STYLE$2);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.STYLE$2);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.ON$4);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.ON$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.ON$4) != null;
        }
    }
    
    @Override
    public void setOn(final STTrueFalse.Enum on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.ON$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.ON$4);
            }
            target.setEnumValue(on);
        }
    }
    
    @Override
    public void xsetOn(final STTrueFalse on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.ON$4);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextPathImpl.ON$4);
            }
            target.set(on);
        }
    }
    
    @Override
    public void unsetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.ON$4);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFitshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.FITSHAPE$6);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetFitshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.FITSHAPE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetFitshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.FITSHAPE$6) != null;
        }
    }
    
    @Override
    public void setFitshape(final STTrueFalse.Enum fitshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.FITSHAPE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.FITSHAPE$6);
            }
            target.setEnumValue(fitshape);
        }
    }
    
    @Override
    public void xsetFitshape(final STTrueFalse fitshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.FITSHAPE$6);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextPathImpl.FITSHAPE$6);
            }
            target.set(fitshape);
        }
    }
    
    @Override
    public void unsetFitshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.FITSHAPE$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFitpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.FITPATH$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetFitpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.FITPATH$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetFitpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.FITPATH$8) != null;
        }
    }
    
    @Override
    public void setFitpath(final STTrueFalse.Enum fitpath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.FITPATH$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.FITPATH$8);
            }
            target.setEnumValue(fitpath);
        }
    }
    
    @Override
    public void xsetFitpath(final STTrueFalse fitpath) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.FITPATH$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextPathImpl.FITPATH$8);
            }
            target.set(fitpath);
        }
    }
    
    @Override
    public void unsetFitpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.FITPATH$8);
        }
    }
    
    @Override
    public STTrueFalse.Enum getTrim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.TRIM$10);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetTrim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.TRIM$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetTrim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.TRIM$10) != null;
        }
    }
    
    @Override
    public void setTrim(final STTrueFalse.Enum trim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.TRIM$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.TRIM$10);
            }
            target.setEnumValue(trim);
        }
    }
    
    @Override
    public void xsetTrim(final STTrueFalse trim) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.TRIM$10);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextPathImpl.TRIM$10);
            }
            target.set(trim);
        }
    }
    
    @Override
    public void unsetTrim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.TRIM$10);
        }
    }
    
    @Override
    public STTrueFalse.Enum getXscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.XSCALE$12);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetXscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.XSCALE$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetXscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.XSCALE$12) != null;
        }
    }
    
    @Override
    public void setXscale(final STTrueFalse.Enum xscale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.XSCALE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.XSCALE$12);
            }
            target.setEnumValue(xscale);
        }
    }
    
    @Override
    public void xsetXscale(final STTrueFalse xscale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTTextPathImpl.XSCALE$12);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTTextPathImpl.XSCALE$12);
            }
            target.set(xscale);
        }
    }
    
    @Override
    public void unsetXscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.XSCALE$12);
        }
    }
    
    @Override
    public String getString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.STRING$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.STRING$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextPathImpl.STRING$14) != null;
        }
    }
    
    @Override
    public void setString(final String string) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextPathImpl.STRING$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextPathImpl.STRING$14);
            }
            target.setStringValue(string);
        }
    }
    
    @Override
    public void xsetString(final XmlString string) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTextPathImpl.STRING$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTextPathImpl.STRING$14);
            }
            target.set(string);
        }
    }
    
    @Override
    public void unsetString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextPathImpl.STRING$14);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        STYLE$2 = new QName("", "style");
        ON$4 = new QName("", "on");
        FITSHAPE$6 = new QName("", "fitshape");
        FITPATH$8 = new QName("", "fitpath");
        TRIM$10 = new QName("", "trim");
        XSCALE$12 = new QName("", "xscale");
        STRING$14 = new QName("", "string");
    }
}
