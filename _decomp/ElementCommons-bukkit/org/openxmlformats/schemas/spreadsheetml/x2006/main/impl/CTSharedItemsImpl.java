// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDateTime;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTString;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTError;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumber;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMissing;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSharedItems;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSharedItemsImpl extends XmlComplexContentImpl implements CTSharedItems
{
    private static final long serialVersionUID = 1L;
    private static final QName M$0;
    private static final QName N$2;
    private static final QName B$4;
    private static final QName E$6;
    private static final QName S$8;
    private static final QName D$10;
    private static final QName CONTAINSSEMIMIXEDTYPES$12;
    private static final QName CONTAINSNONDATE$14;
    private static final QName CONTAINSDATE$16;
    private static final QName CONTAINSSTRING$18;
    private static final QName CONTAINSBLANK$20;
    private static final QName CONTAINSMIXEDTYPES$22;
    private static final QName CONTAINSNUMBER$24;
    private static final QName CONTAINSINTEGER$26;
    private static final QName MINVALUE$28;
    private static final QName MAXVALUE$30;
    private static final QName MINDATE$32;
    private static final QName MAXDATE$34;
    private static final QName COUNT$36;
    private static final QName LONGTEXT$38;
    
    public CTSharedItemsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTMissing> getMList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MList extends AbstractList<CTMissing>
            {
                @Override
                public CTMissing get(final int i) {
                    return CTSharedItemsImpl.this.getMArray(i);
                }
                
                @Override
                public CTMissing set(final int i, final CTMissing o) {
                    final CTMissing old = CTSharedItemsImpl.this.getMArray(i);
                    CTSharedItemsImpl.this.setMArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMissing o) {
                    CTSharedItemsImpl.this.insertNewM(i).set((XmlObject)o);
                }
                
                @Override
                public CTMissing remove(final int i) {
                    final CTMissing old = CTSharedItemsImpl.this.getMArray(i);
                    CTSharedItemsImpl.this.removeM(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfMArray();
                }
            }
            return new MList();
        }
    }
    
    @Override
    public CTMissing[] getMArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.M$0, new CTMissing[0]);
    }
    
    @Override
    public CTMissing getMArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMissing target = null;
            target = (CTMissing)this.get_store().find_element_user(CTSharedItemsImpl.M$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.M$0);
        }
    }
    
    @Override
    public void setMArray(final CTMissing[] mArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])mArray, CTSharedItemsImpl.M$0);
    }
    
    @Override
    public void setMArray(final int i, final CTMissing m) {
        this.generatedSetterHelperImpl((XmlObject)m, CTSharedItemsImpl.M$0, i, (short)2);
    }
    
    @Override
    public CTMissing insertNewM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMissing target = null;
            target = (CTMissing)this.get_store().insert_element_user(CTSharedItemsImpl.M$0, i);
            return target;
        }
    }
    
    @Override
    public CTMissing addNewM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMissing target = null;
            target = (CTMissing)this.get_store().add_element_user(CTSharedItemsImpl.M$0);
            return target;
        }
    }
    
    @Override
    public void removeM(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.M$0, i);
        }
    }
    
    @Override
    public List<CTNumber> getNList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NList extends AbstractList<CTNumber>
            {
                @Override
                public CTNumber get(final int i) {
                    return CTSharedItemsImpl.this.getNArray(i);
                }
                
                @Override
                public CTNumber set(final int i, final CTNumber o) {
                    final CTNumber old = CTSharedItemsImpl.this.getNArray(i);
                    CTSharedItemsImpl.this.setNArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNumber o) {
                    CTSharedItemsImpl.this.insertNewN(i).set((XmlObject)o);
                }
                
                @Override
                public CTNumber remove(final int i) {
                    final CTNumber old = CTSharedItemsImpl.this.getNArray(i);
                    CTSharedItemsImpl.this.removeN(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfNArray();
                }
            }
            return new NList();
        }
    }
    
    @Override
    public CTNumber[] getNArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.N$2, new CTNumber[0]);
    }
    
    @Override
    public CTNumber getNArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumber target = null;
            target = (CTNumber)this.get_store().find_element_user(CTSharedItemsImpl.N$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.N$2);
        }
    }
    
    @Override
    public void setNArray(final CTNumber[] nArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])nArray, CTSharedItemsImpl.N$2);
    }
    
    @Override
    public void setNArray(final int i, final CTNumber n) {
        this.generatedSetterHelperImpl((XmlObject)n, CTSharedItemsImpl.N$2, i, (short)2);
    }
    
    @Override
    public CTNumber insertNewN(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumber target = null;
            target = (CTNumber)this.get_store().insert_element_user(CTSharedItemsImpl.N$2, i);
            return target;
        }
    }
    
    @Override
    public CTNumber addNewN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumber target = null;
            target = (CTNumber)this.get_store().add_element_user(CTSharedItemsImpl.N$2);
            return target;
        }
    }
    
    @Override
    public void removeN(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.N$2, i);
        }
    }
    
    @Override
    public List<CTBoolean> getBList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BList extends AbstractList<CTBoolean>
            {
                @Override
                public CTBoolean get(final int i) {
                    return CTSharedItemsImpl.this.getBArray(i);
                }
                
                @Override
                public CTBoolean set(final int i, final CTBoolean o) {
                    final CTBoolean old = CTSharedItemsImpl.this.getBArray(i);
                    CTSharedItemsImpl.this.setBArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBoolean o) {
                    CTSharedItemsImpl.this.insertNewB(i).set((XmlObject)o);
                }
                
                @Override
                public CTBoolean remove(final int i) {
                    final CTBoolean old = CTSharedItemsImpl.this.getBArray(i);
                    CTSharedItemsImpl.this.removeB(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }
    
    @Override
    public CTBoolean[] getBArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.B$4, new CTBoolean[0]);
    }
    
    @Override
    public CTBoolean getBArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTSharedItemsImpl.B$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.B$4);
        }
    }
    
    @Override
    public void setBArray(final CTBoolean[] bArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])bArray, CTSharedItemsImpl.B$4);
    }
    
    @Override
    public void setBArray(final int i, final CTBoolean b) {
        this.generatedSetterHelperImpl((XmlObject)b, CTSharedItemsImpl.B$4, i, (short)2);
    }
    
    @Override
    public CTBoolean insertNewB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().insert_element_user(CTSharedItemsImpl.B$4, i);
            return target;
        }
    }
    
    @Override
    public CTBoolean addNewB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTSharedItemsImpl.B$4);
            return target;
        }
    }
    
    @Override
    public void removeB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.B$4, i);
        }
    }
    
    @Override
    public List<CTError> getEList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EList extends AbstractList<CTError>
            {
                @Override
                public CTError get(final int i) {
                    return CTSharedItemsImpl.this.getEArray(i);
                }
                
                @Override
                public CTError set(final int i, final CTError o) {
                    final CTError old = CTSharedItemsImpl.this.getEArray(i);
                    CTSharedItemsImpl.this.setEArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTError o) {
                    CTSharedItemsImpl.this.insertNewE(i).set((XmlObject)o);
                }
                
                @Override
                public CTError remove(final int i) {
                    final CTError old = CTSharedItemsImpl.this.getEArray(i);
                    CTSharedItemsImpl.this.removeE(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfEArray();
                }
            }
            return new EList();
        }
    }
    
    @Override
    public CTError[] getEArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.E$6, new CTError[0]);
    }
    
    @Override
    public CTError getEArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTError target = null;
            target = (CTError)this.get_store().find_element_user(CTSharedItemsImpl.E$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.E$6);
        }
    }
    
    @Override
    public void setEArray(final CTError[] eArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])eArray, CTSharedItemsImpl.E$6);
    }
    
    @Override
    public void setEArray(final int i, final CTError e) {
        this.generatedSetterHelperImpl((XmlObject)e, CTSharedItemsImpl.E$6, i, (short)2);
    }
    
    @Override
    public CTError insertNewE(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTError target = null;
            target = (CTError)this.get_store().insert_element_user(CTSharedItemsImpl.E$6, i);
            return target;
        }
    }
    
    @Override
    public CTError addNewE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTError target = null;
            target = (CTError)this.get_store().add_element_user(CTSharedItemsImpl.E$6);
            return target;
        }
    }
    
    @Override
    public void removeE(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.E$6, i);
        }
    }
    
    @Override
    public List<CTString> getSList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SList extends AbstractList<CTString>
            {
                @Override
                public CTString get(final int i) {
                    return CTSharedItemsImpl.this.getSArray(i);
                }
                
                @Override
                public CTString set(final int i, final CTString o) {
                    final CTString old = CTSharedItemsImpl.this.getSArray(i);
                    CTSharedItemsImpl.this.setSArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTString o) {
                    CTSharedItemsImpl.this.insertNewS(i).set((XmlObject)o);
                }
                
                @Override
                public CTString remove(final int i) {
                    final CTString old = CTSharedItemsImpl.this.getSArray(i);
                    CTSharedItemsImpl.this.removeS(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfSArray();
                }
            }
            return new SList();
        }
    }
    
    @Override
    public CTString[] getSArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.S$8, new CTString[0]);
    }
    
    @Override
    public CTString getSArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSharedItemsImpl.S$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.S$8);
        }
    }
    
    @Override
    public void setSArray(final CTString[] sArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])sArray, CTSharedItemsImpl.S$8);
    }
    
    @Override
    public void setSArray(final int i, final CTString s) {
        this.generatedSetterHelperImpl((XmlObject)s, CTSharedItemsImpl.S$8, i, (short)2);
    }
    
    @Override
    public CTString insertNewS(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().insert_element_user(CTSharedItemsImpl.S$8, i);
            return target;
        }
    }
    
    @Override
    public CTString addNewS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSharedItemsImpl.S$8);
            return target;
        }
    }
    
    @Override
    public void removeS(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.S$8, i);
        }
    }
    
    @Override
    public List<CTDateTime> getDList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DList extends AbstractList<CTDateTime>
            {
                @Override
                public CTDateTime get(final int i) {
                    return CTSharedItemsImpl.this.getDArray(i);
                }
                
                @Override
                public CTDateTime set(final int i, final CTDateTime o) {
                    final CTDateTime old = CTSharedItemsImpl.this.getDArray(i);
                    CTSharedItemsImpl.this.setDArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDateTime o) {
                    CTSharedItemsImpl.this.insertNewD(i).set((XmlObject)o);
                }
                
                @Override
                public CTDateTime remove(final int i) {
                    final CTDateTime old = CTSharedItemsImpl.this.getDArray(i);
                    CTSharedItemsImpl.this.removeD(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSharedItemsImpl.this.sizeOfDArray();
                }
            }
            return new DList();
        }
    }
    
    @Override
    public CTDateTime[] getDArray() {
        return this.getXmlObjectArray(CTSharedItemsImpl.D$10, new CTDateTime[0]);
    }
    
    @Override
    public CTDateTime getDArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateTime target = null;
            target = (CTDateTime)this.get_store().find_element_user(CTSharedItemsImpl.D$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSharedItemsImpl.D$10);
        }
    }
    
    @Override
    public void setDArray(final CTDateTime[] dArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])dArray, CTSharedItemsImpl.D$10);
    }
    
    @Override
    public void setDArray(final int i, final CTDateTime d) {
        this.generatedSetterHelperImpl((XmlObject)d, CTSharedItemsImpl.D$10, i, (short)2);
    }
    
    @Override
    public CTDateTime insertNewD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateTime target = null;
            target = (CTDateTime)this.get_store().insert_element_user(CTSharedItemsImpl.D$10, i);
            return target;
        }
    }
    
    @Override
    public CTDateTime addNewD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDateTime target = null;
            target = (CTDateTime)this.get_store().add_element_user(CTSharedItemsImpl.D$10);
            return target;
        }
    }
    
    @Override
    public void removeD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSharedItemsImpl.D$10, i);
        }
    }
    
    @Override
    public boolean getContainsSemiMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsSemiMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsSemiMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12) != null;
        }
    }
    
    @Override
    public void setContainsSemiMixedTypes(final boolean containsSemiMixedTypes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            }
            target.setBooleanValue(containsSemiMixedTypes);
        }
    }
    
    @Override
    public void xsetContainsSemiMixedTypes(final XmlBoolean containsSemiMixedTypes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
            }
            target.set(containsSemiMixedTypes);
        }
    }
    
    @Override
    public void unsetContainsSemiMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSSEMIMIXEDTYPES$12);
        }
    }
    
    @Override
    public boolean getContainsNonDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSNONDATE$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsNonDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSNONDATE$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsNonDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14) != null;
        }
    }
    
    @Override
    public void setContainsNonDate(final boolean containsNonDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            }
            target.setBooleanValue(containsNonDate);
        }
    }
    
    @Override
    public void xsetContainsNonDate(final XmlBoolean containsNonDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSNONDATE$14);
            }
            target.set(containsNonDate);
        }
    }
    
    @Override
    public void unsetContainsNonDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSNONDATE$14);
        }
    }
    
    @Override
    public boolean getContainsDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSDATE$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSDATE$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16) != null;
        }
    }
    
    @Override
    public void setContainsDate(final boolean containsDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            }
            target.setBooleanValue(containsDate);
        }
    }
    
    @Override
    public void xsetContainsDate(final XmlBoolean containsDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSDATE$16);
            }
            target.set(containsDate);
        }
    }
    
    @Override
    public void unsetContainsDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSDATE$16);
        }
    }
    
    @Override
    public boolean getContainsString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSSTRING$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSSTRING$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18) != null;
        }
    }
    
    @Override
    public void setContainsString(final boolean containsString) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            }
            target.setBooleanValue(containsString);
        }
    }
    
    @Override
    public void xsetContainsString(final XmlBoolean containsString) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSSTRING$18);
            }
            target.set(containsString);
        }
    }
    
    @Override
    public void unsetContainsString() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSSTRING$18);
        }
    }
    
    @Override
    public boolean getContainsBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSBLANK$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSBLANK$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20) != null;
        }
    }
    
    @Override
    public void setContainsBlank(final boolean containsBlank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            }
            target.setBooleanValue(containsBlank);
        }
    }
    
    @Override
    public void xsetContainsBlank(final XmlBoolean containsBlank) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSBLANK$20);
            }
            target.set(containsBlank);
        }
    }
    
    @Override
    public void unsetContainsBlank() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSBLANK$20);
        }
    }
    
    @Override
    public boolean getContainsMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22) != null;
        }
    }
    
    @Override
    public void setContainsMixedTypes(final boolean containsMixedTypes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            }
            target.setBooleanValue(containsMixedTypes);
        }
    }
    
    @Override
    public void xsetContainsMixedTypes(final XmlBoolean containsMixedTypes) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
            }
            target.set(containsMixedTypes);
        }
    }
    
    @Override
    public void unsetContainsMixedTypes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSMIXEDTYPES$22);
        }
    }
    
    @Override
    public boolean getContainsNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSNUMBER$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSNUMBER$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24) != null;
        }
    }
    
    @Override
    public void setContainsNumber(final boolean containsNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            }
            target.setBooleanValue(containsNumber);
        }
    }
    
    @Override
    public void xsetContainsNumber(final XmlBoolean containsNumber) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSNUMBER$24);
            }
            target.set(containsNumber);
        }
    }
    
    @Override
    public void unsetContainsNumber() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSNUMBER$24);
        }
    }
    
    @Override
    public boolean getContainsInteger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSINTEGER$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetContainsInteger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.CONTAINSINTEGER$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContainsInteger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26) != null;
        }
    }
    
    @Override
    public void setContainsInteger(final boolean containsInteger) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            }
            target.setBooleanValue(containsInteger);
        }
    }
    
    @Override
    public void xsetContainsInteger(final XmlBoolean containsInteger) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.CONTAINSINTEGER$26);
            }
            target.set(containsInteger);
        }
    }
    
    @Override
    public void unsetContainsInteger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.CONTAINSINTEGER$26);
        }
    }
    
    @Override
    public double getMinValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetMinValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.MINVALUE$28) != null;
        }
    }
    
    @Override
    public void setMinValue(final double minValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            }
            target.setDoubleValue(minValue);
        }
    }
    
    @Override
    public void xsetMinValue(final XmlDouble minValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTSharedItemsImpl.MINVALUE$28);
            }
            target.set(minValue);
        }
    }
    
    @Override
    public void unsetMinValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.MINVALUE$28);
        }
    }
    
    @Override
    public double getMaxValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetMaxValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.MAXVALUE$30) != null;
        }
    }
    
    @Override
    public void setMaxValue(final double maxValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            }
            target.setDoubleValue(maxValue);
        }
    }
    
    @Override
    public void xsetMaxValue(final XmlDouble maxValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTSharedItemsImpl.MAXVALUE$30);
            }
            target.set(maxValue);
        }
    }
    
    @Override
    public void unsetMaxValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.MAXVALUE$30);
        }
    }
    
    @Override
    public Calendar getMinDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MINDATE$32);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetMinDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTSharedItemsImpl.MINDATE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.MINDATE$32) != null;
        }
    }
    
    @Override
    public void setMinDate(final Calendar minDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MINDATE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.MINDATE$32);
            }
            target.setCalendarValue(minDate);
        }
    }
    
    @Override
    public void xsetMinDate(final XmlDateTime minDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTSharedItemsImpl.MINDATE$32);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_attribute_user(CTSharedItemsImpl.MINDATE$32);
            }
            target.set(minDate);
        }
    }
    
    @Override
    public void unsetMinDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.MINDATE$32);
        }
    }
    
    @Override
    public Calendar getMaxDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetMaxDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.MAXDATE$34) != null;
        }
    }
    
    @Override
    public void setMaxDate(final Calendar maxDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            }
            target.setCalendarValue(maxDate);
        }
    }
    
    @Override
    public void xsetMaxDate(final XmlDateTime maxDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_attribute_user(CTSharedItemsImpl.MAXDATE$34);
            }
            target.set(maxDate);
        }
    }
    
    @Override
    public void unsetMaxDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.MAXDATE$34);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.COUNT$36);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSharedItemsImpl.COUNT$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.COUNT$36) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.COUNT$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.COUNT$36);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSharedItemsImpl.COUNT$36);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSharedItemsImpl.COUNT$36);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.COUNT$36);
        }
    }
    
    @Override
    public boolean getLongText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSharedItemsImpl.LONGTEXT$38);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetLongText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSharedItemsImpl.LONGTEXT$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLongText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSharedItemsImpl.LONGTEXT$38) != null;
        }
    }
    
    @Override
    public void setLongText(final boolean longText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            }
            target.setBooleanValue(longText);
        }
    }
    
    @Override
    public void xsetLongText(final XmlBoolean longText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSharedItemsImpl.LONGTEXT$38);
            }
            target.set(longText);
        }
    }
    
    @Override
    public void unsetLongText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSharedItemsImpl.LONGTEXT$38);
        }
    }
    
    static {
        M$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "m");
        N$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "n");
        B$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "b");
        E$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "e");
        S$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "s");
        D$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "d");
        CONTAINSSEMIMIXEDTYPES$12 = new QName("", "containsSemiMixedTypes");
        CONTAINSNONDATE$14 = new QName("", "containsNonDate");
        CONTAINSDATE$16 = new QName("", "containsDate");
        CONTAINSSTRING$18 = new QName("", "containsString");
        CONTAINSBLANK$20 = new QName("", "containsBlank");
        CONTAINSMIXEDTYPES$22 = new QName("", "containsMixedTypes");
        CONTAINSNUMBER$24 = new QName("", "containsNumber");
        CONTAINSINTEGER$26 = new QName("", "containsInteger");
        MINVALUE$28 = new QName("", "minValue");
        MAXVALUE$30 = new QName("", "maxValue");
        MINDATE$32 = new QName("", "minDate");
        MAXDATE$34 = new QName("", "maxDate");
        COUNT$36 = new QName("", "count");
        LONGTEXT$38 = new QName("", "longText");
    }
}
