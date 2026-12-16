// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STTextRotation;
import java.math.BigInteger;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STVerticalAlignment;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STHorizontalAlignment;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellAlignment;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCellAlignmentImpl extends XmlComplexContentImpl implements CTCellAlignment
{
    private static final long serialVersionUID = 1L;
    private static final QName HORIZONTAL$0;
    private static final QName VERTICAL$2;
    private static final QName TEXTROTATION$4;
    private static final QName WRAPTEXT$6;
    private static final QName INDENT$8;
    private static final QName RELATIVEINDENT$10;
    private static final QName JUSTIFYLASTLINE$12;
    private static final QName SHRINKTOFIT$14;
    private static final QName READINGORDER$16;
    
    public CTCellAlignmentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STHorizontalAlignment.Enum getHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            if (target == null) {
                return null;
            }
            return (STHorizontalAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STHorizontalAlignment xgetHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHorizontalAlignment target = null;
            target = (STHorizontalAlignment)this.get_store().find_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0) != null;
        }
    }
    
    @Override
    public void setHorizontal(final STHorizontalAlignment.Enum horizontal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            }
            target.setEnumValue(horizontal);
        }
    }
    
    @Override
    public void xsetHorizontal(final STHorizontalAlignment horizontal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHorizontalAlignment target = null;
            target = (STHorizontalAlignment)this.get_store().find_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            if (target == null) {
                target = (STHorizontalAlignment)this.get_store().add_attribute_user(CTCellAlignmentImpl.HORIZONTAL$0);
            }
            target.set(horizontal);
        }
    }
    
    @Override
    public void unsetHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.HORIZONTAL$0);
        }
    }
    
    @Override
    public STVerticalAlignment.Enum getVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellAlignmentImpl.VERTICAL$2);
            }
            if (target == null) {
                return null;
            }
            return (STVerticalAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STVerticalAlignment xgetVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalAlignment target = null;
            target = (STVerticalAlignment)this.get_store().find_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            if (target == null) {
                target = (STVerticalAlignment)this.get_default_attribute_value(CTCellAlignmentImpl.VERTICAL$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.VERTICAL$2) != null;
        }
    }
    
    @Override
    public void setVertical(final STVerticalAlignment.Enum vertical) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            }
            target.setEnumValue(vertical);
        }
    }
    
    @Override
    public void xsetVertical(final STVerticalAlignment vertical) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVerticalAlignment target = null;
            target = (STVerticalAlignment)this.get_store().find_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            if (target == null) {
                target = (STVerticalAlignment)this.get_store().add_attribute_user(CTCellAlignmentImpl.VERTICAL$2);
            }
            target.set(vertical);
        }
    }
    
    @Override
    public void unsetVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.VERTICAL$2);
        }
    }
    
    @Override
    public BigInteger getTextRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STTextRotation xgetTextRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextRotation target = null;
            target = (STTextRotation)this.get_store().find_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetTextRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4) != null;
        }
    }
    
    @Override
    public void setTextRotation(final BigInteger textRotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            }
            target.setBigIntegerValue(textRotation);
        }
    }
    
    @Override
    public void xsetTextRotation(final STTextRotation textRotation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTextRotation target = null;
            target = (STTextRotation)this.get_store().find_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            if (target == null) {
                target = (STTextRotation)this.get_store().add_attribute_user(CTCellAlignmentImpl.TEXTROTATION$4);
            }
            target.set(textRotation);
        }
    }
    
    @Override
    public void unsetTextRotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.TEXTROTATION$4);
        }
    }
    
    @Override
    public boolean getWrapText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetWrapText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6) != null;
        }
    }
    
    @Override
    public void setWrapText(final boolean wrapText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            }
            target.setBooleanValue(wrapText);
        }
    }
    
    @Override
    public void xsetWrapText(final XmlBoolean wrapText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellAlignmentImpl.WRAPTEXT$6);
            }
            target.set(wrapText);
        }
    }
    
    @Override
    public void unsetWrapText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.WRAPTEXT$6);
        }
    }
    
    @Override
    public long getIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.INDENT$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.INDENT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.INDENT$8) != null;
        }
    }
    
    @Override
    public void setIndent(final long indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.INDENT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.INDENT$8);
            }
            target.setLongValue(indent);
        }
    }
    
    @Override
    public void xsetIndent(final XmlUnsignedInt indent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.INDENT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellAlignmentImpl.INDENT$8);
            }
            target.set(indent);
        }
    }
    
    @Override
    public void unsetIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.INDENT$8);
        }
    }
    
    @Override
    public int getRelativeIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetRelativeIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetRelativeIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10) != null;
        }
    }
    
    @Override
    public void setRelativeIndent(final int relativeIndent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            }
            target.setIntValue(relativeIndent);
        }
    }
    
    @Override
    public void xsetRelativeIndent(final XmlInt relativeIndent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCellAlignmentImpl.RELATIVEINDENT$10);
            }
            target.set(relativeIndent);
        }
    }
    
    @Override
    public void unsetRelativeIndent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.RELATIVEINDENT$10);
        }
    }
    
    @Override
    public boolean getJustifyLastLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetJustifyLastLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetJustifyLastLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12) != null;
        }
    }
    
    @Override
    public void setJustifyLastLine(final boolean justifyLastLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            }
            target.setBooleanValue(justifyLastLine);
        }
    }
    
    @Override
    public void xsetJustifyLastLine(final XmlBoolean justifyLastLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
            }
            target.set(justifyLastLine);
        }
    }
    
    @Override
    public void unsetJustifyLastLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.JUSTIFYLASTLINE$12);
        }
    }
    
    @Override
    public boolean getShrinkToFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShrinkToFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetShrinkToFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14) != null;
        }
    }
    
    @Override
    public void setShrinkToFit(final boolean shrinkToFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            }
            target.setBooleanValue(shrinkToFit);
        }
    }
    
    @Override
    public void xsetShrinkToFit(final XmlBoolean shrinkToFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellAlignmentImpl.SHRINKTOFIT$14);
            }
            target.set(shrinkToFit);
        }
    }
    
    @Override
    public void unsetShrinkToFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.SHRINKTOFIT$14);
        }
    }
    
    @Override
    public long getReadingOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetReadingOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetReadingOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellAlignmentImpl.READINGORDER$16) != null;
        }
    }
    
    @Override
    public void setReadingOrder(final long readingOrder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            }
            target.setLongValue(readingOrder);
        }
    }
    
    @Override
    public void xsetReadingOrder(final XmlUnsignedInt readingOrder) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellAlignmentImpl.READINGORDER$16);
            }
            target.set(readingOrder);
        }
    }
    
    @Override
    public void unsetReadingOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellAlignmentImpl.READINGORDER$16);
        }
    }
    
    static {
        HORIZONTAL$0 = new QName("", "horizontal");
        VERTICAL$2 = new QName("", "vertical");
        TEXTROTATION$4 = new QName("", "textRotation");
        WRAPTEXT$6 = new QName("", "wrapText");
        INDENT$8 = new QName("", "indent");
        RELATIVEINDENT$10 = new QName("", "relativeIndent");
        JUSTIFYLASTLINE$12 = new QName("", "justifyLastLine");
        SHRINKTOFIT$14 = new QName("", "shrinkToFit");
        READINGORDER$16 = new QName("", "readingOrder");
    }
}
