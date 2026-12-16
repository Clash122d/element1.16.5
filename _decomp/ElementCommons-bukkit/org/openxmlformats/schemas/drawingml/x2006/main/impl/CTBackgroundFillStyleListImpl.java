// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBackgroundFillStyleList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBackgroundFillStyleListImpl extends XmlComplexContentImpl implements CTBackgroundFillStyleList
{
    private static final long serialVersionUID = 1L;
    private static final QName NOFILL$0;
    private static final QName SOLIDFILL$2;
    private static final QName GRADFILL$4;
    private static final QName BLIPFILL$6;
    private static final QName PATTFILL$8;
    private static final QName GRPFILL$10;
    
    public CTBackgroundFillStyleListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTNoFillProperties> getNoFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoFillList extends AbstractList<CTNoFillProperties>
            {
                @Override
                public CTNoFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getNoFillArray(i);
                }
                
                @Override
                public CTNoFillProperties set(final int i, final CTNoFillProperties o) {
                    final CTNoFillProperties old = CTBackgroundFillStyleListImpl.this.getNoFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setNoFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNoFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewNoFill(i).set(o);
                }
                
                @Override
                public CTNoFillProperties remove(final int i) {
                    final CTNoFillProperties old = CTBackgroundFillStyleListImpl.this.getNoFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removeNoFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfNoFillArray();
                }
            }
            return new NoFillList();
        }
    }
    
    @Override
    public CTNoFillProperties[] getNoFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.NOFILL$0, new CTNoFillProperties[0]);
    }
    
    @Override
    public CTNoFillProperties getNoFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.NOFILL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNoFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.NOFILL$0);
        }
    }
    
    @Override
    public void setNoFillArray(final CTNoFillProperties[] noFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(noFillArray, CTBackgroundFillStyleListImpl.NOFILL$0);
    }
    
    @Override
    public void setNoFillArray(final int i, final CTNoFillProperties noFill) {
        this.generatedSetterHelperImpl(noFill, CTBackgroundFillStyleListImpl.NOFILL$0, i, (short)2);
    }
    
    @Override
    public CTNoFillProperties insertNewNoFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.NOFILL$0, i);
            return target;
        }
    }
    
    @Override
    public CTNoFillProperties addNewNoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNoFillProperties target = null;
            target = (CTNoFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.NOFILL$0);
            return target;
        }
    }
    
    @Override
    public void removeNoFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.NOFILL$0, i);
        }
    }
    
    @Override
    public List<CTSolidColorFillProperties> getSolidFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SolidFillList extends AbstractList<CTSolidColorFillProperties>
            {
                @Override
                public CTSolidColorFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getSolidFillArray(i);
                }
                
                @Override
                public CTSolidColorFillProperties set(final int i, final CTSolidColorFillProperties o) {
                    final CTSolidColorFillProperties old = CTBackgroundFillStyleListImpl.this.getSolidFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setSolidFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSolidColorFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewSolidFill(i).set(o);
                }
                
                @Override
                public CTSolidColorFillProperties remove(final int i) {
                    final CTSolidColorFillProperties old = CTBackgroundFillStyleListImpl.this.getSolidFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removeSolidFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfSolidFillArray();
                }
            }
            return new SolidFillList();
        }
    }
    
    @Override
    public CTSolidColorFillProperties[] getSolidFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.SOLIDFILL$2, new CTSolidColorFillProperties[0]);
    }
    
    @Override
    public CTSolidColorFillProperties getSolidFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.SOLIDFILL$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSolidFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.SOLIDFILL$2);
        }
    }
    
    @Override
    public void setSolidFillArray(final CTSolidColorFillProperties[] solidFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(solidFillArray, CTBackgroundFillStyleListImpl.SOLIDFILL$2);
    }
    
    @Override
    public void setSolidFillArray(final int i, final CTSolidColorFillProperties solidFill) {
        this.generatedSetterHelperImpl(solidFill, CTBackgroundFillStyleListImpl.SOLIDFILL$2, i, (short)2);
    }
    
    @Override
    public CTSolidColorFillProperties insertNewSolidFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.SOLIDFILL$2, i);
            return target;
        }
    }
    
    @Override
    public CTSolidColorFillProperties addNewSolidFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSolidColorFillProperties target = null;
            target = (CTSolidColorFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.SOLIDFILL$2);
            return target;
        }
    }
    
    @Override
    public void removeSolidFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.SOLIDFILL$2, i);
        }
    }
    
    @Override
    public List<CTGradientFillProperties> getGradFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GradFillList extends AbstractList<CTGradientFillProperties>
            {
                @Override
                public CTGradientFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getGradFillArray(i);
                }
                
                @Override
                public CTGradientFillProperties set(final int i, final CTGradientFillProperties o) {
                    final CTGradientFillProperties old = CTBackgroundFillStyleListImpl.this.getGradFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setGradFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGradientFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewGradFill(i).set(o);
                }
                
                @Override
                public CTGradientFillProperties remove(final int i) {
                    final CTGradientFillProperties old = CTBackgroundFillStyleListImpl.this.getGradFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removeGradFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfGradFillArray();
                }
            }
            return new GradFillList();
        }
    }
    
    @Override
    public CTGradientFillProperties[] getGradFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.GRADFILL$4, new CTGradientFillProperties[0]);
    }
    
    @Override
    public CTGradientFillProperties getGradFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.GRADFILL$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGradFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.GRADFILL$4);
        }
    }
    
    @Override
    public void setGradFillArray(final CTGradientFillProperties[] gradFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(gradFillArray, CTBackgroundFillStyleListImpl.GRADFILL$4);
    }
    
    @Override
    public void setGradFillArray(final int i, final CTGradientFillProperties gradFill) {
        this.generatedSetterHelperImpl(gradFill, CTBackgroundFillStyleListImpl.GRADFILL$4, i, (short)2);
    }
    
    @Override
    public CTGradientFillProperties insertNewGradFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.GRADFILL$4, i);
            return target;
        }
    }
    
    @Override
    public CTGradientFillProperties addNewGradFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientFillProperties target = null;
            target = (CTGradientFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.GRADFILL$4);
            return target;
        }
    }
    
    @Override
    public void removeGradFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.GRADFILL$4, i);
        }
    }
    
    @Override
    public List<CTBlipFillProperties> getBlipFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlipFillList extends AbstractList<CTBlipFillProperties>
            {
                @Override
                public CTBlipFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getBlipFillArray(i);
                }
                
                @Override
                public CTBlipFillProperties set(final int i, final CTBlipFillProperties o) {
                    final CTBlipFillProperties old = CTBackgroundFillStyleListImpl.this.getBlipFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setBlipFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBlipFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewBlipFill(i).set(o);
                }
                
                @Override
                public CTBlipFillProperties remove(final int i) {
                    final CTBlipFillProperties old = CTBackgroundFillStyleListImpl.this.getBlipFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removeBlipFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfBlipFillArray();
                }
            }
            return new BlipFillList();
        }
    }
    
    @Override
    public CTBlipFillProperties[] getBlipFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.BLIPFILL$6, new CTBlipFillProperties[0]);
    }
    
    @Override
    public CTBlipFillProperties getBlipFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.BLIPFILL$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlipFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.BLIPFILL$6);
        }
    }
    
    @Override
    public void setBlipFillArray(final CTBlipFillProperties[] blipFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(blipFillArray, CTBackgroundFillStyleListImpl.BLIPFILL$6);
    }
    
    @Override
    public void setBlipFillArray(final int i, final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTBackgroundFillStyleListImpl.BLIPFILL$6, i, (short)2);
    }
    
    @Override
    public CTBlipFillProperties insertNewBlipFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.BLIPFILL$6, i);
            return target;
        }
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.BLIPFILL$6);
            return target;
        }
    }
    
    @Override
    public void removeBlipFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.BLIPFILL$6, i);
        }
    }
    
    @Override
    public List<CTPatternFillProperties> getPattFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PattFillList extends AbstractList<CTPatternFillProperties>
            {
                @Override
                public CTPatternFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getPattFillArray(i);
                }
                
                @Override
                public CTPatternFillProperties set(final int i, final CTPatternFillProperties o) {
                    final CTPatternFillProperties old = CTBackgroundFillStyleListImpl.this.getPattFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setPattFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPatternFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewPattFill(i).set(o);
                }
                
                @Override
                public CTPatternFillProperties remove(final int i) {
                    final CTPatternFillProperties old = CTBackgroundFillStyleListImpl.this.getPattFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removePattFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfPattFillArray();
                }
            }
            return new PattFillList();
        }
    }
    
    @Override
    public CTPatternFillProperties[] getPattFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.PATTFILL$8, new CTPatternFillProperties[0]);
    }
    
    @Override
    public CTPatternFillProperties getPattFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.PATTFILL$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPattFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.PATTFILL$8);
        }
    }
    
    @Override
    public void setPattFillArray(final CTPatternFillProperties[] pattFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(pattFillArray, CTBackgroundFillStyleListImpl.PATTFILL$8);
    }
    
    @Override
    public void setPattFillArray(final int i, final CTPatternFillProperties pattFill) {
        this.generatedSetterHelperImpl(pattFill, CTBackgroundFillStyleListImpl.PATTFILL$8, i, (short)2);
    }
    
    @Override
    public CTPatternFillProperties insertNewPattFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.PATTFILL$8, i);
            return target;
        }
    }
    
    @Override
    public CTPatternFillProperties addNewPattFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPatternFillProperties target = null;
            target = (CTPatternFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.PATTFILL$8);
            return target;
        }
    }
    
    @Override
    public void removePattFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.PATTFILL$8, i);
        }
    }
    
    @Override
    public List<CTGroupFillProperties> getGrpFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GrpFillList extends AbstractList<CTGroupFillProperties>
            {
                @Override
                public CTGroupFillProperties get(final int i) {
                    return CTBackgroundFillStyleListImpl.this.getGrpFillArray(i);
                }
                
                @Override
                public CTGroupFillProperties set(final int i, final CTGroupFillProperties o) {
                    final CTGroupFillProperties old = CTBackgroundFillStyleListImpl.this.getGrpFillArray(i);
                    CTBackgroundFillStyleListImpl.this.setGrpFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGroupFillProperties o) {
                    CTBackgroundFillStyleListImpl.this.insertNewGrpFill(i).set(o);
                }
                
                @Override
                public CTGroupFillProperties remove(final int i) {
                    final CTGroupFillProperties old = CTBackgroundFillStyleListImpl.this.getGrpFillArray(i);
                    CTBackgroundFillStyleListImpl.this.removeGrpFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBackgroundFillStyleListImpl.this.sizeOfGrpFillArray();
                }
            }
            return new GrpFillList();
        }
    }
    
    @Override
    public CTGroupFillProperties[] getGrpFillArray() {
        return this.getXmlObjectArray(CTBackgroundFillStyleListImpl.GRPFILL$10, new CTGroupFillProperties[0]);
    }
    
    @Override
    public CTGroupFillProperties getGrpFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().find_element_user(CTBackgroundFillStyleListImpl.GRPFILL$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGrpFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBackgroundFillStyleListImpl.GRPFILL$10);
        }
    }
    
    @Override
    public void setGrpFillArray(final CTGroupFillProperties[] grpFillArray) {
        this.check_orphaned();
        this.arraySetterHelper(grpFillArray, CTBackgroundFillStyleListImpl.GRPFILL$10);
    }
    
    @Override
    public void setGrpFillArray(final int i, final CTGroupFillProperties grpFill) {
        this.generatedSetterHelperImpl(grpFill, CTBackgroundFillStyleListImpl.GRPFILL$10, i, (short)2);
    }
    
    @Override
    public CTGroupFillProperties insertNewGrpFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().insert_element_user(CTBackgroundFillStyleListImpl.GRPFILL$10, i);
            return target;
        }
    }
    
    @Override
    public CTGroupFillProperties addNewGrpFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupFillProperties target = null;
            target = (CTGroupFillProperties)this.get_store().add_element_user(CTBackgroundFillStyleListImpl.GRPFILL$10);
            return target;
        }
    }
    
    @Override
    public void removeGrpFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBackgroundFillStyleListImpl.GRPFILL$10, i);
        }
    }
    
    static {
        NOFILL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "noFill");
        SOLIDFILL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "solidFill");
        GRADFILL$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gradFill");
        BLIPFILL$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blipFill");
        PATTFILL$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pattFill");
        GRPFILL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grpFill");
    }
}
