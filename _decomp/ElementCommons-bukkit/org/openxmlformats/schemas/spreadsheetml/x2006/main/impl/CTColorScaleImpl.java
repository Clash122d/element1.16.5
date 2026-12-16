// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColorScale;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorScaleImpl extends XmlComplexContentImpl implements CTColorScale
{
    private static final long serialVersionUID = 1L;
    private static final QName CFVO$0;
    private static final QName COLOR$2;
    
    public CTColorScaleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCfvo> getCfvoList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CfvoList extends AbstractList<CTCfvo>
            {
                @Override
                public CTCfvo get(final int i) {
                    return CTColorScaleImpl.this.getCfvoArray(i);
                }
                
                @Override
                public CTCfvo set(final int i, final CTCfvo o) {
                    final CTCfvo old = CTColorScaleImpl.this.getCfvoArray(i);
                    CTColorScaleImpl.this.setCfvoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCfvo o) {
                    CTColorScaleImpl.this.insertNewCfvo(i).set(o);
                }
                
                @Override
                public CTCfvo remove(final int i) {
                    final CTCfvo old = CTColorScaleImpl.this.getCfvoArray(i);
                    CTColorScaleImpl.this.removeCfvo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTColorScaleImpl.this.sizeOfCfvoArray();
                }
            }
            return new CfvoList();
        }
    }
    
    @Override
    public CTCfvo[] getCfvoArray() {
        return this.getXmlObjectArray(CTColorScaleImpl.CFVO$0, new CTCfvo[0]);
    }
    
    @Override
    public CTCfvo getCfvoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().find_element_user(CTColorScaleImpl.CFVO$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCfvoArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorScaleImpl.CFVO$0);
        }
    }
    
    @Override
    public void setCfvoArray(final CTCfvo[] cfvoArray) {
        this.check_orphaned();
        this.arraySetterHelper(cfvoArray, CTColorScaleImpl.CFVO$0);
    }
    
    @Override
    public void setCfvoArray(final int i, final CTCfvo cfvo) {
        this.generatedSetterHelperImpl(cfvo, CTColorScaleImpl.CFVO$0, i, (short)2);
    }
    
    @Override
    public CTCfvo insertNewCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().insert_element_user(CTColorScaleImpl.CFVO$0, i);
            return target;
        }
    }
    
    @Override
    public CTCfvo addNewCfvo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfvo target = null;
            target = (CTCfvo)this.get_store().add_element_user(CTColorScaleImpl.CFVO$0);
            return target;
        }
    }
    
    @Override
    public void removeCfvo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorScaleImpl.CFVO$0, i);
        }
    }
    
    @Override
    public List<CTColor> getColorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColorList extends AbstractList<CTColor>
            {
                @Override
                public CTColor get(final int i) {
                    return CTColorScaleImpl.this.getColorArray(i);
                }
                
                @Override
                public CTColor set(final int i, final CTColor o) {
                    final CTColor old = CTColorScaleImpl.this.getColorArray(i);
                    CTColorScaleImpl.this.setColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColor o) {
                    CTColorScaleImpl.this.insertNewColor(i).set(o);
                }
                
                @Override
                public CTColor remove(final int i) {
                    final CTColor old = CTColorScaleImpl.this.getColorArray(i);
                    CTColorScaleImpl.this.removeColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTColorScaleImpl.this.sizeOfColorArray();
                }
            }
            return new ColorList();
        }
    }
    
    @Override
    public CTColor[] getColorArray() {
        return this.getXmlObjectArray(CTColorScaleImpl.COLOR$2, new CTColor[0]);
    }
    
    @Override
    public CTColor getColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTColorScaleImpl.COLOR$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorScaleImpl.COLOR$2);
        }
    }
    
    @Override
    public void setColorArray(final CTColor[] colorArray) {
        this.check_orphaned();
        this.arraySetterHelper(colorArray, CTColorScaleImpl.COLOR$2);
    }
    
    @Override
    public void setColorArray(final int i, final CTColor color) {
        this.generatedSetterHelperImpl(color, CTColorScaleImpl.COLOR$2, i, (short)2);
    }
    
    @Override
    public CTColor insertNewColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().insert_element_user(CTColorScaleImpl.COLOR$2, i);
            return target;
        }
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTColorScaleImpl.COLOR$2);
            return target;
        }
    }
    
    @Override
    public void removeColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorScaleImpl.COLOR$2, i);
        }
    }
    
    static {
        CFVO$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cfvo");
        COLOR$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "color");
    }
}
