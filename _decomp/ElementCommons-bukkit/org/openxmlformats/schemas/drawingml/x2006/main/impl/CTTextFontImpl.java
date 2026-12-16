// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlByte;
import org.openxmlformats.schemas.drawingml.x2006.main.STPitchFamily;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPanose;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextTypeface;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTextFontImpl extends XmlComplexContentImpl implements CTTextFont
{
    private static final long serialVersionUID = 1L;
    private static final QName TYPEFACE$0;
    private static final QName PANOSE$2;
    private static final QName PITCHFAMILY$4;
    private static final QName CHARSET$6;
    
    public CTTextFontImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getTypeface() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.TYPEFACE$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STTextTypeface xgetTypeface() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextTypeface target = null;
            target = (STTextTypeface)this.get_store().find_attribute_user(CTTextFontImpl.TYPEFACE$0);
            return target;
        }
    }
    
    @Override
    public void setTypeface(final String typeface) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.TYPEFACE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFontImpl.TYPEFACE$0);
            }
            target.setStringValue(typeface);
        }
    }
    
    @Override
    public void xsetTypeface(final STTextTypeface typeface) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextTypeface target = null;
            target = (STTextTypeface)this.get_store().find_attribute_user(CTTextFontImpl.TYPEFACE$0);
            if (target == null) {
                target = (STTextTypeface)this.get_store().add_attribute_user(CTTextFontImpl.TYPEFACE$0);
            }
            target.set(typeface);
        }
    }
    
    @Override
    public byte[] getPanose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.PANOSE$2);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STPanose xgetPanose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPanose target = null;
            target = (STPanose)this.get_store().find_attribute_user(CTTextFontImpl.PANOSE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetPanose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextFontImpl.PANOSE$2) != null;
        }
    }
    
    @Override
    public void setPanose(final byte[] panose) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.PANOSE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFontImpl.PANOSE$2);
            }
            target.setByteArrayValue(panose);
        }
    }
    
    @Override
    public void xsetPanose(final STPanose panose) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPanose target = null;
            target = (STPanose)this.get_store().find_attribute_user(CTTextFontImpl.PANOSE$2);
            if (target == null) {
                target = (STPanose)this.get_store().add_attribute_user(CTTextFontImpl.PANOSE$2);
            }
            target.set((XmlObject)panose);
        }
    }
    
    @Override
    public void unsetPanose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextFontImpl.PANOSE$2);
        }
    }
    
    @Override
    public byte getPitchFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextFontImpl.PITCHFAMILY$4);
            }
            if (target == null) {
                return 0;
            }
            return target.getByteValue();
        }
    }
    
    @Override
    public STPitchFamily xgetPitchFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPitchFamily target = null;
            target = (STPitchFamily)this.get_store().find_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            if (target == null) {
                target = (STPitchFamily)this.get_default_attribute_value(CTTextFontImpl.PITCHFAMILY$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPitchFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextFontImpl.PITCHFAMILY$4) != null;
        }
    }
    
    @Override
    public void setPitchFamily(final byte pitchFamily) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            }
            target.setByteValue(pitchFamily);
        }
    }
    
    @Override
    public void xsetPitchFamily(final STPitchFamily pitchFamily) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPitchFamily target = null;
            target = (STPitchFamily)this.get_store().find_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            if (target == null) {
                target = (STPitchFamily)this.get_store().add_attribute_user(CTTextFontImpl.PITCHFAMILY$4);
            }
            target.set(pitchFamily);
        }
    }
    
    @Override
    public void unsetPitchFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextFontImpl.PITCHFAMILY$4);
        }
    }
    
    @Override
    public byte getCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.CHARSET$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTextFontImpl.CHARSET$6);
            }
            if (target == null) {
                return 0;
            }
            return target.getByteValue();
        }
    }
    
    @Override
    public XmlByte xgetCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_attribute_user(CTTextFontImpl.CHARSET$6);
            if (target == null) {
                target = (XmlByte)this.get_default_attribute_value(CTTextFontImpl.CHARSET$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTextFontImpl.CHARSET$6) != null;
        }
    }
    
    @Override
    public void setCharset(final byte charset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTextFontImpl.CHARSET$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTextFontImpl.CHARSET$6);
            }
            target.setByteValue(charset);
        }
    }
    
    @Override
    public void xsetCharset(final XmlByte charset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlByte target = null;
            target = (XmlByte)this.get_store().find_attribute_user(CTTextFontImpl.CHARSET$6);
            if (target == null) {
                target = (XmlByte)this.get_store().add_attribute_user(CTTextFontImpl.CHARSET$6);
            }
            target.set(charset);
        }
    }
    
    @Override
    public void unsetCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTextFontImpl.CHARSET$6);
        }
    }
    
    static {
        TYPEFACE$0 = new QName("", "typeface");
        PANOSE$2 = new QName("", "panose");
        PITCHFAMILY$4 = new QName("", "pitchFamily");
        CHARSET$6 = new QName("", "charset");
    }
}
