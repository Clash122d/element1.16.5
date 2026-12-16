// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STBlipCompression;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTintEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLuminanceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHSLEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGrayscaleEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillOverlayEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDuotoneEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorReplaceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorChangeEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlurEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBiLevelEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaReplaceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaModulateFixedEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaModulateEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaInverseEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaFloorEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaCeilingEffect;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaBiLevelEffect;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlip;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBlipImpl extends XmlComplexContentImpl implements CTBlip
{
    private static final long serialVersionUID = 1L;
    private static final QName ALPHABILEVEL$0;
    private static final QName ALPHACEILING$2;
    private static final QName ALPHAFLOOR$4;
    private static final QName ALPHAINV$6;
    private static final QName ALPHAMOD$8;
    private static final QName ALPHAMODFIX$10;
    private static final QName ALPHAREPL$12;
    private static final QName BILEVEL$14;
    private static final QName BLUR$16;
    private static final QName CLRCHANGE$18;
    private static final QName CLRREPL$20;
    private static final QName DUOTONE$22;
    private static final QName FILLOVERLAY$24;
    private static final QName GRAYSCL$26;
    private static final QName HSL$28;
    private static final QName LUM$30;
    private static final QName TINT$32;
    private static final QName EXTLST$34;
    private static final QName EMBED$36;
    private static final QName LINK$38;
    private static final QName CSTATE$40;
    
    public CTBlipImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTAlphaBiLevelEffect> getAlphaBiLevelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaBiLevelList extends AbstractList<CTAlphaBiLevelEffect>
            {
                @Override
                public CTAlphaBiLevelEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaBiLevelArray(i);
                }
                
                @Override
                public CTAlphaBiLevelEffect set(final int i, final CTAlphaBiLevelEffect o) {
                    final CTAlphaBiLevelEffect old = CTBlipImpl.this.getAlphaBiLevelArray(i);
                    CTBlipImpl.this.setAlphaBiLevelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaBiLevelEffect o) {
                    CTBlipImpl.this.insertNewAlphaBiLevel(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaBiLevelEffect remove(final int i) {
                    final CTAlphaBiLevelEffect old = CTBlipImpl.this.getAlphaBiLevelArray(i);
                    CTBlipImpl.this.removeAlphaBiLevel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaBiLevelArray();
                }
            }
            return new AlphaBiLevelList();
        }
    }
    
    @Override
    public CTAlphaBiLevelEffect[] getAlphaBiLevelArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHABILEVEL$0, new CTAlphaBiLevelEffect[0]);
    }
    
    @Override
    public CTAlphaBiLevelEffect getAlphaBiLevelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().find_element_user(CTBlipImpl.ALPHABILEVEL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaBiLevelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHABILEVEL$0);
        }
    }
    
    @Override
    public void setAlphaBiLevelArray(final CTAlphaBiLevelEffect[] alphaBiLevelArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaBiLevelArray, CTBlipImpl.ALPHABILEVEL$0);
    }
    
    @Override
    public void setAlphaBiLevelArray(final int i, final CTAlphaBiLevelEffect alphaBiLevel) {
        this.generatedSetterHelperImpl((XmlObject)alphaBiLevel, CTBlipImpl.ALPHABILEVEL$0, i, (short)2);
    }
    
    @Override
    public CTAlphaBiLevelEffect insertNewAlphaBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHABILEVEL$0, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaBiLevelEffect addNewAlphaBiLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().add_element_user(CTBlipImpl.ALPHABILEVEL$0);
            return target;
        }
    }
    
    @Override
    public void removeAlphaBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHABILEVEL$0, i);
        }
    }
    
    @Override
    public List<CTAlphaCeilingEffect> getAlphaCeilingList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaCeilingList extends AbstractList<CTAlphaCeilingEffect>
            {
                @Override
                public CTAlphaCeilingEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaCeilingArray(i);
                }
                
                @Override
                public CTAlphaCeilingEffect set(final int i, final CTAlphaCeilingEffect o) {
                    final CTAlphaCeilingEffect old = CTBlipImpl.this.getAlphaCeilingArray(i);
                    CTBlipImpl.this.setAlphaCeilingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaCeilingEffect o) {
                    CTBlipImpl.this.insertNewAlphaCeiling(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaCeilingEffect remove(final int i) {
                    final CTAlphaCeilingEffect old = CTBlipImpl.this.getAlphaCeilingArray(i);
                    CTBlipImpl.this.removeAlphaCeiling(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaCeilingArray();
                }
            }
            return new AlphaCeilingList();
        }
    }
    
    @Override
    public CTAlphaCeilingEffect[] getAlphaCeilingArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHACEILING$2, new CTAlphaCeilingEffect[0]);
    }
    
    @Override
    public CTAlphaCeilingEffect getAlphaCeilingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().find_element_user(CTBlipImpl.ALPHACEILING$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaCeilingArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHACEILING$2);
        }
    }
    
    @Override
    public void setAlphaCeilingArray(final CTAlphaCeilingEffect[] alphaCeilingArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaCeilingArray, CTBlipImpl.ALPHACEILING$2);
    }
    
    @Override
    public void setAlphaCeilingArray(final int i, final CTAlphaCeilingEffect alphaCeiling) {
        this.generatedSetterHelperImpl((XmlObject)alphaCeiling, CTBlipImpl.ALPHACEILING$2, i, (short)2);
    }
    
    @Override
    public CTAlphaCeilingEffect insertNewAlphaCeiling(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHACEILING$2, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaCeilingEffect addNewAlphaCeiling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().add_element_user(CTBlipImpl.ALPHACEILING$2);
            return target;
        }
    }
    
    @Override
    public void removeAlphaCeiling(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHACEILING$2, i);
        }
    }
    
    @Override
    public List<CTAlphaFloorEffect> getAlphaFloorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaFloorList extends AbstractList<CTAlphaFloorEffect>
            {
                @Override
                public CTAlphaFloorEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaFloorArray(i);
                }
                
                @Override
                public CTAlphaFloorEffect set(final int i, final CTAlphaFloorEffect o) {
                    final CTAlphaFloorEffect old = CTBlipImpl.this.getAlphaFloorArray(i);
                    CTBlipImpl.this.setAlphaFloorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaFloorEffect o) {
                    CTBlipImpl.this.insertNewAlphaFloor(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaFloorEffect remove(final int i) {
                    final CTAlphaFloorEffect old = CTBlipImpl.this.getAlphaFloorArray(i);
                    CTBlipImpl.this.removeAlphaFloor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaFloorArray();
                }
            }
            return new AlphaFloorList();
        }
    }
    
    @Override
    public CTAlphaFloorEffect[] getAlphaFloorArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHAFLOOR$4, new CTAlphaFloorEffect[0]);
    }
    
    @Override
    public CTAlphaFloorEffect getAlphaFloorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().find_element_user(CTBlipImpl.ALPHAFLOOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaFloorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHAFLOOR$4);
        }
    }
    
    @Override
    public void setAlphaFloorArray(final CTAlphaFloorEffect[] alphaFloorArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaFloorArray, CTBlipImpl.ALPHAFLOOR$4);
    }
    
    @Override
    public void setAlphaFloorArray(final int i, final CTAlphaFloorEffect alphaFloor) {
        this.generatedSetterHelperImpl((XmlObject)alphaFloor, CTBlipImpl.ALPHAFLOOR$4, i, (short)2);
    }
    
    @Override
    public CTAlphaFloorEffect insertNewAlphaFloor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHAFLOOR$4, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaFloorEffect addNewAlphaFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().add_element_user(CTBlipImpl.ALPHAFLOOR$4);
            return target;
        }
    }
    
    @Override
    public void removeAlphaFloor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHAFLOOR$4, i);
        }
    }
    
    @Override
    public List<CTAlphaInverseEffect> getAlphaInvList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaInvList extends AbstractList<CTAlphaInverseEffect>
            {
                @Override
                public CTAlphaInverseEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaInvArray(i);
                }
                
                @Override
                public CTAlphaInverseEffect set(final int i, final CTAlphaInverseEffect o) {
                    final CTAlphaInverseEffect old = CTBlipImpl.this.getAlphaInvArray(i);
                    CTBlipImpl.this.setAlphaInvArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaInverseEffect o) {
                    CTBlipImpl.this.insertNewAlphaInv(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaInverseEffect remove(final int i) {
                    final CTAlphaInverseEffect old = CTBlipImpl.this.getAlphaInvArray(i);
                    CTBlipImpl.this.removeAlphaInv(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaInvArray();
                }
            }
            return new AlphaInvList();
        }
    }
    
    @Override
    public CTAlphaInverseEffect[] getAlphaInvArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHAINV$6, new CTAlphaInverseEffect[0]);
    }
    
    @Override
    public CTAlphaInverseEffect getAlphaInvArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().find_element_user(CTBlipImpl.ALPHAINV$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaInvArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHAINV$6);
        }
    }
    
    @Override
    public void setAlphaInvArray(final CTAlphaInverseEffect[] alphaInvArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaInvArray, CTBlipImpl.ALPHAINV$6);
    }
    
    @Override
    public void setAlphaInvArray(final int i, final CTAlphaInverseEffect alphaInv) {
        this.generatedSetterHelperImpl((XmlObject)alphaInv, CTBlipImpl.ALPHAINV$6, i, (short)2);
    }
    
    @Override
    public CTAlphaInverseEffect insertNewAlphaInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHAINV$6, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaInverseEffect addNewAlphaInv() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().add_element_user(CTBlipImpl.ALPHAINV$6);
            return target;
        }
    }
    
    @Override
    public void removeAlphaInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHAINV$6, i);
        }
    }
    
    @Override
    public List<CTAlphaModulateEffect> getAlphaModList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaModList extends AbstractList<CTAlphaModulateEffect>
            {
                @Override
                public CTAlphaModulateEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaModArray(i);
                }
                
                @Override
                public CTAlphaModulateEffect set(final int i, final CTAlphaModulateEffect o) {
                    final CTAlphaModulateEffect old = CTBlipImpl.this.getAlphaModArray(i);
                    CTBlipImpl.this.setAlphaModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaModulateEffect o) {
                    CTBlipImpl.this.insertNewAlphaMod(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaModulateEffect remove(final int i) {
                    final CTAlphaModulateEffect old = CTBlipImpl.this.getAlphaModArray(i);
                    CTBlipImpl.this.removeAlphaMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaModArray();
                }
            }
            return new AlphaModList();
        }
    }
    
    @Override
    public CTAlphaModulateEffect[] getAlphaModArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHAMOD$8, new CTAlphaModulateEffect[0]);
    }
    
    @Override
    public CTAlphaModulateEffect getAlphaModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().find_element_user(CTBlipImpl.ALPHAMOD$8, i);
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
            return this.get_store().count_elements(CTBlipImpl.ALPHAMOD$8);
        }
    }
    
    @Override
    public void setAlphaModArray(final CTAlphaModulateEffect[] alphaModArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaModArray, CTBlipImpl.ALPHAMOD$8);
    }
    
    @Override
    public void setAlphaModArray(final int i, final CTAlphaModulateEffect alphaMod) {
        this.generatedSetterHelperImpl((XmlObject)alphaMod, CTBlipImpl.ALPHAMOD$8, i, (short)2);
    }
    
    @Override
    public CTAlphaModulateEffect insertNewAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHAMOD$8, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaModulateEffect addNewAlphaMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().add_element_user(CTBlipImpl.ALPHAMOD$8);
            return target;
        }
    }
    
    @Override
    public void removeAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHAMOD$8, i);
        }
    }
    
    @Override
    public List<CTAlphaModulateFixedEffect> getAlphaModFixList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaModFixList extends AbstractList<CTAlphaModulateFixedEffect>
            {
                @Override
                public CTAlphaModulateFixedEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaModFixArray(i);
                }
                
                @Override
                public CTAlphaModulateFixedEffect set(final int i, final CTAlphaModulateFixedEffect o) {
                    final CTAlphaModulateFixedEffect old = CTBlipImpl.this.getAlphaModFixArray(i);
                    CTBlipImpl.this.setAlphaModFixArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaModulateFixedEffect o) {
                    CTBlipImpl.this.insertNewAlphaModFix(i).set(o);
                }
                
                @Override
                public CTAlphaModulateFixedEffect remove(final int i) {
                    final CTAlphaModulateFixedEffect old = CTBlipImpl.this.getAlphaModFixArray(i);
                    CTBlipImpl.this.removeAlphaModFix(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaModFixArray();
                }
            }
            return new AlphaModFixList();
        }
    }
    
    @Override
    public CTAlphaModulateFixedEffect[] getAlphaModFixArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHAMODFIX$10, new CTAlphaModulateFixedEffect[0]);
    }
    
    @Override
    public CTAlphaModulateFixedEffect getAlphaModFixArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().find_element_user(CTBlipImpl.ALPHAMODFIX$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaModFixArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHAMODFIX$10);
        }
    }
    
    @Override
    public void setAlphaModFixArray(final CTAlphaModulateFixedEffect[] alphaModFixArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaModFixArray, CTBlipImpl.ALPHAMODFIX$10);
    }
    
    @Override
    public void setAlphaModFixArray(final int i, final CTAlphaModulateFixedEffect alphaModFix) {
        this.generatedSetterHelperImpl(alphaModFix, CTBlipImpl.ALPHAMODFIX$10, i, (short)2);
    }
    
    @Override
    public CTAlphaModulateFixedEffect insertNewAlphaModFix(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHAMODFIX$10, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaModulateFixedEffect addNewAlphaModFix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().add_element_user(CTBlipImpl.ALPHAMODFIX$10);
            return target;
        }
    }
    
    @Override
    public void removeAlphaModFix(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHAMODFIX$10, i);
        }
    }
    
    @Override
    public List<CTAlphaReplaceEffect> getAlphaReplList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaReplList extends AbstractList<CTAlphaReplaceEffect>
            {
                @Override
                public CTAlphaReplaceEffect get(final int i) {
                    return CTBlipImpl.this.getAlphaReplArray(i);
                }
                
                @Override
                public CTAlphaReplaceEffect set(final int i, final CTAlphaReplaceEffect o) {
                    final CTAlphaReplaceEffect old = CTBlipImpl.this.getAlphaReplArray(i);
                    CTBlipImpl.this.setAlphaReplArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaReplaceEffect o) {
                    CTBlipImpl.this.insertNewAlphaRepl(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaReplaceEffect remove(final int i) {
                    final CTAlphaReplaceEffect old = CTBlipImpl.this.getAlphaReplArray(i);
                    CTBlipImpl.this.removeAlphaRepl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfAlphaReplArray();
                }
            }
            return new AlphaReplList();
        }
    }
    
    @Override
    public CTAlphaReplaceEffect[] getAlphaReplArray() {
        return this.getXmlObjectArray(CTBlipImpl.ALPHAREPL$12, new CTAlphaReplaceEffect[0]);
    }
    
    @Override
    public CTAlphaReplaceEffect getAlphaReplArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().find_element_user(CTBlipImpl.ALPHAREPL$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaReplArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.ALPHAREPL$12);
        }
    }
    
    @Override
    public void setAlphaReplArray(final CTAlphaReplaceEffect[] alphaReplArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaReplArray, CTBlipImpl.ALPHAREPL$12);
    }
    
    @Override
    public void setAlphaReplArray(final int i, final CTAlphaReplaceEffect alphaRepl) {
        this.generatedSetterHelperImpl((XmlObject)alphaRepl, CTBlipImpl.ALPHAREPL$12, i, (short)2);
    }
    
    @Override
    public CTAlphaReplaceEffect insertNewAlphaRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().insert_element_user(CTBlipImpl.ALPHAREPL$12, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaReplaceEffect addNewAlphaRepl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().add_element_user(CTBlipImpl.ALPHAREPL$12);
            return target;
        }
    }
    
    @Override
    public void removeAlphaRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.ALPHAREPL$12, i);
        }
    }
    
    @Override
    public List<CTBiLevelEffect> getBiLevelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BiLevelList extends AbstractList<CTBiLevelEffect>
            {
                @Override
                public CTBiLevelEffect get(final int i) {
                    return CTBlipImpl.this.getBiLevelArray(i);
                }
                
                @Override
                public CTBiLevelEffect set(final int i, final CTBiLevelEffect o) {
                    final CTBiLevelEffect old = CTBlipImpl.this.getBiLevelArray(i);
                    CTBlipImpl.this.setBiLevelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBiLevelEffect o) {
                    CTBlipImpl.this.insertNewBiLevel(i).set((XmlObject)o);
                }
                
                @Override
                public CTBiLevelEffect remove(final int i) {
                    final CTBiLevelEffect old = CTBlipImpl.this.getBiLevelArray(i);
                    CTBlipImpl.this.removeBiLevel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfBiLevelArray();
                }
            }
            return new BiLevelList();
        }
    }
    
    @Override
    public CTBiLevelEffect[] getBiLevelArray() {
        return this.getXmlObjectArray(CTBlipImpl.BILEVEL$14, new CTBiLevelEffect[0]);
    }
    
    @Override
    public CTBiLevelEffect getBiLevelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().find_element_user(CTBlipImpl.BILEVEL$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBiLevelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.BILEVEL$14);
        }
    }
    
    @Override
    public void setBiLevelArray(final CTBiLevelEffect[] biLevelArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])biLevelArray, CTBlipImpl.BILEVEL$14);
    }
    
    @Override
    public void setBiLevelArray(final int i, final CTBiLevelEffect biLevel) {
        this.generatedSetterHelperImpl((XmlObject)biLevel, CTBlipImpl.BILEVEL$14, i, (short)2);
    }
    
    @Override
    public CTBiLevelEffect insertNewBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().insert_element_user(CTBlipImpl.BILEVEL$14, i);
            return target;
        }
    }
    
    @Override
    public CTBiLevelEffect addNewBiLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().add_element_user(CTBlipImpl.BILEVEL$14);
            return target;
        }
    }
    
    @Override
    public void removeBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.BILEVEL$14, i);
        }
    }
    
    @Override
    public List<CTBlurEffect> getBlurList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlurList extends AbstractList<CTBlurEffect>
            {
                @Override
                public CTBlurEffect get(final int i) {
                    return CTBlipImpl.this.getBlurArray(i);
                }
                
                @Override
                public CTBlurEffect set(final int i, final CTBlurEffect o) {
                    final CTBlurEffect old = CTBlipImpl.this.getBlurArray(i);
                    CTBlipImpl.this.setBlurArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBlurEffect o) {
                    CTBlipImpl.this.insertNewBlur(i).set((XmlObject)o);
                }
                
                @Override
                public CTBlurEffect remove(final int i) {
                    final CTBlurEffect old = CTBlipImpl.this.getBlurArray(i);
                    CTBlipImpl.this.removeBlur(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfBlurArray();
                }
            }
            return new BlurList();
        }
    }
    
    @Override
    public CTBlurEffect[] getBlurArray() {
        return this.getXmlObjectArray(CTBlipImpl.BLUR$16, new CTBlurEffect[0]);
    }
    
    @Override
    public CTBlurEffect getBlurArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().find_element_user(CTBlipImpl.BLUR$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlurArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.BLUR$16);
        }
    }
    
    @Override
    public void setBlurArray(final CTBlurEffect[] blurArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])blurArray, CTBlipImpl.BLUR$16);
    }
    
    @Override
    public void setBlurArray(final int i, final CTBlurEffect blur) {
        this.generatedSetterHelperImpl((XmlObject)blur, CTBlipImpl.BLUR$16, i, (short)2);
    }
    
    @Override
    public CTBlurEffect insertNewBlur(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().insert_element_user(CTBlipImpl.BLUR$16, i);
            return target;
        }
    }
    
    @Override
    public CTBlurEffect addNewBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().add_element_user(CTBlipImpl.BLUR$16);
            return target;
        }
    }
    
    @Override
    public void removeBlur(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.BLUR$16, i);
        }
    }
    
    @Override
    public List<CTColorChangeEffect> getClrChangeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClrChangeList extends AbstractList<CTColorChangeEffect>
            {
                @Override
                public CTColorChangeEffect get(final int i) {
                    return CTBlipImpl.this.getClrChangeArray(i);
                }
                
                @Override
                public CTColorChangeEffect set(final int i, final CTColorChangeEffect o) {
                    final CTColorChangeEffect old = CTBlipImpl.this.getClrChangeArray(i);
                    CTBlipImpl.this.setClrChangeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColorChangeEffect o) {
                    CTBlipImpl.this.insertNewClrChange(i).set((XmlObject)o);
                }
                
                @Override
                public CTColorChangeEffect remove(final int i) {
                    final CTColorChangeEffect old = CTBlipImpl.this.getClrChangeArray(i);
                    CTBlipImpl.this.removeClrChange(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfClrChangeArray();
                }
            }
            return new ClrChangeList();
        }
    }
    
    @Override
    public CTColorChangeEffect[] getClrChangeArray() {
        return this.getXmlObjectArray(CTBlipImpl.CLRCHANGE$18, new CTColorChangeEffect[0]);
    }
    
    @Override
    public CTColorChangeEffect getClrChangeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().find_element_user(CTBlipImpl.CLRCHANGE$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClrChangeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.CLRCHANGE$18);
        }
    }
    
    @Override
    public void setClrChangeArray(final CTColorChangeEffect[] clrChangeArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clrChangeArray, CTBlipImpl.CLRCHANGE$18);
    }
    
    @Override
    public void setClrChangeArray(final int i, final CTColorChangeEffect clrChange) {
        this.generatedSetterHelperImpl((XmlObject)clrChange, CTBlipImpl.CLRCHANGE$18, i, (short)2);
    }
    
    @Override
    public CTColorChangeEffect insertNewClrChange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().insert_element_user(CTBlipImpl.CLRCHANGE$18, i);
            return target;
        }
    }
    
    @Override
    public CTColorChangeEffect addNewClrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().add_element_user(CTBlipImpl.CLRCHANGE$18);
            return target;
        }
    }
    
    @Override
    public void removeClrChange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.CLRCHANGE$18, i);
        }
    }
    
    @Override
    public List<CTColorReplaceEffect> getClrReplList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClrReplList extends AbstractList<CTColorReplaceEffect>
            {
                @Override
                public CTColorReplaceEffect get(final int i) {
                    return CTBlipImpl.this.getClrReplArray(i);
                }
                
                @Override
                public CTColorReplaceEffect set(final int i, final CTColorReplaceEffect o) {
                    final CTColorReplaceEffect old = CTBlipImpl.this.getClrReplArray(i);
                    CTBlipImpl.this.setClrReplArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColorReplaceEffect o) {
                    CTBlipImpl.this.insertNewClrRepl(i).set((XmlObject)o);
                }
                
                @Override
                public CTColorReplaceEffect remove(final int i) {
                    final CTColorReplaceEffect old = CTBlipImpl.this.getClrReplArray(i);
                    CTBlipImpl.this.removeClrRepl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfClrReplArray();
                }
            }
            return new ClrReplList();
        }
    }
    
    @Override
    public CTColorReplaceEffect[] getClrReplArray() {
        return this.getXmlObjectArray(CTBlipImpl.CLRREPL$20, new CTColorReplaceEffect[0]);
    }
    
    @Override
    public CTColorReplaceEffect getClrReplArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().find_element_user(CTBlipImpl.CLRREPL$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClrReplArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.CLRREPL$20);
        }
    }
    
    @Override
    public void setClrReplArray(final CTColorReplaceEffect[] clrReplArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clrReplArray, CTBlipImpl.CLRREPL$20);
    }
    
    @Override
    public void setClrReplArray(final int i, final CTColorReplaceEffect clrRepl) {
        this.generatedSetterHelperImpl((XmlObject)clrRepl, CTBlipImpl.CLRREPL$20, i, (short)2);
    }
    
    @Override
    public CTColorReplaceEffect insertNewClrRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().insert_element_user(CTBlipImpl.CLRREPL$20, i);
            return target;
        }
    }
    
    @Override
    public CTColorReplaceEffect addNewClrRepl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().add_element_user(CTBlipImpl.CLRREPL$20);
            return target;
        }
    }
    
    @Override
    public void removeClrRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.CLRREPL$20, i);
        }
    }
    
    @Override
    public List<CTDuotoneEffect> getDuotoneList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DuotoneList extends AbstractList<CTDuotoneEffect>
            {
                @Override
                public CTDuotoneEffect get(final int i) {
                    return CTBlipImpl.this.getDuotoneArray(i);
                }
                
                @Override
                public CTDuotoneEffect set(final int i, final CTDuotoneEffect o) {
                    final CTDuotoneEffect old = CTBlipImpl.this.getDuotoneArray(i);
                    CTBlipImpl.this.setDuotoneArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDuotoneEffect o) {
                    CTBlipImpl.this.insertNewDuotone(i).set(o);
                }
                
                @Override
                public CTDuotoneEffect remove(final int i) {
                    final CTDuotoneEffect old = CTBlipImpl.this.getDuotoneArray(i);
                    CTBlipImpl.this.removeDuotone(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfDuotoneArray();
                }
            }
            return new DuotoneList();
        }
    }
    
    @Override
    public CTDuotoneEffect[] getDuotoneArray() {
        return this.getXmlObjectArray(CTBlipImpl.DUOTONE$22, new CTDuotoneEffect[0]);
    }
    
    @Override
    public CTDuotoneEffect getDuotoneArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().find_element_user(CTBlipImpl.DUOTONE$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDuotoneArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.DUOTONE$22);
        }
    }
    
    @Override
    public void setDuotoneArray(final CTDuotoneEffect[] duotoneArray) {
        this.check_orphaned();
        this.arraySetterHelper(duotoneArray, CTBlipImpl.DUOTONE$22);
    }
    
    @Override
    public void setDuotoneArray(final int i, final CTDuotoneEffect duotone) {
        this.generatedSetterHelperImpl(duotone, CTBlipImpl.DUOTONE$22, i, (short)2);
    }
    
    @Override
    public CTDuotoneEffect insertNewDuotone(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().insert_element_user(CTBlipImpl.DUOTONE$22, i);
            return target;
        }
    }
    
    @Override
    public CTDuotoneEffect addNewDuotone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().add_element_user(CTBlipImpl.DUOTONE$22);
            return target;
        }
    }
    
    @Override
    public void removeDuotone(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.DUOTONE$22, i);
        }
    }
    
    @Override
    public List<CTFillOverlayEffect> getFillOverlayList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FillOverlayList extends AbstractList<CTFillOverlayEffect>
            {
                @Override
                public CTFillOverlayEffect get(final int i) {
                    return CTBlipImpl.this.getFillOverlayArray(i);
                }
                
                @Override
                public CTFillOverlayEffect set(final int i, final CTFillOverlayEffect o) {
                    final CTFillOverlayEffect old = CTBlipImpl.this.getFillOverlayArray(i);
                    CTBlipImpl.this.setFillOverlayArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFillOverlayEffect o) {
                    CTBlipImpl.this.insertNewFillOverlay(i).set((XmlObject)o);
                }
                
                @Override
                public CTFillOverlayEffect remove(final int i) {
                    final CTFillOverlayEffect old = CTBlipImpl.this.getFillOverlayArray(i);
                    CTBlipImpl.this.removeFillOverlay(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfFillOverlayArray();
                }
            }
            return new FillOverlayList();
        }
    }
    
    @Override
    public CTFillOverlayEffect[] getFillOverlayArray() {
        return this.getXmlObjectArray(CTBlipImpl.FILLOVERLAY$24, new CTFillOverlayEffect[0]);
    }
    
    @Override
    public CTFillOverlayEffect getFillOverlayArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().find_element_user(CTBlipImpl.FILLOVERLAY$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFillOverlayArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.FILLOVERLAY$24);
        }
    }
    
    @Override
    public void setFillOverlayArray(final CTFillOverlayEffect[] fillOverlayArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fillOverlayArray, CTBlipImpl.FILLOVERLAY$24);
    }
    
    @Override
    public void setFillOverlayArray(final int i, final CTFillOverlayEffect fillOverlay) {
        this.generatedSetterHelperImpl((XmlObject)fillOverlay, CTBlipImpl.FILLOVERLAY$24, i, (short)2);
    }
    
    @Override
    public CTFillOverlayEffect insertNewFillOverlay(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().insert_element_user(CTBlipImpl.FILLOVERLAY$24, i);
            return target;
        }
    }
    
    @Override
    public CTFillOverlayEffect addNewFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().add_element_user(CTBlipImpl.FILLOVERLAY$24);
            return target;
        }
    }
    
    @Override
    public void removeFillOverlay(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.FILLOVERLAY$24, i);
        }
    }
    
    @Override
    public List<CTGrayscaleEffect> getGraysclList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GraysclList extends AbstractList<CTGrayscaleEffect>
            {
                @Override
                public CTGrayscaleEffect get(final int i) {
                    return CTBlipImpl.this.getGraysclArray(i);
                }
                
                @Override
                public CTGrayscaleEffect set(final int i, final CTGrayscaleEffect o) {
                    final CTGrayscaleEffect old = CTBlipImpl.this.getGraysclArray(i);
                    CTBlipImpl.this.setGraysclArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGrayscaleEffect o) {
                    CTBlipImpl.this.insertNewGrayscl(i).set((XmlObject)o);
                }
                
                @Override
                public CTGrayscaleEffect remove(final int i) {
                    final CTGrayscaleEffect old = CTBlipImpl.this.getGraysclArray(i);
                    CTBlipImpl.this.removeGrayscl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfGraysclArray();
                }
            }
            return new GraysclList();
        }
    }
    
    @Override
    public CTGrayscaleEffect[] getGraysclArray() {
        return this.getXmlObjectArray(CTBlipImpl.GRAYSCL$26, new CTGrayscaleEffect[0]);
    }
    
    @Override
    public CTGrayscaleEffect getGraysclArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().find_element_user(CTBlipImpl.GRAYSCL$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGraysclArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.GRAYSCL$26);
        }
    }
    
    @Override
    public void setGraysclArray(final CTGrayscaleEffect[] graysclArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])graysclArray, CTBlipImpl.GRAYSCL$26);
    }
    
    @Override
    public void setGraysclArray(final int i, final CTGrayscaleEffect grayscl) {
        this.generatedSetterHelperImpl((XmlObject)grayscl, CTBlipImpl.GRAYSCL$26, i, (short)2);
    }
    
    @Override
    public CTGrayscaleEffect insertNewGrayscl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().insert_element_user(CTBlipImpl.GRAYSCL$26, i);
            return target;
        }
    }
    
    @Override
    public CTGrayscaleEffect addNewGrayscl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().add_element_user(CTBlipImpl.GRAYSCL$26);
            return target;
        }
    }
    
    @Override
    public void removeGrayscl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.GRAYSCL$26, i);
        }
    }
    
    @Override
    public List<CTHSLEffect> getHslList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HslList extends AbstractList<CTHSLEffect>
            {
                @Override
                public CTHSLEffect get(final int i) {
                    return CTBlipImpl.this.getHslArray(i);
                }
                
                @Override
                public CTHSLEffect set(final int i, final CTHSLEffect o) {
                    final CTHSLEffect old = CTBlipImpl.this.getHslArray(i);
                    CTBlipImpl.this.setHslArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHSLEffect o) {
                    CTBlipImpl.this.insertNewHsl(i).set((XmlObject)o);
                }
                
                @Override
                public CTHSLEffect remove(final int i) {
                    final CTHSLEffect old = CTBlipImpl.this.getHslArray(i);
                    CTBlipImpl.this.removeHsl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfHslArray();
                }
            }
            return new HslList();
        }
    }
    
    @Override
    public CTHSLEffect[] getHslArray() {
        return this.getXmlObjectArray(CTBlipImpl.HSL$28, new CTHSLEffect[0]);
    }
    
    @Override
    public CTHSLEffect getHslArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().find_element_user(CTBlipImpl.HSL$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHslArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipImpl.HSL$28);
        }
    }
    
    @Override
    public void setHslArray(final CTHSLEffect[] hslArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hslArray, CTBlipImpl.HSL$28);
    }
    
    @Override
    public void setHslArray(final int i, final CTHSLEffect hsl) {
        this.generatedSetterHelperImpl((XmlObject)hsl, CTBlipImpl.HSL$28, i, (short)2);
    }
    
    @Override
    public CTHSLEffect insertNewHsl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().insert_element_user(CTBlipImpl.HSL$28, i);
            return target;
        }
    }
    
    @Override
    public CTHSLEffect addNewHsl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().add_element_user(CTBlipImpl.HSL$28);
            return target;
        }
    }
    
    @Override
    public void removeHsl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.HSL$28, i);
        }
    }
    
    @Override
    public List<CTLuminanceEffect> getLumList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LumList extends AbstractList<CTLuminanceEffect>
            {
                @Override
                public CTLuminanceEffect get(final int i) {
                    return CTBlipImpl.this.getLumArray(i);
                }
                
                @Override
                public CTLuminanceEffect set(final int i, final CTLuminanceEffect o) {
                    final CTLuminanceEffect old = CTBlipImpl.this.getLumArray(i);
                    CTBlipImpl.this.setLumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLuminanceEffect o) {
                    CTBlipImpl.this.insertNewLum(i).set((XmlObject)o);
                }
                
                @Override
                public CTLuminanceEffect remove(final int i) {
                    final CTLuminanceEffect old = CTBlipImpl.this.getLumArray(i);
                    CTBlipImpl.this.removeLum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfLumArray();
                }
            }
            return new LumList();
        }
    }
    
    @Override
    public CTLuminanceEffect[] getLumArray() {
        return this.getXmlObjectArray(CTBlipImpl.LUM$30, new CTLuminanceEffect[0]);
    }
    
    @Override
    public CTLuminanceEffect getLumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().find_element_user(CTBlipImpl.LUM$30, i);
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
            return this.get_store().count_elements(CTBlipImpl.LUM$30);
        }
    }
    
    @Override
    public void setLumArray(final CTLuminanceEffect[] lumArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])lumArray, CTBlipImpl.LUM$30);
    }
    
    @Override
    public void setLumArray(final int i, final CTLuminanceEffect lum) {
        this.generatedSetterHelperImpl((XmlObject)lum, CTBlipImpl.LUM$30, i, (short)2);
    }
    
    @Override
    public CTLuminanceEffect insertNewLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().insert_element_user(CTBlipImpl.LUM$30, i);
            return target;
        }
    }
    
    @Override
    public CTLuminanceEffect addNewLum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().add_element_user(CTBlipImpl.LUM$30);
            return target;
        }
    }
    
    @Override
    public void removeLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.LUM$30, i);
        }
    }
    
    @Override
    public List<CTTintEffect> getTintList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TintList extends AbstractList<CTTintEffect>
            {
                @Override
                public CTTintEffect get(final int i) {
                    return CTBlipImpl.this.getTintArray(i);
                }
                
                @Override
                public CTTintEffect set(final int i, final CTTintEffect o) {
                    final CTTintEffect old = CTBlipImpl.this.getTintArray(i);
                    CTBlipImpl.this.setTintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTintEffect o) {
                    CTBlipImpl.this.insertNewTint(i).set((XmlObject)o);
                }
                
                @Override
                public CTTintEffect remove(final int i) {
                    final CTTintEffect old = CTBlipImpl.this.getTintArray(i);
                    CTBlipImpl.this.removeTint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBlipImpl.this.sizeOfTintArray();
                }
            }
            return new TintList();
        }
    }
    
    @Override
    public CTTintEffect[] getTintArray() {
        return this.getXmlObjectArray(CTBlipImpl.TINT$32, new CTTintEffect[0]);
    }
    
    @Override
    public CTTintEffect getTintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().find_element_user(CTBlipImpl.TINT$32, i);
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
            return this.get_store().count_elements(CTBlipImpl.TINT$32);
        }
    }
    
    @Override
    public void setTintArray(final CTTintEffect[] tintArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])tintArray, CTBlipImpl.TINT$32);
    }
    
    @Override
    public void setTintArray(final int i, final CTTintEffect tint) {
        this.generatedSetterHelperImpl((XmlObject)tint, CTBlipImpl.TINT$32, i, (short)2);
    }
    
    @Override
    public CTTintEffect insertNewTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().insert_element_user(CTBlipImpl.TINT$32, i);
            return target;
        }
    }
    
    @Override
    public CTTintEffect addNewTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().add_element_user(CTBlipImpl.TINT$32);
            return target;
        }
    }
    
    @Override
    public void removeTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.TINT$32, i);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTBlipImpl.EXTLST$34, 0);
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
            return this.get_store().count_elements(CTBlipImpl.EXTLST$34) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTBlipImpl.EXTLST$34, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTBlipImpl.EXTLST$34);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipImpl.EXTLST$34, 0);
        }
    }
    
    @Override
    public String getEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.EMBED$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBlipImpl.EMBED$36);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTBlipImpl.EMBED$36);
            if (target == null) {
                target = (STRelationshipId)this.get_default_attribute_value(CTBlipImpl.EMBED$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBlipImpl.EMBED$36) != null;
        }
    }
    
    @Override
    public void setEmbed(final String embed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.EMBED$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBlipImpl.EMBED$36);
            }
            target.setStringValue(embed);
        }
    }
    
    @Override
    public void xsetEmbed(final STRelationshipId embed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTBlipImpl.EMBED$36);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTBlipImpl.EMBED$36);
            }
            target.set(embed);
        }
    }
    
    @Override
    public void unsetEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBlipImpl.EMBED$36);
        }
    }
    
    @Override
    public String getLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.LINK$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBlipImpl.LINK$38);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTBlipImpl.LINK$38);
            if (target == null) {
                target = (STRelationshipId)this.get_default_attribute_value(CTBlipImpl.LINK$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBlipImpl.LINK$38) != null;
        }
    }
    
    @Override
    public void setLink(final String link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.LINK$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBlipImpl.LINK$38);
            }
            target.setStringValue(link);
        }
    }
    
    @Override
    public void xsetLink(final STRelationshipId link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTBlipImpl.LINK$38);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTBlipImpl.LINK$38);
            }
            target.set(link);
        }
    }
    
    @Override
    public void unsetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBlipImpl.LINK$38);
        }
    }
    
    @Override
    public STBlipCompression.Enum getCstate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.CSTATE$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBlipImpl.CSTATE$40);
            }
            if (target == null) {
                return null;
            }
            return (STBlipCompression.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBlipCompression xgetCstate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlipCompression target = null;
            target = (STBlipCompression)this.get_store().find_attribute_user(CTBlipImpl.CSTATE$40);
            if (target == null) {
                target = (STBlipCompression)this.get_default_attribute_value(CTBlipImpl.CSTATE$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCstate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBlipImpl.CSTATE$40) != null;
        }
    }
    
    @Override
    public void setCstate(final STBlipCompression.Enum cstate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipImpl.CSTATE$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBlipImpl.CSTATE$40);
            }
            target.setEnumValue((StringEnumAbstractBase)cstate);
        }
    }
    
    @Override
    public void xsetCstate(final STBlipCompression cstate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBlipCompression target = null;
            target = (STBlipCompression)this.get_store().find_attribute_user(CTBlipImpl.CSTATE$40);
            if (target == null) {
                target = (STBlipCompression)this.get_store().add_attribute_user(CTBlipImpl.CSTATE$40);
            }
            target.set((XmlObject)cstate);
        }
    }
    
    @Override
    public void unsetCstate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBlipImpl.CSTATE$40);
        }
    }
    
    static {
        ALPHABILEVEL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaBiLevel");
        ALPHACEILING$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaCeiling");
        ALPHAFLOOR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaFloor");
        ALPHAINV$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaInv");
        ALPHAMOD$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaMod");
        ALPHAMODFIX$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaModFix");
        ALPHAREPL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaRepl");
        BILEVEL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "biLevel");
        BLUR$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blur");
        CLRCHANGE$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrChange");
        CLRREPL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrRepl");
        DUOTONE$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "duotone");
        FILLOVERLAY$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillOverlay");
        GRAYSCL$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grayscl");
        HSL$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hsl");
        LUM$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lum");
        TINT$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tint");
        EXTLST$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        EMBED$36 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "embed");
        LINK$38 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "link");
        CSTATE$40 = new QName("", "cstate");
    }
}
