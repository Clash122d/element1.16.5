// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.RefByType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.CellType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CellTypeImpl extends XmlComplexContentImpl implements CellType
{
    private static final long serialVersionUID = 1L;
    private static final QName REFBY$0;
    private static final QName N$2;
    private static final QName U$4;
    private static final QName E$6;
    private static final QName F$8;
    private static final QName V$10;
    
    public CellTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<RefByType> getRefByList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RefByList extends AbstractList<RefByType>
            {
                @Override
                public RefByType get(final int i) {
                    return CellTypeImpl.this.getRefByArray(i);
                }
                
                @Override
                public RefByType set(final int i, final RefByType o) {
                    final RefByType old = CellTypeImpl.this.getRefByArray(i);
                    CellTypeImpl.this.setRefByArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final RefByType o) {
                    CellTypeImpl.this.insertNewRefBy(i).set((XmlObject)o);
                }
                
                @Override
                public RefByType remove(final int i) {
                    final RefByType old = CellTypeImpl.this.getRefByArray(i);
                    CellTypeImpl.this.removeRefBy(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CellTypeImpl.this.sizeOfRefByArray();
                }
            }
            return new RefByList();
        }
    }
    
    @Override
    public RefByType[] getRefByArray() {
        return this.getXmlObjectArray(CellTypeImpl.REFBY$0, new RefByType[0]);
    }
    
    @Override
    public RefByType getRefByArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RefByType target = null;
            target = (RefByType)this.get_store().find_element_user(CellTypeImpl.REFBY$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRefByArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CellTypeImpl.REFBY$0);
        }
    }
    
    @Override
    public void setRefByArray(final RefByType[] refByArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])refByArray, CellTypeImpl.REFBY$0);
    }
    
    @Override
    public void setRefByArray(final int i, final RefByType refBy) {
        this.generatedSetterHelperImpl((XmlObject)refBy, CellTypeImpl.REFBY$0, i, (short)2);
    }
    
    @Override
    public RefByType insertNewRefBy(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RefByType target = null;
            target = (RefByType)this.get_store().insert_element_user(CellTypeImpl.REFBY$0, i);
            return target;
        }
    }
    
    @Override
    public RefByType addNewRefBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RefByType target = null;
            target = (RefByType)this.get_store().add_element_user(CellTypeImpl.REFBY$0);
            return target;
        }
    }
    
    @Override
    public void removeRefBy(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CellTypeImpl.REFBY$0, i);
        }
    }
    
    @Override
    public String getN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.N$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.N$2);
            return target;
        }
    }
    
    @Override
    public void setN(final String n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.N$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CellTypeImpl.N$2);
            }
            target.setStringValue(n);
        }
    }
    
    @Override
    public void xsetN(final XmlString n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.N$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CellTypeImpl.N$2);
            }
            target.set(n);
        }
    }
    
    @Override
    public String getU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.U$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.U$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CellTypeImpl.U$4) != null;
        }
    }
    
    @Override
    public void setU(final String u) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.U$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CellTypeImpl.U$4);
            }
            target.setStringValue(u);
        }
    }
    
    @Override
    public void xsetU(final XmlString u) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.U$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CellTypeImpl.U$4);
            }
            target.set(u);
        }
    }
    
    @Override
    public void unsetU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CellTypeImpl.U$4);
        }
    }
    
    @Override
    public String getE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.E$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.E$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CellTypeImpl.E$6) != null;
        }
    }
    
    @Override
    public void setE(final String e) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.E$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CellTypeImpl.E$6);
            }
            target.setStringValue(e);
        }
    }
    
    @Override
    public void xsetE(final XmlString e) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.E$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CellTypeImpl.E$6);
            }
            target.set(e);
        }
    }
    
    @Override
    public void unsetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CellTypeImpl.E$6);
        }
    }
    
    @Override
    public String getF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.F$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.F$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CellTypeImpl.F$8) != null;
        }
    }
    
    @Override
    public void setF(final String f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.F$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CellTypeImpl.F$8);
            }
            target.setStringValue(f);
        }
    }
    
    @Override
    public void xsetF(final XmlString f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.F$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CellTypeImpl.F$8);
            }
            target.set(f);
        }
    }
    
    @Override
    public void unsetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CellTypeImpl.F$8);
        }
    }
    
    @Override
    public String getV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.V$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.V$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CellTypeImpl.V$10) != null;
        }
    }
    
    @Override
    public void setV(final String v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CellTypeImpl.V$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CellTypeImpl.V$10);
            }
            target.setStringValue(v);
        }
    }
    
    @Override
    public void xsetV(final XmlString v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CellTypeImpl.V$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CellTypeImpl.V$10);
            }
            target.set(v);
        }
    }
    
    @Override
    public void unsetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CellTypeImpl.V$10);
        }
    }
    
    static {
        REFBY$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "RefBy");
        N$2 = new QName("", "N");
        U$4 = new QName("", "U");
        E$6 = new QName("", "E");
        F$8 = new QName("", "F");
        V$10 = new QName("", "V");
    }
}
