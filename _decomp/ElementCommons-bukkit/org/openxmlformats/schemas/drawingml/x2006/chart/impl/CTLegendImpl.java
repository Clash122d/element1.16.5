// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayout;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegendEntry;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegendPos;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegend;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLegendImpl extends XmlComplexContentImpl implements CTLegend
{
    private static final long serialVersionUID = 1L;
    private static final QName LEGENDPOS$0;
    private static final QName LEGENDENTRY$2;
    private static final QName LAYOUT$4;
    private static final QName OVERLAY$6;
    private static final QName SPPR$8;
    private static final QName TXPR$10;
    private static final QName EXTLST$12;
    
    public CTLegendImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLegendPos getLegendPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegendPos target = null;
            target = (CTLegendPos)this.get_store().find_element_user(CTLegendImpl.LEGENDPOS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegendPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.LEGENDPOS$0) != 0;
        }
    }
    
    @Override
    public void setLegendPos(final CTLegendPos legendPos) {
        this.generatedSetterHelperImpl(legendPos, CTLegendImpl.LEGENDPOS$0, 0, (short)1);
    }
    
    @Override
    public CTLegendPos addNewLegendPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegendPos target = null;
            target = (CTLegendPos)this.get_store().add_element_user(CTLegendImpl.LEGENDPOS$0);
            return target;
        }
    }
    
    @Override
    public void unsetLegendPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.LEGENDPOS$0, 0);
        }
    }
    
    @Override
    public List<CTLegendEntry> getLegendEntryList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LegendEntryList extends AbstractList<CTLegendEntry>
            {
                @Override
                public CTLegendEntry get(final int i) {
                    return CTLegendImpl.this.getLegendEntryArray(i);
                }
                
                @Override
                public CTLegendEntry set(final int i, final CTLegendEntry o) {
                    final CTLegendEntry old = CTLegendImpl.this.getLegendEntryArray(i);
                    CTLegendImpl.this.setLegendEntryArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLegendEntry o) {
                    CTLegendImpl.this.insertNewLegendEntry(i).set(o);
                }
                
                @Override
                public CTLegendEntry remove(final int i) {
                    final CTLegendEntry old = CTLegendImpl.this.getLegendEntryArray(i);
                    CTLegendImpl.this.removeLegendEntry(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTLegendImpl.this.sizeOfLegendEntryArray();
                }
            }
            return new LegendEntryList();
        }
    }
    
    @Override
    public CTLegendEntry[] getLegendEntryArray() {
        return this.getXmlObjectArray(CTLegendImpl.LEGENDENTRY$2, new CTLegendEntry[0]);
    }
    
    @Override
    public CTLegendEntry getLegendEntryArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegendEntry target = null;
            target = (CTLegendEntry)this.get_store().find_element_user(CTLegendImpl.LEGENDENTRY$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLegendEntryArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.LEGENDENTRY$2);
        }
    }
    
    @Override
    public void setLegendEntryArray(final CTLegendEntry[] legendEntryArray) {
        this.check_orphaned();
        this.arraySetterHelper(legendEntryArray, CTLegendImpl.LEGENDENTRY$2);
    }
    
    @Override
    public void setLegendEntryArray(final int i, final CTLegendEntry legendEntry) {
        this.generatedSetterHelperImpl(legendEntry, CTLegendImpl.LEGENDENTRY$2, i, (short)2);
    }
    
    @Override
    public CTLegendEntry insertNewLegendEntry(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegendEntry target = null;
            target = (CTLegendEntry)this.get_store().insert_element_user(CTLegendImpl.LEGENDENTRY$2, i);
            return target;
        }
    }
    
    @Override
    public CTLegendEntry addNewLegendEntry() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLegendEntry target = null;
            target = (CTLegendEntry)this.get_store().add_element_user(CTLegendImpl.LEGENDENTRY$2);
            return target;
        }
    }
    
    @Override
    public void removeLegendEntry(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.LEGENDENTRY$2, i);
        }
    }
    
    @Override
    public CTLayout getLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().find_element_user(CTLegendImpl.LAYOUT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.LAYOUT$4) != 0;
        }
    }
    
    @Override
    public void setLayout(final CTLayout layout) {
        this.generatedSetterHelperImpl(layout, CTLegendImpl.LAYOUT$4, 0, (short)1);
    }
    
    @Override
    public CTLayout addNewLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().add_element_user(CTLegendImpl.LAYOUT$4);
            return target;
        }
    }
    
    @Override
    public void unsetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.LAYOUT$4, 0);
        }
    }
    
    @Override
    public CTBoolean getOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLegendImpl.OVERLAY$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.OVERLAY$6) != 0;
        }
    }
    
    @Override
    public void setOverlay(final CTBoolean overlay) {
        this.generatedSetterHelperImpl(overlay, CTLegendImpl.OVERLAY$6, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLegendImpl.OVERLAY$6);
            return target;
        }
    }
    
    @Override
    public void unsetOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.OVERLAY$6, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTLegendImpl.SPPR$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.SPPR$8) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTLegendImpl.SPPR$8, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTLegendImpl.SPPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.SPPR$8, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTLegendImpl.TXPR$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendImpl.TXPR$10) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTLegendImpl.TXPR$10, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTLegendImpl.TXPR$10);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.TXPR$10, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTLegendImpl.EXTLST$12, 0);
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
            return this.get_store().count_elements(CTLegendImpl.EXTLST$12) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLegendImpl.EXTLST$12, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTLegendImpl.EXTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendImpl.EXTLST$12, 0);
        }
    }
    
    static {
        LEGENDPOS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "legendPos");
        LEGENDENTRY$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "legendEntry");
        LAYOUT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "layout");
        OVERLAY$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "overlay");
        SPPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        TXPR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        EXTLST$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
