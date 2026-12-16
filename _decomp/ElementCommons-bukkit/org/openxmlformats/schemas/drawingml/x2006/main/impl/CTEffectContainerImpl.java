// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STEffectContainerType;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransformEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTintEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSoftEdgesEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeOffsetEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTReflectionEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOuterShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLuminanceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInnerShadowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHSLEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGrayscaleEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGlowEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillOverlayEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFillEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTDuotoneEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorReplaceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorChangeEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlurEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlendEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBiLevelEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaReplaceEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaOutsetEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaModulateFixedEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaModulateEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaInverseEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaFloorEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaCeilingEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAlphaBiLevelEffect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectReference;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEffectContainerImpl extends XmlComplexContentImpl implements CTEffectContainer
{
    private static final long serialVersionUID = 1L;
    private static final QName CONT$0;
    private static final QName EFFECT$2;
    private static final QName ALPHABILEVEL$4;
    private static final QName ALPHACEILING$6;
    private static final QName ALPHAFLOOR$8;
    private static final QName ALPHAINV$10;
    private static final QName ALPHAMOD$12;
    private static final QName ALPHAMODFIX$14;
    private static final QName ALPHAOUTSET$16;
    private static final QName ALPHAREPL$18;
    private static final QName BILEVEL$20;
    private static final QName BLEND$22;
    private static final QName BLUR$24;
    private static final QName CLRCHANGE$26;
    private static final QName CLRREPL$28;
    private static final QName DUOTONE$30;
    private static final QName FILL$32;
    private static final QName FILLOVERLAY$34;
    private static final QName GLOW$36;
    private static final QName GRAYSCL$38;
    private static final QName HSL$40;
    private static final QName INNERSHDW$42;
    private static final QName LUM$44;
    private static final QName OUTERSHDW$46;
    private static final QName PRSTSHDW$48;
    private static final QName REFLECTION$50;
    private static final QName RELOFF$52;
    private static final QName SOFTEDGE$54;
    private static final QName TINT$56;
    private static final QName XFRM$58;
    private static final QName TYPE$60;
    private static final QName NAME$62;
    
    public CTEffectContainerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTEffectContainer> getContList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ContList extends AbstractList<CTEffectContainer>
            {
                @Override
                public CTEffectContainer get(final int i) {
                    return CTEffectContainerImpl.this.getContArray(i);
                }
                
                @Override
                public CTEffectContainer set(final int i, final CTEffectContainer o) {
                    final CTEffectContainer old = CTEffectContainerImpl.this.getContArray(i);
                    CTEffectContainerImpl.this.setContArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEffectContainer o) {
                    CTEffectContainerImpl.this.insertNewCont(i).set(o);
                }
                
                @Override
                public CTEffectContainer remove(final int i) {
                    final CTEffectContainer old = CTEffectContainerImpl.this.getContArray(i);
                    CTEffectContainerImpl.this.removeCont(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfContArray();
                }
            }
            return new ContList();
        }
    }
    
    @Override
    public CTEffectContainer[] getContArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.CONT$0, new CTEffectContainer[0]);
    }
    
    @Override
    public CTEffectContainer getContArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().find_element_user(CTEffectContainerImpl.CONT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfContArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.CONT$0);
        }
    }
    
    @Override
    public void setContArray(final CTEffectContainer[] contArray) {
        this.check_orphaned();
        this.arraySetterHelper(contArray, CTEffectContainerImpl.CONT$0);
    }
    
    @Override
    public void setContArray(final int i, final CTEffectContainer cont) {
        this.generatedSetterHelperImpl(cont, CTEffectContainerImpl.CONT$0, i, (short)2);
    }
    
    @Override
    public CTEffectContainer insertNewCont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().insert_element_user(CTEffectContainerImpl.CONT$0, i);
            return target;
        }
    }
    
    @Override
    public CTEffectContainer addNewCont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectContainer target = null;
            target = (CTEffectContainer)this.get_store().add_element_user(CTEffectContainerImpl.CONT$0);
            return target;
        }
    }
    
    @Override
    public void removeCont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.CONT$0, i);
        }
    }
    
    @Override
    public List<CTEffectReference> getEffectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EffectList extends AbstractList<CTEffectReference>
            {
                @Override
                public CTEffectReference get(final int i) {
                    return CTEffectContainerImpl.this.getEffectArray(i);
                }
                
                @Override
                public CTEffectReference set(final int i, final CTEffectReference o) {
                    final CTEffectReference old = CTEffectContainerImpl.this.getEffectArray(i);
                    CTEffectContainerImpl.this.setEffectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEffectReference o) {
                    CTEffectContainerImpl.this.insertNewEffect(i).set((XmlObject)o);
                }
                
                @Override
                public CTEffectReference remove(final int i) {
                    final CTEffectReference old = CTEffectContainerImpl.this.getEffectArray(i);
                    CTEffectContainerImpl.this.removeEffect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfEffectArray();
                }
            }
            return new EffectList();
        }
    }
    
    @Override
    public CTEffectReference[] getEffectArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.EFFECT$2, new CTEffectReference[0]);
    }
    
    @Override
    public CTEffectReference getEffectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectReference target = null;
            target = (CTEffectReference)this.get_store().find_element_user(CTEffectContainerImpl.EFFECT$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEffectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.EFFECT$2);
        }
    }
    
    @Override
    public void setEffectArray(final CTEffectReference[] effectArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])effectArray, CTEffectContainerImpl.EFFECT$2);
    }
    
    @Override
    public void setEffectArray(final int i, final CTEffectReference effect) {
        this.generatedSetterHelperImpl((XmlObject)effect, CTEffectContainerImpl.EFFECT$2, i, (short)2);
    }
    
    @Override
    public CTEffectReference insertNewEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectReference target = null;
            target = (CTEffectReference)this.get_store().insert_element_user(CTEffectContainerImpl.EFFECT$2, i);
            return target;
        }
    }
    
    @Override
    public CTEffectReference addNewEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEffectReference target = null;
            target = (CTEffectReference)this.get_store().add_element_user(CTEffectContainerImpl.EFFECT$2);
            return target;
        }
    }
    
    @Override
    public void removeEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.EFFECT$2, i);
        }
    }
    
    @Override
    public List<CTAlphaBiLevelEffect> getAlphaBiLevelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaBiLevelList extends AbstractList<CTAlphaBiLevelEffect>
            {
                @Override
                public CTAlphaBiLevelEffect get(final int i) {
                    return CTEffectContainerImpl.this.getAlphaBiLevelArray(i);
                }
                
                @Override
                public CTAlphaBiLevelEffect set(final int i, final CTAlphaBiLevelEffect o) {
                    final CTAlphaBiLevelEffect old = CTEffectContainerImpl.this.getAlphaBiLevelArray(i);
                    CTEffectContainerImpl.this.setAlphaBiLevelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaBiLevelEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaBiLevel(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaBiLevelEffect remove(final int i) {
                    final CTAlphaBiLevelEffect old = CTEffectContainerImpl.this.getAlphaBiLevelArray(i);
                    CTEffectContainerImpl.this.removeAlphaBiLevel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaBiLevelArray();
                }
            }
            return new AlphaBiLevelList();
        }
    }
    
    @Override
    public CTAlphaBiLevelEffect[] getAlphaBiLevelArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHABILEVEL$4, new CTAlphaBiLevelEffect[0]);
    }
    
    @Override
    public CTAlphaBiLevelEffect getAlphaBiLevelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHABILEVEL$4, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHABILEVEL$4);
        }
    }
    
    @Override
    public void setAlphaBiLevelArray(final CTAlphaBiLevelEffect[] alphaBiLevelArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaBiLevelArray, CTEffectContainerImpl.ALPHABILEVEL$4);
    }
    
    @Override
    public void setAlphaBiLevelArray(final int i, final CTAlphaBiLevelEffect alphaBiLevel) {
        this.generatedSetterHelperImpl((XmlObject)alphaBiLevel, CTEffectContainerImpl.ALPHABILEVEL$4, i, (short)2);
    }
    
    @Override
    public CTAlphaBiLevelEffect insertNewAlphaBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHABILEVEL$4, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaBiLevelEffect addNewAlphaBiLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaBiLevelEffect target = null;
            target = (CTAlphaBiLevelEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHABILEVEL$4);
            return target;
        }
    }
    
    @Override
    public void removeAlphaBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHABILEVEL$4, i);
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
                    return CTEffectContainerImpl.this.getAlphaCeilingArray(i);
                }
                
                @Override
                public CTAlphaCeilingEffect set(final int i, final CTAlphaCeilingEffect o) {
                    final CTAlphaCeilingEffect old = CTEffectContainerImpl.this.getAlphaCeilingArray(i);
                    CTEffectContainerImpl.this.setAlphaCeilingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaCeilingEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaCeiling(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaCeilingEffect remove(final int i) {
                    final CTAlphaCeilingEffect old = CTEffectContainerImpl.this.getAlphaCeilingArray(i);
                    CTEffectContainerImpl.this.removeAlphaCeiling(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaCeilingArray();
                }
            }
            return new AlphaCeilingList();
        }
    }
    
    @Override
    public CTAlphaCeilingEffect[] getAlphaCeilingArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHACEILING$6, new CTAlphaCeilingEffect[0]);
    }
    
    @Override
    public CTAlphaCeilingEffect getAlphaCeilingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHACEILING$6, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHACEILING$6);
        }
    }
    
    @Override
    public void setAlphaCeilingArray(final CTAlphaCeilingEffect[] alphaCeilingArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaCeilingArray, CTEffectContainerImpl.ALPHACEILING$6);
    }
    
    @Override
    public void setAlphaCeilingArray(final int i, final CTAlphaCeilingEffect alphaCeiling) {
        this.generatedSetterHelperImpl((XmlObject)alphaCeiling, CTEffectContainerImpl.ALPHACEILING$6, i, (short)2);
    }
    
    @Override
    public CTAlphaCeilingEffect insertNewAlphaCeiling(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHACEILING$6, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaCeilingEffect addNewAlphaCeiling() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaCeilingEffect target = null;
            target = (CTAlphaCeilingEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHACEILING$6);
            return target;
        }
    }
    
    @Override
    public void removeAlphaCeiling(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHACEILING$6, i);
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
                    return CTEffectContainerImpl.this.getAlphaFloorArray(i);
                }
                
                @Override
                public CTAlphaFloorEffect set(final int i, final CTAlphaFloorEffect o) {
                    final CTAlphaFloorEffect old = CTEffectContainerImpl.this.getAlphaFloorArray(i);
                    CTEffectContainerImpl.this.setAlphaFloorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaFloorEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaFloor(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaFloorEffect remove(final int i) {
                    final CTAlphaFloorEffect old = CTEffectContainerImpl.this.getAlphaFloorArray(i);
                    CTEffectContainerImpl.this.removeAlphaFloor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaFloorArray();
                }
            }
            return new AlphaFloorList();
        }
    }
    
    @Override
    public CTAlphaFloorEffect[] getAlphaFloorArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAFLOOR$8, new CTAlphaFloorEffect[0]);
    }
    
    @Override
    public CTAlphaFloorEffect getAlphaFloorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAFLOOR$8, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAFLOOR$8);
        }
    }
    
    @Override
    public void setAlphaFloorArray(final CTAlphaFloorEffect[] alphaFloorArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaFloorArray, CTEffectContainerImpl.ALPHAFLOOR$8);
    }
    
    @Override
    public void setAlphaFloorArray(final int i, final CTAlphaFloorEffect alphaFloor) {
        this.generatedSetterHelperImpl((XmlObject)alphaFloor, CTEffectContainerImpl.ALPHAFLOOR$8, i, (short)2);
    }
    
    @Override
    public CTAlphaFloorEffect insertNewAlphaFloor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAFLOOR$8, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaFloorEffect addNewAlphaFloor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaFloorEffect target = null;
            target = (CTAlphaFloorEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAFLOOR$8);
            return target;
        }
    }
    
    @Override
    public void removeAlphaFloor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAFLOOR$8, i);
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
                    return CTEffectContainerImpl.this.getAlphaInvArray(i);
                }
                
                @Override
                public CTAlphaInverseEffect set(final int i, final CTAlphaInverseEffect o) {
                    final CTAlphaInverseEffect old = CTEffectContainerImpl.this.getAlphaInvArray(i);
                    CTEffectContainerImpl.this.setAlphaInvArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaInverseEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaInv(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaInverseEffect remove(final int i) {
                    final CTAlphaInverseEffect old = CTEffectContainerImpl.this.getAlphaInvArray(i);
                    CTEffectContainerImpl.this.removeAlphaInv(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaInvArray();
                }
            }
            return new AlphaInvList();
        }
    }
    
    @Override
    public CTAlphaInverseEffect[] getAlphaInvArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAINV$10, new CTAlphaInverseEffect[0]);
    }
    
    @Override
    public CTAlphaInverseEffect getAlphaInvArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAINV$10, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAINV$10);
        }
    }
    
    @Override
    public void setAlphaInvArray(final CTAlphaInverseEffect[] alphaInvArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaInvArray, CTEffectContainerImpl.ALPHAINV$10);
    }
    
    @Override
    public void setAlphaInvArray(final int i, final CTAlphaInverseEffect alphaInv) {
        this.generatedSetterHelperImpl((XmlObject)alphaInv, CTEffectContainerImpl.ALPHAINV$10, i, (short)2);
    }
    
    @Override
    public CTAlphaInverseEffect insertNewAlphaInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAINV$10, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaInverseEffect addNewAlphaInv() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaInverseEffect target = null;
            target = (CTAlphaInverseEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAINV$10);
            return target;
        }
    }
    
    @Override
    public void removeAlphaInv(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAINV$10, i);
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
                    return CTEffectContainerImpl.this.getAlphaModArray(i);
                }
                
                @Override
                public CTAlphaModulateEffect set(final int i, final CTAlphaModulateEffect o) {
                    final CTAlphaModulateEffect old = CTEffectContainerImpl.this.getAlphaModArray(i);
                    CTEffectContainerImpl.this.setAlphaModArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaModulateEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaMod(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaModulateEffect remove(final int i) {
                    final CTAlphaModulateEffect old = CTEffectContainerImpl.this.getAlphaModArray(i);
                    CTEffectContainerImpl.this.removeAlphaMod(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaModArray();
                }
            }
            return new AlphaModList();
        }
    }
    
    @Override
    public CTAlphaModulateEffect[] getAlphaModArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAMOD$12, new CTAlphaModulateEffect[0]);
    }
    
    @Override
    public CTAlphaModulateEffect getAlphaModArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAMOD$12, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAMOD$12);
        }
    }
    
    @Override
    public void setAlphaModArray(final CTAlphaModulateEffect[] alphaModArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaModArray, CTEffectContainerImpl.ALPHAMOD$12);
    }
    
    @Override
    public void setAlphaModArray(final int i, final CTAlphaModulateEffect alphaMod) {
        this.generatedSetterHelperImpl((XmlObject)alphaMod, CTEffectContainerImpl.ALPHAMOD$12, i, (short)2);
    }
    
    @Override
    public CTAlphaModulateEffect insertNewAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAMOD$12, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaModulateEffect addNewAlphaMod() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateEffect target = null;
            target = (CTAlphaModulateEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAMOD$12);
            return target;
        }
    }
    
    @Override
    public void removeAlphaMod(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAMOD$12, i);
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
                    return CTEffectContainerImpl.this.getAlphaModFixArray(i);
                }
                
                @Override
                public CTAlphaModulateFixedEffect set(final int i, final CTAlphaModulateFixedEffect o) {
                    final CTAlphaModulateFixedEffect old = CTEffectContainerImpl.this.getAlphaModFixArray(i);
                    CTEffectContainerImpl.this.setAlphaModFixArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaModulateFixedEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaModFix(i).set(o);
                }
                
                @Override
                public CTAlphaModulateFixedEffect remove(final int i) {
                    final CTAlphaModulateFixedEffect old = CTEffectContainerImpl.this.getAlphaModFixArray(i);
                    CTEffectContainerImpl.this.removeAlphaModFix(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaModFixArray();
                }
            }
            return new AlphaModFixList();
        }
    }
    
    @Override
    public CTAlphaModulateFixedEffect[] getAlphaModFixArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAMODFIX$14, new CTAlphaModulateFixedEffect[0]);
    }
    
    @Override
    public CTAlphaModulateFixedEffect getAlphaModFixArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAMODFIX$14, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAMODFIX$14);
        }
    }
    
    @Override
    public void setAlphaModFixArray(final CTAlphaModulateFixedEffect[] alphaModFixArray) {
        this.check_orphaned();
        this.arraySetterHelper(alphaModFixArray, CTEffectContainerImpl.ALPHAMODFIX$14);
    }
    
    @Override
    public void setAlphaModFixArray(final int i, final CTAlphaModulateFixedEffect alphaModFix) {
        this.generatedSetterHelperImpl(alphaModFix, CTEffectContainerImpl.ALPHAMODFIX$14, i, (short)2);
    }
    
    @Override
    public CTAlphaModulateFixedEffect insertNewAlphaModFix(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAMODFIX$14, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaModulateFixedEffect addNewAlphaModFix() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaModulateFixedEffect target = null;
            target = (CTAlphaModulateFixedEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAMODFIX$14);
            return target;
        }
    }
    
    @Override
    public void removeAlphaModFix(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAMODFIX$14, i);
        }
    }
    
    @Override
    public List<CTAlphaOutsetEffect> getAlphaOutsetList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AlphaOutsetList extends AbstractList<CTAlphaOutsetEffect>
            {
                @Override
                public CTAlphaOutsetEffect get(final int i) {
                    return CTEffectContainerImpl.this.getAlphaOutsetArray(i);
                }
                
                @Override
                public CTAlphaOutsetEffect set(final int i, final CTAlphaOutsetEffect o) {
                    final CTAlphaOutsetEffect old = CTEffectContainerImpl.this.getAlphaOutsetArray(i);
                    CTEffectContainerImpl.this.setAlphaOutsetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaOutsetEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaOutset(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaOutsetEffect remove(final int i) {
                    final CTAlphaOutsetEffect old = CTEffectContainerImpl.this.getAlphaOutsetArray(i);
                    CTEffectContainerImpl.this.removeAlphaOutset(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaOutsetArray();
                }
            }
            return new AlphaOutsetList();
        }
    }
    
    @Override
    public CTAlphaOutsetEffect[] getAlphaOutsetArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAOUTSET$16, new CTAlphaOutsetEffect[0]);
    }
    
    @Override
    public CTAlphaOutsetEffect getAlphaOutsetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaOutsetEffect target = null;
            target = (CTAlphaOutsetEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAOUTSET$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAlphaOutsetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAOUTSET$16);
        }
    }
    
    @Override
    public void setAlphaOutsetArray(final CTAlphaOutsetEffect[] alphaOutsetArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaOutsetArray, CTEffectContainerImpl.ALPHAOUTSET$16);
    }
    
    @Override
    public void setAlphaOutsetArray(final int i, final CTAlphaOutsetEffect alphaOutset) {
        this.generatedSetterHelperImpl((XmlObject)alphaOutset, CTEffectContainerImpl.ALPHAOUTSET$16, i, (short)2);
    }
    
    @Override
    public CTAlphaOutsetEffect insertNewAlphaOutset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaOutsetEffect target = null;
            target = (CTAlphaOutsetEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAOUTSET$16, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaOutsetEffect addNewAlphaOutset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaOutsetEffect target = null;
            target = (CTAlphaOutsetEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAOUTSET$16);
            return target;
        }
    }
    
    @Override
    public void removeAlphaOutset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAOUTSET$16, i);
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
                    return CTEffectContainerImpl.this.getAlphaReplArray(i);
                }
                
                @Override
                public CTAlphaReplaceEffect set(final int i, final CTAlphaReplaceEffect o) {
                    final CTAlphaReplaceEffect old = CTEffectContainerImpl.this.getAlphaReplArray(i);
                    CTEffectContainerImpl.this.setAlphaReplArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAlphaReplaceEffect o) {
                    CTEffectContainerImpl.this.insertNewAlphaRepl(i).set((XmlObject)o);
                }
                
                @Override
                public CTAlphaReplaceEffect remove(final int i) {
                    final CTAlphaReplaceEffect old = CTEffectContainerImpl.this.getAlphaReplArray(i);
                    CTEffectContainerImpl.this.removeAlphaRepl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfAlphaReplArray();
                }
            }
            return new AlphaReplList();
        }
    }
    
    @Override
    public CTAlphaReplaceEffect[] getAlphaReplArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.ALPHAREPL$18, new CTAlphaReplaceEffect[0]);
    }
    
    @Override
    public CTAlphaReplaceEffect getAlphaReplArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().find_element_user(CTEffectContainerImpl.ALPHAREPL$18, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.ALPHAREPL$18);
        }
    }
    
    @Override
    public void setAlphaReplArray(final CTAlphaReplaceEffect[] alphaReplArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])alphaReplArray, CTEffectContainerImpl.ALPHAREPL$18);
    }
    
    @Override
    public void setAlphaReplArray(final int i, final CTAlphaReplaceEffect alphaRepl) {
        this.generatedSetterHelperImpl((XmlObject)alphaRepl, CTEffectContainerImpl.ALPHAREPL$18, i, (short)2);
    }
    
    @Override
    public CTAlphaReplaceEffect insertNewAlphaRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().insert_element_user(CTEffectContainerImpl.ALPHAREPL$18, i);
            return target;
        }
    }
    
    @Override
    public CTAlphaReplaceEffect addNewAlphaRepl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAlphaReplaceEffect target = null;
            target = (CTAlphaReplaceEffect)this.get_store().add_element_user(CTEffectContainerImpl.ALPHAREPL$18);
            return target;
        }
    }
    
    @Override
    public void removeAlphaRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.ALPHAREPL$18, i);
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
                    return CTEffectContainerImpl.this.getBiLevelArray(i);
                }
                
                @Override
                public CTBiLevelEffect set(final int i, final CTBiLevelEffect o) {
                    final CTBiLevelEffect old = CTEffectContainerImpl.this.getBiLevelArray(i);
                    CTEffectContainerImpl.this.setBiLevelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBiLevelEffect o) {
                    CTEffectContainerImpl.this.insertNewBiLevel(i).set((XmlObject)o);
                }
                
                @Override
                public CTBiLevelEffect remove(final int i) {
                    final CTBiLevelEffect old = CTEffectContainerImpl.this.getBiLevelArray(i);
                    CTEffectContainerImpl.this.removeBiLevel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfBiLevelArray();
                }
            }
            return new BiLevelList();
        }
    }
    
    @Override
    public CTBiLevelEffect[] getBiLevelArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.BILEVEL$20, new CTBiLevelEffect[0]);
    }
    
    @Override
    public CTBiLevelEffect getBiLevelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().find_element_user(CTEffectContainerImpl.BILEVEL$20, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.BILEVEL$20);
        }
    }
    
    @Override
    public void setBiLevelArray(final CTBiLevelEffect[] biLevelArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])biLevelArray, CTEffectContainerImpl.BILEVEL$20);
    }
    
    @Override
    public void setBiLevelArray(final int i, final CTBiLevelEffect biLevel) {
        this.generatedSetterHelperImpl((XmlObject)biLevel, CTEffectContainerImpl.BILEVEL$20, i, (short)2);
    }
    
    @Override
    public CTBiLevelEffect insertNewBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().insert_element_user(CTEffectContainerImpl.BILEVEL$20, i);
            return target;
        }
    }
    
    @Override
    public CTBiLevelEffect addNewBiLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBiLevelEffect target = null;
            target = (CTBiLevelEffect)this.get_store().add_element_user(CTEffectContainerImpl.BILEVEL$20);
            return target;
        }
    }
    
    @Override
    public void removeBiLevel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.BILEVEL$20, i);
        }
    }
    
    @Override
    public List<CTBlendEffect> getBlendList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BlendList extends AbstractList<CTBlendEffect>
            {
                @Override
                public CTBlendEffect get(final int i) {
                    return CTEffectContainerImpl.this.getBlendArray(i);
                }
                
                @Override
                public CTBlendEffect set(final int i, final CTBlendEffect o) {
                    final CTBlendEffect old = CTEffectContainerImpl.this.getBlendArray(i);
                    CTEffectContainerImpl.this.setBlendArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBlendEffect o) {
                    CTEffectContainerImpl.this.insertNewBlend(i).set((XmlObject)o);
                }
                
                @Override
                public CTBlendEffect remove(final int i) {
                    final CTBlendEffect old = CTEffectContainerImpl.this.getBlendArray(i);
                    CTEffectContainerImpl.this.removeBlend(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfBlendArray();
                }
            }
            return new BlendList();
        }
    }
    
    @Override
    public CTBlendEffect[] getBlendArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.BLEND$22, new CTBlendEffect[0]);
    }
    
    @Override
    public CTBlendEffect getBlendArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlendEffect target = null;
            target = (CTBlendEffect)this.get_store().find_element_user(CTEffectContainerImpl.BLEND$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBlendArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.BLEND$22);
        }
    }
    
    @Override
    public void setBlendArray(final CTBlendEffect[] blendArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])blendArray, CTEffectContainerImpl.BLEND$22);
    }
    
    @Override
    public void setBlendArray(final int i, final CTBlendEffect blend) {
        this.generatedSetterHelperImpl((XmlObject)blend, CTEffectContainerImpl.BLEND$22, i, (short)2);
    }
    
    @Override
    public CTBlendEffect insertNewBlend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlendEffect target = null;
            target = (CTBlendEffect)this.get_store().insert_element_user(CTEffectContainerImpl.BLEND$22, i);
            return target;
        }
    }
    
    @Override
    public CTBlendEffect addNewBlend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlendEffect target = null;
            target = (CTBlendEffect)this.get_store().add_element_user(CTEffectContainerImpl.BLEND$22);
            return target;
        }
    }
    
    @Override
    public void removeBlend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.BLEND$22, i);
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
                    return CTEffectContainerImpl.this.getBlurArray(i);
                }
                
                @Override
                public CTBlurEffect set(final int i, final CTBlurEffect o) {
                    final CTBlurEffect old = CTEffectContainerImpl.this.getBlurArray(i);
                    CTEffectContainerImpl.this.setBlurArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBlurEffect o) {
                    CTEffectContainerImpl.this.insertNewBlur(i).set((XmlObject)o);
                }
                
                @Override
                public CTBlurEffect remove(final int i) {
                    final CTBlurEffect old = CTEffectContainerImpl.this.getBlurArray(i);
                    CTEffectContainerImpl.this.removeBlur(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfBlurArray();
                }
            }
            return new BlurList();
        }
    }
    
    @Override
    public CTBlurEffect[] getBlurArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.BLUR$24, new CTBlurEffect[0]);
    }
    
    @Override
    public CTBlurEffect getBlurArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().find_element_user(CTEffectContainerImpl.BLUR$24, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.BLUR$24);
        }
    }
    
    @Override
    public void setBlurArray(final CTBlurEffect[] blurArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])blurArray, CTEffectContainerImpl.BLUR$24);
    }
    
    @Override
    public void setBlurArray(final int i, final CTBlurEffect blur) {
        this.generatedSetterHelperImpl((XmlObject)blur, CTEffectContainerImpl.BLUR$24, i, (short)2);
    }
    
    @Override
    public CTBlurEffect insertNewBlur(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().insert_element_user(CTEffectContainerImpl.BLUR$24, i);
            return target;
        }
    }
    
    @Override
    public CTBlurEffect addNewBlur() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlurEffect target = null;
            target = (CTBlurEffect)this.get_store().add_element_user(CTEffectContainerImpl.BLUR$24);
            return target;
        }
    }
    
    @Override
    public void removeBlur(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.BLUR$24, i);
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
                    return CTEffectContainerImpl.this.getClrChangeArray(i);
                }
                
                @Override
                public CTColorChangeEffect set(final int i, final CTColorChangeEffect o) {
                    final CTColorChangeEffect old = CTEffectContainerImpl.this.getClrChangeArray(i);
                    CTEffectContainerImpl.this.setClrChangeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColorChangeEffect o) {
                    CTEffectContainerImpl.this.insertNewClrChange(i).set((XmlObject)o);
                }
                
                @Override
                public CTColorChangeEffect remove(final int i) {
                    final CTColorChangeEffect old = CTEffectContainerImpl.this.getClrChangeArray(i);
                    CTEffectContainerImpl.this.removeClrChange(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfClrChangeArray();
                }
            }
            return new ClrChangeList();
        }
    }
    
    @Override
    public CTColorChangeEffect[] getClrChangeArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.CLRCHANGE$26, new CTColorChangeEffect[0]);
    }
    
    @Override
    public CTColorChangeEffect getClrChangeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().find_element_user(CTEffectContainerImpl.CLRCHANGE$26, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.CLRCHANGE$26);
        }
    }
    
    @Override
    public void setClrChangeArray(final CTColorChangeEffect[] clrChangeArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clrChangeArray, CTEffectContainerImpl.CLRCHANGE$26);
    }
    
    @Override
    public void setClrChangeArray(final int i, final CTColorChangeEffect clrChange) {
        this.generatedSetterHelperImpl((XmlObject)clrChange, CTEffectContainerImpl.CLRCHANGE$26, i, (short)2);
    }
    
    @Override
    public CTColorChangeEffect insertNewClrChange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().insert_element_user(CTEffectContainerImpl.CLRCHANGE$26, i);
            return target;
        }
    }
    
    @Override
    public CTColorChangeEffect addNewClrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorChangeEffect target = null;
            target = (CTColorChangeEffect)this.get_store().add_element_user(CTEffectContainerImpl.CLRCHANGE$26);
            return target;
        }
    }
    
    @Override
    public void removeClrChange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.CLRCHANGE$26, i);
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
                    return CTEffectContainerImpl.this.getClrReplArray(i);
                }
                
                @Override
                public CTColorReplaceEffect set(final int i, final CTColorReplaceEffect o) {
                    final CTColorReplaceEffect old = CTEffectContainerImpl.this.getClrReplArray(i);
                    CTEffectContainerImpl.this.setClrReplArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColorReplaceEffect o) {
                    CTEffectContainerImpl.this.insertNewClrRepl(i).set((XmlObject)o);
                }
                
                @Override
                public CTColorReplaceEffect remove(final int i) {
                    final CTColorReplaceEffect old = CTEffectContainerImpl.this.getClrReplArray(i);
                    CTEffectContainerImpl.this.removeClrRepl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfClrReplArray();
                }
            }
            return new ClrReplList();
        }
    }
    
    @Override
    public CTColorReplaceEffect[] getClrReplArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.CLRREPL$28, new CTColorReplaceEffect[0]);
    }
    
    @Override
    public CTColorReplaceEffect getClrReplArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().find_element_user(CTEffectContainerImpl.CLRREPL$28, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.CLRREPL$28);
        }
    }
    
    @Override
    public void setClrReplArray(final CTColorReplaceEffect[] clrReplArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clrReplArray, CTEffectContainerImpl.CLRREPL$28);
    }
    
    @Override
    public void setClrReplArray(final int i, final CTColorReplaceEffect clrRepl) {
        this.generatedSetterHelperImpl((XmlObject)clrRepl, CTEffectContainerImpl.CLRREPL$28, i, (short)2);
    }
    
    @Override
    public CTColorReplaceEffect insertNewClrRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().insert_element_user(CTEffectContainerImpl.CLRREPL$28, i);
            return target;
        }
    }
    
    @Override
    public CTColorReplaceEffect addNewClrRepl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorReplaceEffect target = null;
            target = (CTColorReplaceEffect)this.get_store().add_element_user(CTEffectContainerImpl.CLRREPL$28);
            return target;
        }
    }
    
    @Override
    public void removeClrRepl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.CLRREPL$28, i);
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
                    return CTEffectContainerImpl.this.getDuotoneArray(i);
                }
                
                @Override
                public CTDuotoneEffect set(final int i, final CTDuotoneEffect o) {
                    final CTDuotoneEffect old = CTEffectContainerImpl.this.getDuotoneArray(i);
                    CTEffectContainerImpl.this.setDuotoneArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDuotoneEffect o) {
                    CTEffectContainerImpl.this.insertNewDuotone(i).set(o);
                }
                
                @Override
                public CTDuotoneEffect remove(final int i) {
                    final CTDuotoneEffect old = CTEffectContainerImpl.this.getDuotoneArray(i);
                    CTEffectContainerImpl.this.removeDuotone(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfDuotoneArray();
                }
            }
            return new DuotoneList();
        }
    }
    
    @Override
    public CTDuotoneEffect[] getDuotoneArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.DUOTONE$30, new CTDuotoneEffect[0]);
    }
    
    @Override
    public CTDuotoneEffect getDuotoneArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().find_element_user(CTEffectContainerImpl.DUOTONE$30, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.DUOTONE$30);
        }
    }
    
    @Override
    public void setDuotoneArray(final CTDuotoneEffect[] duotoneArray) {
        this.check_orphaned();
        this.arraySetterHelper(duotoneArray, CTEffectContainerImpl.DUOTONE$30);
    }
    
    @Override
    public void setDuotoneArray(final int i, final CTDuotoneEffect duotone) {
        this.generatedSetterHelperImpl(duotone, CTEffectContainerImpl.DUOTONE$30, i, (short)2);
    }
    
    @Override
    public CTDuotoneEffect insertNewDuotone(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().insert_element_user(CTEffectContainerImpl.DUOTONE$30, i);
            return target;
        }
    }
    
    @Override
    public CTDuotoneEffect addNewDuotone() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDuotoneEffect target = null;
            target = (CTDuotoneEffect)this.get_store().add_element_user(CTEffectContainerImpl.DUOTONE$30);
            return target;
        }
    }
    
    @Override
    public void removeDuotone(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.DUOTONE$30, i);
        }
    }
    
    @Override
    public List<CTFillEffect> getFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FillList extends AbstractList<CTFillEffect>
            {
                @Override
                public CTFillEffect get(final int i) {
                    return CTEffectContainerImpl.this.getFillArray(i);
                }
                
                @Override
                public CTFillEffect set(final int i, final CTFillEffect o) {
                    final CTFillEffect old = CTEffectContainerImpl.this.getFillArray(i);
                    CTEffectContainerImpl.this.setFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFillEffect o) {
                    CTEffectContainerImpl.this.insertNewFill(i).set((XmlObject)o);
                }
                
                @Override
                public CTFillEffect remove(final int i) {
                    final CTFillEffect old = CTEffectContainerImpl.this.getFillArray(i);
                    CTEffectContainerImpl.this.removeFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfFillArray();
                }
            }
            return new FillList();
        }
    }
    
    @Override
    public CTFillEffect[] getFillArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.FILL$32, new CTFillEffect[0]);
    }
    
    @Override
    public CTFillEffect getFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillEffect target = null;
            target = (CTFillEffect)this.get_store().find_element_user(CTEffectContainerImpl.FILL$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.FILL$32);
        }
    }
    
    @Override
    public void setFillArray(final CTFillEffect[] fillArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fillArray, CTEffectContainerImpl.FILL$32);
    }
    
    @Override
    public void setFillArray(final int i, final CTFillEffect fill) {
        this.generatedSetterHelperImpl((XmlObject)fill, CTEffectContainerImpl.FILL$32, i, (short)2);
    }
    
    @Override
    public CTFillEffect insertNewFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillEffect target = null;
            target = (CTFillEffect)this.get_store().insert_element_user(CTEffectContainerImpl.FILL$32, i);
            return target;
        }
    }
    
    @Override
    public CTFillEffect addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillEffect target = null;
            target = (CTFillEffect)this.get_store().add_element_user(CTEffectContainerImpl.FILL$32);
            return target;
        }
    }
    
    @Override
    public void removeFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.FILL$32, i);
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
                    return CTEffectContainerImpl.this.getFillOverlayArray(i);
                }
                
                @Override
                public CTFillOverlayEffect set(final int i, final CTFillOverlayEffect o) {
                    final CTFillOverlayEffect old = CTEffectContainerImpl.this.getFillOverlayArray(i);
                    CTEffectContainerImpl.this.setFillOverlayArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFillOverlayEffect o) {
                    CTEffectContainerImpl.this.insertNewFillOverlay(i).set((XmlObject)o);
                }
                
                @Override
                public CTFillOverlayEffect remove(final int i) {
                    final CTFillOverlayEffect old = CTEffectContainerImpl.this.getFillOverlayArray(i);
                    CTEffectContainerImpl.this.removeFillOverlay(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfFillOverlayArray();
                }
            }
            return new FillOverlayList();
        }
    }
    
    @Override
    public CTFillOverlayEffect[] getFillOverlayArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.FILLOVERLAY$34, new CTFillOverlayEffect[0]);
    }
    
    @Override
    public CTFillOverlayEffect getFillOverlayArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().find_element_user(CTEffectContainerImpl.FILLOVERLAY$34, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.FILLOVERLAY$34);
        }
    }
    
    @Override
    public void setFillOverlayArray(final CTFillOverlayEffect[] fillOverlayArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fillOverlayArray, CTEffectContainerImpl.FILLOVERLAY$34);
    }
    
    @Override
    public void setFillOverlayArray(final int i, final CTFillOverlayEffect fillOverlay) {
        this.generatedSetterHelperImpl((XmlObject)fillOverlay, CTEffectContainerImpl.FILLOVERLAY$34, i, (short)2);
    }
    
    @Override
    public CTFillOverlayEffect insertNewFillOverlay(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().insert_element_user(CTEffectContainerImpl.FILLOVERLAY$34, i);
            return target;
        }
    }
    
    @Override
    public CTFillOverlayEffect addNewFillOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFillOverlayEffect target = null;
            target = (CTFillOverlayEffect)this.get_store().add_element_user(CTEffectContainerImpl.FILLOVERLAY$34);
            return target;
        }
    }
    
    @Override
    public void removeFillOverlay(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.FILLOVERLAY$34, i);
        }
    }
    
    @Override
    public List<CTGlowEffect> getGlowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GlowList extends AbstractList<CTGlowEffect>
            {
                @Override
                public CTGlowEffect get(final int i) {
                    return CTEffectContainerImpl.this.getGlowArray(i);
                }
                
                @Override
                public CTGlowEffect set(final int i, final CTGlowEffect o) {
                    final CTGlowEffect old = CTEffectContainerImpl.this.getGlowArray(i);
                    CTEffectContainerImpl.this.setGlowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGlowEffect o) {
                    CTEffectContainerImpl.this.insertNewGlow(i).set((XmlObject)o);
                }
                
                @Override
                public CTGlowEffect remove(final int i) {
                    final CTGlowEffect old = CTEffectContainerImpl.this.getGlowArray(i);
                    CTEffectContainerImpl.this.removeGlow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfGlowArray();
                }
            }
            return new GlowList();
        }
    }
    
    @Override
    public CTGlowEffect[] getGlowArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.GLOW$36, new CTGlowEffect[0]);
    }
    
    @Override
    public CTGlowEffect getGlowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGlowEffect target = null;
            target = (CTGlowEffect)this.get_store().find_element_user(CTEffectContainerImpl.GLOW$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGlowArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.GLOW$36);
        }
    }
    
    @Override
    public void setGlowArray(final CTGlowEffect[] glowArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])glowArray, CTEffectContainerImpl.GLOW$36);
    }
    
    @Override
    public void setGlowArray(final int i, final CTGlowEffect glow) {
        this.generatedSetterHelperImpl((XmlObject)glow, CTEffectContainerImpl.GLOW$36, i, (short)2);
    }
    
    @Override
    public CTGlowEffect insertNewGlow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGlowEffect target = null;
            target = (CTGlowEffect)this.get_store().insert_element_user(CTEffectContainerImpl.GLOW$36, i);
            return target;
        }
    }
    
    @Override
    public CTGlowEffect addNewGlow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGlowEffect target = null;
            target = (CTGlowEffect)this.get_store().add_element_user(CTEffectContainerImpl.GLOW$36);
            return target;
        }
    }
    
    @Override
    public void removeGlow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.GLOW$36, i);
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
                    return CTEffectContainerImpl.this.getGraysclArray(i);
                }
                
                @Override
                public CTGrayscaleEffect set(final int i, final CTGrayscaleEffect o) {
                    final CTGrayscaleEffect old = CTEffectContainerImpl.this.getGraysclArray(i);
                    CTEffectContainerImpl.this.setGraysclArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGrayscaleEffect o) {
                    CTEffectContainerImpl.this.insertNewGrayscl(i).set((XmlObject)o);
                }
                
                @Override
                public CTGrayscaleEffect remove(final int i) {
                    final CTGrayscaleEffect old = CTEffectContainerImpl.this.getGraysclArray(i);
                    CTEffectContainerImpl.this.removeGrayscl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfGraysclArray();
                }
            }
            return new GraysclList();
        }
    }
    
    @Override
    public CTGrayscaleEffect[] getGraysclArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.GRAYSCL$38, new CTGrayscaleEffect[0]);
    }
    
    @Override
    public CTGrayscaleEffect getGraysclArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().find_element_user(CTEffectContainerImpl.GRAYSCL$38, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.GRAYSCL$38);
        }
    }
    
    @Override
    public void setGraysclArray(final CTGrayscaleEffect[] graysclArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])graysclArray, CTEffectContainerImpl.GRAYSCL$38);
    }
    
    @Override
    public void setGraysclArray(final int i, final CTGrayscaleEffect grayscl) {
        this.generatedSetterHelperImpl((XmlObject)grayscl, CTEffectContainerImpl.GRAYSCL$38, i, (short)2);
    }
    
    @Override
    public CTGrayscaleEffect insertNewGrayscl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().insert_element_user(CTEffectContainerImpl.GRAYSCL$38, i);
            return target;
        }
    }
    
    @Override
    public CTGrayscaleEffect addNewGrayscl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGrayscaleEffect target = null;
            target = (CTGrayscaleEffect)this.get_store().add_element_user(CTEffectContainerImpl.GRAYSCL$38);
            return target;
        }
    }
    
    @Override
    public void removeGrayscl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.GRAYSCL$38, i);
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
                    return CTEffectContainerImpl.this.getHslArray(i);
                }
                
                @Override
                public CTHSLEffect set(final int i, final CTHSLEffect o) {
                    final CTHSLEffect old = CTEffectContainerImpl.this.getHslArray(i);
                    CTEffectContainerImpl.this.setHslArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHSLEffect o) {
                    CTEffectContainerImpl.this.insertNewHsl(i).set((XmlObject)o);
                }
                
                @Override
                public CTHSLEffect remove(final int i) {
                    final CTHSLEffect old = CTEffectContainerImpl.this.getHslArray(i);
                    CTEffectContainerImpl.this.removeHsl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfHslArray();
                }
            }
            return new HslList();
        }
    }
    
    @Override
    public CTHSLEffect[] getHslArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.HSL$40, new CTHSLEffect[0]);
    }
    
    @Override
    public CTHSLEffect getHslArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().find_element_user(CTEffectContainerImpl.HSL$40, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.HSL$40);
        }
    }
    
    @Override
    public void setHslArray(final CTHSLEffect[] hslArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])hslArray, CTEffectContainerImpl.HSL$40);
    }
    
    @Override
    public void setHslArray(final int i, final CTHSLEffect hsl) {
        this.generatedSetterHelperImpl((XmlObject)hsl, CTEffectContainerImpl.HSL$40, i, (short)2);
    }
    
    @Override
    public CTHSLEffect insertNewHsl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().insert_element_user(CTEffectContainerImpl.HSL$40, i);
            return target;
        }
    }
    
    @Override
    public CTHSLEffect addNewHsl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHSLEffect target = null;
            target = (CTHSLEffect)this.get_store().add_element_user(CTEffectContainerImpl.HSL$40);
            return target;
        }
    }
    
    @Override
    public void removeHsl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.HSL$40, i);
        }
    }
    
    @Override
    public List<CTInnerShadowEffect> getInnerShdwList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InnerShdwList extends AbstractList<CTInnerShadowEffect>
            {
                @Override
                public CTInnerShadowEffect get(final int i) {
                    return CTEffectContainerImpl.this.getInnerShdwArray(i);
                }
                
                @Override
                public CTInnerShadowEffect set(final int i, final CTInnerShadowEffect o) {
                    final CTInnerShadowEffect old = CTEffectContainerImpl.this.getInnerShdwArray(i);
                    CTEffectContainerImpl.this.setInnerShdwArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInnerShadowEffect o) {
                    CTEffectContainerImpl.this.insertNewInnerShdw(i).set((XmlObject)o);
                }
                
                @Override
                public CTInnerShadowEffect remove(final int i) {
                    final CTInnerShadowEffect old = CTEffectContainerImpl.this.getInnerShdwArray(i);
                    CTEffectContainerImpl.this.removeInnerShdw(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfInnerShdwArray();
                }
            }
            return new InnerShdwList();
        }
    }
    
    @Override
    public CTInnerShadowEffect[] getInnerShdwArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.INNERSHDW$42, new CTInnerShadowEffect[0]);
    }
    
    @Override
    public CTInnerShadowEffect getInnerShdwArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInnerShadowEffect target = null;
            target = (CTInnerShadowEffect)this.get_store().find_element_user(CTEffectContainerImpl.INNERSHDW$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInnerShdwArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.INNERSHDW$42);
        }
    }
    
    @Override
    public void setInnerShdwArray(final CTInnerShadowEffect[] innerShdwArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])innerShdwArray, CTEffectContainerImpl.INNERSHDW$42);
    }
    
    @Override
    public void setInnerShdwArray(final int i, final CTInnerShadowEffect innerShdw) {
        this.generatedSetterHelperImpl((XmlObject)innerShdw, CTEffectContainerImpl.INNERSHDW$42, i, (short)2);
    }
    
    @Override
    public CTInnerShadowEffect insertNewInnerShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInnerShadowEffect target = null;
            target = (CTInnerShadowEffect)this.get_store().insert_element_user(CTEffectContainerImpl.INNERSHDW$42, i);
            return target;
        }
    }
    
    @Override
    public CTInnerShadowEffect addNewInnerShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInnerShadowEffect target = null;
            target = (CTInnerShadowEffect)this.get_store().add_element_user(CTEffectContainerImpl.INNERSHDW$42);
            return target;
        }
    }
    
    @Override
    public void removeInnerShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.INNERSHDW$42, i);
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
                    return CTEffectContainerImpl.this.getLumArray(i);
                }
                
                @Override
                public CTLuminanceEffect set(final int i, final CTLuminanceEffect o) {
                    final CTLuminanceEffect old = CTEffectContainerImpl.this.getLumArray(i);
                    CTEffectContainerImpl.this.setLumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLuminanceEffect o) {
                    CTEffectContainerImpl.this.insertNewLum(i).set((XmlObject)o);
                }
                
                @Override
                public CTLuminanceEffect remove(final int i) {
                    final CTLuminanceEffect old = CTEffectContainerImpl.this.getLumArray(i);
                    CTEffectContainerImpl.this.removeLum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfLumArray();
                }
            }
            return new LumList();
        }
    }
    
    @Override
    public CTLuminanceEffect[] getLumArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.LUM$44, new CTLuminanceEffect[0]);
    }
    
    @Override
    public CTLuminanceEffect getLumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().find_element_user(CTEffectContainerImpl.LUM$44, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.LUM$44);
        }
    }
    
    @Override
    public void setLumArray(final CTLuminanceEffect[] lumArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])lumArray, CTEffectContainerImpl.LUM$44);
    }
    
    @Override
    public void setLumArray(final int i, final CTLuminanceEffect lum) {
        this.generatedSetterHelperImpl((XmlObject)lum, CTEffectContainerImpl.LUM$44, i, (short)2);
    }
    
    @Override
    public CTLuminanceEffect insertNewLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().insert_element_user(CTEffectContainerImpl.LUM$44, i);
            return target;
        }
    }
    
    @Override
    public CTLuminanceEffect addNewLum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLuminanceEffect target = null;
            target = (CTLuminanceEffect)this.get_store().add_element_user(CTEffectContainerImpl.LUM$44);
            return target;
        }
    }
    
    @Override
    public void removeLum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.LUM$44, i);
        }
    }
    
    @Override
    public List<CTOuterShadowEffect> getOuterShdwList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OuterShdwList extends AbstractList<CTOuterShadowEffect>
            {
                @Override
                public CTOuterShadowEffect get(final int i) {
                    return CTEffectContainerImpl.this.getOuterShdwArray(i);
                }
                
                @Override
                public CTOuterShadowEffect set(final int i, final CTOuterShadowEffect o) {
                    final CTOuterShadowEffect old = CTEffectContainerImpl.this.getOuterShdwArray(i);
                    CTEffectContainerImpl.this.setOuterShdwArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOuterShadowEffect o) {
                    CTEffectContainerImpl.this.insertNewOuterShdw(i).set(o);
                }
                
                @Override
                public CTOuterShadowEffect remove(final int i) {
                    final CTOuterShadowEffect old = CTEffectContainerImpl.this.getOuterShdwArray(i);
                    CTEffectContainerImpl.this.removeOuterShdw(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfOuterShdwArray();
                }
            }
            return new OuterShdwList();
        }
    }
    
    @Override
    public CTOuterShadowEffect[] getOuterShdwArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.OUTERSHDW$46, new CTOuterShadowEffect[0]);
    }
    
    @Override
    public CTOuterShadowEffect getOuterShdwArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOuterShadowEffect target = null;
            target = (CTOuterShadowEffect)this.get_store().find_element_user(CTEffectContainerImpl.OUTERSHDW$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOuterShdwArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.OUTERSHDW$46);
        }
    }
    
    @Override
    public void setOuterShdwArray(final CTOuterShadowEffect[] outerShdwArray) {
        this.check_orphaned();
        this.arraySetterHelper(outerShdwArray, CTEffectContainerImpl.OUTERSHDW$46);
    }
    
    @Override
    public void setOuterShdwArray(final int i, final CTOuterShadowEffect outerShdw) {
        this.generatedSetterHelperImpl(outerShdw, CTEffectContainerImpl.OUTERSHDW$46, i, (short)2);
    }
    
    @Override
    public CTOuterShadowEffect insertNewOuterShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOuterShadowEffect target = null;
            target = (CTOuterShadowEffect)this.get_store().insert_element_user(CTEffectContainerImpl.OUTERSHDW$46, i);
            return target;
        }
    }
    
    @Override
    public CTOuterShadowEffect addNewOuterShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOuterShadowEffect target = null;
            target = (CTOuterShadowEffect)this.get_store().add_element_user(CTEffectContainerImpl.OUTERSHDW$46);
            return target;
        }
    }
    
    @Override
    public void removeOuterShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.OUTERSHDW$46, i);
        }
    }
    
    @Override
    public List<CTPresetShadowEffect> getPrstShdwList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PrstShdwList extends AbstractList<CTPresetShadowEffect>
            {
                @Override
                public CTPresetShadowEffect get(final int i) {
                    return CTEffectContainerImpl.this.getPrstShdwArray(i);
                }
                
                @Override
                public CTPresetShadowEffect set(final int i, final CTPresetShadowEffect o) {
                    final CTPresetShadowEffect old = CTEffectContainerImpl.this.getPrstShdwArray(i);
                    CTEffectContainerImpl.this.setPrstShdwArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPresetShadowEffect o) {
                    CTEffectContainerImpl.this.insertNewPrstShdw(i).set((XmlObject)o);
                }
                
                @Override
                public CTPresetShadowEffect remove(final int i) {
                    final CTPresetShadowEffect old = CTEffectContainerImpl.this.getPrstShdwArray(i);
                    CTEffectContainerImpl.this.removePrstShdw(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfPrstShdwArray();
                }
            }
            return new PrstShdwList();
        }
    }
    
    @Override
    public CTPresetShadowEffect[] getPrstShdwArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.PRSTSHDW$48, new CTPresetShadowEffect[0]);
    }
    
    @Override
    public CTPresetShadowEffect getPrstShdwArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetShadowEffect target = null;
            target = (CTPresetShadowEffect)this.get_store().find_element_user(CTEffectContainerImpl.PRSTSHDW$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPrstShdwArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.PRSTSHDW$48);
        }
    }
    
    @Override
    public void setPrstShdwArray(final CTPresetShadowEffect[] prstShdwArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])prstShdwArray, CTEffectContainerImpl.PRSTSHDW$48);
    }
    
    @Override
    public void setPrstShdwArray(final int i, final CTPresetShadowEffect prstShdw) {
        this.generatedSetterHelperImpl((XmlObject)prstShdw, CTEffectContainerImpl.PRSTSHDW$48, i, (short)2);
    }
    
    @Override
    public CTPresetShadowEffect insertNewPrstShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetShadowEffect target = null;
            target = (CTPresetShadowEffect)this.get_store().insert_element_user(CTEffectContainerImpl.PRSTSHDW$48, i);
            return target;
        }
    }
    
    @Override
    public CTPresetShadowEffect addNewPrstShdw() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPresetShadowEffect target = null;
            target = (CTPresetShadowEffect)this.get_store().add_element_user(CTEffectContainerImpl.PRSTSHDW$48);
            return target;
        }
    }
    
    @Override
    public void removePrstShdw(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.PRSTSHDW$48, i);
        }
    }
    
    @Override
    public List<CTReflectionEffect> getReflectionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ReflectionList extends AbstractList<CTReflectionEffect>
            {
                @Override
                public CTReflectionEffect get(final int i) {
                    return CTEffectContainerImpl.this.getReflectionArray(i);
                }
                
                @Override
                public CTReflectionEffect set(final int i, final CTReflectionEffect o) {
                    final CTReflectionEffect old = CTEffectContainerImpl.this.getReflectionArray(i);
                    CTEffectContainerImpl.this.setReflectionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTReflectionEffect o) {
                    CTEffectContainerImpl.this.insertNewReflection(i).set((XmlObject)o);
                }
                
                @Override
                public CTReflectionEffect remove(final int i) {
                    final CTReflectionEffect old = CTEffectContainerImpl.this.getReflectionArray(i);
                    CTEffectContainerImpl.this.removeReflection(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfReflectionArray();
                }
            }
            return new ReflectionList();
        }
    }
    
    @Override
    public CTReflectionEffect[] getReflectionArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.REFLECTION$50, new CTReflectionEffect[0]);
    }
    
    @Override
    public CTReflectionEffect getReflectionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReflectionEffect target = null;
            target = (CTReflectionEffect)this.get_store().find_element_user(CTEffectContainerImpl.REFLECTION$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfReflectionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.REFLECTION$50);
        }
    }
    
    @Override
    public void setReflectionArray(final CTReflectionEffect[] reflectionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])reflectionArray, CTEffectContainerImpl.REFLECTION$50);
    }
    
    @Override
    public void setReflectionArray(final int i, final CTReflectionEffect reflection) {
        this.generatedSetterHelperImpl((XmlObject)reflection, CTEffectContainerImpl.REFLECTION$50, i, (short)2);
    }
    
    @Override
    public CTReflectionEffect insertNewReflection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReflectionEffect target = null;
            target = (CTReflectionEffect)this.get_store().insert_element_user(CTEffectContainerImpl.REFLECTION$50, i);
            return target;
        }
    }
    
    @Override
    public CTReflectionEffect addNewReflection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTReflectionEffect target = null;
            target = (CTReflectionEffect)this.get_store().add_element_user(CTEffectContainerImpl.REFLECTION$50);
            return target;
        }
    }
    
    @Override
    public void removeReflection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.REFLECTION$50, i);
        }
    }
    
    @Override
    public List<CTRelativeOffsetEffect> getRelOffList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RelOffList extends AbstractList<CTRelativeOffsetEffect>
            {
                @Override
                public CTRelativeOffsetEffect get(final int i) {
                    return CTEffectContainerImpl.this.getRelOffArray(i);
                }
                
                @Override
                public CTRelativeOffsetEffect set(final int i, final CTRelativeOffsetEffect o) {
                    final CTRelativeOffsetEffect old = CTEffectContainerImpl.this.getRelOffArray(i);
                    CTEffectContainerImpl.this.setRelOffArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRelativeOffsetEffect o) {
                    CTEffectContainerImpl.this.insertNewRelOff(i).set((XmlObject)o);
                }
                
                @Override
                public CTRelativeOffsetEffect remove(final int i) {
                    final CTRelativeOffsetEffect old = CTEffectContainerImpl.this.getRelOffArray(i);
                    CTEffectContainerImpl.this.removeRelOff(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfRelOffArray();
                }
            }
            return new RelOffList();
        }
    }
    
    @Override
    public CTRelativeOffsetEffect[] getRelOffArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.RELOFF$52, new CTRelativeOffsetEffect[0]);
    }
    
    @Override
    public CTRelativeOffsetEffect getRelOffArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeOffsetEffect target = null;
            target = (CTRelativeOffsetEffect)this.get_store().find_element_user(CTEffectContainerImpl.RELOFF$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRelOffArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.RELOFF$52);
        }
    }
    
    @Override
    public void setRelOffArray(final CTRelativeOffsetEffect[] relOffArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])relOffArray, CTEffectContainerImpl.RELOFF$52);
    }
    
    @Override
    public void setRelOffArray(final int i, final CTRelativeOffsetEffect relOff) {
        this.generatedSetterHelperImpl((XmlObject)relOff, CTEffectContainerImpl.RELOFF$52, i, (short)2);
    }
    
    @Override
    public CTRelativeOffsetEffect insertNewRelOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeOffsetEffect target = null;
            target = (CTRelativeOffsetEffect)this.get_store().insert_element_user(CTEffectContainerImpl.RELOFF$52, i);
            return target;
        }
    }
    
    @Override
    public CTRelativeOffsetEffect addNewRelOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeOffsetEffect target = null;
            target = (CTRelativeOffsetEffect)this.get_store().add_element_user(CTEffectContainerImpl.RELOFF$52);
            return target;
        }
    }
    
    @Override
    public void removeRelOff(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.RELOFF$52, i);
        }
    }
    
    @Override
    public List<CTSoftEdgesEffect> getSoftEdgeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SoftEdgeList extends AbstractList<CTSoftEdgesEffect>
            {
                @Override
                public CTSoftEdgesEffect get(final int i) {
                    return CTEffectContainerImpl.this.getSoftEdgeArray(i);
                }
                
                @Override
                public CTSoftEdgesEffect set(final int i, final CTSoftEdgesEffect o) {
                    final CTSoftEdgesEffect old = CTEffectContainerImpl.this.getSoftEdgeArray(i);
                    CTEffectContainerImpl.this.setSoftEdgeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSoftEdgesEffect o) {
                    CTEffectContainerImpl.this.insertNewSoftEdge(i).set((XmlObject)o);
                }
                
                @Override
                public CTSoftEdgesEffect remove(final int i) {
                    final CTSoftEdgesEffect old = CTEffectContainerImpl.this.getSoftEdgeArray(i);
                    CTEffectContainerImpl.this.removeSoftEdge(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfSoftEdgeArray();
                }
            }
            return new SoftEdgeList();
        }
    }
    
    @Override
    public CTSoftEdgesEffect[] getSoftEdgeArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.SOFTEDGE$54, new CTSoftEdgesEffect[0]);
    }
    
    @Override
    public CTSoftEdgesEffect getSoftEdgeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSoftEdgesEffect target = null;
            target = (CTSoftEdgesEffect)this.get_store().find_element_user(CTEffectContainerImpl.SOFTEDGE$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSoftEdgeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.SOFTEDGE$54);
        }
    }
    
    @Override
    public void setSoftEdgeArray(final CTSoftEdgesEffect[] softEdgeArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])softEdgeArray, CTEffectContainerImpl.SOFTEDGE$54);
    }
    
    @Override
    public void setSoftEdgeArray(final int i, final CTSoftEdgesEffect softEdge) {
        this.generatedSetterHelperImpl((XmlObject)softEdge, CTEffectContainerImpl.SOFTEDGE$54, i, (short)2);
    }
    
    @Override
    public CTSoftEdgesEffect insertNewSoftEdge(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSoftEdgesEffect target = null;
            target = (CTSoftEdgesEffect)this.get_store().insert_element_user(CTEffectContainerImpl.SOFTEDGE$54, i);
            return target;
        }
    }
    
    @Override
    public CTSoftEdgesEffect addNewSoftEdge() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSoftEdgesEffect target = null;
            target = (CTSoftEdgesEffect)this.get_store().add_element_user(CTEffectContainerImpl.SOFTEDGE$54);
            return target;
        }
    }
    
    @Override
    public void removeSoftEdge(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.SOFTEDGE$54, i);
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
                    return CTEffectContainerImpl.this.getTintArray(i);
                }
                
                @Override
                public CTTintEffect set(final int i, final CTTintEffect o) {
                    final CTTintEffect old = CTEffectContainerImpl.this.getTintArray(i);
                    CTEffectContainerImpl.this.setTintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTintEffect o) {
                    CTEffectContainerImpl.this.insertNewTint(i).set((XmlObject)o);
                }
                
                @Override
                public CTTintEffect remove(final int i) {
                    final CTTintEffect old = CTEffectContainerImpl.this.getTintArray(i);
                    CTEffectContainerImpl.this.removeTint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfTintArray();
                }
            }
            return new TintList();
        }
    }
    
    @Override
    public CTTintEffect[] getTintArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.TINT$56, new CTTintEffect[0]);
    }
    
    @Override
    public CTTintEffect getTintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().find_element_user(CTEffectContainerImpl.TINT$56, i);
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
            return this.get_store().count_elements(CTEffectContainerImpl.TINT$56);
        }
    }
    
    @Override
    public void setTintArray(final CTTintEffect[] tintArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])tintArray, CTEffectContainerImpl.TINT$56);
    }
    
    @Override
    public void setTintArray(final int i, final CTTintEffect tint) {
        this.generatedSetterHelperImpl((XmlObject)tint, CTEffectContainerImpl.TINT$56, i, (short)2);
    }
    
    @Override
    public CTTintEffect insertNewTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().insert_element_user(CTEffectContainerImpl.TINT$56, i);
            return target;
        }
    }
    
    @Override
    public CTTintEffect addNewTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTintEffect target = null;
            target = (CTTintEffect)this.get_store().add_element_user(CTEffectContainerImpl.TINT$56);
            return target;
        }
    }
    
    @Override
    public void removeTint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.TINT$56, i);
        }
    }
    
    @Override
    public List<CTTransformEffect> getXfrmList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class XfrmList extends AbstractList<CTTransformEffect>
            {
                @Override
                public CTTransformEffect get(final int i) {
                    return CTEffectContainerImpl.this.getXfrmArray(i);
                }
                
                @Override
                public CTTransformEffect set(final int i, final CTTransformEffect o) {
                    final CTTransformEffect old = CTEffectContainerImpl.this.getXfrmArray(i);
                    CTEffectContainerImpl.this.setXfrmArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTransformEffect o) {
                    CTEffectContainerImpl.this.insertNewXfrm(i).set((XmlObject)o);
                }
                
                @Override
                public CTTransformEffect remove(final int i) {
                    final CTTransformEffect old = CTEffectContainerImpl.this.getXfrmArray(i);
                    CTEffectContainerImpl.this.removeXfrm(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEffectContainerImpl.this.sizeOfXfrmArray();
                }
            }
            return new XfrmList();
        }
    }
    
    @Override
    public CTTransformEffect[] getXfrmArray() {
        return this.getXmlObjectArray(CTEffectContainerImpl.XFRM$58, new CTTransformEffect[0]);
    }
    
    @Override
    public CTTransformEffect getXfrmArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransformEffect target = null;
            target = (CTTransformEffect)this.get_store().find_element_user(CTEffectContainerImpl.XFRM$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfXfrmArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEffectContainerImpl.XFRM$58);
        }
    }
    
    @Override
    public void setXfrmArray(final CTTransformEffect[] xfrmArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])xfrmArray, CTEffectContainerImpl.XFRM$58);
    }
    
    @Override
    public void setXfrmArray(final int i, final CTTransformEffect xfrm) {
        this.generatedSetterHelperImpl((XmlObject)xfrm, CTEffectContainerImpl.XFRM$58, i, (short)2);
    }
    
    @Override
    public CTTransformEffect insertNewXfrm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransformEffect target = null;
            target = (CTTransformEffect)this.get_store().insert_element_user(CTEffectContainerImpl.XFRM$58, i);
            return target;
        }
    }
    
    @Override
    public CTTransformEffect addNewXfrm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTransformEffect target = null;
            target = (CTTransformEffect)this.get_store().add_element_user(CTEffectContainerImpl.XFRM$58);
            return target;
        }
    }
    
    @Override
    public void removeXfrm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEffectContainerImpl.XFRM$58, i);
        }
    }
    
    @Override
    public STEffectContainerType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTEffectContainerImpl.TYPE$60);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTEffectContainerImpl.TYPE$60);
            }
            if (target == null) {
                return null;
            }
            return (STEffectContainerType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STEffectContainerType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEffectContainerType target = null;
            target = (STEffectContainerType)this.get_store().find_attribute_user(CTEffectContainerImpl.TYPE$60);
            if (target == null) {
                target = (STEffectContainerType)this.get_default_attribute_value(CTEffectContainerImpl.TYPE$60);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTEffectContainerImpl.TYPE$60) != null;
        }
    }
    
    @Override
    public void setType(final STEffectContainerType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTEffectContainerImpl.TYPE$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTEffectContainerImpl.TYPE$60);
            }
            target.setEnumValue((StringEnumAbstractBase)type);
        }
    }
    
    @Override
    public void xsetType(final STEffectContainerType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEffectContainerType target = null;
            target = (STEffectContainerType)this.get_store().find_attribute_user(CTEffectContainerImpl.TYPE$60);
            if (target == null) {
                target = (STEffectContainerType)this.get_store().add_attribute_user(CTEffectContainerImpl.TYPE$60);
            }
            target.set((XmlObject)type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTEffectContainerImpl.TYPE$60);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTEffectContainerImpl.NAME$62);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTEffectContainerImpl.NAME$62);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTEffectContainerImpl.NAME$62) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTEffectContainerImpl.NAME$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTEffectContainerImpl.NAME$62);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlToken name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(CTEffectContainerImpl.NAME$62);
            if (target == null) {
                target = (XmlToken)this.get_store().add_attribute_user(CTEffectContainerImpl.NAME$62);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTEffectContainerImpl.NAME$62);
        }
    }
    
    static {
        CONT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cont");
        EFFECT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effect");
        ALPHABILEVEL$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaBiLevel");
        ALPHACEILING$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaCeiling");
        ALPHAFLOOR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaFloor");
        ALPHAINV$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaInv");
        ALPHAMOD$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaMod");
        ALPHAMODFIX$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaModFix");
        ALPHAOUTSET$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaOutset");
        ALPHAREPL$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaRepl");
        BILEVEL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "biLevel");
        BLEND$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blend");
        BLUR$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blur");
        CLRCHANGE$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrChange");
        CLRREPL$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrRepl");
        DUOTONE$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "duotone");
        FILL$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fill");
        FILLOVERLAY$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fillOverlay");
        GLOW$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "glow");
        GRAYSCL$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "grayscl");
        HSL$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hsl");
        INNERSHDW$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "innerShdw");
        LUM$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lum");
        OUTERSHDW$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "outerShdw");
        PRSTSHDW$48 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstShdw");
        REFLECTION$50 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "reflection");
        RELOFF$52 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "relOff");
        SOFTEDGE$54 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "softEdge");
        TINT$56 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tint");
        XFRM$58 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "xfrm");
        TYPE$60 = new QName("", "type");
        NAME$62 = new QName("", "name");
    }
}
