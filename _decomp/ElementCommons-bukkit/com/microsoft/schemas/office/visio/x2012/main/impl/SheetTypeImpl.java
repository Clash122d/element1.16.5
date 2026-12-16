// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.SectionType;
import com.microsoft.schemas.office.visio.x2012.main.TriggerType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.CellType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.SheetType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SheetTypeImpl extends XmlComplexContentImpl implements SheetType
{
    private static final long serialVersionUID = 1L;
    private static final QName CELL$0;
    private static final QName TRIGGER$2;
    private static final QName SECTION$4;
    private static final QName LINESTYLE$6;
    private static final QName FILLSTYLE$8;
    private static final QName TEXTSTYLE$10;
    
    public SheetTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CellType> getCellList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CellList extends AbstractList<CellType>
            {
                @Override
                public CellType get(final int i) {
                    return SheetTypeImpl.this.getCellArray(i);
                }
                
                @Override
                public CellType set(final int i, final CellType o) {
                    final CellType old = SheetTypeImpl.this.getCellArray(i);
                    SheetTypeImpl.this.setCellArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CellType o) {
                    SheetTypeImpl.this.insertNewCell(i).set(o);
                }
                
                @Override
                public CellType remove(final int i) {
                    final CellType old = SheetTypeImpl.this.getCellArray(i);
                    SheetTypeImpl.this.removeCell(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SheetTypeImpl.this.sizeOfCellArray();
                }
            }
            return new CellList();
        }
    }
    
    @Override
    public CellType[] getCellArray() {
        return this.getXmlObjectArray(SheetTypeImpl.CELL$0, new CellType[0]);
    }
    
    @Override
    public CellType getCellArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().find_element_user(SheetTypeImpl.CELL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCellArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SheetTypeImpl.CELL$0);
        }
    }
    
    @Override
    public void setCellArray(final CellType[] cellArray) {
        this.check_orphaned();
        this.arraySetterHelper(cellArray, SheetTypeImpl.CELL$0);
    }
    
    @Override
    public void setCellArray(final int i, final CellType cell) {
        this.generatedSetterHelperImpl(cell, SheetTypeImpl.CELL$0, i, (short)2);
    }
    
    @Override
    public CellType insertNewCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().insert_element_user(SheetTypeImpl.CELL$0, i);
            return target;
        }
    }
    
    @Override
    public CellType addNewCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().add_element_user(SheetTypeImpl.CELL$0);
            return target;
        }
    }
    
    @Override
    public void removeCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SheetTypeImpl.CELL$0, i);
        }
    }
    
    @Override
    public List<TriggerType> getTriggerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TriggerList extends AbstractList<TriggerType>
            {
                @Override
                public TriggerType get(final int i) {
                    return SheetTypeImpl.this.getTriggerArray(i);
                }
                
                @Override
                public TriggerType set(final int i, final TriggerType o) {
                    final TriggerType old = SheetTypeImpl.this.getTriggerArray(i);
                    SheetTypeImpl.this.setTriggerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final TriggerType o) {
                    SheetTypeImpl.this.insertNewTrigger(i).set((XmlObject)o);
                }
                
                @Override
                public TriggerType remove(final int i) {
                    final TriggerType old = SheetTypeImpl.this.getTriggerArray(i);
                    SheetTypeImpl.this.removeTrigger(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SheetTypeImpl.this.sizeOfTriggerArray();
                }
            }
            return new TriggerList();
        }
    }
    
    @Override
    public TriggerType[] getTriggerArray() {
        return this.getXmlObjectArray(SheetTypeImpl.TRIGGER$2, new TriggerType[0]);
    }
    
    @Override
    public TriggerType getTriggerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().find_element_user(SheetTypeImpl.TRIGGER$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTriggerArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SheetTypeImpl.TRIGGER$2);
        }
    }
    
    @Override
    public void setTriggerArray(final TriggerType[] triggerArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])triggerArray, SheetTypeImpl.TRIGGER$2);
    }
    
    @Override
    public void setTriggerArray(final int i, final TriggerType trigger) {
        this.generatedSetterHelperImpl((XmlObject)trigger, SheetTypeImpl.TRIGGER$2, i, (short)2);
    }
    
    @Override
    public TriggerType insertNewTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().insert_element_user(SheetTypeImpl.TRIGGER$2, i);
            return target;
        }
    }
    
    @Override
    public TriggerType addNewTrigger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().add_element_user(SheetTypeImpl.TRIGGER$2);
            return target;
        }
    }
    
    @Override
    public void removeTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SheetTypeImpl.TRIGGER$2, i);
        }
    }
    
    @Override
    public List<SectionType> getSectionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SectionList extends AbstractList<SectionType>
            {
                @Override
                public SectionType get(final int i) {
                    return SheetTypeImpl.this.getSectionArray(i);
                }
                
                @Override
                public SectionType set(final int i, final SectionType o) {
                    final SectionType old = SheetTypeImpl.this.getSectionArray(i);
                    SheetTypeImpl.this.setSectionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final SectionType o) {
                    SheetTypeImpl.this.insertNewSection(i).set(o);
                }
                
                @Override
                public SectionType remove(final int i) {
                    final SectionType old = SheetTypeImpl.this.getSectionArray(i);
                    SheetTypeImpl.this.removeSection(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SheetTypeImpl.this.sizeOfSectionArray();
                }
            }
            return new SectionList();
        }
    }
    
    @Override
    public SectionType[] getSectionArray() {
        return this.getXmlObjectArray(SheetTypeImpl.SECTION$4, new SectionType[0]);
    }
    
    @Override
    public SectionType getSectionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SectionType target = null;
            target = (SectionType)this.get_store().find_element_user(SheetTypeImpl.SECTION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSectionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SheetTypeImpl.SECTION$4);
        }
    }
    
    @Override
    public void setSectionArray(final SectionType[] sectionArray) {
        this.check_orphaned();
        this.arraySetterHelper(sectionArray, SheetTypeImpl.SECTION$4);
    }
    
    @Override
    public void setSectionArray(final int i, final SectionType section) {
        this.generatedSetterHelperImpl(section, SheetTypeImpl.SECTION$4, i, (short)2);
    }
    
    @Override
    public SectionType insertNewSection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SectionType target = null;
            target = (SectionType)this.get_store().insert_element_user(SheetTypeImpl.SECTION$4, i);
            return target;
        }
    }
    
    @Override
    public SectionType addNewSection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SectionType target = null;
            target = (SectionType)this.get_store().add_element_user(SheetTypeImpl.SECTION$4);
            return target;
        }
    }
    
    @Override
    public void removeSection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SheetTypeImpl.SECTION$4, i);
        }
    }
    
    @Override
    public long getLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.LINESTYLE$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.LINESTYLE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SheetTypeImpl.LINESTYLE$6) != null;
        }
    }
    
    @Override
    public void setLineStyle(final long lineStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.LINESTYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SheetTypeImpl.LINESTYLE$6);
            }
            target.setLongValue(lineStyle);
        }
    }
    
    @Override
    public void xsetLineStyle(final XmlUnsignedInt lineStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.LINESTYLE$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(SheetTypeImpl.LINESTYLE$6);
            }
            target.set(lineStyle);
        }
    }
    
    @Override
    public void unsetLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SheetTypeImpl.LINESTYLE$6);
        }
    }
    
    @Override
    public long getFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SheetTypeImpl.FILLSTYLE$8) != null;
        }
    }
    
    @Override
    public void setFillStyle(final long fillStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            }
            target.setLongValue(fillStyle);
        }
    }
    
    @Override
    public void xsetFillStyle(final XmlUnsignedInt fillStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(SheetTypeImpl.FILLSTYLE$8);
            }
            target.set(fillStyle);
        }
    }
    
    @Override
    public void unsetFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SheetTypeImpl.FILLSTYLE$8);
        }
    }
    
    @Override
    public long getTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SheetTypeImpl.TEXTSTYLE$10) != null;
        }
    }
    
    @Override
    public void setTextStyle(final long textStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            }
            target.setLongValue(textStyle);
        }
    }
    
    @Override
    public void xsetTextStyle(final XmlUnsignedInt textStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(SheetTypeImpl.TEXTSTYLE$10);
            }
            target.set(textStyle);
        }
    }
    
    @Override
    public void unsetTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SheetTypeImpl.TEXTSTYLE$10);
        }
    }
    
    static {
        CELL$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Cell");
        TRIGGER$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Trigger");
        SECTION$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Section");
        LINESTYLE$6 = new QName("", "LineStyle");
        FILLSTYLE$8 = new QName("", "FillStyle");
        TEXTSTYLE$10 = new QName("", "TextStyle");
    }
}
