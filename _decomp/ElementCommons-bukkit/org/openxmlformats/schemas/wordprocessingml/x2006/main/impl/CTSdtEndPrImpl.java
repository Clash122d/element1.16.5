// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtEndPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtEndPrImpl extends XmlComplexContentImpl implements CTSdtEndPr
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    
    public CTSdtEndPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTRPr> getRPrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RPrList extends AbstractList<CTRPr>
            {
                @Override
                public CTRPr get(final int i) {
                    return CTSdtEndPrImpl.this.getRPrArray(i);
                }
                
                @Override
                public CTRPr set(final int i, final CTRPr o) {
                    final CTRPr old = CTSdtEndPrImpl.this.getRPrArray(i);
                    CTSdtEndPrImpl.this.setRPrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRPr o) {
                    CTSdtEndPrImpl.this.insertNewRPr(i).set(o);
                }
                
                @Override
                public CTRPr remove(final int i) {
                    final CTRPr old = CTSdtEndPrImpl.this.getRPrArray(i);
                    CTSdtEndPrImpl.this.removeRPr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSdtEndPrImpl.this.sizeOfRPrArray();
                }
            }
            return new RPrList();
        }
    }
    
    @Override
    public CTRPr[] getRPrArray() {
        return this.getXmlObjectArray(CTSdtEndPrImpl.RPR$0, new CTRPr[0]);
    }
    
    @Override
    public CTRPr getRPrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().find_element_user(CTSdtEndPrImpl.RPR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRPrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtEndPrImpl.RPR$0);
        }
    }
    
    @Override
    public void setRPrArray(final CTRPr[] rPrArray) {
        this.check_orphaned();
        this.arraySetterHelper(rPrArray, CTSdtEndPrImpl.RPR$0);
    }
    
    @Override
    public void setRPrArray(final int i, final CTRPr rPr) {
        this.generatedSetterHelperImpl(rPr, CTSdtEndPrImpl.RPR$0, i, (short)2);
    }
    
    @Override
    public CTRPr insertNewRPr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().insert_element_user(CTSdtEndPrImpl.RPR$0, i);
            return target;
        }
    }
    
    @Override
    public CTRPr addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().add_element_user(CTSdtEndPrImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void removeRPr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtEndPrImpl.RPR$0, i);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
    }
}
