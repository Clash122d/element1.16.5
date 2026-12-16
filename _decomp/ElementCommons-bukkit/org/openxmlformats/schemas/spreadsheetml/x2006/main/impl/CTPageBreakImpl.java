// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBreak;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageBreak;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageBreakImpl extends XmlComplexContentImpl implements CTPageBreak
{
    private static final long serialVersionUID = 1L;
    private static final QName BRK$0;
    private static final QName COUNT$2;
    private static final QName MANUALBREAKCOUNT$4;
    
    public CTPageBreakImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTBreak> getBrkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BrkList extends AbstractList<CTBreak>
            {
                @Override
                public CTBreak get(final int i) {
                    return CTPageBreakImpl.this.getBrkArray(i);
                }
                
                @Override
                public CTBreak set(final int i, final CTBreak o) {
                    final CTBreak old = CTPageBreakImpl.this.getBrkArray(i);
                    CTPageBreakImpl.this.setBrkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBreak o) {
                    CTPageBreakImpl.this.insertNewBrk(i).set(o);
                }
                
                @Override
                public CTBreak remove(final int i) {
                    final CTBreak old = CTPageBreakImpl.this.getBrkArray(i);
                    CTPageBreakImpl.this.removeBrk(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPageBreakImpl.this.sizeOfBrkArray();
                }
            }
            return new BrkList();
        }
    }
    
    @Override
    public CTBreak[] getBrkArray() {
        return this.getXmlObjectArray(CTPageBreakImpl.BRK$0, new CTBreak[0]);
    }
    
    @Override
    public CTBreak getBrkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBreak target = null;
            target = (CTBreak)this.get_store().find_element_user(CTPageBreakImpl.BRK$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBrkArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPageBreakImpl.BRK$0);
        }
    }
    
    @Override
    public void setBrkArray(final CTBreak[] brkArray) {
        this.check_orphaned();
        this.arraySetterHelper(brkArray, CTPageBreakImpl.BRK$0);
    }
    
    @Override
    public void setBrkArray(final int i, final CTBreak brk) {
        this.generatedSetterHelperImpl(brk, CTPageBreakImpl.BRK$0, i, (short)2);
    }
    
    @Override
    public CTBreak insertNewBrk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBreak target = null;
            target = (CTBreak)this.get_store().insert_element_user(CTPageBreakImpl.BRK$0, i);
            return target;
        }
    }
    
    @Override
    public CTBreak addNewBrk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBreak target = null;
            target = (CTBreak)this.get_store().add_element_user(CTPageBreakImpl.BRK$0);
            return target;
        }
    }
    
    @Override
    public void removeBrk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPageBreakImpl.BRK$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageBreakImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageBreakImpl.COUNT$2);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageBreakImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageBreakImpl.COUNT$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageBreakImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageBreakImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageBreakImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageBreakImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageBreakImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageBreakImpl.COUNT$2);
        }
    }
    
    @Override
    public long getManualBreakCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetManualBreakCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetManualBreakCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4) != null;
        }
    }
    
    @Override
    public void setManualBreakCount(final long manualBreakCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            }
            target.setLongValue(manualBreakCount);
        }
    }
    
    @Override
    public void xsetManualBreakCount(final XmlUnsignedInt manualBreakCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageBreakImpl.MANUALBREAKCOUNT$4);
            }
            target.set(manualBreakCount);
        }
    }
    
    @Override
    public void unsetManualBreakCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageBreakImpl.MANUALBREAKCOUNT$4);
        }
    }
    
    static {
        BRK$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "brk");
        COUNT$2 = new QName("", "count");
        MANUALBREAKCOUNT$4 = new QName("", "manualBreakCount");
    }
}
