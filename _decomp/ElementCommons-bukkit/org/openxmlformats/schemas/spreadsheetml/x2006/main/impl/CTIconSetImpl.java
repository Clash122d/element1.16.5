// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STIconSetType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIconSet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIconSetImpl extends XmlComplexContentImpl implements CTIconSet
{
    private static final long serialVersionUID = 1L;
    private static final QName CFVO$0;
    private static final QName ICONSET$2;
    private static final QName SHOWVALUE$4;
    private static final QName PERCENT$6;
    private static final QName REVERSE$8;
    
    public CTIconSetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCfvo> getCfvoList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CfvoList extends AbstractList<CTCfvo>
            {
                @Override
                public CTCfvo get(final int i) {
                    return CTIconSetImpl.this.getCfvoArray(i);
                }
                
                @Override
                public CTCfvo set(final int i, final CTCfvo o) {
                    final CTCfvo old = CTIconSetImpl.this.getCfvoArray(i);
                    CTIconSetImpl.this.setCfvoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCfvo o) {
                    CTIconSetImpl.this.insertNewCfvo(i).set(o);
                }
                
                @Override
                public CTCfvo remove(final int i) {
                    final CTCfvo old = CTIconSetImpl.this.getCfvoArray(i);
                    CTIconSetImpl.this.removeCfvo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTIconSetImpl.this.sizeOfCfvoArray();
                }
            }
            return new CfvoList();
        }
    }
    
    @Override
    public CTCfvo[] getCfvoArray() {
        return this.getXmlObjectArray(CTIconSetImpl.CFVO$0, new CTCfvo[0]);
    }
    
    @Override
    public CTCfvo getCfvoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().find_element_user(CTIconSetImpl.CFVO$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCfvoArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTIconSetImpl.CFVO$0);
        }
    }
    
    @Override
    public void setCfvoArray(final CTCfvo[] cfvoArray) {
        this.check_orphaned();
        this.arraySetterHelper(cfvoArray, CTIconSetImpl.CFVO$0);
    }
    
    @Override
    public void setCfvoArray(final int i, final CTCfvo cfvo) {
        this.generatedSetterHelperImpl(cfvo, CTIconSetImpl.CFVO$0, i, (short)2);
    }
    
    @Override
    public CTCfvo insertNewCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().insert_element_user(CTIconSetImpl.CFVO$0, i);
            return target;
        }
    }
    
    @Override
    public CTCfvo addNewCfvo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().add_element_user(CTIconSetImpl.CFVO$0);
            return target;
        }
    }
    
    @Override
    public void removeCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTIconSetImpl.CFVO$0, i);
        }
    }
    
    @Override
    public STIconSetType.Enum getIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.ICONSET$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIconSetImpl.ICONSET$2);
            }
            if (target == null) {
                return null;
            }
            return (STIconSetType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STIconSetType xgetIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STIconSetType target = null;
            target = (STIconSetType)this.get_store().find_attribute_user(CTIconSetImpl.ICONSET$2);
            if (target == null) {
                target = (STIconSetType)this.get_default_attribute_value(CTIconSetImpl.ICONSET$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIconSetImpl.ICONSET$2) != null;
        }
    }
    
    @Override
    public void setIconSet(final STIconSetType.Enum iconSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.ICONSET$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIconSetImpl.ICONSET$2);
            }
            target.setEnumValue(iconSet);
        }
    }
    
    @Override
    public void xsetIconSet(final STIconSetType iconSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STIconSetType target = null;
            target = (STIconSetType)this.get_store().find_attribute_user(CTIconSetImpl.ICONSET$2);
            if (target == null) {
                target = (STIconSetType)this.get_store().add_attribute_user(CTIconSetImpl.ICONSET$2);
            }
            target.set(iconSet);
        }
    }
    
    @Override
    public void unsetIconSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIconSetImpl.ICONSET$2);
        }
    }
    
    @Override
    public boolean getShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIconSetImpl.SHOWVALUE$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIconSetImpl.SHOWVALUE$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIconSetImpl.SHOWVALUE$4) != null;
        }
    }
    
    @Override
    public void setShowValue(final boolean showValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            }
            target.setBooleanValue(showValue);
        }
    }
    
    @Override
    public void xsetShowValue(final XmlBoolean showValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIconSetImpl.SHOWVALUE$4);
            }
            target.set(showValue);
        }
    }
    
    @Override
    public void unsetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIconSetImpl.SHOWVALUE$4);
        }
    }
    
    @Override
    public boolean getPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.PERCENT$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIconSetImpl.PERCENT$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.PERCENT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIconSetImpl.PERCENT$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIconSetImpl.PERCENT$6) != null;
        }
    }
    
    @Override
    public void setPercent(final boolean percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.PERCENT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIconSetImpl.PERCENT$6);
            }
            target.setBooleanValue(percent);
        }
    }
    
    @Override
    public void xsetPercent(final XmlBoolean percent) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.PERCENT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIconSetImpl.PERCENT$6);
            }
            target.set(percent);
        }
    }
    
    @Override
    public void unsetPercent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIconSetImpl.PERCENT$6);
        }
    }
    
    @Override
    public boolean getReverse() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.REVERSE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTIconSetImpl.REVERSE$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetReverse() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.REVERSE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTIconSetImpl.REVERSE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetReverse() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTIconSetImpl.REVERSE$8) != null;
        }
    }
    
    @Override
    public void setReverse(final boolean reverse) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTIconSetImpl.REVERSE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTIconSetImpl.REVERSE$8);
            }
            target.setBooleanValue(reverse);
        }
    }
    
    @Override
    public void xsetReverse(final XmlBoolean reverse) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTIconSetImpl.REVERSE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTIconSetImpl.REVERSE$8);
            }
            target.set(reverse);
        }
    }
    
    @Override
    public void unsetReverse() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTIconSetImpl.REVERSE$8);
        }
    }
    
    static {
        CFVO$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cfvo");
        ICONSET$2 = new QName("", "iconSet");
        SHOWVALUE$4 = new QName("", "showValue");
        PERCENT$6 = new QName("", "percent");
        REVERSE$8 = new QName("", "reverse");
    }
}
