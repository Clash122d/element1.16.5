// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import com.microsoft.schemas.vml.STStrokeArrowLength;
import com.microsoft.schemas.vml.STStrokeArrowWidth;
import com.microsoft.schemas.vml.STStrokeArrowType;
import com.microsoft.schemas.vml.STImageAspect;
import com.microsoft.schemas.vml.STFillType;
import com.microsoft.schemas.vml.STStrokeEndCap;
import com.microsoft.schemas.vml.STStrokeJoinStyle;
import org.apache.xmlbeans.XmlDecimal;
import java.math.BigDecimal;
import com.microsoft.schemas.vml.STStrokeLineStyle;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.office.CTStrokeChild;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTStroke;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStrokeImpl extends XmlComplexContentImpl implements CTStroke
{
    private static final long serialVersionUID = 1L;
    private static final QName LEFT$0;
    private static final QName TOP$2;
    private static final QName RIGHT$4;
    private static final QName BOTTOM$6;
    private static final QName COLUMN$8;
    private static final QName ID$10;
    private static final QName ON$12;
    private static final QName WEIGHT$14;
    private static final QName COLOR$16;
    private static final QName OPACITY$18;
    private static final QName LINESTYLE$20;
    private static final QName MITERLIMIT$22;
    private static final QName JOINSTYLE$24;
    private static final QName ENDCAP$26;
    private static final QName DASHSTYLE$28;
    private static final QName FILLTYPE$30;
    private static final QName SRC$32;
    private static final QName IMAGEASPECT$34;
    private static final QName IMAGESIZE$36;
    private static final QName IMAGEALIGNSHAPE$38;
    private static final QName COLOR2$40;
    private static final QName STARTARROW$42;
    private static final QName STARTARROWWIDTH$44;
    private static final QName STARTARROWLENGTH$46;
    private static final QName ENDARROW$48;
    private static final QName ENDARROWWIDTH$50;
    private static final QName ENDARROWLENGTH$52;
    private static final QName HREF$54;
    private static final QName ALTHREF$56;
    private static final QName TITLE$58;
    private static final QName FORCEDASH$60;
    private static final QName ID2$62;
    private static final QName INSETPEN$64;
    private static final QName RELID$66;
    
    public CTStrokeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStrokeChild getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().find_element_user(CTStrokeImpl.LEFT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrokeImpl.LEFT$0) != 0;
        }
    }
    
    @Override
    public void setLeft(final CTStrokeChild left) {
        this.generatedSetterHelperImpl((XmlObject)left, CTStrokeImpl.LEFT$0, 0, (short)1);
    }
    
    @Override
    public CTStrokeChild addNewLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().add_element_user(CTStrokeImpl.LEFT$0);
            return target;
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrokeImpl.LEFT$0, 0);
        }
    }
    
    @Override
    public CTStrokeChild getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().find_element_user(CTStrokeImpl.TOP$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrokeImpl.TOP$2) != 0;
        }
    }
    
    @Override
    public void setTop(final CTStrokeChild top) {
        this.generatedSetterHelperImpl((XmlObject)top, CTStrokeImpl.TOP$2, 0, (short)1);
    }
    
    @Override
    public CTStrokeChild addNewTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().add_element_user(CTStrokeImpl.TOP$2);
            return target;
        }
    }
    
    @Override
    public void unsetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrokeImpl.TOP$2, 0);
        }
    }
    
    @Override
    public CTStrokeChild getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().find_element_user(CTStrokeImpl.RIGHT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrokeImpl.RIGHT$4) != 0;
        }
    }
    
    @Override
    public void setRight(final CTStrokeChild right) {
        this.generatedSetterHelperImpl((XmlObject)right, CTStrokeImpl.RIGHT$4, 0, (short)1);
    }
    
    @Override
    public CTStrokeChild addNewRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().add_element_user(CTStrokeImpl.RIGHT$4);
            return target;
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrokeImpl.RIGHT$4, 0);
        }
    }
    
    @Override
    public CTStrokeChild getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().find_element_user(CTStrokeImpl.BOTTOM$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrokeImpl.BOTTOM$6) != 0;
        }
    }
    
    @Override
    public void setBottom(final CTStrokeChild bottom) {
        this.generatedSetterHelperImpl((XmlObject)bottom, CTStrokeImpl.BOTTOM$6, 0, (short)1);
    }
    
    @Override
    public CTStrokeChild addNewBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().add_element_user(CTStrokeImpl.BOTTOM$6);
            return target;
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrokeImpl.BOTTOM$6, 0);
        }
    }
    
    @Override
    public CTStrokeChild getColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().find_element_user(CTStrokeImpl.COLUMN$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrokeImpl.COLUMN$8) != 0;
        }
    }
    
    @Override
    public void setColumn(final CTStrokeChild column) {
        this.generatedSetterHelperImpl((XmlObject)column, CTStrokeImpl.COLUMN$8, 0, (short)1);
    }
    
    @Override
    public CTStrokeChild addNewColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrokeChild target = null;
            target = (CTStrokeChild)this.get_store().add_element_user(CTStrokeImpl.COLUMN$8);
            return target;
        }
    }
    
    @Override
    public void unsetColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrokeImpl.COLUMN$8, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ID$10);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.ID$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ID$10) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ID$10);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.ID$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.ID$10);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ID$10);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ON$12);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.ON$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ON$12) != null;
        }
    }
    
    @Override
    public void setOn(final STTrueFalse.Enum on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ON$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ON$12);
            }
            target.setEnumValue(on);
        }
    }
    
    @Override
    public void xsetOn(final STTrueFalse on) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.ON$12);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTStrokeImpl.ON$12);
            }
            target.set(on);
        }
    }
    
    @Override
    public void unsetOn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ON$12);
        }
    }
    
    @Override
    public String getWeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.WEIGHT$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetWeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.WEIGHT$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetWeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.WEIGHT$14) != null;
        }
    }
    
    @Override
    public void setWeight(final String weight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.WEIGHT$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.WEIGHT$14);
            }
            target.setStringValue(weight);
        }
    }
    
    @Override
    public void xsetWeight(final XmlString weight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.WEIGHT$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.WEIGHT$14);
            }
            target.set(weight);
        }
    }
    
    @Override
    public void unsetWeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.WEIGHT$14);
        }
    }
    
    @Override
    public String getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.COLOR$16);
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
            target = (STColorType)this.get_store().find_attribute_user(CTStrokeImpl.COLOR$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.COLOR$16) != null;
        }
    }
    
    @Override
    public void setColor(final String color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.COLOR$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.COLOR$16);
            }
            target.setStringValue(color);
        }
    }
    
    @Override
    public void xsetColor(final STColorType color) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTStrokeImpl.COLOR$16);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTStrokeImpl.COLOR$16);
            }
            target.set(color);
        }
    }
    
    @Override
    public void unsetColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.COLOR$16);
        }
    }
    
    @Override
    public String getOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.OPACITY$18);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.OPACITY$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.OPACITY$18) != null;
        }
    }
    
    @Override
    public void setOpacity(final String opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.OPACITY$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.OPACITY$18);
            }
            target.setStringValue(opacity);
        }
    }
    
    @Override
    public void xsetOpacity(final XmlString opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.OPACITY$18);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.OPACITY$18);
            }
            target.set(opacity);
        }
    }
    
    @Override
    public void unsetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.OPACITY$18);
        }
    }
    
    @Override
    public STStrokeLineStyle.Enum getLinestyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.LINESTYLE$20);
            if (target == null) {
                return null;
            }
            return (STStrokeLineStyle.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeLineStyle xgetLinestyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeLineStyle target = null;
            target = (STStrokeLineStyle)this.get_store().find_attribute_user(CTStrokeImpl.LINESTYLE$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetLinestyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.LINESTYLE$20) != null;
        }
    }
    
    @Override
    public void setLinestyle(final STStrokeLineStyle.Enum linestyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.LINESTYLE$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.LINESTYLE$20);
            }
            target.setEnumValue((StringEnumAbstractBase)linestyle);
        }
    }
    
    @Override
    public void xsetLinestyle(final STStrokeLineStyle linestyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeLineStyle target = null;
            target = (STStrokeLineStyle)this.get_store().find_attribute_user(CTStrokeImpl.LINESTYLE$20);
            if (target == null) {
                target = (STStrokeLineStyle)this.get_store().add_attribute_user(CTStrokeImpl.LINESTYLE$20);
            }
            target.set((XmlObject)linestyle);
        }
    }
    
    @Override
    public void unsetLinestyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.LINESTYLE$20);
        }
    }
    
    @Override
    public BigDecimal getMiterlimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            if (target == null) {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    @Override
    public XmlDecimal xgetMiterlimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetMiterlimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.MITERLIMIT$22) != null;
        }
    }
    
    @Override
    public void setMiterlimit(final BigDecimal miterlimit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            }
            target.setBigDecimalValue(miterlimit);
        }
    }
    
    @Override
    public void xsetMiterlimit(final XmlDecimal miterlimit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDecimal target = null;
            target = (XmlDecimal)this.get_store().find_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            if (target == null) {
                target = (XmlDecimal)this.get_store().add_attribute_user(CTStrokeImpl.MITERLIMIT$22);
            }
            target.set(miterlimit);
        }
    }
    
    @Override
    public void unsetMiterlimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.MITERLIMIT$22);
        }
    }
    
    @Override
    public STStrokeJoinStyle.Enum getJoinstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            if (target == null) {
                return null;
            }
            return (STStrokeJoinStyle.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeJoinStyle xgetJoinstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeJoinStyle target = null;
            target = (STStrokeJoinStyle)this.get_store().find_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetJoinstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.JOINSTYLE$24) != null;
        }
    }
    
    @Override
    public void setJoinstyle(final STStrokeJoinStyle.Enum joinstyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            }
            target.setEnumValue(joinstyle);
        }
    }
    
    @Override
    public void xsetJoinstyle(final STStrokeJoinStyle joinstyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeJoinStyle target = null;
            target = (STStrokeJoinStyle)this.get_store().find_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            if (target == null) {
                target = (STStrokeJoinStyle)this.get_store().add_attribute_user(CTStrokeImpl.JOINSTYLE$24);
            }
            target.set(joinstyle);
        }
    }
    
    @Override
    public void unsetJoinstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.JOINSTYLE$24);
        }
    }
    
    @Override
    public STStrokeEndCap.Enum getEndcap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDCAP$26);
            if (target == null) {
                return null;
            }
            return (STStrokeEndCap.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeEndCap xgetEndcap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeEndCap target = null;
            target = (STStrokeEndCap)this.get_store().find_attribute_user(CTStrokeImpl.ENDCAP$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetEndcap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ENDCAP$26) != null;
        }
    }
    
    @Override
    public void setEndcap(final STStrokeEndCap.Enum endcap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDCAP$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ENDCAP$26);
            }
            target.setEnumValue((StringEnumAbstractBase)endcap);
        }
    }
    
    @Override
    public void xsetEndcap(final STStrokeEndCap endcap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeEndCap target = null;
            target = (STStrokeEndCap)this.get_store().find_attribute_user(CTStrokeImpl.ENDCAP$26);
            if (target == null) {
                target = (STStrokeEndCap)this.get_store().add_attribute_user(CTStrokeImpl.ENDCAP$26);
            }
            target.set((XmlObject)endcap);
        }
    }
    
    @Override
    public void unsetEndcap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ENDCAP$26);
        }
    }
    
    @Override
    public String getDashstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDashstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetDashstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.DASHSTYLE$28) != null;
        }
    }
    
    @Override
    public void setDashstyle(final String dashstyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            }
            target.setStringValue(dashstyle);
        }
    }
    
    @Override
    public void xsetDashstyle(final XmlString dashstyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.DASHSTYLE$28);
            }
            target.set(dashstyle);
        }
    }
    
    @Override
    public void unsetDashstyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.DASHSTYLE$28);
        }
    }
    
    @Override
    public STFillType.Enum getFilltype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.FILLTYPE$30);
            if (target == null) {
                return null;
            }
            return (STFillType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STFillType xgetFilltype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillType target = null;
            target = (STFillType)this.get_store().find_attribute_user(CTStrokeImpl.FILLTYPE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetFilltype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.FILLTYPE$30) != null;
        }
    }
    
    @Override
    public void setFilltype(final STFillType.Enum filltype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.FILLTYPE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.FILLTYPE$30);
            }
            target.setEnumValue((StringEnumAbstractBase)filltype);
        }
    }
    
    @Override
    public void xsetFilltype(final STFillType filltype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFillType target = null;
            target = (STFillType)this.get_store().find_attribute_user(CTStrokeImpl.FILLTYPE$30);
            if (target == null) {
                target = (STFillType)this.get_store().add_attribute_user(CTStrokeImpl.FILLTYPE$30);
            }
            target.set((XmlObject)filltype);
        }
    }
    
    @Override
    public void unsetFilltype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.FILLTYPE$30);
        }
    }
    
    @Override
    public String getSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.SRC$32);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.SRC$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.SRC$32) != null;
        }
    }
    
    @Override
    public void setSrc(final String src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.SRC$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.SRC$32);
            }
            target.setStringValue(src);
        }
    }
    
    @Override
    public void xsetSrc(final XmlString src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.SRC$32);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.SRC$32);
            }
            target.set(src);
        }
    }
    
    @Override
    public void unsetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.SRC$32);
        }
    }
    
    @Override
    public STImageAspect.Enum getImageaspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            if (target == null) {
                return null;
            }
            return (STImageAspect.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STImageAspect xgetImageaspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STImageAspect target = null;
            target = (STImageAspect)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetImageaspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.IMAGEASPECT$34) != null;
        }
    }
    
    @Override
    public void setImageaspect(final STImageAspect.Enum imageaspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            }
            target.setEnumValue((StringEnumAbstractBase)imageaspect);
        }
    }
    
    @Override
    public void xsetImageaspect(final STImageAspect imageaspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STImageAspect target = null;
            target = (STImageAspect)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            if (target == null) {
                target = (STImageAspect)this.get_store().add_attribute_user(CTStrokeImpl.IMAGEASPECT$34);
            }
            target.set((XmlObject)imageaspect);
        }
    }
    
    @Override
    public void unsetImageaspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.IMAGEASPECT$34);
        }
    }
    
    @Override
    public String getImagesize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetImagesize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetImagesize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.IMAGESIZE$36) != null;
        }
    }
    
    @Override
    public void setImagesize(final String imagesize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            }
            target.setStringValue(imagesize);
        }
    }
    
    @Override
    public void xsetImagesize(final XmlString imagesize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.IMAGESIZE$36);
            }
            target.set(imagesize);
        }
    }
    
    @Override
    public void unsetImagesize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.IMAGESIZE$36);
        }
    }
    
    @Override
    public STTrueFalse.Enum getImagealignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetImagealignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetImagealignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38) != null;
        }
    }
    
    @Override
    public void setImagealignshape(final STTrueFalse.Enum imagealignshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            }
            target.setEnumValue(imagealignshape);
        }
    }
    
    @Override
    public void xsetImagealignshape(final STTrueFalse imagealignshape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTStrokeImpl.IMAGEALIGNSHAPE$38);
            }
            target.set(imagealignshape);
        }
    }
    
    @Override
    public void unsetImagealignshape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.IMAGEALIGNSHAPE$38);
        }
    }
    
    @Override
    public String getColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.COLOR2$40);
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
            target = (STColorType)this.get_store().find_attribute_user(CTStrokeImpl.COLOR2$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.COLOR2$40) != null;
        }
    }
    
    @Override
    public void setColor2(final String color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.COLOR2$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.COLOR2$40);
            }
            target.setStringValue(color2);
        }
    }
    
    @Override
    public void xsetColor2(final STColorType color2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTStrokeImpl.COLOR2$40);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTStrokeImpl.COLOR2$40);
            }
            target.set(color2);
        }
    }
    
    @Override
    public void unsetColor2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.COLOR2$40);
        }
    }
    
    @Override
    public STStrokeArrowType.Enum getStartarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROW$42);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowType xgetStartarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowType target = null;
            target = (STStrokeArrowType)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROW$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetStartarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.STARTARROW$42) != null;
        }
    }
    
    @Override
    public void setStartarrow(final STStrokeArrowType.Enum startarrow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROW$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROW$42);
            }
            target.setEnumValue((StringEnumAbstractBase)startarrow);
        }
    }
    
    @Override
    public void xsetStartarrow(final STStrokeArrowType startarrow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowType target = null;
            target = (STStrokeArrowType)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROW$42);
            if (target == null) {
                target = (STStrokeArrowType)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROW$42);
            }
            target.set((XmlObject)startarrow);
        }
    }
    
    @Override
    public void unsetStartarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.STARTARROW$42);
        }
    }
    
    @Override
    public STStrokeArrowWidth.Enum getStartarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowWidth.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowWidth xgetStartarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowWidth target = null;
            target = (STStrokeArrowWidth)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetStartarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44) != null;
        }
    }
    
    @Override
    public void setStartarrowwidth(final STStrokeArrowWidth.Enum startarrowwidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            }
            target.setEnumValue((StringEnumAbstractBase)startarrowwidth);
        }
    }
    
    @Override
    public void xsetStartarrowwidth(final STStrokeArrowWidth startarrowwidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowWidth target = null;
            target = (STStrokeArrowWidth)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            if (target == null) {
                target = (STStrokeArrowWidth)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROWWIDTH$44);
            }
            target.set((XmlObject)startarrowwidth);
        }
    }
    
    @Override
    public void unsetStartarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.STARTARROWWIDTH$44);
        }
    }
    
    @Override
    public STStrokeArrowLength.Enum getStartarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowLength.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowLength xgetStartarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowLength target = null;
            target = (STStrokeArrowLength)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetStartarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46) != null;
        }
    }
    
    @Override
    public void setStartarrowlength(final STStrokeArrowLength.Enum startarrowlength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            }
            target.setEnumValue((StringEnumAbstractBase)startarrowlength);
        }
    }
    
    @Override
    public void xsetStartarrowlength(final STStrokeArrowLength startarrowlength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowLength target = null;
            target = (STStrokeArrowLength)this.get_store().find_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            if (target == null) {
                target = (STStrokeArrowLength)this.get_store().add_attribute_user(CTStrokeImpl.STARTARROWLENGTH$46);
            }
            target.set((XmlObject)startarrowlength);
        }
    }
    
    @Override
    public void unsetStartarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.STARTARROWLENGTH$46);
        }
    }
    
    @Override
    public STStrokeArrowType.Enum getEndarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROW$48);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowType xgetEndarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowType target = null;
            target = (STStrokeArrowType)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROW$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetEndarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ENDARROW$48) != null;
        }
    }
    
    @Override
    public void setEndarrow(final STStrokeArrowType.Enum endarrow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROW$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROW$48);
            }
            target.setEnumValue((StringEnumAbstractBase)endarrow);
        }
    }
    
    @Override
    public void xsetEndarrow(final STStrokeArrowType endarrow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowType target = null;
            target = (STStrokeArrowType)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROW$48);
            if (target == null) {
                target = (STStrokeArrowType)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROW$48);
            }
            target.set((XmlObject)endarrow);
        }
    }
    
    @Override
    public void unsetEndarrow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ENDARROW$48);
        }
    }
    
    @Override
    public STStrokeArrowWidth.Enum getEndarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowWidth.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowWidth xgetEndarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowWidth target = null;
            target = (STStrokeArrowWidth)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetEndarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50) != null;
        }
    }
    
    @Override
    public void setEndarrowwidth(final STStrokeArrowWidth.Enum endarrowwidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            }
            target.setEnumValue((StringEnumAbstractBase)endarrowwidth);
        }
    }
    
    @Override
    public void xsetEndarrowwidth(final STStrokeArrowWidth endarrowwidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowWidth target = null;
            target = (STStrokeArrowWidth)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            if (target == null) {
                target = (STStrokeArrowWidth)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROWWIDTH$50);
            }
            target.set((XmlObject)endarrowwidth);
        }
    }
    
    @Override
    public void unsetEndarrowwidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ENDARROWWIDTH$50);
        }
    }
    
    @Override
    public STStrokeArrowLength.Enum getEndarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            if (target == null) {
                return null;
            }
            return (STStrokeArrowLength.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STStrokeArrowLength xgetEndarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowLength target = null;
            target = (STStrokeArrowLength)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetEndarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52) != null;
        }
    }
    
    @Override
    public void setEndarrowlength(final STStrokeArrowLength.Enum endarrowlength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            }
            target.setEnumValue((StringEnumAbstractBase)endarrowlength);
        }
    }
    
    @Override
    public void xsetEndarrowlength(final STStrokeArrowLength endarrowlength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STStrokeArrowLength target = null;
            target = (STStrokeArrowLength)this.get_store().find_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            if (target == null) {
                target = (STStrokeArrowLength)this.get_store().add_attribute_user(CTStrokeImpl.ENDARROWLENGTH$52);
            }
            target.set((XmlObject)endarrowlength);
        }
    }
    
    @Override
    public void unsetEndarrowlength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ENDARROWLENGTH$52);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.HREF$54);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.HREF$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.HREF$54) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.HREF$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.HREF$54);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.HREF$54);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.HREF$54);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.HREF$54);
        }
    }
    
    @Override
    public String getAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ALTHREF$56);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.ALTHREF$56);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ALTHREF$56) != null;
        }
    }
    
    @Override
    public void setAlthref(final String althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ALTHREF$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ALTHREF$56);
            }
            target.setStringValue(althref);
        }
    }
    
    @Override
    public void xsetAlthref(final XmlString althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.ALTHREF$56);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.ALTHREF$56);
            }
            target.set(althref);
        }
    }
    
    @Override
    public void unsetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ALTHREF$56);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.TITLE$58);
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
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.TITLE$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.TITLE$58) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.TITLE$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.TITLE$58);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTStrokeImpl.TITLE$58);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTStrokeImpl.TITLE$58);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.TITLE$58);
        }
    }
    
    @Override
    public STTrueFalse.Enum getForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.FORCEDASH$60);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.FORCEDASH$60);
            return target;
        }
    }
    
    @Override
    public boolean isSetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.FORCEDASH$60) != null;
        }
    }
    
    @Override
    public void setForcedash(final STTrueFalse.Enum forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.FORCEDASH$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.FORCEDASH$60);
            }
            target.setEnumValue(forcedash);
        }
    }
    
    @Override
    public void xsetForcedash(final STTrueFalse forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.FORCEDASH$60);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTStrokeImpl.FORCEDASH$60);
            }
            target.set(forcedash);
        }
    }
    
    @Override
    public void unsetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.FORCEDASH$60);
        }
    }
    
    @Override
    public String getId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ID2$62);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTStrokeImpl.ID2$62);
            return target;
        }
    }
    
    @Override
    public boolean isSetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.ID2$62) != null;
        }
    }
    
    @Override
    public void setId2(final String id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.ID2$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.ID2$62);
            }
            target.setStringValue(id2);
        }
    }
    
    @Override
    public void xsetId2(final STRelationshipId id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTStrokeImpl.ID2$62);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTStrokeImpl.ID2$62);
            }
            target.set(id2);
        }
    }
    
    @Override
    public void unsetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.ID2$62);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.INSETPEN$64);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.INSETPEN$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.INSETPEN$64) != null;
        }
    }
    
    @Override
    public void setInsetpen(final STTrueFalse.Enum insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.INSETPEN$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.INSETPEN$64);
            }
            target.setEnumValue(insetpen);
        }
    }
    
    @Override
    public void xsetInsetpen(final STTrueFalse insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTStrokeImpl.INSETPEN$64);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTStrokeImpl.INSETPEN$64);
            }
            target.set(insetpen);
        }
    }
    
    @Override
    public void unsetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.INSETPEN$64);
        }
    }
    
    @Override
    public String getRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.RELID$66);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTStrokeImpl.RELID$66);
            return target;
        }
    }
    
    @Override
    public boolean isSetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTStrokeImpl.RELID$66) != null;
        }
    }
    
    @Override
    public void setRelid(final String relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTStrokeImpl.RELID$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTStrokeImpl.RELID$66);
            }
            target.setStringValue(relid);
        }
    }
    
    @Override
    public void xsetRelid(final STRelationshipId relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTStrokeImpl.RELID$66);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTStrokeImpl.RELID$66);
            }
            target.set(relid);
        }
    }
    
    @Override
    public void unsetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTStrokeImpl.RELID$66);
        }
    }
    
    static {
        LEFT$0 = new QName("urn:schemas-microsoft-com:office:office", "left");
        TOP$2 = new QName("urn:schemas-microsoft-com:office:office", "top");
        RIGHT$4 = new QName("urn:schemas-microsoft-com:office:office", "right");
        BOTTOM$6 = new QName("urn:schemas-microsoft-com:office:office", "bottom");
        COLUMN$8 = new QName("urn:schemas-microsoft-com:office:office", "column");
        ID$10 = new QName("", "id");
        ON$12 = new QName("", "on");
        WEIGHT$14 = new QName("", "weight");
        COLOR$16 = new QName("", "color");
        OPACITY$18 = new QName("", "opacity");
        LINESTYLE$20 = new QName("", "linestyle");
        MITERLIMIT$22 = new QName("", "miterlimit");
        JOINSTYLE$24 = new QName("", "joinstyle");
        ENDCAP$26 = new QName("", "endcap");
        DASHSTYLE$28 = new QName("", "dashstyle");
        FILLTYPE$30 = new QName("", "filltype");
        SRC$32 = new QName("", "src");
        IMAGEASPECT$34 = new QName("", "imageaspect");
        IMAGESIZE$36 = new QName("", "imagesize");
        IMAGEALIGNSHAPE$38 = new QName("", "imagealignshape");
        COLOR2$40 = new QName("", "color2");
        STARTARROW$42 = new QName("", "startarrow");
        STARTARROWWIDTH$44 = new QName("", "startarrowwidth");
        STARTARROWLENGTH$46 = new QName("", "startarrowlength");
        ENDARROW$48 = new QName("", "endarrow");
        ENDARROWWIDTH$50 = new QName("", "endarrowwidth");
        ENDARROWLENGTH$52 = new QName("", "endarrowlength");
        HREF$54 = new QName("urn:schemas-microsoft-com:office:office", "href");
        ALTHREF$56 = new QName("urn:schemas-microsoft-com:office:office", "althref");
        TITLE$58 = new QName("urn:schemas-microsoft-com:office:office", "title");
        FORCEDASH$60 = new QName("urn:schemas-microsoft-com:office:office", "forcedash");
        ID2$62 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        INSETPEN$64 = new QName("", "insetpen");
        RELID$66 = new QName("urn:schemas-microsoft-com:office:office", "relid");
    }
}
