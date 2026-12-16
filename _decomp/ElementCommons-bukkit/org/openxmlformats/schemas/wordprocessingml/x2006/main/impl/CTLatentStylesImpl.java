// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLsdException;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLatentStyles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLatentStylesImpl extends XmlComplexContentImpl implements CTLatentStyles
{
    private static final long serialVersionUID = 1L;
    private static final QName LSDEXCEPTION$0;
    private static final QName DEFLOCKEDSTATE$2;
    private static final QName DEFUIPRIORITY$4;
    private static final QName DEFSEMIHIDDEN$6;
    private static final QName DEFUNHIDEWHENUSED$8;
    private static final QName DEFQFORMAT$10;
    private static final QName COUNT$12;
    
    public CTLatentStylesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTLsdException> getLsdExceptionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LsdExceptionList extends AbstractList<CTLsdException>
            {
                @Override
                public CTLsdException get(final int i) {
                    return CTLatentStylesImpl.this.getLsdExceptionArray(i);
                }
                
                @Override
                public CTLsdException set(final int i, final CTLsdException o) {
                    final CTLsdException old = CTLatentStylesImpl.this.getLsdExceptionArray(i);
                    CTLatentStylesImpl.this.setLsdExceptionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLsdException o) {
                    CTLatentStylesImpl.this.insertNewLsdException(i).set(o);
                }
                
                @Override
                public CTLsdException remove(final int i) {
                    final CTLsdException old = CTLatentStylesImpl.this.getLsdExceptionArray(i);
                    CTLatentStylesImpl.this.removeLsdException(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLatentStylesImpl.this.sizeOfLsdExceptionArray();
                }
            }
            return new LsdExceptionList();
        }
    }
    
    @Override
    public CTLsdException[] getLsdExceptionArray() {
        return this.getXmlObjectArray(CTLatentStylesImpl.LSDEXCEPTION$0, new CTLsdException[0]);
    }
    
    @Override
    public CTLsdException getLsdExceptionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLsdException target = null;
            target = (CTLsdException)this.get_store().find_element_user(CTLatentStylesImpl.LSDEXCEPTION$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLsdExceptionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLatentStylesImpl.LSDEXCEPTION$0);
        }
    }
    
    @Override
    public void setLsdExceptionArray(final CTLsdException[] lsdExceptionArray) {
        this.check_orphaned();
        this.arraySetterHelper(lsdExceptionArray, CTLatentStylesImpl.LSDEXCEPTION$0);
    }
    
    @Override
    public void setLsdExceptionArray(final int i, final CTLsdException lsdException) {
        this.generatedSetterHelperImpl(lsdException, CTLatentStylesImpl.LSDEXCEPTION$0, i, (short)2);
    }
    
    @Override
    public CTLsdException insertNewLsdException(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLsdException target = null;
            target = (CTLsdException)this.get_store().insert_element_user(CTLatentStylesImpl.LSDEXCEPTION$0, i);
            return target;
        }
    }
    
    @Override
    public CTLsdException addNewLsdException() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLsdException target = null;
            target = (CTLsdException)this.get_store().add_element_user(CTLatentStylesImpl.LSDEXCEPTION$0);
            return target;
        }
    }
    
    @Override
    public void removeLsdException(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLatentStylesImpl.LSDEXCEPTION$0, i);
        }
    }
    
    @Override
    public Object getDefLockedState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDefLockedState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefLockedState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2) != null;
        }
    }
    
    @Override
    public void setDefLockedState(final Object defLockedState) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            }
            target.setObjectValue(defLockedState);
        }
    }
    
    @Override
    public void xsetDefLockedState(final STOnOff defLockedState) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
            }
            target.set(defLockedState);
        }
    }
    
    @Override
    public void unsetDefLockedState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.DEFLOCKEDSTATE$2);
        }
    }
    
    @Override
    public BigInteger getDefUIPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetDefUIPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefUIPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4) != null;
        }
    }
    
    @Override
    public void setDefUIPriority(final BigInteger defUIPriority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            }
            target.setBigIntegerValue(defUIPriority);
        }
    }
    
    @Override
    public void xsetDefUIPriority(final STDecimalNumber defUIPriority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFUIPRIORITY$4);
            }
            target.set(defUIPriority);
        }
    }
    
    @Override
    public void unsetDefUIPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.DEFUIPRIORITY$4);
        }
    }
    
    @Override
    public Object getDefSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDefSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6) != null;
        }
    }
    
    @Override
    public void setDefSemiHidden(final Object defSemiHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            }
            target.setObjectValue(defSemiHidden);
        }
    }
    
    @Override
    public void xsetDefSemiHidden(final STOnOff defSemiHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
            }
            target.set(defSemiHidden);
        }
    }
    
    @Override
    public void unsetDefSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.DEFSEMIHIDDEN$6);
        }
    }
    
    @Override
    public Object getDefUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDefUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8) != null;
        }
    }
    
    @Override
    public void setDefUnhideWhenUsed(final Object defUnhideWhenUsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            }
            target.setObjectValue(defUnhideWhenUsed);
        }
    }
    
    @Override
    public void xsetDefUnhideWhenUsed(final STOnOff defUnhideWhenUsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
            }
            target.set(defUnhideWhenUsed);
        }
    }
    
    @Override
    public void unsetDefUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.DEFUNHIDEWHENUSED$8);
        }
    }
    
    @Override
    public Object getDefQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetDefQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10) != null;
        }
    }
    
    @Override
    public void setDefQFormat(final Object defQFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            }
            target.setObjectValue(defQFormat);
        }
    }
    
    @Override
    public void xsetDefQFormat(final STOnOff defQFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLatentStylesImpl.DEFQFORMAT$10);
            }
            target.set(defQFormat);
        }
    }
    
    @Override
    public void unsetDefQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.DEFQFORMAT$10);
        }
    }
    
    @Override
    public BigInteger getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.COUNT$12);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLatentStylesImpl.COUNT$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLatentStylesImpl.COUNT$12) != null;
        }
    }
    
    @Override
    public void setCount(final BigInteger count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLatentStylesImpl.COUNT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLatentStylesImpl.COUNT$12);
            }
            target.setBigIntegerValue(count);
        }
    }
    
    @Override
    public void xsetCount(final STDecimalNumber count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLatentStylesImpl.COUNT$12);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTLatentStylesImpl.COUNT$12);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLatentStylesImpl.COUNT$12);
        }
    }
    
    static {
        LSDEXCEPTION$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lsdException");
        DEFLOCKEDSTATE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defLockedState");
        DEFUIPRIORITY$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defUIPriority");
        DEFSEMIHIDDEN$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defSemiHidden");
        DEFUNHIDEWHENUSED$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defUnhideWhenUsed");
        DEFQFORMAT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "defQFormat");
        COUNT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "count");
    }
}
