// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumVal;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumDataImpl extends XmlComplexContentImpl implements CTNumData
{
    private static final long serialVersionUID = 1L;
    private static final QName FORMATCODE$0;
    private static final QName PTCOUNT$2;
    private static final QName PT$4;
    private static final QName EXTLST$6;
    
    public CTNumDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTNumDataImpl.FORMATCODE$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTNumDataImpl.FORMATCODE$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumDataImpl.FORMATCODE$0) != 0;
        }
    }
    
    @Override
    public void setFormatCode(final String formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTNumDataImpl.FORMATCODE$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTNumDataImpl.FORMATCODE$0);
            }
            target.setStringValue(formatCode);
        }
    }
    
    @Override
    public void xsetFormatCode(final STXstring formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTNumDataImpl.FORMATCODE$0, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTNumDataImpl.FORMATCODE$0);
            }
            target.set(formatCode);
        }
    }
    
    @Override
    public void unsetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataImpl.FORMATCODE$0, 0);
        }
    }
    
    @Override
    public CTUnsignedInt getPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTNumDataImpl.PTCOUNT$2, 0);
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
            return this.get_store().count_elements(CTNumDataImpl.PTCOUNT$2) != 0;
        }
    }
    
    @Override
    public void setPtCount(final CTUnsignedInt ptCount) {
        this.generatedSetterHelperImpl(ptCount, CTNumDataImpl.PTCOUNT$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTNumDataImpl.PTCOUNT$2);
            return target;
        }
    }
    
    @Override
    public void unsetPtCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataImpl.PTCOUNT$2, 0);
        }
    }
    
    @Override
    public List<CTNumVal> getPtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PtList extends AbstractList<CTNumVal>
            {
                @Override
                public CTNumVal get(final int i) {
                    return CTNumDataImpl.this.getPtArray(i);
                }
                
                @Override
                public CTNumVal set(final int i, final CTNumVal o) {
                    final CTNumVal old = CTNumDataImpl.this.getPtArray(i);
                    CTNumDataImpl.this.setPtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNumVal o) {
                    CTNumDataImpl.this.insertNewPt(i).set(o);
                }
                
                @Override
                public CTNumVal remove(final int i) {
                    final CTNumVal old = CTNumDataImpl.this.getPtArray(i);
                    CTNumDataImpl.this.removePt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumDataImpl.this.sizeOfPtArray();
                }
            }
            return new PtList();
        }
    }
    
    @Override
    public CTNumVal[] getPtArray() {
        return this.getXmlObjectArray(CTNumDataImpl.PT$4, new CTNumVal[0]);
    }
    
    @Override
    public CTNumVal getPtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumVal target = null;
            target = (CTNumVal)this.get_store().find_element_user(CTNumDataImpl.PT$4, i);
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
            return this.get_store().count_elements(CTNumDataImpl.PT$4);
        }
    }
    
    @Override
    public void setPtArray(final CTNumVal[] ptArray) {
        this.check_orphaned();
        this.arraySetterHelper(ptArray, CTNumDataImpl.PT$4);
    }
    
    @Override
    public void setPtArray(final int i, final CTNumVal pt) {
        this.generatedSetterHelperImpl(pt, CTNumDataImpl.PT$4, i, (short)2);
    }
    
    @Override
    public CTNumVal insertNewPt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumVal target = null;
            target = (CTNumVal)this.get_store().insert_element_user(CTNumDataImpl.PT$4, i);
            return target;
        }
    }
    
    @Override
    public CTNumVal addNewPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumVal target = null;
            target = (CTNumVal)this.get_store().add_element_user(CTNumDataImpl.PT$4);
            return target;
        }
    }
    
    @Override
    public void removePt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataImpl.PT$4, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTNumDataImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTNumDataImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNumDataImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTNumDataImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataImpl.EXTLST$6, 0);
        }
    }
    
    static {
        FORMATCODE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "formatCode");
        PTCOUNT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ptCount");
        PT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pt");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
