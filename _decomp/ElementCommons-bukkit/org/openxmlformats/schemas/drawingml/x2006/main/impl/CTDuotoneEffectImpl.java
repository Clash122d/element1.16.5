// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDuotoneEffect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDuotoneEffectImpl extends XmlComplexContentImpl implements CTDuotoneEffect
{
    private static final long serialVersionUID = 1L;
    private static final QName SCRGBCLR$0;
    private static final QName SRGBCLR$2;
    private static final QName HSLCLR$4;
    private static final QName SYSCLR$6;
    private static final QName SCHEMECLR$8;
    private static final QName PRSTCLR$10;
    
    public CTDuotoneEffectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTScRgbColor> getScrgbClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScrgbClrList extends AbstractList<CTScRgbColor>
            {
                @Override
                public CTScRgbColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getScrgbClrArray(i);
                }
                
                @Override
                public CTScRgbColor set(final int i, final CTScRgbColor o) {
                    final CTScRgbColor old = CTDuotoneEffectImpl.this.getScrgbClrArray(i);
                    CTDuotoneEffectImpl.this.setScrgbClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTScRgbColor o) {
                    CTDuotoneEffectImpl.this.insertNewScrgbClr(i).set(o);
                }
                
                @Override
                public CTScRgbColor remove(final int i) {
                    final CTScRgbColor old = CTDuotoneEffectImpl.this.getScrgbClrArray(i);
                    CTDuotoneEffectImpl.this.removeScrgbClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfScrgbClrArray();
                }
            }
            return new ScrgbClrList();
        }
    }
    
    @Override
    public CTScRgbColor[] getScrgbClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.SCRGBCLR$0, new CTScRgbColor[0]);
    }
    
    @Override
    public CTScRgbColor getScrgbClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().find_element_user(CTDuotoneEffectImpl.SCRGBCLR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScrgbClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.SCRGBCLR$0);
        }
    }
    
    @Override
    public void setScrgbClrArray(final CTScRgbColor[] scrgbClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(scrgbClrArray, CTDuotoneEffectImpl.SCRGBCLR$0);
    }
    
    @Override
    public void setScrgbClrArray(final int i, final CTScRgbColor scrgbClr) {
        this.generatedSetterHelperImpl(scrgbClr, CTDuotoneEffectImpl.SCRGBCLR$0, i, (short)2);
    }
    
    @Override
    public CTScRgbColor insertNewScrgbClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.SCRGBCLR$0, i);
            return target;
        }
    }
    
    @Override
    public CTScRgbColor addNewScrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTScRgbColor target = null;
            target = (CTScRgbColor)this.get_store().add_element_user(CTDuotoneEffectImpl.SCRGBCLR$0);
            return target;
        }
    }
    
    @Override
    public void removeScrgbClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.SCRGBCLR$0, i);
        }
    }
    
    @Override
    public List<CTSRgbColor> getSrgbClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SrgbClrList extends AbstractList<CTSRgbColor>
            {
                @Override
                public CTSRgbColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getSrgbClrArray(i);
                }
                
                @Override
                public CTSRgbColor set(final int i, final CTSRgbColor o) {
                    final CTSRgbColor old = CTDuotoneEffectImpl.this.getSrgbClrArray(i);
                    CTDuotoneEffectImpl.this.setSrgbClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSRgbColor o) {
                    CTDuotoneEffectImpl.this.insertNewSrgbClr(i).set(o);
                }
                
                @Override
                public CTSRgbColor remove(final int i) {
                    final CTSRgbColor old = CTDuotoneEffectImpl.this.getSrgbClrArray(i);
                    CTDuotoneEffectImpl.this.removeSrgbClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfSrgbClrArray();
                }
            }
            return new SrgbClrList();
        }
    }
    
    @Override
    public CTSRgbColor[] getSrgbClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.SRGBCLR$2, new CTSRgbColor[0]);
    }
    
    @Override
    public CTSRgbColor getSrgbClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().find_element_user(CTDuotoneEffectImpl.SRGBCLR$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSrgbClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.SRGBCLR$2);
        }
    }
    
    @Override
    public void setSrgbClrArray(final CTSRgbColor[] srgbClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(srgbClrArray, CTDuotoneEffectImpl.SRGBCLR$2);
    }
    
    @Override
    public void setSrgbClrArray(final int i, final CTSRgbColor srgbClr) {
        this.generatedSetterHelperImpl(srgbClr, CTDuotoneEffectImpl.SRGBCLR$2, i, (short)2);
    }
    
    @Override
    public CTSRgbColor insertNewSrgbClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.SRGBCLR$2, i);
            return target;
        }
    }
    
    @Override
    public CTSRgbColor addNewSrgbClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSRgbColor target = null;
            target = (CTSRgbColor)this.get_store().add_element_user(CTDuotoneEffectImpl.SRGBCLR$2);
            return target;
        }
    }
    
    @Override
    public void removeSrgbClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.SRGBCLR$2, i);
        }
    }
    
    @Override
    public List<CTHslColor> getHslClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HslClrList extends AbstractList<CTHslColor>
            {
                @Override
                public CTHslColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getHslClrArray(i);
                }
                
                @Override
                public CTHslColor set(final int i, final CTHslColor o) {
                    final CTHslColor old = CTDuotoneEffectImpl.this.getHslClrArray(i);
                    CTDuotoneEffectImpl.this.setHslClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHslColor o) {
                    CTDuotoneEffectImpl.this.insertNewHslClr(i).set(o);
                }
                
                @Override
                public CTHslColor remove(final int i) {
                    final CTHslColor old = CTDuotoneEffectImpl.this.getHslClrArray(i);
                    CTDuotoneEffectImpl.this.removeHslClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfHslClrArray();
                }
            }
            return new HslClrList();
        }
    }
    
    @Override
    public CTHslColor[] getHslClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.HSLCLR$4, new CTHslColor[0]);
    }
    
    @Override
    public CTHslColor getHslClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().find_element_user(CTDuotoneEffectImpl.HSLCLR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHslClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.HSLCLR$4);
        }
    }
    
    @Override
    public void setHslClrArray(final CTHslColor[] hslClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(hslClrArray, CTDuotoneEffectImpl.HSLCLR$4);
    }
    
    @Override
    public void setHslClrArray(final int i, final CTHslColor hslClr) {
        this.generatedSetterHelperImpl(hslClr, CTDuotoneEffectImpl.HSLCLR$4, i, (short)2);
    }
    
    @Override
    public CTHslColor insertNewHslClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.HSLCLR$4, i);
            return target;
        }
    }
    
    @Override
    public CTHslColor addNewHslClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHslColor target = null;
            target = (CTHslColor)this.get_store().add_element_user(CTDuotoneEffectImpl.HSLCLR$4);
            return target;
        }
    }
    
    @Override
    public void removeHslClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.HSLCLR$4, i);
        }
    }
    
    @Override
    public List<CTSystemColor> getSysClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SysClrList extends AbstractList<CTSystemColor>
            {
                @Override
                public CTSystemColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getSysClrArray(i);
                }
                
                @Override
                public CTSystemColor set(final int i, final CTSystemColor o) {
                    final CTSystemColor old = CTDuotoneEffectImpl.this.getSysClrArray(i);
                    CTDuotoneEffectImpl.this.setSysClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSystemColor o) {
                    CTDuotoneEffectImpl.this.insertNewSysClr(i).set(o);
                }
                
                @Override
                public CTSystemColor remove(final int i) {
                    final CTSystemColor old = CTDuotoneEffectImpl.this.getSysClrArray(i);
                    CTDuotoneEffectImpl.this.removeSysClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfSysClrArray();
                }
            }
            return new SysClrList();
        }
    }
    
    @Override
    public CTSystemColor[] getSysClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.SYSCLR$6, new CTSystemColor[0]);
    }
    
    @Override
    public CTSystemColor getSysClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().find_element_user(CTDuotoneEffectImpl.SYSCLR$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSysClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.SYSCLR$6);
        }
    }
    
    @Override
    public void setSysClrArray(final CTSystemColor[] sysClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(sysClrArray, CTDuotoneEffectImpl.SYSCLR$6);
    }
    
    @Override
    public void setSysClrArray(final int i, final CTSystemColor sysClr) {
        this.generatedSetterHelperImpl(sysClr, CTDuotoneEffectImpl.SYSCLR$6, i, (short)2);
    }
    
    @Override
    public CTSystemColor insertNewSysClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.SYSCLR$6, i);
            return target;
        }
    }
    
    @Override
    public CTSystemColor addNewSysClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSystemColor target = null;
            target = (CTSystemColor)this.get_store().add_element_user(CTDuotoneEffectImpl.SYSCLR$6);
            return target;
        }
    }
    
    @Override
    public void removeSysClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.SYSCLR$6, i);
        }
    }
    
    @Override
    public List<CTSchemeColor> getSchemeClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SchemeClrList extends AbstractList<CTSchemeColor>
            {
                @Override
                public CTSchemeColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getSchemeClrArray(i);
                }
                
                @Override
                public CTSchemeColor set(final int i, final CTSchemeColor o) {
                    final CTSchemeColor old = CTDuotoneEffectImpl.this.getSchemeClrArray(i);
                    CTDuotoneEffectImpl.this.setSchemeClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSchemeColor o) {
                    CTDuotoneEffectImpl.this.insertNewSchemeClr(i).set(o);
                }
                
                @Override
                public CTSchemeColor remove(final int i) {
                    final CTSchemeColor old = CTDuotoneEffectImpl.this.getSchemeClrArray(i);
                    CTDuotoneEffectImpl.this.removeSchemeClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfSchemeClrArray();
                }
            }
            return new SchemeClrList();
        }
    }
    
    @Override
    public CTSchemeColor[] getSchemeClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.SCHEMECLR$8, new CTSchemeColor[0]);
    }
    
    @Override
    public CTSchemeColor getSchemeClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().find_element_user(CTDuotoneEffectImpl.SCHEMECLR$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSchemeClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.SCHEMECLR$8);
        }
    }
    
    @Override
    public void setSchemeClrArray(final CTSchemeColor[] schemeClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(schemeClrArray, CTDuotoneEffectImpl.SCHEMECLR$8);
    }
    
    @Override
    public void setSchemeClrArray(final int i, final CTSchemeColor schemeClr) {
        this.generatedSetterHelperImpl(schemeClr, CTDuotoneEffectImpl.SCHEMECLR$8, i, (short)2);
    }
    
    @Override
    public CTSchemeColor insertNewSchemeClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.SCHEMECLR$8, i);
            return target;
        }
    }
    
    @Override
    public CTSchemeColor addNewSchemeClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSchemeColor target = null;
            target = (CTSchemeColor)this.get_store().add_element_user(CTDuotoneEffectImpl.SCHEMECLR$8);
            return target;
        }
    }
    
    @Override
    public void removeSchemeClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.SCHEMECLR$8, i);
        }
    }
    
    @Override
    public List<CTPresetColor> getPrstClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PrstClrList extends AbstractList<CTPresetColor>
            {
                @Override
                public CTPresetColor get(final int i) {
                    return CTDuotoneEffectImpl.this.getPrstClrArray(i);
                }
                
                @Override
                public CTPresetColor set(final int i, final CTPresetColor o) {
                    final CTPresetColor old = CTDuotoneEffectImpl.this.getPrstClrArray(i);
                    CTDuotoneEffectImpl.this.setPrstClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPresetColor o) {
                    CTDuotoneEffectImpl.this.insertNewPrstClr(i).set(o);
                }
                
                @Override
                public CTPresetColor remove(final int i) {
                    final CTPresetColor old = CTDuotoneEffectImpl.this.getPrstClrArray(i);
                    CTDuotoneEffectImpl.this.removePrstClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDuotoneEffectImpl.this.sizeOfPrstClrArray();
                }
            }
            return new PrstClrList();
        }
    }
    
    @Override
    public CTPresetColor[] getPrstClrArray() {
        return this.getXmlObjectArray(CTDuotoneEffectImpl.PRSTCLR$10, new CTPresetColor[0]);
    }
    
    @Override
    public CTPresetColor getPrstClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().find_element_user(CTDuotoneEffectImpl.PRSTCLR$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPrstClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDuotoneEffectImpl.PRSTCLR$10);
        }
    }
    
    @Override
    public void setPrstClrArray(final CTPresetColor[] prstClrArray) {
        this.check_orphaned();
        this.arraySetterHelper(prstClrArray, CTDuotoneEffectImpl.PRSTCLR$10);
    }
    
    @Override
    public void setPrstClrArray(final int i, final CTPresetColor prstClr) {
        this.generatedSetterHelperImpl(prstClr, CTDuotoneEffectImpl.PRSTCLR$10, i, (short)2);
    }
    
    @Override
    public CTPresetColor insertNewPrstClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().insert_element_user(CTDuotoneEffectImpl.PRSTCLR$10, i);
            return target;
        }
    }
    
    @Override
    public CTPresetColor addNewPrstClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetColor target = null;
            target = (CTPresetColor)this.get_store().add_element_user(CTDuotoneEffectImpl.PRSTCLR$10);
            return target;
        }
    }
    
    @Override
    public void removePrstClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDuotoneEffectImpl.PRSTCLR$10, i);
        }
    }
    
    static {
        SCRGBCLR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scrgbClr");
        SRGBCLR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srgbClr");
        HSLCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hslClr");
        SYSCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sysClr");
        SCHEMECLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "schemeClr");
        PRSTCLR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstClr");
    }
}
