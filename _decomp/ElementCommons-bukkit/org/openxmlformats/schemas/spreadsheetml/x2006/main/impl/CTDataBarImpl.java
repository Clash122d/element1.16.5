// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataBar;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDataBarImpl extends XmlComplexContentImpl implements CTDataBar
{
    private static final long serialVersionUID = 1L;
    private static final QName CFVO$0;
    private static final QName COLOR$2;
    private static final QName MINLENGTH$4;
    private static final QName MAXLENGTH$6;
    private static final QName SHOWVALUE$8;
    
    public CTDataBarImpl(final SchemaType sType) {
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
                    return CTDataBarImpl.this.getCfvoArray(i);
                }
                
                @Override
                public CTCfvo set(final int i, final CTCfvo o) {
                    final CTCfvo old = CTDataBarImpl.this.getCfvoArray(i);
                    CTDataBarImpl.this.setCfvoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCfvo o) {
                    CTDataBarImpl.this.insertNewCfvo(i).set(o);
                }
                
                @Override
                public CTCfvo remove(final int i) {
                    final CTCfvo old = CTDataBarImpl.this.getCfvoArray(i);
                    CTDataBarImpl.this.removeCfvo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDataBarImpl.this.sizeOfCfvoArray();
                }
            }
            return new CfvoList();
        }
    }
    
    @Override
    public CTCfvo[] getCfvoArray() {
        return this.getXmlObjectArray(CTDataBarImpl.CFVO$0, new CTCfvo[0]);
    }
    
    @Override
    public CTCfvo getCfvoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().find_element_user(CTDataBarImpl.CFVO$0, i);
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
            return this.get_store().count_elements(CTDataBarImpl.CFVO$0);
        }
    }
    
    @Override
    public void setCfvoArray(final CTCfvo[] cfvoArray) {
        this.check_orphaned();
        this.arraySetterHelper(cfvoArray, CTDataBarImpl.CFVO$0);
    }
    
    @Override
    public void setCfvoArray(final int i, final CTCfvo cfvo) {
        this.generatedSetterHelperImpl(cfvo, CTDataBarImpl.CFVO$0, i, (short)2);
    }
    
    @Override
    public CTCfvo insertNewCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().insert_element_user(CTDataBarImpl.CFVO$0, i);
            return target;
        }
    }
    
    @Override
    public CTCfvo addNewCfvo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().add_element_user(CTDataBarImpl.CFVO$0);
            return target;
        }
    }
    
    @Override
    public void removeCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataBarImpl.CFVO$0, i);
        }
    }
    
    @Override
    public CTColor getColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTDataBarImpl.COLOR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setColor(final CTColor color) {
        this.generatedSetterHelperImpl(color, CTDataBarImpl.COLOR$2, 0, (short)1);
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTDataBarImpl.COLOR$2);
            return target;
        }
    }
    
    @Override
    public long getMinLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.MINLENGTH$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataBarImpl.MINLENGTH$4);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMinLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataBarImpl.MINLENGTH$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTDataBarImpl.MINLENGTH$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataBarImpl.MINLENGTH$4) != null;
        }
    }
    
    @Override
    public void setMinLength(final long minLength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.MINLENGTH$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataBarImpl.MINLENGTH$4);
            }
            target.setLongValue(minLength);
        }
    }
    
    @Override
    public void xsetMinLength(final XmlUnsignedInt minLength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataBarImpl.MINLENGTH$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataBarImpl.MINLENGTH$4);
            }
            target.set(minLength);
        }
    }
    
    @Override
    public void unsetMinLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataBarImpl.MINLENGTH$4);
        }
    }
    
    @Override
    public long getMaxLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataBarImpl.MAXLENGTH$6);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMaxLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTDataBarImpl.MAXLENGTH$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataBarImpl.MAXLENGTH$6) != null;
        }
    }
    
    @Override
    public void setMaxLength(final long maxLength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            }
            target.setLongValue(maxLength);
        }
    }
    
    @Override
    public void xsetMaxLength(final XmlUnsignedInt maxLength) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataBarImpl.MAXLENGTH$6);
            }
            target.set(maxLength);
        }
    }
    
    @Override
    public void unsetMaxLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataBarImpl.MAXLENGTH$6);
        }
    }
    
    @Override
    public boolean getShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDataBarImpl.SHOWVALUE$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDataBarImpl.SHOWVALUE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataBarImpl.SHOWVALUE$8) != null;
        }
    }
    
    @Override
    public void setShowValue(final boolean showValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            }
            target.setBooleanValue(showValue);
        }
    }
    
    @Override
    public void xsetShowValue(final XmlBoolean showValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDataBarImpl.SHOWVALUE$8);
            }
            target.set(showValue);
        }
    }
    
    @Override
    public void unsetShowValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataBarImpl.SHOWVALUE$8);
        }
    }
    
    static {
        CFVO$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cfvo");
        COLOR$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "color");
        MINLENGTH$4 = new QName("", "minLength");
        MAXLENGTH$6 = new QName("", "maxLength");
        SHOWVALUE$8 = new QName("", "showValue");
    }
}
