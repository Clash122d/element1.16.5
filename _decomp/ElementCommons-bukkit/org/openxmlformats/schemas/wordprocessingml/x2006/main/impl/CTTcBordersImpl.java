// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcBorders;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTcBordersImpl extends XmlComplexContentImpl implements CTTcBorders
{
    private static final long serialVersionUID = 1L;
    private static final QName TOP$0;
    private static final QName START$2;
    private static final QName LEFT$4;
    private static final QName BOTTOM$6;
    private static final QName END$8;
    private static final QName RIGHT$10;
    private static final QName INSIDEH$12;
    private static final QName INSIDEV$14;
    private static final QName TL2BR$16;
    private static final QName TR2BL$18;
    
    public CTTcBordersImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBorder getTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.TOP$0, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.TOP$0) != 0;
        }
    }
    
    @Override
    public void setTop(final CTBorder top) {
        this.generatedSetterHelperImpl(top, CTTcBordersImpl.TOP$0, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.TOP$0);
            return target;
        }
    }
    
    @Override
    public void unsetTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.TOP$0, 0);
        }
    }
    
    @Override
    public CTBorder getStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.START$2, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.START$2) != 0;
        }
    }
    
    @Override
    public void setStart(final CTBorder start) {
        this.generatedSetterHelperImpl(start, CTTcBordersImpl.START$2, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.START$2);
            return target;
        }
    }
    
    @Override
    public void unsetStart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.START$2, 0);
        }
    }
    
    @Override
    public CTBorder getLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.LEFT$4, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.LEFT$4) != 0;
        }
    }
    
    @Override
    public void setLeft(final CTBorder left) {
        this.generatedSetterHelperImpl(left, CTTcBordersImpl.LEFT$4, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.LEFT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.LEFT$4, 0);
        }
    }
    
    @Override
    public CTBorder getBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.BOTTOM$6, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.BOTTOM$6) != 0;
        }
    }
    
    @Override
    public void setBottom(final CTBorder bottom) {
        this.generatedSetterHelperImpl(bottom, CTTcBordersImpl.BOTTOM$6, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.BOTTOM$6);
            return target;
        }
    }
    
    @Override
    public void unsetBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.BOTTOM$6, 0);
        }
    }
    
    @Override
    public CTBorder getEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.END$8, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.END$8) != 0;
        }
    }
    
    @Override
    public void setEnd(final CTBorder end) {
        this.generatedSetterHelperImpl(end, CTTcBordersImpl.END$8, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.END$8);
            return target;
        }
    }
    
    @Override
    public void unsetEnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.END$8, 0);
        }
    }
    
    @Override
    public CTBorder getRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.RIGHT$10, 0);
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
            return this.get_store().count_elements(CTTcBordersImpl.RIGHT$10) != 0;
        }
    }
    
    @Override
    public void setRight(final CTBorder right) {
        this.generatedSetterHelperImpl(right, CTTcBordersImpl.RIGHT$10, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.RIGHT$10);
            return target;
        }
    }
    
    @Override
    public void unsetRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.RIGHT$10, 0);
        }
    }
    
    @Override
    public CTBorder getInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.INSIDEH$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcBordersImpl.INSIDEH$12) != 0;
        }
    }
    
    @Override
    public void setInsideH(final CTBorder insideH) {
        this.generatedSetterHelperImpl(insideH, CTTcBordersImpl.INSIDEH$12, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.INSIDEH$12);
            return target;
        }
    }
    
    @Override
    public void unsetInsideH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.INSIDEH$12, 0);
        }
    }
    
    @Override
    public CTBorder getInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.INSIDEV$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcBordersImpl.INSIDEV$14) != 0;
        }
    }
    
    @Override
    public void setInsideV(final CTBorder insideV) {
        this.generatedSetterHelperImpl(insideV, CTTcBordersImpl.INSIDEV$14, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.INSIDEV$14);
            return target;
        }
    }
    
    @Override
    public void unsetInsideV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.INSIDEV$14, 0);
        }
    }
    
    @Override
    public CTBorder getTl2Br() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.TL2BR$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTl2Br() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcBordersImpl.TL2BR$16) != 0;
        }
    }
    
    @Override
    public void setTl2Br(final CTBorder tl2Br) {
        this.generatedSetterHelperImpl(tl2Br, CTTcBordersImpl.TL2BR$16, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewTl2Br() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.TL2BR$16);
            return target;
        }
    }
    
    @Override
    public void unsetTl2Br() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.TL2BR$16, 0);
        }
    }
    
    @Override
    public CTBorder getTr2Bl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTTcBordersImpl.TR2BL$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTr2Bl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcBordersImpl.TR2BL$18) != 0;
        }
    }
    
    @Override
    public void setTr2Bl(final CTBorder tr2Bl) {
        this.generatedSetterHelperImpl(tr2Bl, CTTcBordersImpl.TR2BL$18, 0, (short)1);
    }
    
    @Override
    public CTBorder addNewTr2Bl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTTcBordersImpl.TR2BL$18);
            return target;
        }
    }
    
    @Override
    public void unsetTr2Bl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcBordersImpl.TR2BL$18, 0);
        }
    }
    
    static {
        TOP$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "top");
        START$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "start");
        LEFT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "left");
        BOTTOM$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bottom");
        END$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "end");
        RIGHT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "right");
        INSIDEH$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "insideH");
        INSIDEV$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "insideV");
        TL2BR$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tl2br");
        TR2BL$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tr2bl");
    }
}
