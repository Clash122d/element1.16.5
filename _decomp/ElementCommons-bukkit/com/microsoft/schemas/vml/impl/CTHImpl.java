// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalseBlank;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTH;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHImpl extends XmlComplexContentImpl implements CTH
{
    private static final long serialVersionUID = 1L;
    private static final QName POSITION$0;
    private static final QName POLAR$2;
    private static final QName MAP$4;
    private static final QName INVX$6;
    private static final QName INVY$8;
    private static final QName SWITCH$10;
    private static final QName XRANGE$12;
    private static final QName YRANGE$14;
    private static final QName RADIUSRANGE$16;
    
    public CTHImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.POSITION$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.POSITION$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.POSITION$0) != null;
        }
    }
    
    @Override
    public void setPosition(final String position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.POSITION$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.POSITION$0);
            }
            target.setStringValue(position);
        }
    }
    
    @Override
    public void xsetPosition(final XmlString position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.POSITION$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.POSITION$0);
            }
            target.set(position);
        }
    }
    
    @Override
    public void unsetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.POSITION$0);
        }
    }
    
    @Override
    public String getPolar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.POLAR$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetPolar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.POLAR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetPolar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.POLAR$2) != null;
        }
    }
    
    @Override
    public void setPolar(final String polar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.POLAR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.POLAR$2);
            }
            target.setStringValue(polar);
        }
    }
    
    @Override
    public void xsetPolar(final XmlString polar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.POLAR$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.POLAR$2);
            }
            target.set(polar);
        }
    }
    
    @Override
    public void unsetPolar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.POLAR$2);
        }
    }
    
    @Override
    public String getMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.MAP$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.MAP$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.MAP$4) != null;
        }
    }
    
    @Override
    public void setMap(final String map) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.MAP$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.MAP$4);
            }
            target.setStringValue(map);
        }
    }
    
    @Override
    public void xsetMap(final XmlString map) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.MAP$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.MAP$4);
            }
            target.set(map);
        }
    }
    
    @Override
    public void unsetMap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.MAP$4);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInvx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.INVX$6);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetInvx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTHImpl.INVX$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetInvx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.INVX$6) != null;
        }
    }
    
    @Override
    public void setInvx(final STTrueFalse.Enum invx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.INVX$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.INVX$6);
            }
            target.setEnumValue(invx);
        }
    }
    
    @Override
    public void xsetInvx(final STTrueFalse invx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTHImpl.INVX$6);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTHImpl.INVX$6);
            }
            target.set(invx);
        }
    }
    
    @Override
    public void unsetInvx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.INVX$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInvy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.INVY$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetInvy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTHImpl.INVY$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetInvy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.INVY$8) != null;
        }
    }
    
    @Override
    public void setInvy(final STTrueFalse.Enum invy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.INVY$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.INVY$8);
            }
            target.setEnumValue(invy);
        }
    }
    
    @Override
    public void xsetInvy(final STTrueFalse invy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTHImpl.INVY$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTHImpl.INVY$8);
            }
            target.set(invy);
        }
    }
    
    @Override
    public void unsetInvy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.INVY$8);
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum getSwitch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.SWITCH$10);
            if (target == null) {
                return null;
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalseBlank xgetSwitch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTHImpl.SWITCH$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetSwitch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.SWITCH$10) != null;
        }
    }
    
    @Override
    public void setSwitch(final STTrueFalseBlank.Enum xswitch) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.SWITCH$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.SWITCH$10);
            }
            target.setEnumValue(xswitch);
        }
    }
    
    @Override
    public void xsetSwitch(final STTrueFalseBlank xswitch) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTHImpl.SWITCH$10);
            if (target == null) {
                target = (STTrueFalseBlank)this.get_store().add_attribute_user(CTHImpl.SWITCH$10);
            }
            target.set(xswitch);
        }
    }
    
    @Override
    public void unsetSwitch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.SWITCH$10);
        }
    }
    
    @Override
    public String getXrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.XRANGE$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetXrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.XRANGE$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetXrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.XRANGE$12) != null;
        }
    }
    
    @Override
    public void setXrange(final String xrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.XRANGE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.XRANGE$12);
            }
            target.setStringValue(xrange);
        }
    }
    
    @Override
    public void xsetXrange(final XmlString xrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.XRANGE$12);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.XRANGE$12);
            }
            target.set(xrange);
        }
    }
    
    @Override
    public void unsetXrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.XRANGE$12);
        }
    }
    
    @Override
    public String getYrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.YRANGE$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetYrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.YRANGE$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetYrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.YRANGE$14) != null;
        }
    }
    
    @Override
    public void setYrange(final String yrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.YRANGE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.YRANGE$14);
            }
            target.setStringValue(yrange);
        }
    }
    
    @Override
    public void xsetYrange(final XmlString yrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.YRANGE$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.YRANGE$14);
            }
            target.set(yrange);
        }
    }
    
    @Override
    public void unsetYrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.YRANGE$14);
        }
    }
    
    @Override
    public String getRadiusrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.RADIUSRANGE$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetRadiusrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.RADIUSRANGE$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetRadiusrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHImpl.RADIUSRANGE$16) != null;
        }
    }
    
    @Override
    public void setRadiusrange(final String radiusrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHImpl.RADIUSRANGE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHImpl.RADIUSRANGE$16);
            }
            target.setStringValue(radiusrange);
        }
    }
    
    @Override
    public void xsetRadiusrange(final XmlString radiusrange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHImpl.RADIUSRANGE$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHImpl.RADIUSRANGE$16);
            }
            target.set(radiusrange);
        }
    }
    
    @Override
    public void unsetRadiusrange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHImpl.RADIUSRANGE$16);
        }
    }
    
    static {
        POSITION$0 = new QName("", "position");
        POLAR$2 = new QName("", "polar");
        MAP$4 = new QName("", "map");
        INVX$6 = new QName("", "invx");
        INVY$8 = new QName("", "invy");
        SWITCH$10 = new QName("", "switch");
        XRANGE$12 = new QName("", "xrange");
        YRANGE$14 = new QName("", "yrange");
        RADIUSRANGE$16 = new QName("", "radiusrange");
    }
}
