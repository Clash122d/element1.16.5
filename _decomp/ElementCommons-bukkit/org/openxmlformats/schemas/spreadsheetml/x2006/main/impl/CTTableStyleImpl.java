// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleElement;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleImpl extends XmlComplexContentImpl implements CTTableStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName TABLESTYLEELEMENT$0;
    private static final QName NAME$2;
    private static final QName PIVOT$4;
    private static final QName TABLE$6;
    private static final QName COUNT$8;
    
    public CTTableStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableStyleElement> getTableStyleElementList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TableStyleElementList extends AbstractList<CTTableStyleElement>
            {
                @Override
                public CTTableStyleElement get(final int i) {
                    return CTTableStyleImpl.this.getTableStyleElementArray(i);
                }
                
                @Override
                public CTTableStyleElement set(final int i, final CTTableStyleElement o) {
                    final CTTableStyleElement old = CTTableStyleImpl.this.getTableStyleElementArray(i);
                    CTTableStyleImpl.this.setTableStyleElementArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableStyleElement o) {
                    CTTableStyleImpl.this.insertNewTableStyleElement(i).set(o);
                }
                
                @Override
                public CTTableStyleElement remove(final int i) {
                    final CTTableStyleElement old = CTTableStyleImpl.this.getTableStyleElementArray(i);
                    CTTableStyleImpl.this.removeTableStyleElement(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableStyleImpl.this.sizeOfTableStyleElementArray();
                }
            }
            return new TableStyleElementList();
        }
    }
    
    @Override
    public CTTableStyleElement[] getTableStyleElementArray() {
        return this.getXmlObjectArray(CTTableStyleImpl.TABLESTYLEELEMENT$0, new CTTableStyleElement[0]);
    }
    
    @Override
    public CTTableStyleElement getTableStyleElementArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleElement target = null;
            target = (CTTableStyleElement)this.get_store().find_element_user(CTTableStyleImpl.TABLESTYLEELEMENT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTableStyleElementArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.TABLESTYLEELEMENT$0);
        }
    }
    
    @Override
    public void setTableStyleElementArray(final CTTableStyleElement[] tableStyleElementArray) {
        this.check_orphaned();
        this.arraySetterHelper(tableStyleElementArray, CTTableStyleImpl.TABLESTYLEELEMENT$0);
    }
    
    @Override
    public void setTableStyleElementArray(final int i, final CTTableStyleElement tableStyleElement) {
        this.generatedSetterHelperImpl(tableStyleElement, CTTableStyleImpl.TABLESTYLEELEMENT$0, i, (short)2);
    }
    
    @Override
    public CTTableStyleElement insertNewTableStyleElement(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleElement target = null;
            target = (CTTableStyleElement)this.get_store().insert_element_user(CTTableStyleImpl.TABLESTYLEELEMENT$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableStyleElement addNewTableStyleElement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleElement target = null;
            target = (CTTableStyleElement)this.get_store().add_element_user(CTTableStyleImpl.TABLESTYLEELEMENT$0);
            return target;
        }
    }
    
    @Override
    public void removeTableStyleElement(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.TABLESTYLEELEMENT$0, i);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.NAME$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStyleImpl.NAME$2);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.NAME$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.NAME$2);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStyleImpl.NAME$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTableStyleImpl.NAME$2);
            }
            target.set(name);
        }
    }
    
    @Override
    public boolean getPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.PIVOT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableStyleImpl.PIVOT$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleImpl.PIVOT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableStyleImpl.PIVOT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleImpl.PIVOT$4) != null;
        }
    }
    
    @Override
    public void setPivot(final boolean pivot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.PIVOT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.PIVOT$4);
            }
            target.setBooleanValue(pivot);
        }
    }
    
    @Override
    public void xsetPivot(final XmlBoolean pivot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleImpl.PIVOT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleImpl.PIVOT$4);
            }
            target.set(pivot);
        }
    }
    
    @Override
    public void unsetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleImpl.PIVOT$4);
        }
    }
    
    @Override
    public boolean getTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.TABLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTableStyleImpl.TABLE$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleImpl.TABLE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTableStyleImpl.TABLE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleImpl.TABLE$6) != null;
        }
    }
    
    @Override
    public void setTable(final boolean table) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.TABLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.TABLE$6);
            }
            target.setBooleanValue(table);
        }
    }
    
    @Override
    public void xsetTable(final XmlBoolean table) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTableStyleImpl.TABLE$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTableStyleImpl.TABLE$6);
            }
            target.set(table);
        }
    }
    
    @Override
    public void unsetTable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleImpl.TABLE$6);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.COUNT$8);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStyleImpl.COUNT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStyleImpl.COUNT$8) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.COUNT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.COUNT$8);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStyleImpl.COUNT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableStyleImpl.COUNT$8);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStyleImpl.COUNT$8);
        }
    }
    
    static {
        TABLESTYLEELEMENT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableStyleElement");
        NAME$2 = new QName("", "name");
        PIVOT$4 = new QName("", "pivot");
        TABLE$6 = new QName("", "table");
        COUNT$8 = new QName("", "count");
    }
}
