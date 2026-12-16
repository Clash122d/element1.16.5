// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRgbColor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIndexedColors;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIndexedColorsImpl extends XmlComplexContentImpl implements CTIndexedColors
{
    private static final long serialVersionUID = 1L;
    private static final QName RGBCOLOR$0;
    
    public CTIndexedColorsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTRgbColor> getRgbColorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RgbColorList extends AbstractList<CTRgbColor>
            {
                @Override
                public CTRgbColor get(final int i) {
                    return CTIndexedColorsImpl.this.getRgbColorArray(i);
                }
                
                @Override
                public CTRgbColor set(final int i, final CTRgbColor o) {
                    final CTRgbColor old = CTIndexedColorsImpl.this.getRgbColorArray(i);
                    CTIndexedColorsImpl.this.setRgbColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRgbColor o) {
                    CTIndexedColorsImpl.this.insertNewRgbColor(i).set(o);
                }
                
                @Override
                public CTRgbColor remove(final int i) {
                    final CTRgbColor old = CTIndexedColorsImpl.this.getRgbColorArray(i);
                    CTIndexedColorsImpl.this.removeRgbColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTIndexedColorsImpl.this.sizeOfRgbColorArray();
                }
            }
            return new RgbColorList();
        }
    }
    
    @Override
    public CTRgbColor[] getRgbColorArray() {
        return this.getXmlObjectArray(CTIndexedColorsImpl.RGBCOLOR$0, new CTRgbColor[0]);
    }
    
    @Override
    public CTRgbColor getRgbColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRgbColor target = null;
            target = (CTRgbColor)this.get_store().find_element_user(CTIndexedColorsImpl.RGBCOLOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRgbColorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTIndexedColorsImpl.RGBCOLOR$0);
        }
    }
    
    @Override
    public void setRgbColorArray(final CTRgbColor[] rgbColorArray) {
        this.check_orphaned();
        this.arraySetterHelper(rgbColorArray, CTIndexedColorsImpl.RGBCOLOR$0);
    }
    
    @Override
    public void setRgbColorArray(final int i, final CTRgbColor rgbColor) {
        this.generatedSetterHelperImpl(rgbColor, CTIndexedColorsImpl.RGBCOLOR$0, i, (short)2);
    }
    
    @Override
    public CTRgbColor insertNewRgbColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRgbColor target = null;
            target = (CTRgbColor)this.get_store().insert_element_user(CTIndexedColorsImpl.RGBCOLOR$0, i);
            return target;
        }
    }
    
    @Override
    public CTRgbColor addNewRgbColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRgbColor target = null;
            target = (CTRgbColor)this.get_store().add_element_user(CTIndexedColorsImpl.RGBCOLOR$0);
            return target;
        }
    }
    
    @Override
    public void removeRgbColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTIndexedColorsImpl.RGBCOLOR$0, i);
        }
    }
    
    static {
        RGBCOLOR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rgbColor");
    }
}
