// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyle;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleListImpl extends XmlComplexContentImpl implements CTTableStyleList
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLSTYLE$0;
    private static final QName DEF$2;
    
    public CTTableStyleListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableStyle> getTblStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TblStyleList extends AbstractList<CTTableStyle>
            {
                @Override
                public CTTableStyle get(final int i) {
                    return CTTableStyleListImpl.this.getTblStyleArray(i);
                }
                
                @Override
                public CTTableStyle set(final int i, final CTTableStyle o) {
                    final CTTableStyle old = CTTableStyleListImpl.this.getTblStyleArray(i);
                    CTTableStyleListImpl.this.setTblStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableStyle o) {
                    CTTableStyleListImpl.this.insertNewTblStyle(i).set(o);
                }
                
                @Override
                public CTTableStyle remove(final int i) {
                    final CTTableStyle old = CTTableStyleListImpl.this.getTblStyleArray(i);
                    CTTableStyleListImpl.this.removeTblStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableStyleListImpl.this.sizeOfTblStyleArray();
                }
            }
            return new TblStyleList();
        }
    }
    
    @Override
    public CTTableStyle[] getTblStyleArray() {
        return this.getXmlObjectArray(CTTableStyleListImpl.TBLSTYLE$0, new CTTableStyle[0]);
    }
    
    @Override
    public CTTableStyle getTblStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().find_element_user(CTTableStyleListImpl.TBLSTYLE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTblStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleListImpl.TBLSTYLE$0);
        }
    }
    
    @Override
    public void setTblStyleArray(final CTTableStyle[] tblStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper(tblStyleArray, CTTableStyleListImpl.TBLSTYLE$0);
    }
    
    @Override
    public void setTblStyleArray(final int i, final CTTableStyle tblStyle) {
        this.generatedSetterHelperImpl(tblStyle, CTTableStyleListImpl.TBLSTYLE$0, i, (short)2);
    }
    
    @Override
    public CTTableStyle insertNewTblStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().insert_element_user(CTTableStyleListImpl.TBLSTYLE$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableStyle addNewTblStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyle target = null;
            target = (CTTableStyle)this.get_store().add_element_user(CTTableStyleListImpl.TBLSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void removeTblStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleListImpl.TBLSTYLE$0, i);
        }
    }
    
    @Override
    public String getDef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleListImpl.DEF$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetDef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTableStyleListImpl.DEF$2);
            return target;
        }
    }
    
    @Override
    public void setDef(final String def) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleListImpl.DEF$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleListImpl.DEF$2);
            }
            target.setStringValue(def);
        }
    }
    
    @Override
    public void xsetDef(final STGuid def) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTableStyleListImpl.DEF$2);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTTableStyleListImpl.DEF$2);
            }
            target.set(def);
        }
    }
    
    static {
        TBLSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblStyle");
        DEF$2 = new QName("", "def");
    }
}
