// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInverseGammaTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGammaTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositivePercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGrayscaleTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInverseTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTComplementTransform;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedPercentage;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTScRgbColorImpl extends XmlComplexContentImpl implements CTScRgbColor
{
    private static final long serialVersionUID = 1L;
    private static final QName TINT$0;
    private static final QName SHADE$2;
    private static final QName COMP$4;
    private static final QName INV$6;
    private static final QName GRAY$8;
    private static final QName ALPHA$10;
    private static final QName ALPHAOFF$12;
    private static final QName ALPHAMOD$14;
    private static final QName HUE$16;
    private static final QName HUEOFF$18;
    private static final QName HUEMOD$20;
    private static final QName SAT$22;
    private static final QName SATOFF$24;
    private static final QName SATMOD$26;
    private static final QName LUM$28;
    private static final QName LUMOFF$30;
    private static final QName LUMMOD$32;
    private static final QName RED$34;
    private static final QName REDOFF$36;
    private static final QName REDMOD$38;
    private static final QName GREEN$40;
    private static final QName GREENOFF$42;
    private static final QName GREENMOD$44;
    private static final QName BLUE$46;
    private static final QName BLUEOFF$48;
    private static final QName BLUEMOD$50;
    private static final QName GAMMA$52;
    private static final QName INVGAMMA$54;
    private static final QName R$56;
    private static final QName G$58;
    private static final QName B$60;
    
    public CTScRgbColorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPositiveFixedPercentage> getTintList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TintList extends AbstractList<CTPositiveFixedPercentage>
            {
                @Override
                public CTPositiveFixedPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getTintArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getTintArray(i);
                    CTScRgbColorImpl.this.setTintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTScRgbColorImpl.this.insertNewTint(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getTintArray(i);
                    CTScRgbColorImpl.this.removeTint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfTintArray();
                }
            }
            return new TintList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getTintArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.TINT$0, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getTintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTScRgbColorImpl.TINT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTintArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.TINT$0);
        }
    }
    
    @Override
    public void setTintArray(final CTPositiveFixedPercentage[] tintArray) {
        this.check_orphaned();
        this.arraySetterHelper(tintArray, CTScRgbColorImpl.TINT$0);
    }
    
    @Override
    public void setTintArray(final int i, final CTPositiveFixedPercentage tint) {
        this.generatedSetterHelperImpl(tint, CTScRgbColorImpl.TINT$0, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.TINT$0, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTScRgbColorImpl.TINT$0);
            return target;
        }
    }
    
    @Override
    public void removeTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.TINT$0, i);
        }
    }
    
    @Override
    public List<CTPositiveFixedPercentage> getShadeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShadeList extends AbstractList<CTPositiveFixedPercentage>
            {
                @Override
                public CTPositiveFixedPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getShadeArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getShadeArray(i);
                    CTScRgbColorImpl.this.setShadeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTScRgbColorImpl.this.insertNewShade(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getShadeArray(i);
                    CTScRgbColorImpl.this.removeShade(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfShadeArray();
                }
            }
            return new ShadeList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getShadeArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.SHADE$2, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getShadeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTScRgbColorImpl.SHADE$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShadeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.SHADE$2);
        }
    }
    
    @Override
    public void setShadeArray(final CTPositiveFixedPercentage[] shadeArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadeArray, CTScRgbColorImpl.SHADE$2);
    }
    
    @Override
    public void setShadeArray(final int i, final CTPositiveFixedPercentage shade) {
        this.generatedSetterHelperImpl(shade, CTScRgbColorImpl.SHADE$2, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewShade(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.SHADE$2, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTScRgbColorImpl.SHADE$2);
            return target;
        }
    }
    
    @Override
    public void removeShade(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.SHADE$2, i);
        }
    }
    
    @Override
    public List<CTComplementTransform> getCompList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CompList extends AbstractList<CTComplementTransform>
            {
                @Override
                public CTComplementTransform get(final int i) {
                    return CTScRgbColorImpl.this.getCompArray(i);
                }
                
                @Override
                public CTComplementTransform set(final int i, final CTComplementTransform o) {
                    final CTComplementTransform old = CTScRgbColorImpl.this.getCompArray(i);
                    CTScRgbColorImpl.this.setCompArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTComplementTransform o) {
                    CTScRgbColorImpl.this.insertNewComp(i).set((XmlObject)o);
                }
                
                @Override
                public CTComplementTransform remove(final int i) {
                    final CTComplementTransform old = CTScRgbColorImpl.this.getCompArray(i);
                    CTScRgbColorImpl.this.removeComp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfCompArray();
                }
            }
            return new CompList();
        }
    }
    
    @Override
    public CTComplementTransform[] getCompArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.COMP$4, new CTComplementTransform[0]);
    }
    
    @Override
    public CTComplementTransform getCompArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().find_element_user(CTScRgbColorImpl.COMP$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCompArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.COMP$4);
        }
    }
    
    @Override
    public void setCompArray(final CTComplementTransform[] compArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])compArray, CTScRgbColorImpl.COMP$4);
    }
    
    @Override
    public void setCompArray(final int i, final CTComplementTransform comp) {
        this.generatedSetterHelperImpl((XmlObject)comp, CTScRgbColorImpl.COMP$4, i, (short)2);
    }
    
    @Override
    public CTComplementTransform insertNewComp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().insert_element_user(CTScRgbColorImpl.COMP$4, i);
            return target;
        }
    }
    
    @Override
    public CTComplementTransform addNewComp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().add_element_user(CTScRgbColorImpl.COMP$4);
            return target;
        }
    }
    
    @Override
    public void removeComp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.COMP$4, i);
        }
    }
    
    @Override
    public List<CTInverseTransform> getInvList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InvList extends AbstractList<CTInverseTransform>
            {
                @Override
                public CTInverseTransform get(final int i) {
                    return CTScRgbColorImpl.this.getInvArray(i);
                }
                
                @Override
                public CTInverseTransform set(final int i, final CTInverseTransform o) {
                    final CTInverseTransform old = CTScRgbColorImpl.this.getInvArray(i);
                    CTScRgbColorImpl.this.setInvArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInverseTransform o) {
                    CTScRgbColorImpl.this.insertNewInv(i).set((XmlObject)o);
                }
                
                @Override
                public CTInverseTransform remove(final int i) {
                    final CTInverseTransform old = CTScRgbColorImpl.this.getInvArray(i);
                    CTScRgbColorImpl.this.removeInv(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfInvArray();
                }
            }
            return new InvList();
        }
    }
    
    @Override
    public CTInverseTransform[] getInvArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.INV$6, new CTInverseTransform[0]);
    }
    
    @Override
    public CTInverseTransform getInvArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().find_element_user(CTScRgbColorImpl.INV$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInvArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.INV$6);
        }
    }
    
    @Override
    public void setInvArray(final CTInverseTransform[] invArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])invArray, CTScRgbColorImpl.INV$6);
    }
    
    @Override
    public void setInvArray(final int i, final CTInverseTransform inv) {
        this.generatedSetterHelperImpl((XmlObject)inv, CTScRgbColorImpl.INV$6, i, (short)2);
    }
    
    @Override
    public CTInverseTransform insertNewInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().insert_element_user(CTScRgbColorImpl.INV$6, i);
            return target;
        }
    }
    
    @Override
    public CTInverseTransform addNewInv() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().add_element_user(CTScRgbColorImpl.INV$6);
            return target;
        }
    }
    
    @Override
    public void removeInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.INV$6, i);
        }
    }
    
    @Override
    public List<CTGrayscaleTransform> getGrayList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GrayList extends AbstractList<CTGrayscaleTransform>
            {
                @Override
                public CTGrayscaleTransform get(final int i) {
                    return CTScRgbColorImpl.this.getGrayArray(i);
                }
                
                @Override
                public CTGrayscaleTransform set(final int i, final CTGrayscaleTransform o) {
                    final CTGrayscaleTransform old = CTScRgbColorImpl.this.getGrayArray(i);
                    CTScRgbColorImpl.this.setGrayArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGrayscaleTransform o) {
                    CTScRgbColorImpl.this.insertNewGray(i).set((XmlObject)o);
                }
                
                @Override
                public CTGrayscaleTransform remove(final int i) {
                    final CTGrayscaleTransform old = CTScRgbColorImpl.this.getGrayArray(i);
                    CTScRgbColorImpl.this.removeGray(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfGrayArray();
                }
            }
            return new GrayList();
        }
    }
    
    @Override
    public CTGrayscaleTransform[] getGrayArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.GRAY$8, new CTGrayscaleTransform[0]);
    }
    
    @Override
    public CTGrayscaleTransform getGrayArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().find_element_user(CTScRgbColorImpl.GRAY$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGrayArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.GRAY$8);
        }
    }
    
    @Override
    public void setGrayArray(final CTGrayscaleTransform[] grayArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])grayArray, CTScRgbColorImpl.GRAY$8);
    }
    
    @Override
    public void setGrayArray(final int i, final CTGrayscaleTransform gray) {
        this.generatedSetterHelperImpl((XmlObject)gray, CTScRgbColorImpl.GRAY$8, i, (short)2);
    }
    
    @Override
    public CTGrayscaleTransform insertNewGray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().insert_element_user(CTScRgbColorImpl.GRAY$8, i);
            return target;
        }
    }
    
    @Override
    public CTGrayscaleTransform addNewGray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().add_element_user(CTScRgbColorImpl.GRAY$8);
            return target;
        }
    }
    
    @Override
    public void removeGray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.GRAY$8, i);
        }
    }
    
    @Override
    public List<CTPositiveFixedPercentage> getAlphaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaList extends AbstractList<CTPositiveFixedPercentage>
            {
                @Override
                public CTPositiveFixedPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getAlphaArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getAlphaArray(i);
                    CTScRgbColorImpl.this.setAlphaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTScRgbColorImpl.this.insertNewAlpha(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTScRgbColorImpl.this.getAlphaArray(i);
                    CTScRgbColorImpl.this.removeAlpha(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfAlphaArray();
                }
            }
            return new AlphaList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getAlphaArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.ALPHA$10, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getAlphaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTScRgbColorImpl.ALPHA$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.ALPHA$10);
        }
    }
    
    @Override
    public void setAlphaArray(final CTPositiveFixedPercentage[] alphaArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaArray, CTScRgbColorImpl.ALPHA$10);
    }
    
    @Override
    public void setAlphaArray(final int i, final CTPositiveFixedPercentage alpha) {
        this.generatedSetterHelperImpl(alpha, CTScRgbColorImpl.ALPHA$10, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewAlpha(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.ALPHA$10, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewAlpha() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTScRgbColorImpl.ALPHA$10);
            return target;
        }
    }
    
    @Override
    public void removeAlpha(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.ALPHA$10, i);
        }
    }
    
    @Override
    public List<CTFixedPercentage> getAlphaOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaOffList extends AbstractList<CTFixedPercentage>
            {
                @Override
                public CTFixedPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getAlphaOffArray(i);
                }
                
                @Override
                public CTFixedPercentage set(final int i, final CTFixedPercentage o) {
                    final CTFixedPercentage old = CTScRgbColorImpl.this.getAlphaOffArray(i);
                    CTScRgbColorImpl.this.setAlphaOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFixedPercentage o) {
                    CTScRgbColorImpl.this.insertNewAlphaOff(i).set(o);
                }
                
                @Override
                public CTFixedPercentage remove(final int i) {
                    final CTFixedPercentage old = CTScRgbColorImpl.this.getAlphaOffArray(i);
                    CTScRgbColorImpl.this.removeAlphaOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfAlphaOffArray();
                }
            }
            return new AlphaOffList();
        }
    }
    
    @Override
    public CTFixedPercentage[] getAlphaOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.ALPHAOFF$12, new CTFixedPercentage[0]);
    }
    
    @Override
    public CTFixedPercentage getAlphaOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().find_element_user(CTScRgbColorImpl.ALPHAOFF$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.ALPHAOFF$12);
        }
    }
    
    @Override
    public void setAlphaOffArray(final CTFixedPercentage[] alphaOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaOffArray, CTScRgbColorImpl.ALPHAOFF$12);
    }
    
    @Override
    public void setAlphaOffArray(final int i, final CTFixedPercentage alphaOff) {
        this.generatedSetterHelperImpl(alphaOff, CTScRgbColorImpl.ALPHAOFF$12, i, (short)2);
    }
    
    @Override
    public CTFixedPercentage insertNewAlphaOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.ALPHAOFF$12, i);
            return target;
        }
    }
    
    @Override
    public CTFixedPercentage addNewAlphaOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().add_element_user(CTScRgbColorImpl.ALPHAOFF$12);
            return target;
        }
    }
    
    @Override
    public void removeAlphaOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.ALPHAOFF$12, i);
        }
    }
    
    @Override
    public List<CTPositivePercentage> getAlphaModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaModList extends AbstractList<CTPositivePercentage>
            {
                @Override
                public CTPositivePercentage get(final int i) {
                    return CTScRgbColorImpl.this.getAlphaModArray(i);
                }
                
                @Override
                public CTPositivePercentage set(final int i, final CTPositivePercentage o) {
                    final CTPositivePercentage old = CTScRgbColorImpl.this.getAlphaModArray(i);
                    CTScRgbColorImpl.this.setAlphaModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositivePercentage o) {
                    CTScRgbColorImpl.this.insertNewAlphaMod(i).set(o);
                }
                
                @Override
                public CTPositivePercentage remove(final int i) {
                    final CTPositivePercentage old = CTScRgbColorImpl.this.getAlphaModArray(i);
                    CTScRgbColorImpl.this.removeAlphaMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfAlphaModArray();
                }
            }
            return new AlphaModList();
        }
    }
    
    @Override
    public CTPositivePercentage[] getAlphaModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.ALPHAMOD$14, new CTPositivePercentage[0]);
    }
    
    @Override
    public CTPositivePercentage getAlphaModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().find_element_user(CTScRgbColorImpl.ALPHAMOD$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.ALPHAMOD$14);
        }
    }
    
    @Override
    public void setAlphaModArray(final CTPositivePercentage[] alphaModArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaModArray, CTScRgbColorImpl.ALPHAMOD$14);
    }
    
    @Override
    public void setAlphaModArray(final int i, final CTPositivePercentage alphaMod) {
        this.generatedSetterHelperImpl(alphaMod, CTScRgbColorImpl.ALPHAMOD$14, i, (short)2);
    }
    
    @Override
    public CTPositivePercentage insertNewAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().insert_element_user(CTScRgbColorImpl.ALPHAMOD$14, i);
            return target;
        }
    }
    
    @Override
    public CTPositivePercentage addNewAlphaMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().add_element_user(CTScRgbColorImpl.ALPHAMOD$14);
            return target;
        }
    }
    
    @Override
    public void removeAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.ALPHAMOD$14, i);
        }
    }
    
    @Override
    public List<CTPositiveFixedAngle> getHueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HueList extends AbstractList<CTPositiveFixedAngle>
            {
                @Override
                public CTPositiveFixedAngle get(final int i) {
                    return CTScRgbColorImpl.this.getHueArray(i);
                }
                
                @Override
                public CTPositiveFixedAngle set(final int i, final CTPositiveFixedAngle o) {
                    final CTPositiveFixedAngle old = CTScRgbColorImpl.this.getHueArray(i);
                    CTScRgbColorImpl.this.setHueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedAngle o) {
                    CTScRgbColorImpl.this.insertNewHue(i).set((XmlObject)o);
                }
                
                @Override
                public CTPositiveFixedAngle remove(final int i) {
                    final CTPositiveFixedAngle old = CTScRgbColorImpl.this.getHueArray(i);
                    CTScRgbColorImpl.this.removeHue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfHueArray();
                }
            }
            return new HueList();
        }
    }
    
    @Override
    public CTPositiveFixedAngle[] getHueArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.HUE$16, new CTPositiveFixedAngle[0]);
    }
    
    @Override
    public CTPositiveFixedAngle getHueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().find_element_user(CTScRgbColorImpl.HUE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHueArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.HUE$16);
        }
    }
    
    @Override
    public void setHueArray(final CTPositiveFixedAngle[] hueArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hueArray, CTScRgbColorImpl.HUE$16);
    }
    
    @Override
    public void setHueArray(final int i, final CTPositiveFixedAngle hue) {
        this.generatedSetterHelperImpl((XmlObject)hue, CTScRgbColorImpl.HUE$16, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedAngle insertNewHue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().insert_element_user(CTScRgbColorImpl.HUE$16, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedAngle addNewHue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().add_element_user(CTScRgbColorImpl.HUE$16);
            return target;
        }
    }
    
    @Override
    public void removeHue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.HUE$16, i);
        }
    }
    
    @Override
    public List<CTAngle> getHueOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HueOffList extends AbstractList<CTAngle>
            {
                @Override
                public CTAngle get(final int i) {
                    return CTScRgbColorImpl.this.getHueOffArray(i);
                }
                
                @Override
                public CTAngle set(final int i, final CTAngle o) {
                    final CTAngle old = CTScRgbColorImpl.this.getHueOffArray(i);
                    CTScRgbColorImpl.this.setHueOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAngle o) {
                    CTScRgbColorImpl.this.insertNewHueOff(i).set((XmlObject)o);
                }
                
                @Override
                public CTAngle remove(final int i) {
                    final CTAngle old = CTScRgbColorImpl.this.getHueOffArray(i);
                    CTScRgbColorImpl.this.removeHueOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfHueOffArray();
                }
            }
            return new HueOffList();
        }
    }
    
    @Override
    public CTAngle[] getHueOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.HUEOFF$18, new CTAngle[0]);
    }
    
    @Override
    public CTAngle getHueOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().find_element_user(CTScRgbColorImpl.HUEOFF$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHueOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.HUEOFF$18);
        }
    }
    
    @Override
    public void setHueOffArray(final CTAngle[] hueOffArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hueOffArray, CTScRgbColorImpl.HUEOFF$18);
    }
    
    @Override
    public void setHueOffArray(final int i, final CTAngle hueOff) {
        this.generatedSetterHelperImpl((XmlObject)hueOff, CTScRgbColorImpl.HUEOFF$18, i, (short)2);
    }
    
    @Override
    public CTAngle insertNewHueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().insert_element_user(CTScRgbColorImpl.HUEOFF$18, i);
            return target;
        }
    }
    
    @Override
    public CTAngle addNewHueOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().add_element_user(CTScRgbColorImpl.HUEOFF$18);
            return target;
        }
    }
    
    @Override
    public void removeHueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.HUEOFF$18, i);
        }
    }
    
    @Override
    public List<CTPositivePercentage> getHueModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HueModList extends AbstractList<CTPositivePercentage>
            {
                @Override
                public CTPositivePercentage get(final int i) {
                    return CTScRgbColorImpl.this.getHueModArray(i);
                }
                
                @Override
                public CTPositivePercentage set(final int i, final CTPositivePercentage o) {
                    final CTPositivePercentage old = CTScRgbColorImpl.this.getHueModArray(i);
                    CTScRgbColorImpl.this.setHueModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositivePercentage o) {
                    CTScRgbColorImpl.this.insertNewHueMod(i).set(o);
                }
                
                @Override
                public CTPositivePercentage remove(final int i) {
                    final CTPositivePercentage old = CTScRgbColorImpl.this.getHueModArray(i);
                    CTScRgbColorImpl.this.removeHueMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfHueModArray();
                }
            }
            return new HueModList();
        }
    }
    
    @Override
    public CTPositivePercentage[] getHueModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.HUEMOD$20, new CTPositivePercentage[0]);
    }
    
    @Override
    public CTPositivePercentage getHueModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().find_element_user(CTScRgbColorImpl.HUEMOD$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHueModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.HUEMOD$20);
        }
    }
    
    @Override
    public void setHueModArray(final CTPositivePercentage[] hueModArray) {
        this.check_orphaned();
        this.arraySetterHelper(hueModArray, CTScRgbColorImpl.HUEMOD$20);
    }
    
    @Override
    public void setHueModArray(final int i, final CTPositivePercentage hueMod) {
        this.generatedSetterHelperImpl(hueMod, CTScRgbColorImpl.HUEMOD$20, i, (short)2);
    }
    
    @Override
    public CTPositivePercentage insertNewHueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().insert_element_user(CTScRgbColorImpl.HUEMOD$20, i);
            return target;
        }
    }
    
    @Override
    public CTPositivePercentage addNewHueMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().add_element_user(CTScRgbColorImpl.HUEMOD$20);
            return target;
        }
    }
    
    @Override
    public void removeHueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.HUEMOD$20, i);
        }
    }
    
    @Override
    public List<CTPercentage> getSatList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SatList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getSatArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatArray(i);
                    CTScRgbColorImpl.this.setSatArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewSat(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatArray(i);
                    CTScRgbColorImpl.this.removeSat(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfSatArray();
                }
            }
            return new SatList();
        }
    }
    
    @Override
    public CTPercentage[] getSatArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.SAT$22, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.SAT$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSatArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.SAT$22);
        }
    }
    
    @Override
    public void setSatArray(final CTPercentage[] satArray) {
        this.check_orphaned();
        this.arraySetterHelper(satArray, CTScRgbColorImpl.SAT$22);
    }
    
    @Override
    public void setSatArray(final int i, final CTPercentage sat) {
        this.generatedSetterHelperImpl(sat, CTScRgbColorImpl.SAT$22, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSat(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.SAT$22, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.SAT$22);
            return target;
        }
    }
    
    @Override
    public void removeSat(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.SAT$22, i);
        }
    }
    
    @Override
    public List<CTPercentage> getSatOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SatOffList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getSatOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatOffArray(i);
                    CTScRgbColorImpl.this.setSatOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewSatOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatOffArray(i);
                    CTScRgbColorImpl.this.removeSatOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfSatOffArray();
                }
            }
            return new SatOffList();
        }
    }
    
    @Override
    public CTPercentage[] getSatOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.SATOFF$24, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.SATOFF$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSatOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.SATOFF$24);
        }
    }
    
    @Override
    public void setSatOffArray(final CTPercentage[] satOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(satOffArray, CTScRgbColorImpl.SATOFF$24);
    }
    
    @Override
    public void setSatOffArray(final int i, final CTPercentage satOff) {
        this.generatedSetterHelperImpl(satOff, CTScRgbColorImpl.SATOFF$24, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSatOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.SATOFF$24, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSatOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.SATOFF$24);
            return target;
        }
    }
    
    @Override
    public void removeSatOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.SATOFF$24, i);
        }
    }
    
    @Override
    public List<CTPercentage> getSatModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SatModList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getSatModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatModArray(i);
                    CTScRgbColorImpl.this.setSatModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewSatMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getSatModArray(i);
                    CTScRgbColorImpl.this.removeSatMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfSatModArray();
                }
            }
            return new SatModList();
        }
    }
    
    @Override
    public CTPercentage[] getSatModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.SATMOD$26, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.SATMOD$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSatModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.SATMOD$26);
        }
    }
    
    @Override
    public void setSatModArray(final CTPercentage[] satModArray) {
        this.check_orphaned();
        this.arraySetterHelper(satModArray, CTScRgbColorImpl.SATMOD$26);
    }
    
    @Override
    public void setSatModArray(final int i, final CTPercentage satMod) {
        this.generatedSetterHelperImpl(satMod, CTScRgbColorImpl.SATMOD$26, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSatMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.SATMOD$26, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSatMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.SATMOD$26);
            return target;
        }
    }
    
    @Override
    public void removeSatMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.SATMOD$26, i);
        }
    }
    
    @Override
    public List<CTPercentage> getLumList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LumList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getLumArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumArray(i);
                    CTScRgbColorImpl.this.setLumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewLum(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumArray(i);
                    CTScRgbColorImpl.this.removeLum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfLumArray();
                }
            }
            return new LumList();
        }
    }
    
    @Override
    public CTPercentage[] getLumArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.LUM$28, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.LUM$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLumArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.LUM$28);
        }
    }
    
    @Override
    public void setLumArray(final CTPercentage[] lumArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumArray, CTScRgbColorImpl.LUM$28);
    }
    
    @Override
    public void setLumArray(final int i, final CTPercentage lum) {
        this.generatedSetterHelperImpl(lum, CTScRgbColorImpl.LUM$28, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.LUM$28, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.LUM$28);
            return target;
        }
    }
    
    @Override
    public void removeLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.LUM$28, i);
        }
    }
    
    @Override
    public List<CTPercentage> getLumOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LumOffList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getLumOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumOffArray(i);
                    CTScRgbColorImpl.this.setLumOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewLumOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumOffArray(i);
                    CTScRgbColorImpl.this.removeLumOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfLumOffArray();
                }
            }
            return new LumOffList();
        }
    }
    
    @Override
    public CTPercentage[] getLumOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.LUMOFF$30, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.LUMOFF$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLumOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.LUMOFF$30);
        }
    }
    
    @Override
    public void setLumOffArray(final CTPercentage[] lumOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumOffArray, CTScRgbColorImpl.LUMOFF$30);
    }
    
    @Override
    public void setLumOffArray(final int i, final CTPercentage lumOff) {
        this.generatedSetterHelperImpl(lumOff, CTScRgbColorImpl.LUMOFF$30, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLumOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.LUMOFF$30, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLumOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.LUMOFF$30);
            return target;
        }
    }
    
    @Override
    public void removeLumOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.LUMOFF$30, i);
        }
    }
    
    @Override
    public List<CTPercentage> getLumModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LumModList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getLumModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumModArray(i);
                    CTScRgbColorImpl.this.setLumModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewLumMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getLumModArray(i);
                    CTScRgbColorImpl.this.removeLumMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfLumModArray();
                }
            }
            return new LumModList();
        }
    }
    
    @Override
    public CTPercentage[] getLumModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.LUMMOD$32, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.LUMMOD$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLumModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.LUMMOD$32);
        }
    }
    
    @Override
    public void setLumModArray(final CTPercentage[] lumModArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumModArray, CTScRgbColorImpl.LUMMOD$32);
    }
    
    @Override
    public void setLumModArray(final int i, final CTPercentage lumMod) {
        this.generatedSetterHelperImpl(lumMod, CTScRgbColorImpl.LUMMOD$32, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLumMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.LUMMOD$32, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLumMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.LUMMOD$32);
            return target;
        }
    }
    
    @Override
    public void removeLumMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.LUMMOD$32, i);
        }
    }
    
    @Override
    public List<CTPercentage> getRedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RedList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getRedArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedArray(i);
                    CTScRgbColorImpl.this.setRedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewRed(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedArray(i);
                    CTScRgbColorImpl.this.removeRed(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfRedArray();
                }
            }
            return new RedList();
        }
    }
    
    @Override
    public CTPercentage[] getRedArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.RED$34, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.RED$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRedArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.RED$34);
        }
    }
    
    @Override
    public void setRedArray(final CTPercentage[] redArray) {
        this.check_orphaned();
        this.arraySetterHelper(redArray, CTScRgbColorImpl.RED$34);
    }
    
    @Override
    public void setRedArray(final int i, final CTPercentage red) {
        this.generatedSetterHelperImpl(red, CTScRgbColorImpl.RED$34, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRed(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.RED$34, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.RED$34);
            return target;
        }
    }
    
    @Override
    public void removeRed(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.RED$34, i);
        }
    }
    
    @Override
    public List<CTPercentage> getRedOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RedOffList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getRedOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedOffArray(i);
                    CTScRgbColorImpl.this.setRedOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewRedOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedOffArray(i);
                    CTScRgbColorImpl.this.removeRedOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfRedOffArray();
                }
            }
            return new RedOffList();
        }
    }
    
    @Override
    public CTPercentage[] getRedOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.REDOFF$36, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.REDOFF$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRedOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.REDOFF$36);
        }
    }
    
    @Override
    public void setRedOffArray(final CTPercentage[] redOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(redOffArray, CTScRgbColorImpl.REDOFF$36);
    }
    
    @Override
    public void setRedOffArray(final int i, final CTPercentage redOff) {
        this.generatedSetterHelperImpl(redOff, CTScRgbColorImpl.REDOFF$36, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRedOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.REDOFF$36, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRedOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.REDOFF$36);
            return target;
        }
    }
    
    @Override
    public void removeRedOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.REDOFF$36, i);
        }
    }
    
    @Override
    public List<CTPercentage> getRedModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RedModList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getRedModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedModArray(i);
                    CTScRgbColorImpl.this.setRedModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewRedMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getRedModArray(i);
                    CTScRgbColorImpl.this.removeRedMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfRedModArray();
                }
            }
            return new RedModList();
        }
    }
    
    @Override
    public CTPercentage[] getRedModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.REDMOD$38, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.REDMOD$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRedModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.REDMOD$38);
        }
    }
    
    @Override
    public void setRedModArray(final CTPercentage[] redModArray) {
        this.check_orphaned();
        this.arraySetterHelper(redModArray, CTScRgbColorImpl.REDMOD$38);
    }
    
    @Override
    public void setRedModArray(final int i, final CTPercentage redMod) {
        this.generatedSetterHelperImpl(redMod, CTScRgbColorImpl.REDMOD$38, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRedMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.REDMOD$38, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRedMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.REDMOD$38);
            return target;
        }
    }
    
    @Override
    public void removeRedMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.REDMOD$38, i);
        }
    }
    
    @Override
    public List<CTPercentage> getGreenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GreenList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getGreenArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenArray(i);
                    CTScRgbColorImpl.this.setGreenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewGreen(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenArray(i);
                    CTScRgbColorImpl.this.removeGreen(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfGreenArray();
                }
            }
            return new GreenList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.GREEN$40, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.GREEN$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGreenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.GREEN$40);
        }
    }
    
    @Override
    public void setGreenArray(final CTPercentage[] greenArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenArray, CTScRgbColorImpl.GREEN$40);
    }
    
    @Override
    public void setGreenArray(final int i, final CTPercentage green) {
        this.generatedSetterHelperImpl(green, CTScRgbColorImpl.GREEN$40, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.GREEN$40, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.GREEN$40);
            return target;
        }
    }
    
    @Override
    public void removeGreen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.GREEN$40, i);
        }
    }
    
    @Override
    public List<CTPercentage> getGreenOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GreenOffList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getGreenOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenOffArray(i);
                    CTScRgbColorImpl.this.setGreenOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewGreenOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenOffArray(i);
                    CTScRgbColorImpl.this.removeGreenOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfGreenOffArray();
                }
            }
            return new GreenOffList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.GREENOFF$42, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.GREENOFF$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGreenOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.GREENOFF$42);
        }
    }
    
    @Override
    public void setGreenOffArray(final CTPercentage[] greenOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenOffArray, CTScRgbColorImpl.GREENOFF$42);
    }
    
    @Override
    public void setGreenOffArray(final int i, final CTPercentage greenOff) {
        this.generatedSetterHelperImpl(greenOff, CTScRgbColorImpl.GREENOFF$42, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreenOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.GREENOFF$42, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreenOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.GREENOFF$42);
            return target;
        }
    }
    
    @Override
    public void removeGreenOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.GREENOFF$42, i);
        }
    }
    
    @Override
    public List<CTPercentage> getGreenModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GreenModList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getGreenModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenModArray(i);
                    CTScRgbColorImpl.this.setGreenModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewGreenMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getGreenModArray(i);
                    CTScRgbColorImpl.this.removeGreenMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfGreenModArray();
                }
            }
            return new GreenModList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.GREENMOD$44, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.GREENMOD$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGreenModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.GREENMOD$44);
        }
    }
    
    @Override
    public void setGreenModArray(final CTPercentage[] greenModArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenModArray, CTScRgbColorImpl.GREENMOD$44);
    }
    
    @Override
    public void setGreenModArray(final int i, final CTPercentage greenMod) {
        this.generatedSetterHelperImpl(greenMod, CTScRgbColorImpl.GREENMOD$44, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreenMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.GREENMOD$44, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreenMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.GREENMOD$44);
            return target;
        }
    }
    
    @Override
    public void removeGreenMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.GREENMOD$44, i);
        }
    }
    
    @Override
    public List<CTPercentage> getBlueList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlueList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getBlueArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueArray(i);
                    CTScRgbColorImpl.this.setBlueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewBlue(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueArray(i);
                    CTScRgbColorImpl.this.removeBlue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfBlueArray();
                }
            }
            return new BlueList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.BLUE$46, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.BLUE$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlueArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.BLUE$46);
        }
    }
    
    @Override
    public void setBlueArray(final CTPercentage[] blueArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueArray, CTScRgbColorImpl.BLUE$46);
    }
    
    @Override
    public void setBlueArray(final int i, final CTPercentage blue) {
        this.generatedSetterHelperImpl(blue, CTScRgbColorImpl.BLUE$46, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.BLUE$46, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.BLUE$46);
            return target;
        }
    }
    
    @Override
    public void removeBlue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.BLUE$46, i);
        }
    }
    
    @Override
    public List<CTPercentage> getBlueOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlueOffList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getBlueOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueOffArray(i);
                    CTScRgbColorImpl.this.setBlueOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewBlueOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueOffArray(i);
                    CTScRgbColorImpl.this.removeBlueOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfBlueOffArray();
                }
            }
            return new BlueOffList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueOffArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.BLUEOFF$48, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.BLUEOFF$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlueOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.BLUEOFF$48);
        }
    }
    
    @Override
    public void setBlueOffArray(final CTPercentage[] blueOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueOffArray, CTScRgbColorImpl.BLUEOFF$48);
    }
    
    @Override
    public void setBlueOffArray(final int i, final CTPercentage blueOff) {
        this.generatedSetterHelperImpl(blueOff, CTScRgbColorImpl.BLUEOFF$48, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.BLUEOFF$48, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlueOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.BLUEOFF$48);
            return target;
        }
    }
    
    @Override
    public void removeBlueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.BLUEOFF$48, i);
        }
    }
    
    @Override
    public List<CTPercentage> getBlueModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlueModList extends AbstractList<CTPercentage>
            {
                @Override
                public CTPercentage get(final int i) {
                    return CTScRgbColorImpl.this.getBlueModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueModArray(i);
                    CTScRgbColorImpl.this.setBlueModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTScRgbColorImpl.this.insertNewBlueMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTScRgbColorImpl.this.getBlueModArray(i);
                    CTScRgbColorImpl.this.removeBlueMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfBlueModArray();
                }
            }
            return new BlueModList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueModArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.BLUEMOD$50, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTScRgbColorImpl.BLUEMOD$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlueModArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.BLUEMOD$50);
        }
    }
    
    @Override
    public void setBlueModArray(final CTPercentage[] blueModArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueModArray, CTScRgbColorImpl.BLUEMOD$50);
    }
    
    @Override
    public void setBlueModArray(final int i, final CTPercentage blueMod) {
        this.generatedSetterHelperImpl(blueMod, CTScRgbColorImpl.BLUEMOD$50, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTScRgbColorImpl.BLUEMOD$50, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlueMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTScRgbColorImpl.BLUEMOD$50);
            return target;
        }
    }
    
    @Override
    public void removeBlueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.BLUEMOD$50, i);
        }
    }
    
    @Override
    public List<CTGammaTransform> getGammaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GammaList extends AbstractList<CTGammaTransform>
            {
                @Override
                public CTGammaTransform get(final int i) {
                    return CTScRgbColorImpl.this.getGammaArray(i);
                }
                
                @Override
                public CTGammaTransform set(final int i, final CTGammaTransform o) {
                    final CTGammaTransform old = CTScRgbColorImpl.this.getGammaArray(i);
                    CTScRgbColorImpl.this.setGammaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGammaTransform o) {
                    CTScRgbColorImpl.this.insertNewGamma(i).set((XmlObject)o);
                }
                
                @Override
                public CTGammaTransform remove(final int i) {
                    final CTGammaTransform old = CTScRgbColorImpl.this.getGammaArray(i);
                    CTScRgbColorImpl.this.removeGamma(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfGammaArray();
                }
            }
            return new GammaList();
        }
    }
    
    @Override
    public CTGammaTransform[] getGammaArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.GAMMA$52, new CTGammaTransform[0]);
    }
    
    @Override
    public CTGammaTransform getGammaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().find_element_user(CTScRgbColorImpl.GAMMA$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGammaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.GAMMA$52);
        }
    }
    
    @Override
    public void setGammaArray(final CTGammaTransform[] gammaArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])gammaArray, CTScRgbColorImpl.GAMMA$52);
    }
    
    @Override
    public void setGammaArray(final int i, final CTGammaTransform gamma) {
        this.generatedSetterHelperImpl((XmlObject)gamma, CTScRgbColorImpl.GAMMA$52, i, (short)2);
    }
    
    @Override
    public CTGammaTransform insertNewGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().insert_element_user(CTScRgbColorImpl.GAMMA$52, i);
            return target;
        }
    }
    
    @Override
    public CTGammaTransform addNewGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().add_element_user(CTScRgbColorImpl.GAMMA$52);
            return target;
        }
    }
    
    @Override
    public void removeGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.GAMMA$52, i);
        }
    }
    
    @Override
    public List<CTInverseGammaTransform> getInvGammaList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InvGammaList extends AbstractList<CTInverseGammaTransform>
            {
                @Override
                public CTInverseGammaTransform get(final int i) {
                    return CTScRgbColorImpl.this.getInvGammaArray(i);
                }
                
                @Override
                public CTInverseGammaTransform set(final int i, final CTInverseGammaTransform o) {
                    final CTInverseGammaTransform old = CTScRgbColorImpl.this.getInvGammaArray(i);
                    CTScRgbColorImpl.this.setInvGammaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInverseGammaTransform o) {
                    CTScRgbColorImpl.this.insertNewInvGamma(i).set((XmlObject)o);
                }
                
                @Override
                public CTInverseGammaTransform remove(final int i) {
                    final CTInverseGammaTransform old = CTScRgbColorImpl.this.getInvGammaArray(i);
                    CTScRgbColorImpl.this.removeInvGamma(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTScRgbColorImpl.this.sizeOfInvGammaArray();
                }
            }
            return new InvGammaList();
        }
    }
    
    @Override
    public CTInverseGammaTransform[] getInvGammaArray() {
        return this.getXmlObjectArray(CTScRgbColorImpl.INVGAMMA$54, new CTInverseGammaTransform[0]);
    }
    
    @Override
    public CTInverseGammaTransform getInvGammaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().find_element_user(CTScRgbColorImpl.INVGAMMA$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInvGammaArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScRgbColorImpl.INVGAMMA$54);
        }
    }
    
    @Override
    public void setInvGammaArray(final CTInverseGammaTransform[] invGammaArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])invGammaArray, CTScRgbColorImpl.INVGAMMA$54);
    }
    
    @Override
    public void setInvGammaArray(final int i, final CTInverseGammaTransform invGamma) {
        this.generatedSetterHelperImpl((XmlObject)invGamma, CTScRgbColorImpl.INVGAMMA$54, i, (short)2);
    }
    
    @Override
    public CTInverseGammaTransform insertNewInvGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().insert_element_user(CTScRgbColorImpl.INVGAMMA$54, i);
            return target;
        }
    }
    
    @Override
    public CTInverseGammaTransform addNewInvGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().add_element_user(CTScRgbColorImpl.INVGAMMA$54);
            return target;
        }
    }
    
    @Override
    public void removeInvGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScRgbColorImpl.INVGAMMA$54, i);
        }
    }
    
    @Override
    public Object getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.R$56);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.R$56);
            return target;
        }
    }
    
    @Override
    public void setR(final Object r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.R$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTScRgbColorImpl.R$56);
            }
            target.setObjectValue(r);
        }
    }
    
    @Override
    public void xsetR(final STPercentage r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.R$56);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTScRgbColorImpl.R$56);
            }
            target.set(r);
        }
    }
    
    @Override
    public Object getG() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.G$58);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetG() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.G$58);
            return target;
        }
    }
    
    @Override
    public void setG(final Object g) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.G$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTScRgbColorImpl.G$58);
            }
            target.setObjectValue(g);
        }
    }
    
    @Override
    public void xsetG(final STPercentage g) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.G$58);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTScRgbColorImpl.G$58);
            }
            target.set(g);
        }
    }
    
    @Override
    public Object getB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.B$60);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.B$60);
            return target;
        }
    }
    
    @Override
    public void setB(final Object b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTScRgbColorImpl.B$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTScRgbColorImpl.B$60);
            }
            target.setObjectValue(b);
        }
    }
    
    @Override
    public void xsetB(final STPercentage b) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTScRgbColorImpl.B$60);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTScRgbColorImpl.B$60);
            }
            target.set(b);
        }
    }
    
    static {
        TINT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tint");
        SHADE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "shade");
        COMP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "comp");
        INV$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "inv");
        GRAY$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gray");
        ALPHA$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alpha");
        ALPHAOFF$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaOff");
        ALPHAMOD$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaMod");
        HUE$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hue");
        HUEOFF$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hueOff");
        HUEMOD$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hueMod");
        SAT$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sat");
        SATOFF$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "satOff");
        SATMOD$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "satMod");
        LUM$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lum");
        LUMOFF$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lumOff");
        LUMMOD$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lumMod");
        RED$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "red");
        REDOFF$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "redOff");
        REDMOD$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "redMod");
        GREEN$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "green");
        GREENOFF$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "greenOff");
        GREENMOD$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "greenMod");
        BLUE$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blue");
        BLUEOFF$48 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blueOff");
        BLUEMOD$50 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blueMod");
        GAMMA$52 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gamma");
        INVGAMMA$54 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "invGamma");
        R$56 = new QName("", "r");
        G$58 = new QName("", "g");
        B$60 = new QName("", "b");
    }
}
