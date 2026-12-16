// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyle;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStylesImpl extends XmlComplexContentImpl implements CTTableStyles
{
    private static final long serialVersionUID = 1L;
    private static final QName TABLESTYLE$0;
    private static final QName COUNT$2;
    private static final QName DEFAULTTABLESTYLE$4;
    private static final QName DEFAULTPIVOTSTYLE$6;
    
    public CTTableStylesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableStyle> getTableStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TableStyleList extends AbstractList<CTTableStyle>
            {
                @Override
                public CTTableStyle get(final int i) {
                    return CTTableStylesImpl.this.getTableStyleArray(i);
                }
                
                @Override
                public CTTableStyle set(final int i, final CTTableStyle o) {
                    final CTTableStyle old = CTTableStylesImpl.this.getTableStyleArray(i);
                    CTTableStylesImpl.this.setTableStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableStyle o) {
                    CTTableStylesImpl.this.insertNewTableStyle(i).set(o);
                }
                
                @Override
                public CTTableStyle remove(final int i) {
                    final CTTableStyle old = CTTableStylesImpl.this.getTableStyleArray(i);
                    CTTableStylesImpl.this.removeTableStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableStylesImpl.this.sizeOfTableStyleArray();
                }
            }
            return new TableStyleList();
        }
    }
    
    @Override
    public CTTableStyle[] getTableStyleArray() {
        return this.getXmlObjectArray(CTTableStylesImpl.TABLESTYLE$0, new CTTableStyle[0]);
    }
    
    @Override
    public CTTableStyle getTableStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().find_element_user(CTTableStylesImpl.TABLESTYLE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTableStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStylesImpl.TABLESTYLE$0);
        }
    }
    
    @Override
    public void setTableStyleArray(final CTTableStyle[] tableStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper(tableStyleArray, CTTableStylesImpl.TABLESTYLE$0);
    }
    
    @Override
    public void setTableStyleArray(final int i, final CTTableStyle tableStyle) {
        this.generatedSetterHelperImpl(tableStyle, CTTableStylesImpl.TABLESTYLE$0, i, (short)2);
    }
    
    @Override
    public CTTableStyle insertNewTableStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().insert_element_user(CTTableStylesImpl.TABLESTYLE$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableStyle addNewTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().add_element_user(CTTableStylesImpl.TABLESTYLE$0);
            return target;
        }
    }
    
    @Override
    public void removeTableStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStylesImpl.TABLESTYLE$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStylesImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStylesImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStylesImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableStylesImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableStylesImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStylesImpl.COUNT$2);
        }
    }
    
    @Override
    public String getDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4) != null;
        }
    }
    
    @Override
    public void setDefaultTableStyle(final String defaultTableStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            }
            target.setStringValue(defaultTableStyle);
        }
    }
    
    @Override
    public void xsetDefaultTableStyle(final XmlString defaultTableStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
            }
            target.set(defaultTableStyle);
        }
    }
    
    @Override
    public void unsetDefaultTableStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStylesImpl.DEFAULTTABLESTYLE$4);
        }
    }
    
    @Override
    public String getDefaultPivotStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDefaultPivotStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultPivotStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6) != null;
        }
    }
    
    @Override
    public void setDefaultPivotStyle(final String defaultPivotStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            }
            target.setStringValue(defaultPivotStyle);
        }
    }
    
    @Override
    public void xsetDefaultPivotStyle(final XmlString defaultPivotStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
            }
            target.set(defaultPivotStyle);
        }
    }
    
    @Override
    public void unsetDefaultPivotStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableStylesImpl.DEFAULTPIVOTSTYLE$6);
        }
    }
    
    static {
        TABLESTYLE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableStyle");
        COUNT$2 = new QName("", "count");
        DEFAULTTABLESTYLE$4 = new QName("", "defaultTableStyle");
        DEFAULTPIVOTSTYLE$6 = new QName("", "defaultPivotStyle");
    }
}
