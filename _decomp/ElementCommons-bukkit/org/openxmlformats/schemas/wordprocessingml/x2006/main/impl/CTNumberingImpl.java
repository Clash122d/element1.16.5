// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNum;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAbstractNum;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumPicBullet;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumbering;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumberingImpl extends XmlComplexContentImpl implements CTNumbering
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMPICBULLET$0;
    private static final QName ABSTRACTNUM$2;
    private static final QName NUM$4;
    private static final QName NUMIDMACATCLEANUP$6;
    
    public CTNumberingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTNumPicBullet> getNumPicBulletList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NumPicBulletList extends AbstractList<CTNumPicBullet>
            {
                @Override
                public CTNumPicBullet get(final int i) {
                    return CTNumberingImpl.this.getNumPicBulletArray(i);
                }
                
                @Override
                public CTNumPicBullet set(final int i, final CTNumPicBullet o) {
                    final CTNumPicBullet old = CTNumberingImpl.this.getNumPicBulletArray(i);
                    CTNumberingImpl.this.setNumPicBulletArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNumPicBullet o) {
                    CTNumberingImpl.this.insertNewNumPicBullet(i).set((XmlObject)o);
                }
                
                @Override
                public CTNumPicBullet remove(final int i) {
                    final CTNumPicBullet old = CTNumberingImpl.this.getNumPicBulletArray(i);
                    CTNumberingImpl.this.removeNumPicBullet(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumberingImpl.this.sizeOfNumPicBulletArray();
                }
            }
            return new NumPicBulletList();
        }
    }
    
    @Override
    public CTNumPicBullet[] getNumPicBulletArray() {
        return this.getXmlObjectArray(CTNumberingImpl.NUMPICBULLET$0, new CTNumPicBullet[0]);
    }
    
    @Override
    public CTNumPicBullet getNumPicBulletArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumPicBullet target = null;
            target = (CTNumPicBullet)this.get_store().find_element_user(CTNumberingImpl.NUMPICBULLET$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNumPicBulletArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumberingImpl.NUMPICBULLET$0);
        }
    }
    
    @Override
    public void setNumPicBulletArray(final CTNumPicBullet[] numPicBulletArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])numPicBulletArray, CTNumberingImpl.NUMPICBULLET$0);
    }
    
    @Override
    public void setNumPicBulletArray(final int i, final CTNumPicBullet numPicBullet) {
        this.generatedSetterHelperImpl((XmlObject)numPicBullet, CTNumberingImpl.NUMPICBULLET$0, i, (short)2);
    }
    
    @Override
    public CTNumPicBullet insertNewNumPicBullet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumPicBullet target = null;
            target = (CTNumPicBullet)this.get_store().insert_element_user(CTNumberingImpl.NUMPICBULLET$0, i);
            return target;
        }
    }
    
    @Override
    public CTNumPicBullet addNewNumPicBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumPicBullet target = null;
            target = (CTNumPicBullet)this.get_store().add_element_user(CTNumberingImpl.NUMPICBULLET$0);
            return target;
        }
    }
    
    @Override
    public void removeNumPicBullet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumberingImpl.NUMPICBULLET$0, i);
        }
    }
    
    @Override
    public List<CTAbstractNum> getAbstractNumList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AbstractNumList extends AbstractList<CTAbstractNum>
            {
                @Override
                public CTAbstractNum get(final int i) {
                    return CTNumberingImpl.this.getAbstractNumArray(i);
                }
                
                @Override
                public CTAbstractNum set(final int i, final CTAbstractNum o) {
                    final CTAbstractNum old = CTNumberingImpl.this.getAbstractNumArray(i);
                    CTNumberingImpl.this.setAbstractNumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAbstractNum o) {
                    CTNumberingImpl.this.insertNewAbstractNum(i).set(o);
                }
                
                @Override
                public CTAbstractNum remove(final int i) {
                    final CTAbstractNum old = CTNumberingImpl.this.getAbstractNumArray(i);
                    CTNumberingImpl.this.removeAbstractNum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumberingImpl.this.sizeOfAbstractNumArray();
                }
            }
            return new AbstractNumList();
        }
    }
    
    @Override
    public CTAbstractNum[] getAbstractNumArray() {
        return this.getXmlObjectArray(CTNumberingImpl.ABSTRACTNUM$2, new CTAbstractNum[0]);
    }
    
    @Override
    public CTAbstractNum getAbstractNumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbstractNum target = null;
            target = (CTAbstractNum)this.get_store().find_element_user(CTNumberingImpl.ABSTRACTNUM$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAbstractNumArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumberingImpl.ABSTRACTNUM$2);
        }
    }
    
    @Override
    public void setAbstractNumArray(final CTAbstractNum[] abstractNumArray) {
        this.check_orphaned();
        this.arraySetterHelper(abstractNumArray, CTNumberingImpl.ABSTRACTNUM$2);
    }
    
    @Override
    public void setAbstractNumArray(final int i, final CTAbstractNum abstractNum) {
        this.generatedSetterHelperImpl(abstractNum, CTNumberingImpl.ABSTRACTNUM$2, i, (short)2);
    }
    
    @Override
    public CTAbstractNum insertNewAbstractNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbstractNum target = null;
            target = (CTAbstractNum)this.get_store().insert_element_user(CTNumberingImpl.ABSTRACTNUM$2, i);
            return target;
        }
    }
    
    @Override
    public CTAbstractNum addNewAbstractNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbstractNum target = null;
            target = (CTAbstractNum)this.get_store().add_element_user(CTNumberingImpl.ABSTRACTNUM$2);
            return target;
        }
    }
    
    @Override
    public void removeAbstractNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumberingImpl.ABSTRACTNUM$2, i);
        }
    }
    
    @Override
    public List<CTNum> getNumList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NumList extends AbstractList<CTNum>
            {
                @Override
                public CTNum get(final int i) {
                    return CTNumberingImpl.this.getNumArray(i);
                }
                
                @Override
                public CTNum set(final int i, final CTNum o) {
                    final CTNum old = CTNumberingImpl.this.getNumArray(i);
                    CTNumberingImpl.this.setNumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNum o) {
                    CTNumberingImpl.this.insertNewNum(i).set(o);
                }
                
                @Override
                public CTNum remove(final int i) {
                    final CTNum old = CTNumberingImpl.this.getNumArray(i);
                    CTNumberingImpl.this.removeNum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumberingImpl.this.sizeOfNumArray();
                }
            }
            return new NumList();
        }
    }
    
    @Override
    public CTNum[] getNumArray() {
        return this.getXmlObjectArray(CTNumberingImpl.NUM$4, new CTNum[0]);
    }
    
    @Override
    public CTNum getNumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNum target = null;
            target = (CTNum)this.get_store().find_element_user(CTNumberingImpl.NUM$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNumArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumberingImpl.NUM$4);
        }
    }
    
    @Override
    public void setNumArray(final CTNum[] numArray) {
        this.check_orphaned();
        this.arraySetterHelper(numArray, CTNumberingImpl.NUM$4);
    }
    
    @Override
    public void setNumArray(final int i, final CTNum num) {
        this.generatedSetterHelperImpl(num, CTNumberingImpl.NUM$4, i, (short)2);
    }
    
    @Override
    public CTNum insertNewNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNum target = null;
            target = (CTNum)this.get_store().insert_element_user(CTNumberingImpl.NUM$4, i);
            return target;
        }
    }
    
    @Override
    public CTNum addNewNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNum target = null;
            target = (CTNum)this.get_store().add_element_user(CTNumberingImpl.NUM$4);
            return target;
        }
    }
    
    @Override
    public void removeNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumberingImpl.NUM$4, i);
        }
    }
    
    @Override
    public CTDecimalNumber getNumIdMacAtCleanup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTNumberingImpl.NUMIDMACATCLEANUP$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumIdMacAtCleanup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumberingImpl.NUMIDMACATCLEANUP$6) != 0;
        }
    }
    
    @Override
    public void setNumIdMacAtCleanup(final CTDecimalNumber numIdMacAtCleanup) {
        this.generatedSetterHelperImpl(numIdMacAtCleanup, CTNumberingImpl.NUMIDMACATCLEANUP$6, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewNumIdMacAtCleanup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTNumberingImpl.NUMIDMACATCLEANUP$6);
            return target;
        }
    }
    
    @Override
    public void unsetNumIdMacAtCleanup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumberingImpl.NUMIDMACATCLEANUP$6, 0);
        }
    }
    
    static {
        NUMPICBULLET$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numPicBullet");
        ABSTRACTNUM$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "abstractNum");
        NUM$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "num");
        NUMIDMACATCLEANUP$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numIdMacAtCleanup");
    }
}
