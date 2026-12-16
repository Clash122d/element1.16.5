// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import com.microsoft.schemas.vml.STShadowType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTShadow;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShadowImpl extends XmlComplexContentImpl implements CTShadow
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName ON$2;
    private static final QName TYPE$4;
    private static final QName OBSCURED$6;
    private static final QName COLOR$8;
    private static final QName OPACITY$10;
    private static final QName OFFSET$12;
    private static final QName COLOR2$14;
    private static final QName OFFSET2$16;
    private static final QName ORIGIN$18;
    private static final QName MATRIX$20;
    
    public CTShadowImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ID$0);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.ID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.ID$0);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ON$2);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShadowImpl.ON$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.ON$2) != null;
        }
    }
    
    @Override
    public void setOn(final STTrueFalse.Enum on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ON$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.ON$2);
            }
            target.setEnumValue(on);
        }
    }
    
    @Override
    public void xsetOn(final STTrueFalse on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShadowImpl.ON$2);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShadowImpl.ON$2);
            }
            target.set(on);
        }
    }
    
    @Override
    public void unsetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.ON$2);
        }
    }
    
    @Override
    public STShadowType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.TYPE$4);
            if (target == null) {
                return null;
            }
            return (STShadowType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STShadowType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShadowType target = null;
            target = (STShadowType)this.get_store().find_attribute_user(CTShadowImpl.TYPE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.TYPE$4) != null;
        }
    }
    
    @Override
    public void setType(final STShadowType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.TYPE$4);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STShadowType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShadowType target = null;
            target = (STShadowType)this.get_store().find_attribute_user(CTShadowImpl.TYPE$4);
            if (target == null) {
                target = (STShadowType)this.get_store().add_attribute_user(CTShadowImpl.TYPE$4);
            }
            target.set((XmlObject)type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.TYPE$4);
        }
    }
    
    @Override
    public STTrueFalse.Enum getObscured() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OBSCURED$6);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetObscured() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShadowImpl.OBSCURED$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetObscured() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.OBSCURED$6) != null;
        }
    }
    
    @Override
    public void setObscured(final STTrueFalse.Enum obscured) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OBSCURED$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.OBSCURED$6);
            }
            target.setEnumValue(obscured);
        }
    }
    
    @Override
    public void xsetObscured(final STTrueFalse obscured) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShadowImpl.OBSCURED$6);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShadowImpl.OBSCURED$6);
            }
            target.set(obscured);
        }
    }
    
    @Override
    public void unsetObscured() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.OBSCURED$6);
        }
    }
    
    @Override
    public String getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.COLOR$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShadowImpl.COLOR$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.COLOR$8) != null;
        }
    }
    
    @Override
    public void setColor(final String color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.COLOR$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.COLOR$8);
            }
            target.setStringValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STColorType color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShadowImpl.COLOR$8);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTShadowImpl.COLOR$8);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.COLOR$8);
        }
    }
    
    @Override
    public String getOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OPACITY$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OPACITY$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.OPACITY$10) != null;
        }
    }
    
    @Override
    public void setOpacity(final String opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OPACITY$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.OPACITY$10);
            }
            target.setStringValue(opacity);
        }
    }
    
    @Override
    public void xsetOpacity(final XmlString opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OPACITY$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.OPACITY$10);
            }
            target.set(opacity);
        }
    }
    
    @Override
    public void unsetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.OPACITY$10);
        }
    }
    
    @Override
    public String getOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OFFSET$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OFFSET$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.OFFSET$12) != null;
        }
    }
    
    @Override
    public void setOffset(final String offset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OFFSET$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.OFFSET$12);
            }
            target.setStringValue(offset);
        }
    }
    
    @Override
    public void xsetOffset(final XmlString offset) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OFFSET$12);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.OFFSET$12);
            }
            target.set(offset);
        }
    }
    
    @Override
    public void unsetOffset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.OFFSET$12);
        }
    }
    
    @Override
    public String getColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.COLOR2$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShadowImpl.COLOR2$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.COLOR2$14) != null;
        }
    }
    
    @Override
    public void setColor2(final String color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.COLOR2$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.COLOR2$14);
            }
            target.setStringValue(color2);
        }
    }
    
    @Override
    public void xsetColor2(final STColorType color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShadowImpl.COLOR2$14);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTShadowImpl.COLOR2$14);
            }
            target.set(color2);
        }
    }
    
    @Override
    public void unsetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.COLOR2$14);
        }
    }
    
    @Override
    public String getOffset2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OFFSET2$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOffset2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OFFSET2$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetOffset2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.OFFSET2$16) != null;
        }
    }
    
    @Override
    public void setOffset2(final String offset2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.OFFSET2$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.OFFSET2$16);
            }
            target.setStringValue(offset2);
        }
    }
    
    @Override
    public void xsetOffset2(final XmlString offset2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.OFFSET2$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.OFFSET2$16);
            }
            target.set(offset2);
        }
    }
    
    @Override
    public void unsetOffset2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.OFFSET2$16);
        }
    }
    
    @Override
    public String getOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ORIGIN$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.ORIGIN$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.ORIGIN$18) != null;
        }
    }
    
    @Override
    public void setOrigin(final String origin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.ORIGIN$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.ORIGIN$18);
            }
            target.setStringValue(origin);
        }
    }
    
    @Override
    public void xsetOrigin(final XmlString origin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.ORIGIN$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.ORIGIN$18);
            }
            target.set(origin);
        }
    }
    
    @Override
    public void unsetOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.ORIGIN$18);
        }
    }
    
    @Override
    public String getMatrix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.MATRIX$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetMatrix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.MATRIX$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetMatrix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShadowImpl.MATRIX$20) != null;
        }
    }
    
    @Override
    public void setMatrix(final String matrix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShadowImpl.MATRIX$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShadowImpl.MATRIX$20);
            }
            target.setStringValue(matrix);
        }
    }
    
    @Override
    public void xsetMatrix(final XmlString matrix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShadowImpl.MATRIX$20);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShadowImpl.MATRIX$20);
            }
            target.set(matrix);
        }
    }
    
    @Override
    public void unsetMatrix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShadowImpl.MATRIX$20);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        ON$2 = new QName("", "on");
        TYPE$4 = new QName("", "type");
        OBSCURED$6 = new QName("", "obscured");
        COLOR$8 = new QName("", "color");
        OPACITY$10 = new QName("", "opacity");
        OFFSET$12 = new QName("", "offset");
        COLOR2$14 = new QName("", "color2");
        OFFSET2$16 = new QName("", "offset2");
        ORIGIN$18 = new QName("", "origin");
        MATRIX$20 = new QName("", "matrix");
    }
}
