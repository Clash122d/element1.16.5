// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrVal;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStrDataImpl extends XmlComplexContentImpl implements CTStrData
{
    private static final long serialVersionUID = 1L;
    private static final QName PTCOUNT$0;
    private static final QName PT$2;
    private static final QName EXTLST$4;
    
    public CTStrDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTStrDataImpl.PTCOUNT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrDataImpl.PTCOUNT$0) != 0;
        }
    }
    
    @Override
    public void setPtCount(final CTUnsignedInt ptCount) {
        this.generatedSetterHelperImpl(ptCount, CTStrDataImpl.PTCOUNT$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTStrDataImpl.PTCOUNT$0);
            return target;
        }
    }
    
    @Override
    public void unsetPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrDataImpl.PTCOUNT$0, 0);
        }
    }
    
    @Override
    public List<CTStrVal> getPtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PtList extends AbstractList<CTStrVal>
            {
                @Override
                public CTStrVal get(final int i) {
                    return CTStrDataImpl.this.getPtArray(i);
                }
                
                @Override
                public CTStrVal set(final int i, final CTStrVal o) {
                    final CTStrVal old = CTStrDataImpl.this.getPtArray(i);
                    CTStrDataImpl.this.setPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStrVal o) {
                    CTStrDataImpl.this.insertNewPt(i).set(o);
                }
                
                @Override
                public CTStrVal remove(final int i) {
                    final CTStrVal old = CTStrDataImpl.this.getPtArray(i);
                    CTStrDataImpl.this.removePt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTStrDataImpl.this.sizeOfPtArray();
                }
            }
            return new PtList();
        }
    }
    
    @Override
    public CTStrVal[] getPtArray() {
        return this.getXmlObjectArray(CTStrDataImpl.PT$2, new CTStrVal[0]);
    }
    
    @Override
    public CTStrVal getPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrVal target = null;
            target = (CTStrVal)this.get_store().find_element_user(CTStrDataImpl.PT$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrDataImpl.PT$2);
        }
    }
    
    @Override
    public void setPtArray(final CTStrVal[] ptArray) {
        this.check_orphaned();
        this.arraySetterHelper(ptArray, CTStrDataImpl.PT$2);
    }
    
    @Override
    public void setPtArray(final int i, final CTStrVal pt) {
        this.generatedSetterHelperImpl(pt, CTStrDataImpl.PT$2, i, (short)2);
    }
    
    @Override
    public CTStrVal insertNewPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrVal target = null;
            target = (CTStrVal)this.get_store().insert_element_user(CTStrDataImpl.PT$2, i);
            return target;
        }
    }
    
    @Override
    public CTStrVal addNewPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrVal target = null;
            target = (CTStrVal)this.get_store().add_element_user(CTStrDataImpl.PT$2);
            return target;
        }
    }
    
    @Override
    public void removePt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrDataImpl.PT$2, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTStrDataImpl.EXTLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrDataImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTStrDataImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTStrDataImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrDataImpl.EXTLST$4, 0);
        }
    }
    
    static {
        PTCOUNT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ptCount");
        PT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pt");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
