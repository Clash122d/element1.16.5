// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorderPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBorderImpl extends XmlComplexContentImpl implements CTBorder
{
    private static final long serialVersionUID = 1L;
    private static final QName START$0;
    private static final QName END$2;
    private static final QName LEFT$4;
    private static final QName RIGHT$6;
    private static final QName TOP$8;
    private static final QName BOTTOM$10;
    private static final QName DIAGONAL$12;
    private static final QName VERTICAL$14;
    private static final QName HORIZONTAL$16;
    private static final QName DIAGONALUP$18;
    private static final QName DIAGONALDOWN$20;
    private static final QName OUTLINE$22;
    
    public CTBorderImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBorderPr getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.START$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderImpl.START$0) != 0;
        }
    }
    
    @Override
    public void setStart(final CTBorderPr start) {
        this.generatedSetterHelperImpl(start, CTBorderImpl.START$0, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.START$0);
            return target;
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.START$0, 0);
        }
    }
    
    @Override
    public CTBorderPr getEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.END$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderImpl.END$2) != 0;
        }
    }
    
    @Override
    public void setEnd(final CTBorderPr end) {
        this.generatedSetterHelperImpl(end, CTBorderImpl.END$2, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.END$2);
            return target;
        }
    }
    
    @Override
    public void unsetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.END$2, 0);
        }
    }
    
    @Override
    public CTBorderPr getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.LEFT$4, 0);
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
            return this.get_store().count_elements(CTBorderImpl.LEFT$4) != 0;
        }
    }
    
    @Override
    public void setLeft(final CTBorderPr left) {
        this.generatedSetterHelperImpl(left, CTBorderImpl.LEFT$4, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.LEFT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.LEFT$4, 0);
        }
    }
    
    @Override
    public CTBorderPr getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.RIGHT$6, 0);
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
            return this.get_store().count_elements(CTBorderImpl.RIGHT$6) != 0;
        }
    }
    
    @Override
    public void setRight(final CTBorderPr right) {
        this.generatedSetterHelperImpl(right, CTBorderImpl.RIGHT$6, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.RIGHT$6);
            return target;
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.RIGHT$6, 0);
        }
    }
    
    @Override
    public CTBorderPr getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.TOP$8, 0);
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
            return this.get_store().count_elements(CTBorderImpl.TOP$8) != 0;
        }
    }
    
    @Override
    public void setTop(final CTBorderPr top) {
        this.generatedSetterHelperImpl(top, CTBorderImpl.TOP$8, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.TOP$8);
            return target;
        }
    }
    
    @Override
    public void unsetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.TOP$8, 0);
        }
    }
    
    @Override
    public CTBorderPr getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.BOTTOM$10, 0);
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
            return this.get_store().count_elements(CTBorderImpl.BOTTOM$10) != 0;
        }
    }
    
    @Override
    public void setBottom(final CTBorderPr bottom) {
        this.generatedSetterHelperImpl(bottom, CTBorderImpl.BOTTOM$10, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.BOTTOM$10);
            return target;
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.BOTTOM$10, 0);
        }
    }
    
    @Override
    public CTBorderPr getDiagonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.DIAGONAL$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDiagonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderImpl.DIAGONAL$12) != 0;
        }
    }
    
    @Override
    public void setDiagonal(final CTBorderPr diagonal) {
        this.generatedSetterHelperImpl(diagonal, CTBorderImpl.DIAGONAL$12, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewDiagonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.DIAGONAL$12);
            return target;
        }
    }
    
    @Override
    public void unsetDiagonal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.DIAGONAL$12, 0);
        }
    }
    
    @Override
    public CTBorderPr getVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.VERTICAL$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderImpl.VERTICAL$14) != 0;
        }
    }
    
    @Override
    public void setVertical(final CTBorderPr vertical) {
        this.generatedSetterHelperImpl(vertical, CTBorderImpl.VERTICAL$14, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.VERTICAL$14);
            return target;
        }
    }
    
    @Override
    public void unsetVertical() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.VERTICAL$14, 0);
        }
    }
    
    @Override
    public CTBorderPr getHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().find_element_user(CTBorderImpl.HORIZONTAL$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBorderImpl.HORIZONTAL$16) != 0;
        }
    }
    
    @Override
    public void setHorizontal(final CTBorderPr horizontal) {
        this.generatedSetterHelperImpl(horizontal, CTBorderImpl.HORIZONTAL$16, 0, (short)1);
    }
    
    @Override
    public CTBorderPr addNewHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorderPr target = null;
            target = (CTBorderPr)this.get_store().add_element_user(CTBorderImpl.HORIZONTAL$16);
            return target;
        }
    }
    
    @Override
    public void unsetHorizontal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBorderImpl.HORIZONTAL$16, 0);
        }
    }
    
    @Override
    public boolean getDiagonalUp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALUP$18);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDiagonalUp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALUP$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetDiagonalUp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.DIAGONALUP$18) != null;
        }
    }
    
    @Override
    public void setDiagonalUp(final boolean diagonalUp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALUP$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.DIAGONALUP$18);
            }
            target.setBooleanValue(diagonalUp);
        }
    }
    
    @Override
    public void xsetDiagonalUp(final XmlBoolean diagonalUp) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALUP$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBorderImpl.DIAGONALUP$18);
            }
            target.set(diagonalUp);
        }
    }
    
    @Override
    public void unsetDiagonalUp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.DIAGONALUP$18);
        }
    }
    
    @Override
    public boolean getDiagonalDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDiagonalDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetDiagonalDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.DIAGONALDOWN$20) != null;
        }
    }
    
    @Override
    public void setDiagonalDown(final boolean diagonalDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            }
            target.setBooleanValue(diagonalDown);
        }
    }
    
    @Override
    public void xsetDiagonalDown(final XmlBoolean diagonalDown) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBorderImpl.DIAGONALDOWN$20);
            }
            target.set(diagonalDown);
        }
    }
    
    @Override
    public void unsetDiagonalDown() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.DIAGONALDOWN$20);
        }
    }
    
    @Override
    public boolean getOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.OUTLINE$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBorderImpl.OUTLINE$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.OUTLINE$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBorderImpl.OUTLINE$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBorderImpl.OUTLINE$22) != null;
        }
    }
    
    @Override
    public void setOutline(final boolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBorderImpl.OUTLINE$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBorderImpl.OUTLINE$22);
            }
            target.setBooleanValue(outline);
        }
    }
    
    @Override
    public void xsetOutline(final XmlBoolean outline) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBorderImpl.OUTLINE$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBorderImpl.OUTLINE$22);
            }
            target.set(outline);
        }
    }
    
    @Override
    public void unsetOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBorderImpl.OUTLINE$22);
        }
    }
    
    static {
        START$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "start");
        END$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "end");
        LEFT$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "left");
        RIGHT$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "right");
        TOP$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "top");
        BOTTOM$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "bottom");
        DIAGONAL$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "diagonal");
        VERTICAL$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "vertical");
        HORIZONTAL$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "horizontal");
        DIAGONALUP$18 = new QName("", "diagonalUp");
        DIAGONALDOWN$20 = new QName("", "diagonalDown");
        OUTLINE$22 = new QName("", "outline");
    }
}
