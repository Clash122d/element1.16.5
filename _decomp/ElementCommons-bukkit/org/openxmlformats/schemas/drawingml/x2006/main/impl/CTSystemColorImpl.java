// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STHexColorRGB;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STSystemColorVal;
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSystemColorImpl extends XmlComplexContentImpl implements CTSystemColor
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
    private static final QName VAL$56;
    private static final QName LASTCLR$58;
    
    public CTSystemColorImpl(final SchemaType sType) {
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
                    return CTSystemColorImpl.this.getTintArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getTintArray(i);
                    CTSystemColorImpl.this.setTintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTSystemColorImpl.this.insertNewTint(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getTintArray(i);
                    CTSystemColorImpl.this.removeTint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfTintArray();
                }
            }
            return new TintList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getTintArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.TINT$0, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getTintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTSystemColorImpl.TINT$0, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.TINT$0);
        }
    }
    
    @Override
    public void setTintArray(final CTPositiveFixedPercentage[] tintArray) {
        this.check_orphaned();
        this.arraySetterHelper(tintArray, CTSystemColorImpl.TINT$0);
    }
    
    @Override
    public void setTintArray(final int i, final CTPositiveFixedPercentage tint) {
        this.generatedSetterHelperImpl(tint, CTSystemColorImpl.TINT$0, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTSystemColorImpl.TINT$0, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTSystemColorImpl.TINT$0);
            return target;
        }
    }
    
    @Override
    public void removeTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.TINT$0, i);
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
                    return CTSystemColorImpl.this.getShadeArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getShadeArray(i);
                    CTSystemColorImpl.this.setShadeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTSystemColorImpl.this.insertNewShade(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getShadeArray(i);
                    CTSystemColorImpl.this.removeShade(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfShadeArray();
                }
            }
            return new ShadeList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getShadeArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.SHADE$2, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getShadeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTSystemColorImpl.SHADE$2, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.SHADE$2);
        }
    }
    
    @Override
    public void setShadeArray(final CTPositiveFixedPercentage[] shadeArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadeArray, CTSystemColorImpl.SHADE$2);
    }
    
    @Override
    public void setShadeArray(final int i, final CTPositiveFixedPercentage shade) {
        this.generatedSetterHelperImpl(shade, CTSystemColorImpl.SHADE$2, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewShade(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTSystemColorImpl.SHADE$2, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewShade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTSystemColorImpl.SHADE$2);
            return target;
        }
    }
    
    @Override
    public void removeShade(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.SHADE$2, i);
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
                    return CTSystemColorImpl.this.getCompArray(i);
                }
                
                @Override
                public CTComplementTransform set(final int i, final CTComplementTransform o) {
                    final CTComplementTransform old = CTSystemColorImpl.this.getCompArray(i);
                    CTSystemColorImpl.this.setCompArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTComplementTransform o) {
                    CTSystemColorImpl.this.insertNewComp(i).set((XmlObject)o);
                }
                
                @Override
                public CTComplementTransform remove(final int i) {
                    final CTComplementTransform old = CTSystemColorImpl.this.getCompArray(i);
                    CTSystemColorImpl.this.removeComp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfCompArray();
                }
            }
            return new CompList();
        }
    }
    
    @Override
    public CTComplementTransform[] getCompArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.COMP$4, new CTComplementTransform[0]);
    }
    
    @Override
    public CTComplementTransform getCompArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().find_element_user(CTSystemColorImpl.COMP$4, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.COMP$4);
        }
    }
    
    @Override
    public void setCompArray(final CTComplementTransform[] compArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])compArray, CTSystemColorImpl.COMP$4);
    }
    
    @Override
    public void setCompArray(final int i, final CTComplementTransform comp) {
        this.generatedSetterHelperImpl((XmlObject)comp, CTSystemColorImpl.COMP$4, i, (short)2);
    }
    
    @Override
    public CTComplementTransform insertNewComp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().insert_element_user(CTSystemColorImpl.COMP$4, i);
            return target;
        }
    }
    
    @Override
    public CTComplementTransform addNewComp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComplementTransform target = null;
            target = (CTComplementTransform)this.get_store().add_element_user(CTSystemColorImpl.COMP$4);
            return target;
        }
    }
    
    @Override
    public void removeComp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.COMP$4, i);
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
                    return CTSystemColorImpl.this.getInvArray(i);
                }
                
                @Override
                public CTInverseTransform set(final int i, final CTInverseTransform o) {
                    final CTInverseTransform old = CTSystemColorImpl.this.getInvArray(i);
                    CTSystemColorImpl.this.setInvArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInverseTransform o) {
                    CTSystemColorImpl.this.insertNewInv(i).set((XmlObject)o);
                }
                
                @Override
                public CTInverseTransform remove(final int i) {
                    final CTInverseTransform old = CTSystemColorImpl.this.getInvArray(i);
                    CTSystemColorImpl.this.removeInv(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfInvArray();
                }
            }
            return new InvList();
        }
    }
    
    @Override
    public CTInverseTransform[] getInvArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.INV$6, new CTInverseTransform[0]);
    }
    
    @Override
    public CTInverseTransform getInvArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().find_element_user(CTSystemColorImpl.INV$6, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.INV$6);
        }
    }
    
    @Override
    public void setInvArray(final CTInverseTransform[] invArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])invArray, CTSystemColorImpl.INV$6);
    }
    
    @Override
    public void setInvArray(final int i, final CTInverseTransform inv) {
        this.generatedSetterHelperImpl((XmlObject)inv, CTSystemColorImpl.INV$6, i, (short)2);
    }
    
    @Override
    public CTInverseTransform insertNewInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().insert_element_user(CTSystemColorImpl.INV$6, i);
            return target;
        }
    }
    
    @Override
    public CTInverseTransform addNewInv() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseTransform target = null;
            target = (CTInverseTransform)this.get_store().add_element_user(CTSystemColorImpl.INV$6);
            return target;
        }
    }
    
    @Override
    public void removeInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.INV$6, i);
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
                    return CTSystemColorImpl.this.getGrayArray(i);
                }
                
                @Override
                public CTGrayscaleTransform set(final int i, final CTGrayscaleTransform o) {
                    final CTGrayscaleTransform old = CTSystemColorImpl.this.getGrayArray(i);
                    CTSystemColorImpl.this.setGrayArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGrayscaleTransform o) {
                    CTSystemColorImpl.this.insertNewGray(i).set((XmlObject)o);
                }
                
                @Override
                public CTGrayscaleTransform remove(final int i) {
                    final CTGrayscaleTransform old = CTSystemColorImpl.this.getGrayArray(i);
                    CTSystemColorImpl.this.removeGray(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfGrayArray();
                }
            }
            return new GrayList();
        }
    }
    
    @Override
    public CTGrayscaleTransform[] getGrayArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.GRAY$8, new CTGrayscaleTransform[0]);
    }
    
    @Override
    public CTGrayscaleTransform getGrayArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().find_element_user(CTSystemColorImpl.GRAY$8, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.GRAY$8);
        }
    }
    
    @Override
    public void setGrayArray(final CTGrayscaleTransform[] grayArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])grayArray, CTSystemColorImpl.GRAY$8);
    }
    
    @Override
    public void setGrayArray(final int i, final CTGrayscaleTransform gray) {
        this.generatedSetterHelperImpl((XmlObject)gray, CTSystemColorImpl.GRAY$8, i, (short)2);
    }
    
    @Override
    public CTGrayscaleTransform insertNewGray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().insert_element_user(CTSystemColorImpl.GRAY$8, i);
            return target;
        }
    }
    
    @Override
    public CTGrayscaleTransform addNewGray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleTransform target = null;
            target = (CTGrayscaleTransform)this.get_store().add_element_user(CTSystemColorImpl.GRAY$8);
            return target;
        }
    }
    
    @Override
    public void removeGray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.GRAY$8, i);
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
                    return CTSystemColorImpl.this.getAlphaArray(i);
                }
                
                @Override
                public CTPositiveFixedPercentage set(final int i, final CTPositiveFixedPercentage o) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getAlphaArray(i);
                    CTSystemColorImpl.this.setAlphaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedPercentage o) {
                    CTSystemColorImpl.this.insertNewAlpha(i).set(o);
                }
                
                @Override
                public CTPositiveFixedPercentage remove(final int i) {
                    final CTPositiveFixedPercentage old = CTSystemColorImpl.this.getAlphaArray(i);
                    CTSystemColorImpl.this.removeAlpha(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfAlphaArray();
                }
            }
            return new AlphaList();
        }
    }
    
    @Override
    public CTPositiveFixedPercentage[] getAlphaArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.ALPHA$10, new CTPositiveFixedPercentage[0]);
    }
    
    @Override
    public CTPositiveFixedPercentage getAlphaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().find_element_user(CTSystemColorImpl.ALPHA$10, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.ALPHA$10);
        }
    }
    
    @Override
    public void setAlphaArray(final CTPositiveFixedPercentage[] alphaArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaArray, CTSystemColorImpl.ALPHA$10);
    }
    
    @Override
    public void setAlphaArray(final int i, final CTPositiveFixedPercentage alpha) {
        this.generatedSetterHelperImpl(alpha, CTSystemColorImpl.ALPHA$10, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedPercentage insertNewAlpha(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().insert_element_user(CTSystemColorImpl.ALPHA$10, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedPercentage addNewAlpha() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedPercentage target = null;
            target = (CTPositiveFixedPercentage)this.get_store().add_element_user(CTSystemColorImpl.ALPHA$10);
            return target;
        }
    }
    
    @Override
    public void removeAlpha(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.ALPHA$10, i);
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
                    return CTSystemColorImpl.this.getAlphaOffArray(i);
                }
                
                @Override
                public CTFixedPercentage set(final int i, final CTFixedPercentage o) {
                    final CTFixedPercentage old = CTSystemColorImpl.this.getAlphaOffArray(i);
                    CTSystemColorImpl.this.setAlphaOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFixedPercentage o) {
                    CTSystemColorImpl.this.insertNewAlphaOff(i).set(o);
                }
                
                @Override
                public CTFixedPercentage remove(final int i) {
                    final CTFixedPercentage old = CTSystemColorImpl.this.getAlphaOffArray(i);
                    CTSystemColorImpl.this.removeAlphaOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfAlphaOffArray();
                }
            }
            return new AlphaOffList();
        }
    }
    
    @Override
    public CTFixedPercentage[] getAlphaOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.ALPHAOFF$12, new CTFixedPercentage[0]);
    }
    
    @Override
    public CTFixedPercentage getAlphaOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().find_element_user(CTSystemColorImpl.ALPHAOFF$12, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.ALPHAOFF$12);
        }
    }
    
    @Override
    public void setAlphaOffArray(final CTFixedPercentage[] alphaOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaOffArray, CTSystemColorImpl.ALPHAOFF$12);
    }
    
    @Override
    public void setAlphaOffArray(final int i, final CTFixedPercentage alphaOff) {
        this.generatedSetterHelperImpl(alphaOff, CTSystemColorImpl.ALPHAOFF$12, i, (short)2);
    }
    
    @Override
    public CTFixedPercentage insertNewAlphaOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().insert_element_user(CTSystemColorImpl.ALPHAOFF$12, i);
            return target;
        }
    }
    
    @Override
    public CTFixedPercentage addNewAlphaOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFixedPercentage target = null;
            target = (CTFixedPercentage)this.get_store().add_element_user(CTSystemColorImpl.ALPHAOFF$12);
            return target;
        }
    }
    
    @Override
    public void removeAlphaOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.ALPHAOFF$12, i);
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
                    return CTSystemColorImpl.this.getAlphaModArray(i);
                }
                
                @Override
                public CTPositivePercentage set(final int i, final CTPositivePercentage o) {
                    final CTPositivePercentage old = CTSystemColorImpl.this.getAlphaModArray(i);
                    CTSystemColorImpl.this.setAlphaModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositivePercentage o) {
                    CTSystemColorImpl.this.insertNewAlphaMod(i).set(o);
                }
                
                @Override
                public CTPositivePercentage remove(final int i) {
                    final CTPositivePercentage old = CTSystemColorImpl.this.getAlphaModArray(i);
                    CTSystemColorImpl.this.removeAlphaMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfAlphaModArray();
                }
            }
            return new AlphaModList();
        }
    }
    
    @Override
    public CTPositivePercentage[] getAlphaModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.ALPHAMOD$14, new CTPositivePercentage[0]);
    }
    
    @Override
    public CTPositivePercentage getAlphaModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().find_element_user(CTSystemColorImpl.ALPHAMOD$14, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.ALPHAMOD$14);
        }
    }
    
    @Override
    public void setAlphaModArray(final CTPositivePercentage[] alphaModArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaModArray, CTSystemColorImpl.ALPHAMOD$14);
    }
    
    @Override
    public void setAlphaModArray(final int i, final CTPositivePercentage alphaMod) {
        this.generatedSetterHelperImpl(alphaMod, CTSystemColorImpl.ALPHAMOD$14, i, (short)2);
    }
    
    @Override
    public CTPositivePercentage insertNewAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().insert_element_user(CTSystemColorImpl.ALPHAMOD$14, i);
            return target;
        }
    }
    
    @Override
    public CTPositivePercentage addNewAlphaMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().add_element_user(CTSystemColorImpl.ALPHAMOD$14);
            return target;
        }
    }
    
    @Override
    public void removeAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.ALPHAMOD$14, i);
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
                    return CTSystemColorImpl.this.getHueArray(i);
                }
                
                @Override
                public CTPositiveFixedAngle set(final int i, final CTPositiveFixedAngle o) {
                    final CTPositiveFixedAngle old = CTSystemColorImpl.this.getHueArray(i);
                    CTSystemColorImpl.this.setHueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositiveFixedAngle o) {
                    CTSystemColorImpl.this.insertNewHue(i).set((XmlObject)o);
                }
                
                @Override
                public CTPositiveFixedAngle remove(final int i) {
                    final CTPositiveFixedAngle old = CTSystemColorImpl.this.getHueArray(i);
                    CTSystemColorImpl.this.removeHue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfHueArray();
                }
            }
            return new HueList();
        }
    }
    
    @Override
    public CTPositiveFixedAngle[] getHueArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.HUE$16, new CTPositiveFixedAngle[0]);
    }
    
    @Override
    public CTPositiveFixedAngle getHueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().find_element_user(CTSystemColorImpl.HUE$16, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.HUE$16);
        }
    }
    
    @Override
    public void setHueArray(final CTPositiveFixedAngle[] hueArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hueArray, CTSystemColorImpl.HUE$16);
    }
    
    @Override
    public void setHueArray(final int i, final CTPositiveFixedAngle hue) {
        this.generatedSetterHelperImpl((XmlObject)hue, CTSystemColorImpl.HUE$16, i, (short)2);
    }
    
    @Override
    public CTPositiveFixedAngle insertNewHue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().insert_element_user(CTSystemColorImpl.HUE$16, i);
            return target;
        }
    }
    
    @Override
    public CTPositiveFixedAngle addNewHue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveFixedAngle target = null;
            target = (CTPositiveFixedAngle)this.get_store().add_element_user(CTSystemColorImpl.HUE$16);
            return target;
        }
    }
    
    @Override
    public void removeHue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.HUE$16, i);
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
                    return CTSystemColorImpl.this.getHueOffArray(i);
                }
                
                @Override
                public CTAngle set(final int i, final CTAngle o) {
                    final CTAngle old = CTSystemColorImpl.this.getHueOffArray(i);
                    CTSystemColorImpl.this.setHueOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAngle o) {
                    CTSystemColorImpl.this.insertNewHueOff(i).set((XmlObject)o);
                }
                
                @Override
                public CTAngle remove(final int i) {
                    final CTAngle old = CTSystemColorImpl.this.getHueOffArray(i);
                    CTSystemColorImpl.this.removeHueOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfHueOffArray();
                }
            }
            return new HueOffList();
        }
    }
    
    @Override
    public CTAngle[] getHueOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.HUEOFF$18, new CTAngle[0]);
    }
    
    @Override
    public CTAngle getHueOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().find_element_user(CTSystemColorImpl.HUEOFF$18, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.HUEOFF$18);
        }
    }
    
    @Override
    public void setHueOffArray(final CTAngle[] hueOffArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hueOffArray, CTSystemColorImpl.HUEOFF$18);
    }
    
    @Override
    public void setHueOffArray(final int i, final CTAngle hueOff) {
        this.generatedSetterHelperImpl((XmlObject)hueOff, CTSystemColorImpl.HUEOFF$18, i, (short)2);
    }
    
    @Override
    public CTAngle insertNewHueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().insert_element_user(CTSystemColorImpl.HUEOFF$18, i);
            return target;
        }
    }
    
    @Override
    public CTAngle addNewHueOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAngle target = null;
            target = (CTAngle)this.get_store().add_element_user(CTSystemColorImpl.HUEOFF$18);
            return target;
        }
    }
    
    @Override
    public void removeHueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.HUEOFF$18, i);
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
                    return CTSystemColorImpl.this.getHueModArray(i);
                }
                
                @Override
                public CTPositivePercentage set(final int i, final CTPositivePercentage o) {
                    final CTPositivePercentage old = CTSystemColorImpl.this.getHueModArray(i);
                    CTSystemColorImpl.this.setHueModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPositivePercentage o) {
                    CTSystemColorImpl.this.insertNewHueMod(i).set(o);
                }
                
                @Override
                public CTPositivePercentage remove(final int i) {
                    final CTPositivePercentage old = CTSystemColorImpl.this.getHueModArray(i);
                    CTSystemColorImpl.this.removeHueMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfHueModArray();
                }
            }
            return new HueModList();
        }
    }
    
    @Override
    public CTPositivePercentage[] getHueModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.HUEMOD$20, new CTPositivePercentage[0]);
    }
    
    @Override
    public CTPositivePercentage getHueModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().find_element_user(CTSystemColorImpl.HUEMOD$20, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.HUEMOD$20);
        }
    }
    
    @Override
    public void setHueModArray(final CTPositivePercentage[] hueModArray) {
        this.check_orphaned();
        this.arraySetterHelper(hueModArray, CTSystemColorImpl.HUEMOD$20);
    }
    
    @Override
    public void setHueModArray(final int i, final CTPositivePercentage hueMod) {
        this.generatedSetterHelperImpl(hueMod, CTSystemColorImpl.HUEMOD$20, i, (short)2);
    }
    
    @Override
    public CTPositivePercentage insertNewHueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().insert_element_user(CTSystemColorImpl.HUEMOD$20, i);
            return target;
        }
    }
    
    @Override
    public CTPositivePercentage addNewHueMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositivePercentage target = null;
            target = (CTPositivePercentage)this.get_store().add_element_user(CTSystemColorImpl.HUEMOD$20);
            return target;
        }
    }
    
    @Override
    public void removeHueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.HUEMOD$20, i);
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
                    return CTSystemColorImpl.this.getSatArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatArray(i);
                    CTSystemColorImpl.this.setSatArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewSat(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatArray(i);
                    CTSystemColorImpl.this.removeSat(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfSatArray();
                }
            }
            return new SatList();
        }
    }
    
    @Override
    public CTPercentage[] getSatArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.SAT$22, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.SAT$22, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.SAT$22);
        }
    }
    
    @Override
    public void setSatArray(final CTPercentage[] satArray) {
        this.check_orphaned();
        this.arraySetterHelper(satArray, CTSystemColorImpl.SAT$22);
    }
    
    @Override
    public void setSatArray(final int i, final CTPercentage sat) {
        this.generatedSetterHelperImpl(sat, CTSystemColorImpl.SAT$22, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSat(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.SAT$22, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.SAT$22);
            return target;
        }
    }
    
    @Override
    public void removeSat(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.SAT$22, i);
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
                    return CTSystemColorImpl.this.getSatOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatOffArray(i);
                    CTSystemColorImpl.this.setSatOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewSatOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatOffArray(i);
                    CTSystemColorImpl.this.removeSatOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfSatOffArray();
                }
            }
            return new SatOffList();
        }
    }
    
    @Override
    public CTPercentage[] getSatOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.SATOFF$24, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.SATOFF$24, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.SATOFF$24);
        }
    }
    
    @Override
    public void setSatOffArray(final CTPercentage[] satOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(satOffArray, CTSystemColorImpl.SATOFF$24);
    }
    
    @Override
    public void setSatOffArray(final int i, final CTPercentage satOff) {
        this.generatedSetterHelperImpl(satOff, CTSystemColorImpl.SATOFF$24, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSatOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.SATOFF$24, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSatOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.SATOFF$24);
            return target;
        }
    }
    
    @Override
    public void removeSatOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.SATOFF$24, i);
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
                    return CTSystemColorImpl.this.getSatModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatModArray(i);
                    CTSystemColorImpl.this.setSatModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewSatMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getSatModArray(i);
                    CTSystemColorImpl.this.removeSatMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfSatModArray();
                }
            }
            return new SatModList();
        }
    }
    
    @Override
    public CTPercentage[] getSatModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.SATMOD$26, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getSatModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.SATMOD$26, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.SATMOD$26);
        }
    }
    
    @Override
    public void setSatModArray(final CTPercentage[] satModArray) {
        this.check_orphaned();
        this.arraySetterHelper(satModArray, CTSystemColorImpl.SATMOD$26);
    }
    
    @Override
    public void setSatModArray(final int i, final CTPercentage satMod) {
        this.generatedSetterHelperImpl(satMod, CTSystemColorImpl.SATMOD$26, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewSatMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.SATMOD$26, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewSatMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.SATMOD$26);
            return target;
        }
    }
    
    @Override
    public void removeSatMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.SATMOD$26, i);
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
                    return CTSystemColorImpl.this.getLumArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumArray(i);
                    CTSystemColorImpl.this.setLumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewLum(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumArray(i);
                    CTSystemColorImpl.this.removeLum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfLumArray();
                }
            }
            return new LumList();
        }
    }
    
    @Override
    public CTPercentage[] getLumArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.LUM$28, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.LUM$28, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.LUM$28);
        }
    }
    
    @Override
    public void setLumArray(final CTPercentage[] lumArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumArray, CTSystemColorImpl.LUM$28);
    }
    
    @Override
    public void setLumArray(final int i, final CTPercentage lum) {
        this.generatedSetterHelperImpl(lum, CTSystemColorImpl.LUM$28, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.LUM$28, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.LUM$28);
            return target;
        }
    }
    
    @Override
    public void removeLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.LUM$28, i);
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
                    return CTSystemColorImpl.this.getLumOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumOffArray(i);
                    CTSystemColorImpl.this.setLumOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewLumOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumOffArray(i);
                    CTSystemColorImpl.this.removeLumOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfLumOffArray();
                }
            }
            return new LumOffList();
        }
    }
    
    @Override
    public CTPercentage[] getLumOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.LUMOFF$30, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.LUMOFF$30, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.LUMOFF$30);
        }
    }
    
    @Override
    public void setLumOffArray(final CTPercentage[] lumOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumOffArray, CTSystemColorImpl.LUMOFF$30);
    }
    
    @Override
    public void setLumOffArray(final int i, final CTPercentage lumOff) {
        this.generatedSetterHelperImpl(lumOff, CTSystemColorImpl.LUMOFF$30, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLumOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.LUMOFF$30, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLumOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.LUMOFF$30);
            return target;
        }
    }
    
    @Override
    public void removeLumOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.LUMOFF$30, i);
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
                    return CTSystemColorImpl.this.getLumModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumModArray(i);
                    CTSystemColorImpl.this.setLumModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewLumMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getLumModArray(i);
                    CTSystemColorImpl.this.removeLumMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfLumModArray();
                }
            }
            return new LumModList();
        }
    }
    
    @Override
    public CTPercentage[] getLumModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.LUMMOD$32, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getLumModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.LUMMOD$32, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.LUMMOD$32);
        }
    }
    
    @Override
    public void setLumModArray(final CTPercentage[] lumModArray) {
        this.check_orphaned();
        this.arraySetterHelper(lumModArray, CTSystemColorImpl.LUMMOD$32);
    }
    
    @Override
    public void setLumModArray(final int i, final CTPercentage lumMod) {
        this.generatedSetterHelperImpl(lumMod, CTSystemColorImpl.LUMMOD$32, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewLumMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.LUMMOD$32, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewLumMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.LUMMOD$32);
            return target;
        }
    }
    
    @Override
    public void removeLumMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.LUMMOD$32, i);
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
                    return CTSystemColorImpl.this.getRedArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedArray(i);
                    CTSystemColorImpl.this.setRedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewRed(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedArray(i);
                    CTSystemColorImpl.this.removeRed(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfRedArray();
                }
            }
            return new RedList();
        }
    }
    
    @Override
    public CTPercentage[] getRedArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.RED$34, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.RED$34, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.RED$34);
        }
    }
    
    @Override
    public void setRedArray(final CTPercentage[] redArray) {
        this.check_orphaned();
        this.arraySetterHelper(redArray, CTSystemColorImpl.RED$34);
    }
    
    @Override
    public void setRedArray(final int i, final CTPercentage red) {
        this.generatedSetterHelperImpl(red, CTSystemColorImpl.RED$34, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRed(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.RED$34, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.RED$34);
            return target;
        }
    }
    
    @Override
    public void removeRed(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.RED$34, i);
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
                    return CTSystemColorImpl.this.getRedOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedOffArray(i);
                    CTSystemColorImpl.this.setRedOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewRedOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedOffArray(i);
                    CTSystemColorImpl.this.removeRedOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfRedOffArray();
                }
            }
            return new RedOffList();
        }
    }
    
    @Override
    public CTPercentage[] getRedOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.REDOFF$36, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.REDOFF$36, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.REDOFF$36);
        }
    }
    
    @Override
    public void setRedOffArray(final CTPercentage[] redOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(redOffArray, CTSystemColorImpl.REDOFF$36);
    }
    
    @Override
    public void setRedOffArray(final int i, final CTPercentage redOff) {
        this.generatedSetterHelperImpl(redOff, CTSystemColorImpl.REDOFF$36, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRedOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.REDOFF$36, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRedOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.REDOFF$36);
            return target;
        }
    }
    
    @Override
    public void removeRedOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.REDOFF$36, i);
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
                    return CTSystemColorImpl.this.getRedModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedModArray(i);
                    CTSystemColorImpl.this.setRedModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewRedMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getRedModArray(i);
                    CTSystemColorImpl.this.removeRedMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfRedModArray();
                }
            }
            return new RedModList();
        }
    }
    
    @Override
    public CTPercentage[] getRedModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.REDMOD$38, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getRedModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.REDMOD$38, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.REDMOD$38);
        }
    }
    
    @Override
    public void setRedModArray(final CTPercentage[] redModArray) {
        this.check_orphaned();
        this.arraySetterHelper(redModArray, CTSystemColorImpl.REDMOD$38);
    }
    
    @Override
    public void setRedModArray(final int i, final CTPercentage redMod) {
        this.generatedSetterHelperImpl(redMod, CTSystemColorImpl.REDMOD$38, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewRedMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.REDMOD$38, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewRedMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.REDMOD$38);
            return target;
        }
    }
    
    @Override
    public void removeRedMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.REDMOD$38, i);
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
                    return CTSystemColorImpl.this.getGreenArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenArray(i);
                    CTSystemColorImpl.this.setGreenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewGreen(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenArray(i);
                    CTSystemColorImpl.this.removeGreen(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfGreenArray();
                }
            }
            return new GreenList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.GREEN$40, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.GREEN$40, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.GREEN$40);
        }
    }
    
    @Override
    public void setGreenArray(final CTPercentage[] greenArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenArray, CTSystemColorImpl.GREEN$40);
    }
    
    @Override
    public void setGreenArray(final int i, final CTPercentage green) {
        this.generatedSetterHelperImpl(green, CTSystemColorImpl.GREEN$40, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.GREEN$40, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.GREEN$40);
            return target;
        }
    }
    
    @Override
    public void removeGreen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.GREEN$40, i);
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
                    return CTSystemColorImpl.this.getGreenOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenOffArray(i);
                    CTSystemColorImpl.this.setGreenOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewGreenOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenOffArray(i);
                    CTSystemColorImpl.this.removeGreenOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfGreenOffArray();
                }
            }
            return new GreenOffList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.GREENOFF$42, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.GREENOFF$42, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.GREENOFF$42);
        }
    }
    
    @Override
    public void setGreenOffArray(final CTPercentage[] greenOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenOffArray, CTSystemColorImpl.GREENOFF$42);
    }
    
    @Override
    public void setGreenOffArray(final int i, final CTPercentage greenOff) {
        this.generatedSetterHelperImpl(greenOff, CTSystemColorImpl.GREENOFF$42, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreenOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.GREENOFF$42, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreenOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.GREENOFF$42);
            return target;
        }
    }
    
    @Override
    public void removeGreenOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.GREENOFF$42, i);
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
                    return CTSystemColorImpl.this.getGreenModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenModArray(i);
                    CTSystemColorImpl.this.setGreenModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewGreenMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getGreenModArray(i);
                    CTSystemColorImpl.this.removeGreenMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfGreenModArray();
                }
            }
            return new GreenModList();
        }
    }
    
    @Override
    public CTPercentage[] getGreenModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.GREENMOD$44, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getGreenModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.GREENMOD$44, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.GREENMOD$44);
        }
    }
    
    @Override
    public void setGreenModArray(final CTPercentage[] greenModArray) {
        this.check_orphaned();
        this.arraySetterHelper(greenModArray, CTSystemColorImpl.GREENMOD$44);
    }
    
    @Override
    public void setGreenModArray(final int i, final CTPercentage greenMod) {
        this.generatedSetterHelperImpl(greenMod, CTSystemColorImpl.GREENMOD$44, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewGreenMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.GREENMOD$44, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewGreenMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.GREENMOD$44);
            return target;
        }
    }
    
    @Override
    public void removeGreenMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.GREENMOD$44, i);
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
                    return CTSystemColorImpl.this.getBlueArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueArray(i);
                    CTSystemColorImpl.this.setBlueArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewBlue(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueArray(i);
                    CTSystemColorImpl.this.removeBlue(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfBlueArray();
                }
            }
            return new BlueList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.BLUE$46, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.BLUE$46, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.BLUE$46);
        }
    }
    
    @Override
    public void setBlueArray(final CTPercentage[] blueArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueArray, CTSystemColorImpl.BLUE$46);
    }
    
    @Override
    public void setBlueArray(final int i, final CTPercentage blue) {
        this.generatedSetterHelperImpl(blue, CTSystemColorImpl.BLUE$46, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.BLUE$46, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.BLUE$46);
            return target;
        }
    }
    
    @Override
    public void removeBlue(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.BLUE$46, i);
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
                    return CTSystemColorImpl.this.getBlueOffArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueOffArray(i);
                    CTSystemColorImpl.this.setBlueOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewBlueOff(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueOffArray(i);
                    CTSystemColorImpl.this.removeBlueOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfBlueOffArray();
                }
            }
            return new BlueOffList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueOffArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.BLUEOFF$48, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.BLUEOFF$48, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.BLUEOFF$48);
        }
    }
    
    @Override
    public void setBlueOffArray(final CTPercentage[] blueOffArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueOffArray, CTSystemColorImpl.BLUEOFF$48);
    }
    
    @Override
    public void setBlueOffArray(final int i, final CTPercentage blueOff) {
        this.generatedSetterHelperImpl(blueOff, CTSystemColorImpl.BLUEOFF$48, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.BLUEOFF$48, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlueOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.BLUEOFF$48);
            return target;
        }
    }
    
    @Override
    public void removeBlueOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.BLUEOFF$48, i);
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
                    return CTSystemColorImpl.this.getBlueModArray(i);
                }
                
                @Override
                public CTPercentage set(final int i, final CTPercentage o) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueModArray(i);
                    CTSystemColorImpl.this.setBlueModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPercentage o) {
                    CTSystemColorImpl.this.insertNewBlueMod(i).set(o);
                }
                
                @Override
                public CTPercentage remove(final int i) {
                    final CTPercentage old = CTSystemColorImpl.this.getBlueModArray(i);
                    CTSystemColorImpl.this.removeBlueMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfBlueModArray();
                }
            }
            return new BlueModList();
        }
    }
    
    @Override
    public CTPercentage[] getBlueModArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.BLUEMOD$50, new CTPercentage[0]);
    }
    
    @Override
    public CTPercentage getBlueModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().find_element_user(CTSystemColorImpl.BLUEMOD$50, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.BLUEMOD$50);
        }
    }
    
    @Override
    public void setBlueModArray(final CTPercentage[] blueModArray) {
        this.check_orphaned();
        this.arraySetterHelper(blueModArray, CTSystemColorImpl.BLUEMOD$50);
    }
    
    @Override
    public void setBlueModArray(final int i, final CTPercentage blueMod) {
        this.generatedSetterHelperImpl(blueMod, CTSystemColorImpl.BLUEMOD$50, i, (short)2);
    }
    
    @Override
    public CTPercentage insertNewBlueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().insert_element_user(CTSystemColorImpl.BLUEMOD$50, i);
            return target;
        }
    }
    
    @Override
    public CTPercentage addNewBlueMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPercentage target = null;
            target = (CTPercentage)this.get_store().add_element_user(CTSystemColorImpl.BLUEMOD$50);
            return target;
        }
    }
    
    @Override
    public void removeBlueMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.BLUEMOD$50, i);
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
                    return CTSystemColorImpl.this.getGammaArray(i);
                }
                
                @Override
                public CTGammaTransform set(final int i, final CTGammaTransform o) {
                    final CTGammaTransform old = CTSystemColorImpl.this.getGammaArray(i);
                    CTSystemColorImpl.this.setGammaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGammaTransform o) {
                    CTSystemColorImpl.this.insertNewGamma(i).set((XmlObject)o);
                }
                
                @Override
                public CTGammaTransform remove(final int i) {
                    final CTGammaTransform old = CTSystemColorImpl.this.getGammaArray(i);
                    CTSystemColorImpl.this.removeGamma(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfGammaArray();
                }
            }
            return new GammaList();
        }
    }
    
    @Override
    public CTGammaTransform[] getGammaArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.GAMMA$52, new CTGammaTransform[0]);
    }
    
    @Override
    public CTGammaTransform getGammaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().find_element_user(CTSystemColorImpl.GAMMA$52, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.GAMMA$52);
        }
    }
    
    @Override
    public void setGammaArray(final CTGammaTransform[] gammaArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])gammaArray, CTSystemColorImpl.GAMMA$52);
    }
    
    @Override
    public void setGammaArray(final int i, final CTGammaTransform gamma) {
        this.generatedSetterHelperImpl((XmlObject)gamma, CTSystemColorImpl.GAMMA$52, i, (short)2);
    }
    
    @Override
    public CTGammaTransform insertNewGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().insert_element_user(CTSystemColorImpl.GAMMA$52, i);
            return target;
        }
    }
    
    @Override
    public CTGammaTransform addNewGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGammaTransform target = null;
            target = (CTGammaTransform)this.get_store().add_element_user(CTSystemColorImpl.GAMMA$52);
            return target;
        }
    }
    
    @Override
    public void removeGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.GAMMA$52, i);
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
                    return CTSystemColorImpl.this.getInvGammaArray(i);
                }
                
                @Override
                public CTInverseGammaTransform set(final int i, final CTInverseGammaTransform o) {
                    final CTInverseGammaTransform old = CTSystemColorImpl.this.getInvGammaArray(i);
                    CTSystemColorImpl.this.setInvGammaArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInverseGammaTransform o) {
                    CTSystemColorImpl.this.insertNewInvGamma(i).set((XmlObject)o);
                }
                
                @Override
                public CTInverseGammaTransform remove(final int i) {
                    final CTInverseGammaTransform old = CTSystemColorImpl.this.getInvGammaArray(i);
                    CTSystemColorImpl.this.removeInvGamma(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSystemColorImpl.this.sizeOfInvGammaArray();
                }
            }
            return new InvGammaList();
        }
    }
    
    @Override
    public CTInverseGammaTransform[] getInvGammaArray() {
        return this.getXmlObjectArray(CTSystemColorImpl.INVGAMMA$54, new CTInverseGammaTransform[0]);
    }
    
    @Override
    public CTInverseGammaTransform getInvGammaArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().find_element_user(CTSystemColorImpl.INVGAMMA$54, i);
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
            return this.get_store().count_elements(CTSystemColorImpl.INVGAMMA$54);
        }
    }
    
    @Override
    public void setInvGammaArray(final CTInverseGammaTransform[] invGammaArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])invGammaArray, CTSystemColorImpl.INVGAMMA$54);
    }
    
    @Override
    public void setInvGammaArray(final int i, final CTInverseGammaTransform invGamma) {
        this.generatedSetterHelperImpl((XmlObject)invGamma, CTSystemColorImpl.INVGAMMA$54, i, (short)2);
    }
    
    @Override
    public CTInverseGammaTransform insertNewInvGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().insert_element_user(CTSystemColorImpl.INVGAMMA$54, i);
            return target;
        }
    }
    
    @Override
    public CTInverseGammaTransform addNewInvGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInverseGammaTransform target = null;
            target = (CTInverseGammaTransform)this.get_store().add_element_user(CTSystemColorImpl.INVGAMMA$54);
            return target;
        }
    }
    
    @Override
    public void removeInvGamma(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSystemColorImpl.INVGAMMA$54, i);
        }
    }
    
    @Override
    public STSystemColorVal.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSystemColorImpl.VAL$56);
            if (target == null) {
                return null;
            }
            return (STSystemColorVal.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSystemColorVal xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSystemColorVal target = null;
            target = (STSystemColorVal)this.get_store().find_attribute_user(CTSystemColorImpl.VAL$56);
            return target;
        }
    }
    
    @Override
    public void setVal(final STSystemColorVal.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSystemColorImpl.VAL$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSystemColorImpl.VAL$56);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STSystemColorVal val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSystemColorVal target = null;
            target = (STSystemColorVal)this.get_store().find_attribute_user(CTSystemColorImpl.VAL$56);
            if (target == null) {
                target = (STSystemColorVal)this.get_store().add_attribute_user(CTSystemColorImpl.VAL$56);
            }
            target.set(val);
        }
    }
    
    @Override
    public byte[] getLastClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSystemColorImpl.LASTCLR$58);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STHexColorRGB xgetLastClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColorRGB target = null;
            target = (STHexColorRGB)this.get_store().find_attribute_user(CTSystemColorImpl.LASTCLR$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetLastClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSystemColorImpl.LASTCLR$58) != null;
        }
    }
    
    @Override
    public void setLastClr(final byte[] lastClr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSystemColorImpl.LASTCLR$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSystemColorImpl.LASTCLR$58);
            }
            target.setByteArrayValue(lastClr);
        }
    }
    
    @Override
    public void xsetLastClr(final STHexColorRGB lastClr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHexColorRGB target = null;
            target = (STHexColorRGB)this.get_store().find_attribute_user(CTSystemColorImpl.LASTCLR$58);
            if (target == null) {
                target = (STHexColorRGB)this.get_store().add_attribute_user(CTSystemColorImpl.LASTCLR$58);
            }
            target.set(lastClr);
        }
    }
    
    @Override
    public void unsetLastClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSystemColorImpl.LASTCLR$58);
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
        VAL$56 = new QName("", "val");
        LASTCLR$58 = new QName("", "lastClr");
    }
}
