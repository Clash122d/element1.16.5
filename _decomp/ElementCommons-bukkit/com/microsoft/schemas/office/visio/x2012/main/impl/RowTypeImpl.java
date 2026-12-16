// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.TriggerType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.CellType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.RowType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class RowTypeImpl extends XmlComplexContentImpl implements RowType
{
    private static final long serialVersionUID = 1L;
    private static final QName CELL$0;
    private static final QName TRIGGER$2;
    private static final QName N$4;
    private static final QName LOCALNAME$6;
    private static final QName IX$8;
    private static final QName T$10;
    private static final QName DEL$12;
    
    public RowTypeImpl(final SchemaType sType) {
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
                    return RowTypeImpl.this.getCellArray(i);
                }
                
                @Override
                public CellType set(final int i, final CellType o) {
                    final CellType old = RowTypeImpl.this.getCellArray(i);
                    RowTypeImpl.this.setCellArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CellType o) {
                    RowTypeImpl.this.insertNewCell(i).set(o);
                }
                
                @Override
                public CellType remove(final int i) {
                    final CellType old = RowTypeImpl.this.getCellArray(i);
                    RowTypeImpl.this.removeCell(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RowTypeImpl.this.sizeOfCellArray();
                }
            }
            return new CellList();
        }
    }
    
    @Override
    public CellType[] getCellArray() {
        return this.getXmlObjectArray(RowTypeImpl.CELL$0, new CellType[0]);
    }
    
    @Override
    public CellType getCellArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().find_element_user(RowTypeImpl.CELL$0, i);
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
            return this.get_store().count_elements(RowTypeImpl.CELL$0);
        }
    }
    
    @Override
    public void setCellArray(final CellType[] cellArray) {
        this.check_orphaned();
        this.arraySetterHelper(cellArray, RowTypeImpl.CELL$0);
    }
    
    @Override
    public void setCellArray(final int i, final CellType cell) {
        this.generatedSetterHelperImpl(cell, RowTypeImpl.CELL$0, i, (short)2);
    }
    
    @Override
    public CellType insertNewCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().insert_element_user(RowTypeImpl.CELL$0, i);
            return target;
        }
    }
    
    @Override
    public CellType addNewCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().add_element_user(RowTypeImpl.CELL$0);
            return target;
        }
    }
    
    @Override
    public void removeCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RowTypeImpl.CELL$0, i);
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
                    return RowTypeImpl.this.getTriggerArray(i);
                }
                
                @Override
                public TriggerType set(final int i, final TriggerType o) {
                    final TriggerType old = RowTypeImpl.this.getTriggerArray(i);
                    RowTypeImpl.this.setTriggerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final TriggerType o) {
                    RowTypeImpl.this.insertNewTrigger(i).set((XmlObject)o);
                }
                
                @Override
                public TriggerType remove(final int i) {
                    final TriggerType old = RowTypeImpl.this.getTriggerArray(i);
                    RowTypeImpl.this.removeTrigger(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RowTypeImpl.this.sizeOfTriggerArray();
                }
            }
            return new TriggerList();
        }
    }
    
    @Override
    public TriggerType[] getTriggerArray() {
        return this.getXmlObjectArray(RowTypeImpl.TRIGGER$2, new TriggerType[0]);
    }
    
    @Override
    public TriggerType getTriggerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().find_element_user(RowTypeImpl.TRIGGER$2, i);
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
            return this.get_store().count_elements(RowTypeImpl.TRIGGER$2);
        }
    }
    
    @Override
    public void setTriggerArray(final TriggerType[] triggerArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])triggerArray, RowTypeImpl.TRIGGER$2);
    }
    
    @Override
    public void setTriggerArray(final int i, final TriggerType trigger) {
        this.generatedSetterHelperImpl((XmlObject)trigger, RowTypeImpl.TRIGGER$2, i, (short)2);
    }
    
    @Override
    public TriggerType insertNewTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().insert_element_user(RowTypeImpl.TRIGGER$2, i);
            return target;
        }
    }
    
    @Override
    public TriggerType addNewTrigger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().add_element_user(RowTypeImpl.TRIGGER$2);
            return target;
        }
    }
    
    @Override
    public void removeTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RowTypeImpl.TRIGGER$2, i);
        }
    }
    
    @Override
    public String getN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.N$4);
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
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.N$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RowTypeImpl.N$4) != null;
        }
    }
    
    @Override
    public void setN(final String n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.N$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RowTypeImpl.N$4);
            }
            target.setStringValue(n);
        }
    }
    
    @Override
    public void xsetN(final XmlString n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.N$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(RowTypeImpl.N$4);
            }
            target.set(n);
        }
    }
    
    @Override
    public void unsetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RowTypeImpl.N$4);
        }
    }
    
    @Override
    public String getLocalName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.LOCALNAME$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetLocalName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.LOCALNAME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetLocalName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RowTypeImpl.LOCALNAME$6) != null;
        }
    }
    
    @Override
    public void setLocalName(final String localName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.LOCALNAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RowTypeImpl.LOCALNAME$6);
            }
            target.setStringValue(localName);
        }
    }
    
    @Override
    public void xsetLocalName(final XmlString localName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.LOCALNAME$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(RowTypeImpl.LOCALNAME$6);
            }
            target.set(localName);
        }
    }
    
    @Override
    public void unsetLocalName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RowTypeImpl.LOCALNAME$6);
        }
    }
    
    @Override
    public long getIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.IX$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(RowTypeImpl.IX$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RowTypeImpl.IX$8) != null;
        }
    }
    
    @Override
    public void setIX(final long ix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.IX$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RowTypeImpl.IX$8);
            }
            target.setLongValue(ix);
        }
    }
    
    @Override
    public void xsetIX(final XmlUnsignedInt ix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(RowTypeImpl.IX$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(RowTypeImpl.IX$8);
            }
            target.set(ix);
        }
    }
    
    @Override
    public void unsetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RowTypeImpl.IX$8);
        }
    }
    
    @Override
    public String getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.T$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.T$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RowTypeImpl.T$10) != null;
        }
    }
    
    @Override
    public void setT(final String t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.T$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RowTypeImpl.T$10);
            }
            target.setStringValue(t);
        }
    }
    
    @Override
    public void xsetT(final XmlString t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(RowTypeImpl.T$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(RowTypeImpl.T$10);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RowTypeImpl.T$10);
        }
    }
    
    @Override
    public boolean getDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.DEL$12);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(RowTypeImpl.DEL$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RowTypeImpl.DEL$12) != null;
        }
    }
    
    @Override
    public void setDel(final boolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RowTypeImpl.DEL$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RowTypeImpl.DEL$12);
            }
            target.setBooleanValue(del);
        }
    }
    
    @Override
    public void xsetDel(final XmlBoolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(RowTypeImpl.DEL$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(RowTypeImpl.DEL$12);
            }
            target.set(del);
        }
    }
    
    @Override
    public void unsetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(RowTypeImpl.DEL$12);
        }
    }
    
    static {
        CELL$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Cell");
        TRIGGER$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Trigger");
        N$4 = new QName("", "N");
        LOCALNAME$6 = new QName("", "LocalName");
        IX$8 = new QName("", "IX");
        T$10 = new QName("", "T");
        DEL$12 = new QName("", "Del");
    }
}
