// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import com.microsoft.schemas.vml.STFillMethod;
import org.apache.xmlbeans.XmlDecimal;
import java.math.BigDecimal;
import com.microsoft.schemas.vml.STImageAspect;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.StringEnumAbstractBase;
import com.microsoft.schemas.vml.STFillType;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTFill;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFillImpl extends XmlComplexContentImpl implements CTFill
{
    private static final long serialVersionUID = 1L;
    private static final QName FILL$0;
    private static final QName ID$2;
    private static final QName TYPE$4;
    private static final QName ON$6;
    private static final QName COLOR$8;
    private static final QName OPACITY$10;
    private static final QName COLOR2$12;
    private static final QName SRC$14;
    private static final QName HREF$16;
    private static final QName ALTHREF$18;
    private static final QName SIZE$20;
    private static final QName ORIGIN$22;
    private static final QName POSITION$24;
    private static final QName ASPECT$26;
    private static final QName COLORS$28;
    private static final QName ANGLE$30;
    private static final QName ALIGNSHAPE$32;
    private static final QName FOCUS$34;
    private static final QName FOCUSSIZE$36;
    private static final QName FOCUSPOSITION$38;
    private static final QName METHOD$40;
    private static final QName DETECTMOUSECLICK$42;
    private static final QName TITLE$44;
    private static final QName OPACITY2$46;
    private static final QName RECOLOR$48;
    private static final QName ROTATE$50;
    private static final QName ID2$52;
    private static final QName RELID$54;
    
    public CTFillImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public com.microsoft.schemas.office.office.CTFill getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            com.microsoft.schemas.office.office.CTFill target = null;
            target = (com.microsoft.schemas.office.office.CTFill)this.get_store().find_element_user(CTFillImpl.FILL$0, 0);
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
            return this.get_store().count_elements(CTFillImpl.FILL$0) != 0;
        }
    }
    
    @Override
    public void setFill(final com.microsoft.schemas.office.office.CTFill fill) {
        this.generatedSetterHelperImpl((XmlObject)fill, CTFillImpl.FILL$0, 0, (short)1);
    }
    
    @Override
    public com.microsoft.schemas.office.office.CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            com.microsoft.schemas.office.office.CTFill target = null;
            target = (com.microsoft.schemas.office.office.CTFill)this.get_store().add_element_user(CTFillImpl.FILL$0);
            return target;
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFillImpl.FILL$0, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ID$2);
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
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ID$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ID$2);
        }
    }
    
    @Override
    public STFillType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.TYPE$4);
            if (target == null) {
                return null;
            }
            return (STFillType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFillType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillType target = null;
            target = (STFillType)this.get_store().find_attribute_user(CTFillImpl.TYPE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.TYPE$4) != null;
        }
    }
    
    @Override
    public void setType(final STFillType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.TYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.TYPE$4);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STFillType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillType target = null;
            target = (STFillType)this.get_store().find_attribute_user(CTFillImpl.TYPE$4);
            if (target == null) {
                target = (STFillType)this.get_store().add_attribute_user(CTFillImpl.TYPE$4);
            }
            target.set((XmlObject)type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.TYPE$4);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ON$6);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ON$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ON$6) != null;
        }
    }
    
    @Override
    public void setOn(final STTrueFalse.Enum on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ON$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ON$6);
            }
            target.setEnumValue(on);
        }
    }
    
    @Override
    public void xsetOn(final STTrueFalse on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ON$6);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTFillImpl.ON$6);
            }
            target.set(on);
        }
    }
    
    @Override
    public void unsetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ON$6);
        }
    }
    
    @Override
    public String getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLOR$8);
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
            target = (STColorType)this.get_store().find_attribute_user(CTFillImpl.COLOR$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.COLOR$8) != null;
        }
    }
    
    @Override
    public void setColor(final String color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLOR$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.COLOR$8);
            }
            target.setStringValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STColorType color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTFillImpl.COLOR$8);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTFillImpl.COLOR$8);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.COLOR$8);
        }
    }
    
    @Override
    public String getOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.OPACITY$10);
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
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.OPACITY$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.OPACITY$10) != null;
        }
    }
    
    @Override
    public void setOpacity(final String opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.OPACITY$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.OPACITY$10);
            }
            target.setStringValue(opacity);
        }
    }
    
    @Override
    public void xsetOpacity(final XmlString opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.OPACITY$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.OPACITY$10);
            }
            target.set(opacity);
        }
    }
    
    @Override
    public void unsetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.OPACITY$10);
        }
    }
    
    @Override
    public String getColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLOR2$12);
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
            target = (STColorType)this.get_store().find_attribute_user(CTFillImpl.COLOR2$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.COLOR2$12) != null;
        }
    }
    
    @Override
    public void setColor2(final String color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLOR2$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.COLOR2$12);
            }
            target.setStringValue(color2);
        }
    }
    
    @Override
    public void xsetColor2(final STColorType color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTFillImpl.COLOR2$12);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTFillImpl.COLOR2$12);
            }
            target.set(color2);
        }
    }
    
    @Override
    public void unsetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.COLOR2$12);
        }
    }
    
    @Override
    public String getSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.SRC$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.SRC$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.SRC$14) != null;
        }
    }
    
    @Override
    public void setSrc(final String src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.SRC$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.SRC$14);
            }
            target.setStringValue(src);
        }
    }
    
    @Override
    public void xsetSrc(final XmlString src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.SRC$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.SRC$14);
            }
            target.set(src);
        }
    }
    
    @Override
    public void unsetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.SRC$14);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.HREF$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.HREF$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.HREF$16) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.HREF$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.HREF$16);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.HREF$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.HREF$16);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.HREF$16);
        }
    }
    
    @Override
    public String getAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ALTHREF$18);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ALTHREF$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ALTHREF$18) != null;
        }
    }
    
    @Override
    public void setAlthref(final String althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ALTHREF$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ALTHREF$18);
            }
            target.setStringValue(althref);
        }
    }
    
    @Override
    public void xsetAlthref(final XmlString althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ALTHREF$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.ALTHREF$18);
            }
            target.set(althref);
        }
    }
    
    @Override
    public void unsetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ALTHREF$18);
        }
    }
    
    @Override
    public String getSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.SIZE$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.SIZE$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.SIZE$20) != null;
        }
    }
    
    @Override
    public void setSize(final String size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.SIZE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.SIZE$20);
            }
            target.setStringValue(size);
        }
    }
    
    @Override
    public void xsetSize(final XmlString size) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.SIZE$20);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.SIZE$20);
            }
            target.set(size);
        }
    }
    
    @Override
    public void unsetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.SIZE$20);
        }
    }
    
    @Override
    public String getOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ORIGIN$22);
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
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ORIGIN$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ORIGIN$22) != null;
        }
    }
    
    @Override
    public void setOrigin(final String origin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ORIGIN$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ORIGIN$22);
            }
            target.setStringValue(origin);
        }
    }
    
    @Override
    public void xsetOrigin(final XmlString origin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.ORIGIN$22);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.ORIGIN$22);
            }
            target.set(origin);
        }
    }
    
    @Override
    public void unsetOrigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ORIGIN$22);
        }
    }
    
    @Override
    public String getPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.POSITION$24);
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
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.POSITION$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.POSITION$24) != null;
        }
    }
    
    @Override
    public void setPosition(final String position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.POSITION$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.POSITION$24);
            }
            target.setStringValue(position);
        }
    }
    
    @Override
    public void xsetPosition(final XmlString position) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.POSITION$24);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.POSITION$24);
            }
            target.set(position);
        }
    }
    
    @Override
    public void unsetPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.POSITION$24);
        }
    }
    
    @Override
    public STImageAspect.Enum getAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ASPECT$26);
            if (target == null) {
                return null;
            }
            return (STImageAspect.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STImageAspect xgetAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STImageAspect target = null;
            target = (STImageAspect)this.get_store().find_attribute_user(CTFillImpl.ASPECT$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ASPECT$26) != null;
        }
    }
    
    @Override
    public void setAspect(final STImageAspect.Enum aspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ASPECT$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ASPECT$26);
            }
            target.setEnumValue((StringEnumAbstractBase)aspect);
        }
    }
    
    @Override
    public void xsetAspect(final STImageAspect aspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STImageAspect target = null;
            target = (STImageAspect)this.get_store().find_attribute_user(CTFillImpl.ASPECT$26);
            if (target == null) {
                target = (STImageAspect)this.get_store().add_attribute_user(CTFillImpl.ASPECT$26);
            }
            target.set((XmlObject)aspect);
        }
    }
    
    @Override
    public void unsetAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ASPECT$26);
        }
    }
    
    @Override
    public String getColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLORS$28);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.COLORS$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.COLORS$28) != null;
        }
    }
    
    @Override
    public void setColors(final String colors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.COLORS$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.COLORS$28);
            }
            target.setStringValue(colors);
        }
    }
    
    @Override
    public void xsetColors(final XmlString colors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.COLORS$28);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.COLORS$28);
            }
            target.set(colors);
        }
    }
    
    @Override
    public void unsetColors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.COLORS$28);
        }
    }
    
    @Override
    public BigDecimal getAngle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ANGLE$30);
            if (target == null) {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    @Override
    public XmlDecimal xgetAngle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_attribute_user(CTFillImpl.ANGLE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetAngle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ANGLE$30) != null;
        }
    }
    
    @Override
    public void setAngle(final BigDecimal angle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ANGLE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ANGLE$30);
            }
            target.setBigDecimalValue(angle);
        }
    }
    
    @Override
    public void xsetAngle(final XmlDecimal angle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_attribute_user(CTFillImpl.ANGLE$30);
            if (target == null) {
                target = (XmlDecimal)this.get_store().add_attribute_user(CTFillImpl.ANGLE$30);
            }
            target.set(angle);
        }
    }
    
    @Override
    public void unsetAngle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ANGLE$30);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAlignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAlignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ALIGNSHAPE$32) != null;
        }
    }
    
    @Override
    public void setAlignshape(final STTrueFalse.Enum alignshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            }
            target.setEnumValue(alignshape);
        }
    }
    
    @Override
    public void xsetAlignshape(final STTrueFalse alignshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTFillImpl.ALIGNSHAPE$32);
            }
            target.set(alignshape);
        }
    }
    
    @Override
    public void unsetAlignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ALIGNSHAPE$32);
        }
    }
    
    @Override
    public String getFocus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUS$34);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetFocus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUS$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetFocus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.FOCUS$34) != null;
        }
    }
    
    @Override
    public void setFocus(final String focus) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUS$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.FOCUS$34);
            }
            target.setStringValue(focus);
        }
    }
    
    @Override
    public void xsetFocus(final XmlString focus) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUS$34);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.FOCUS$34);
            }
            target.set(focus);
        }
    }
    
    @Override
    public void unsetFocus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.FOCUS$34);
        }
    }
    
    @Override
    public String getFocussize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUSSIZE$36);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetFocussize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUSSIZE$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetFocussize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.FOCUSSIZE$36) != null;
        }
    }
    
    @Override
    public void setFocussize(final String focussize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUSSIZE$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.FOCUSSIZE$36);
            }
            target.setStringValue(focussize);
        }
    }
    
    @Override
    public void xsetFocussize(final XmlString focussize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUSSIZE$36);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.FOCUSSIZE$36);
            }
            target.set(focussize);
        }
    }
    
    @Override
    public void unsetFocussize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.FOCUSSIZE$36);
        }
    }
    
    @Override
    public String getFocusposition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetFocusposition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetFocusposition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.FOCUSPOSITION$38) != null;
        }
    }
    
    @Override
    public void setFocusposition(final String focusposition) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            }
            target.setStringValue(focusposition);
        }
    }
    
    @Override
    public void xsetFocusposition(final XmlString focusposition) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.FOCUSPOSITION$38);
            }
            target.set(focusposition);
        }
    }
    
    @Override
    public void unsetFocusposition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.FOCUSPOSITION$38);
        }
    }
    
    @Override
    public STFillMethod.Enum getMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.METHOD$40);
            if (target == null) {
                return null;
            }
            return (STFillMethod.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFillMethod xgetMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillMethod target = null;
            target = (STFillMethod)this.get_store().find_attribute_user(CTFillImpl.METHOD$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.METHOD$40) != null;
        }
    }
    
    @Override
    public void setMethod(final STFillMethod.Enum method) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.METHOD$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.METHOD$40);
            }
            target.setEnumValue((StringEnumAbstractBase)method);
        }
    }
    
    @Override
    public void xsetMethod(final STFillMethod method) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillMethod target = null;
            target = (STFillMethod)this.get_store().find_attribute_user(CTFillImpl.METHOD$40);
            if (target == null) {
                target = (STFillMethod)this.get_store().add_attribute_user(CTFillImpl.METHOD$40);
            }
            target.set((XmlObject)method);
        }
    }
    
    @Override
    public void unsetMethod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.METHOD$40);
        }
    }
    
    @Override
    public STTrueFalse.Enum getDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.DETECTMOUSECLICK$42) != null;
        }
    }
    
    @Override
    public void setDetectmouseclick(final STTrueFalse.Enum detectmouseclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            }
            target.setEnumValue(detectmouseclick);
        }
    }
    
    @Override
    public void xsetDetectmouseclick(final STTrueFalse detectmouseclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTFillImpl.DETECTMOUSECLICK$42);
            }
            target.set(detectmouseclick);
        }
    }
    
    @Override
    public void unsetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.DETECTMOUSECLICK$42);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.TITLE$44);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.TITLE$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.TITLE$44) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.TITLE$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.TITLE$44);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.TITLE$44);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.TITLE$44);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.TITLE$44);
        }
    }
    
    @Override
    public String getOpacity2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.OPACITY2$46);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOpacity2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.OPACITY2$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.OPACITY2$46) != null;
        }
    }
    
    @Override
    public void setOpacity2(final String opacity2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.OPACITY2$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.OPACITY2$46);
            }
            target.setStringValue(opacity2);
        }
    }
    
    @Override
    public void xsetOpacity2(final XmlString opacity2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFillImpl.OPACITY2$46);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFillImpl.OPACITY2$46);
            }
            target.set(opacity2);
        }
    }
    
    @Override
    public void unsetOpacity2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.OPACITY2$46);
        }
    }
    
    @Override
    public STTrueFalse.Enum getRecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.RECOLOR$48);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetRecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.RECOLOR$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetRecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.RECOLOR$48) != null;
        }
    }
    
    @Override
    public void setRecolor(final STTrueFalse.Enum recolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.RECOLOR$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.RECOLOR$48);
            }
            target.setEnumValue(recolor);
        }
    }
    
    @Override
    public void xsetRecolor(final STTrueFalse recolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.RECOLOR$48);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTFillImpl.RECOLOR$48);
            }
            target.set(recolor);
        }
    }
    
    @Override
    public void unsetRecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.RECOLOR$48);
        }
    }
    
    @Override
    public STTrueFalse.Enum getRotate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ROTATE$50);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetRotate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ROTATE$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetRotate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ROTATE$50) != null;
        }
    }
    
    @Override
    public void setRotate(final STTrueFalse.Enum rotate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ROTATE$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ROTATE$50);
            }
            target.setEnumValue(rotate);
        }
    }
    
    @Override
    public void xsetRotate(final STTrueFalse rotate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTFillImpl.ROTATE$50);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTFillImpl.ROTATE$50);
            }
            target.set(rotate);
        }
    }
    
    @Override
    public void unsetRotate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ROTATE$50);
        }
    }
    
    @Override
    public String getId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ID2$52);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTFillImpl.ID2$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.ID2$52) != null;
        }
    }
    
    @Override
    public void setId2(final String id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.ID2$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.ID2$52);
            }
            target.setStringValue(id2);
        }
    }
    
    @Override
    public void xsetId2(final STRelationshipId id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTFillImpl.ID2$52);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTFillImpl.ID2$52);
            }
            target.set(id2);
        }
    }
    
    @Override
    public void unsetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.ID2$52);
        }
    }
    
    @Override
    public String getRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.RELID$54);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTFillImpl.RELID$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillImpl.RELID$54) != null;
        }
    }
    
    @Override
    public void setRelid(final String relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillImpl.RELID$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillImpl.RELID$54);
            }
            target.setStringValue(relid);
        }
    }
    
    @Override
    public void xsetRelid(final STRelationshipId relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTFillImpl.RELID$54);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTFillImpl.RELID$54);
            }
            target.set(relid);
        }
    }
    
    @Override
    public void unsetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillImpl.RELID$54);
        }
    }
    
    static {
        FILL$0 = new QName("urn:schemas-microsoft-com:office:office", "fill");
        ID$2 = new QName("", "id");
        TYPE$4 = new QName("", "type");
        ON$6 = new QName("", "on");
        COLOR$8 = new QName("", "color");
        OPACITY$10 = new QName("", "opacity");
        COLOR2$12 = new QName("", "color2");
        SRC$14 = new QName("", "src");
        HREF$16 = new QName("urn:schemas-microsoft-com:office:office", "href");
        ALTHREF$18 = new QName("urn:schemas-microsoft-com:office:office", "althref");
        SIZE$20 = new QName("", "size");
        ORIGIN$22 = new QName("", "origin");
        POSITION$24 = new QName("", "position");
        ASPECT$26 = new QName("", "aspect");
        COLORS$28 = new QName("", "colors");
        ANGLE$30 = new QName("", "angle");
        ALIGNSHAPE$32 = new QName("", "alignshape");
        FOCUS$34 = new QName("", "focus");
        FOCUSSIZE$36 = new QName("", "focussize");
        FOCUSPOSITION$38 = new QName("", "focusposition");
        METHOD$40 = new QName("", "method");
        DETECTMOUSECLICK$42 = new QName("urn:schemas-microsoft-com:office:office", "detectmouseclick");
        TITLE$44 = new QName("urn:schemas-microsoft-com:office:office", "title");
        OPACITY2$46 = new QName("urn:schemas-microsoft-com:office:office", "opacity2");
        RECOLOR$48 = new QName("", "recolor");
        ROTATE$50 = new QName("", "rotate");
        ID2$52 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        RELID$54 = new QName("urn:schemas-microsoft-com:office:office", "relid");
    }
}
