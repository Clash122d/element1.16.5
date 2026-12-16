// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTTLMediaNodeVideo;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLMediaNodeAudio;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLSetBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommandBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateScaleBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateRotationBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateMotionBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateEffectBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateColorBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLAnimateBehavior;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeNodeExclusive;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeNodeSequence;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeNodeParallel;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTimeNodeList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTimeNodeListImpl extends XmlComplexContentImpl implements CTTimeNodeList
{
    private static final long serialVersionUID = 1L;
    private static final QName PAR$0;
    private static final QName SEQ$2;
    private static final QName EXCL$4;
    private static final QName ANIM$6;
    private static final QName ANIMCLR$8;
    private static final QName ANIMEFFECT$10;
    private static final QName ANIMMOTION$12;
    private static final QName ANIMROT$14;
    private static final QName ANIMSCALE$16;
    private static final QName CMD$18;
    private static final QName SET$20;
    private static final QName AUDIO$22;
    private static final QName VIDEO$24;
    
    public CTTimeNodeListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTLTimeNodeParallel> getParList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ParList extends AbstractList<CTTLTimeNodeParallel>
            {
                @Override
                public CTTLTimeNodeParallel get(final int i) {
                    return CTTimeNodeListImpl.this.getParArray(i);
                }
                
                @Override
                public CTTLTimeNodeParallel set(final int i, final CTTLTimeNodeParallel o) {
                    final CTTLTimeNodeParallel old = CTTimeNodeListImpl.this.getParArray(i);
                    CTTimeNodeListImpl.this.setParArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLTimeNodeParallel o) {
                    CTTimeNodeListImpl.this.insertNewPar(i).set(o);
                }
                
                @Override
                public CTTLTimeNodeParallel remove(final int i) {
                    final CTTLTimeNodeParallel old = CTTimeNodeListImpl.this.getParArray(i);
                    CTTimeNodeListImpl.this.removePar(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfParArray();
                }
            }
            return new ParList();
        }
    }
    
    @Override
    public CTTLTimeNodeParallel[] getParArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.PAR$0, new CTTLTimeNodeParallel[0]);
    }
    
    @Override
    public CTTLTimeNodeParallel getParArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeParallel target = null;
            target = (CTTLTimeNodeParallel)this.get_store().find_element_user(CTTimeNodeListImpl.PAR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfParArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.PAR$0);
        }
    }
    
    @Override
    public void setParArray(final CTTLTimeNodeParallel[] parArray) {
        this.check_orphaned();
        this.arraySetterHelper(parArray, CTTimeNodeListImpl.PAR$0);
    }
    
    @Override
    public void setParArray(final int i, final CTTLTimeNodeParallel par) {
        this.generatedSetterHelperImpl(par, CTTimeNodeListImpl.PAR$0, i, (short)2);
    }
    
    @Override
    public CTTLTimeNodeParallel insertNewPar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeParallel target = null;
            target = (CTTLTimeNodeParallel)this.get_store().insert_element_user(CTTimeNodeListImpl.PAR$0, i);
            return target;
        }
    }
    
    @Override
    public CTTLTimeNodeParallel addNewPar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeParallel target = null;
            target = (CTTLTimeNodeParallel)this.get_store().add_element_user(CTTimeNodeListImpl.PAR$0);
            return target;
        }
    }
    
    @Override
    public void removePar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.PAR$0, i);
        }
    }
    
    @Override
    public List<CTTLTimeNodeSequence> getSeqList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SeqList extends AbstractList<CTTLTimeNodeSequence>
            {
                @Override
                public CTTLTimeNodeSequence get(final int i) {
                    return CTTimeNodeListImpl.this.getSeqArray(i);
                }
                
                @Override
                public CTTLTimeNodeSequence set(final int i, final CTTLTimeNodeSequence o) {
                    final CTTLTimeNodeSequence old = CTTimeNodeListImpl.this.getSeqArray(i);
                    CTTimeNodeListImpl.this.setSeqArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLTimeNodeSequence o) {
                    CTTimeNodeListImpl.this.insertNewSeq(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLTimeNodeSequence remove(final int i) {
                    final CTTLTimeNodeSequence old = CTTimeNodeListImpl.this.getSeqArray(i);
                    CTTimeNodeListImpl.this.removeSeq(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfSeqArray();
                }
            }
            return new SeqList();
        }
    }
    
    @Override
    public CTTLTimeNodeSequence[] getSeqArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.SEQ$2, new CTTLTimeNodeSequence[0]);
    }
    
    @Override
    public CTTLTimeNodeSequence getSeqArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeSequence target = null;
            target = (CTTLTimeNodeSequence)this.get_store().find_element_user(CTTimeNodeListImpl.SEQ$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSeqArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.SEQ$2);
        }
    }
    
    @Override
    public void setSeqArray(final CTTLTimeNodeSequence[] seqArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])seqArray, CTTimeNodeListImpl.SEQ$2);
    }
    
    @Override
    public void setSeqArray(final int i, final CTTLTimeNodeSequence seq) {
        this.generatedSetterHelperImpl((XmlObject)seq, CTTimeNodeListImpl.SEQ$2, i, (short)2);
    }
    
    @Override
    public CTTLTimeNodeSequence insertNewSeq(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeSequence target = null;
            target = (CTTLTimeNodeSequence)this.get_store().insert_element_user(CTTimeNodeListImpl.SEQ$2, i);
            return target;
        }
    }
    
    @Override
    public CTTLTimeNodeSequence addNewSeq() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeSequence target = null;
            target = (CTTLTimeNodeSequence)this.get_store().add_element_user(CTTimeNodeListImpl.SEQ$2);
            return target;
        }
    }
    
    @Override
    public void removeSeq(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.SEQ$2, i);
        }
    }
    
    @Override
    public List<CTTLTimeNodeExclusive> getExclList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExclList extends AbstractList<CTTLTimeNodeExclusive>
            {
                @Override
                public CTTLTimeNodeExclusive get(final int i) {
                    return CTTimeNodeListImpl.this.getExclArray(i);
                }
                
                @Override
                public CTTLTimeNodeExclusive set(final int i, final CTTLTimeNodeExclusive o) {
                    final CTTLTimeNodeExclusive old = CTTimeNodeListImpl.this.getExclArray(i);
                    CTTimeNodeListImpl.this.setExclArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLTimeNodeExclusive o) {
                    CTTimeNodeListImpl.this.insertNewExcl(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLTimeNodeExclusive remove(final int i) {
                    final CTTLTimeNodeExclusive old = CTTimeNodeListImpl.this.getExclArray(i);
                    CTTimeNodeListImpl.this.removeExcl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfExclArray();
                }
            }
            return new ExclList();
        }
    }
    
    @Override
    public CTTLTimeNodeExclusive[] getExclArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.EXCL$4, new CTTLTimeNodeExclusive[0]);
    }
    
    @Override
    public CTTLTimeNodeExclusive getExclArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeExclusive target = null;
            target = (CTTLTimeNodeExclusive)this.get_store().find_element_user(CTTimeNodeListImpl.EXCL$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExclArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.EXCL$4);
        }
    }
    
    @Override
    public void setExclArray(final CTTLTimeNodeExclusive[] exclArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])exclArray, CTTimeNodeListImpl.EXCL$4);
    }
    
    @Override
    public void setExclArray(final int i, final CTTLTimeNodeExclusive excl) {
        this.generatedSetterHelperImpl((XmlObject)excl, CTTimeNodeListImpl.EXCL$4, i, (short)2);
    }
    
    @Override
    public CTTLTimeNodeExclusive insertNewExcl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeExclusive target = null;
            target = (CTTLTimeNodeExclusive)this.get_store().insert_element_user(CTTimeNodeListImpl.EXCL$4, i);
            return target;
        }
    }
    
    @Override
    public CTTLTimeNodeExclusive addNewExcl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTimeNodeExclusive target = null;
            target = (CTTLTimeNodeExclusive)this.get_store().add_element_user(CTTimeNodeListImpl.EXCL$4);
            return target;
        }
    }
    
    @Override
    public void removeExcl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.EXCL$4, i);
        }
    }
    
    @Override
    public List<CTTLAnimateBehavior> getAnimList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimList extends AbstractList<CTTLAnimateBehavior>
            {
                @Override
                public CTTLAnimateBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimArray(i);
                }
                
                @Override
                public CTTLAnimateBehavior set(final int i, final CTTLAnimateBehavior o) {
                    final CTTLAnimateBehavior old = CTTimeNodeListImpl.this.getAnimArray(i);
                    CTTimeNodeListImpl.this.setAnimArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnim(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateBehavior remove(final int i) {
                    final CTTLAnimateBehavior old = CTTimeNodeListImpl.this.getAnimArray(i);
                    CTTimeNodeListImpl.this.removeAnim(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimArray();
                }
            }
            return new AnimList();
        }
    }
    
    @Override
    public CTTLAnimateBehavior[] getAnimArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIM$6, new CTTLAnimateBehavior[0]);
    }
    
    @Override
    public CTTLAnimateBehavior getAnimArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateBehavior target = null;
            target = (CTTLAnimateBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIM$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIM$6);
        }
    }
    
    @Override
    public void setAnimArray(final CTTLAnimateBehavior[] animArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animArray, CTTimeNodeListImpl.ANIM$6);
    }
    
    @Override
    public void setAnimArray(final int i, final CTTLAnimateBehavior anim) {
        this.generatedSetterHelperImpl((XmlObject)anim, CTTimeNodeListImpl.ANIM$6, i, (short)2);
    }
    
    @Override
    public CTTLAnimateBehavior insertNewAnim(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateBehavior target = null;
            target = (CTTLAnimateBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIM$6, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateBehavior addNewAnim() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateBehavior target = null;
            target = (CTTLAnimateBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIM$6);
            return target;
        }
    }
    
    @Override
    public void removeAnim(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIM$6, i);
        }
    }
    
    @Override
    public List<CTTLAnimateColorBehavior> getAnimClrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimClrList extends AbstractList<CTTLAnimateColorBehavior>
            {
                @Override
                public CTTLAnimateColorBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimClrArray(i);
                }
                
                @Override
                public CTTLAnimateColorBehavior set(final int i, final CTTLAnimateColorBehavior o) {
                    final CTTLAnimateColorBehavior old = CTTimeNodeListImpl.this.getAnimClrArray(i);
                    CTTimeNodeListImpl.this.setAnimClrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateColorBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnimClr(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateColorBehavior remove(final int i) {
                    final CTTLAnimateColorBehavior old = CTTimeNodeListImpl.this.getAnimClrArray(i);
                    CTTimeNodeListImpl.this.removeAnimClr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimClrArray();
                }
            }
            return new AnimClrList();
        }
    }
    
    @Override
    public CTTLAnimateColorBehavior[] getAnimClrArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIMCLR$8, new CTTLAnimateColorBehavior[0]);
    }
    
    @Override
    public CTTLAnimateColorBehavior getAnimClrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateColorBehavior target = null;
            target = (CTTLAnimateColorBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIMCLR$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimClrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIMCLR$8);
        }
    }
    
    @Override
    public void setAnimClrArray(final CTTLAnimateColorBehavior[] animClrArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animClrArray, CTTimeNodeListImpl.ANIMCLR$8);
    }
    
    @Override
    public void setAnimClrArray(final int i, final CTTLAnimateColorBehavior animClr) {
        this.generatedSetterHelperImpl((XmlObject)animClr, CTTimeNodeListImpl.ANIMCLR$8, i, (short)2);
    }
    
    @Override
    public CTTLAnimateColorBehavior insertNewAnimClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateColorBehavior target = null;
            target = (CTTLAnimateColorBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIMCLR$8, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateColorBehavior addNewAnimClr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateColorBehavior target = null;
            target = (CTTLAnimateColorBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIMCLR$8);
            return target;
        }
    }
    
    @Override
    public void removeAnimClr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIMCLR$8, i);
        }
    }
    
    @Override
    public List<CTTLAnimateEffectBehavior> getAnimEffectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimEffectList extends AbstractList<CTTLAnimateEffectBehavior>
            {
                @Override
                public CTTLAnimateEffectBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimEffectArray(i);
                }
                
                @Override
                public CTTLAnimateEffectBehavior set(final int i, final CTTLAnimateEffectBehavior o) {
                    final CTTLAnimateEffectBehavior old = CTTimeNodeListImpl.this.getAnimEffectArray(i);
                    CTTimeNodeListImpl.this.setAnimEffectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateEffectBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnimEffect(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateEffectBehavior remove(final int i) {
                    final CTTLAnimateEffectBehavior old = CTTimeNodeListImpl.this.getAnimEffectArray(i);
                    CTTimeNodeListImpl.this.removeAnimEffect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimEffectArray();
                }
            }
            return new AnimEffectList();
        }
    }
    
    @Override
    public CTTLAnimateEffectBehavior[] getAnimEffectArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIMEFFECT$10, new CTTLAnimateEffectBehavior[0]);
    }
    
    @Override
    public CTTLAnimateEffectBehavior getAnimEffectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateEffectBehavior target = null;
            target = (CTTLAnimateEffectBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIMEFFECT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimEffectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIMEFFECT$10);
        }
    }
    
    @Override
    public void setAnimEffectArray(final CTTLAnimateEffectBehavior[] animEffectArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animEffectArray, CTTimeNodeListImpl.ANIMEFFECT$10);
    }
    
    @Override
    public void setAnimEffectArray(final int i, final CTTLAnimateEffectBehavior animEffect) {
        this.generatedSetterHelperImpl((XmlObject)animEffect, CTTimeNodeListImpl.ANIMEFFECT$10, i, (short)2);
    }
    
    @Override
    public CTTLAnimateEffectBehavior insertNewAnimEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateEffectBehavior target = null;
            target = (CTTLAnimateEffectBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIMEFFECT$10, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateEffectBehavior addNewAnimEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateEffectBehavior target = null;
            target = (CTTLAnimateEffectBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIMEFFECT$10);
            return target;
        }
    }
    
    @Override
    public void removeAnimEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIMEFFECT$10, i);
        }
    }
    
    @Override
    public List<CTTLAnimateMotionBehavior> getAnimMotionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimMotionList extends AbstractList<CTTLAnimateMotionBehavior>
            {
                @Override
                public CTTLAnimateMotionBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimMotionArray(i);
                }
                
                @Override
                public CTTLAnimateMotionBehavior set(final int i, final CTTLAnimateMotionBehavior o) {
                    final CTTLAnimateMotionBehavior old = CTTimeNodeListImpl.this.getAnimMotionArray(i);
                    CTTimeNodeListImpl.this.setAnimMotionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateMotionBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnimMotion(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateMotionBehavior remove(final int i) {
                    final CTTLAnimateMotionBehavior old = CTTimeNodeListImpl.this.getAnimMotionArray(i);
                    CTTimeNodeListImpl.this.removeAnimMotion(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimMotionArray();
                }
            }
            return new AnimMotionList();
        }
    }
    
    @Override
    public CTTLAnimateMotionBehavior[] getAnimMotionArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIMMOTION$12, new CTTLAnimateMotionBehavior[0]);
    }
    
    @Override
    public CTTLAnimateMotionBehavior getAnimMotionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateMotionBehavior target = null;
            target = (CTTLAnimateMotionBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIMMOTION$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimMotionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIMMOTION$12);
        }
    }
    
    @Override
    public void setAnimMotionArray(final CTTLAnimateMotionBehavior[] animMotionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animMotionArray, CTTimeNodeListImpl.ANIMMOTION$12);
    }
    
    @Override
    public void setAnimMotionArray(final int i, final CTTLAnimateMotionBehavior animMotion) {
        this.generatedSetterHelperImpl((XmlObject)animMotion, CTTimeNodeListImpl.ANIMMOTION$12, i, (short)2);
    }
    
    @Override
    public CTTLAnimateMotionBehavior insertNewAnimMotion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateMotionBehavior target = null;
            target = (CTTLAnimateMotionBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIMMOTION$12, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateMotionBehavior addNewAnimMotion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateMotionBehavior target = null;
            target = (CTTLAnimateMotionBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIMMOTION$12);
            return target;
        }
    }
    
    @Override
    public void removeAnimMotion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIMMOTION$12, i);
        }
    }
    
    @Override
    public List<CTTLAnimateRotationBehavior> getAnimRotList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimRotList extends AbstractList<CTTLAnimateRotationBehavior>
            {
                @Override
                public CTTLAnimateRotationBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimRotArray(i);
                }
                
                @Override
                public CTTLAnimateRotationBehavior set(final int i, final CTTLAnimateRotationBehavior o) {
                    final CTTLAnimateRotationBehavior old = CTTimeNodeListImpl.this.getAnimRotArray(i);
                    CTTimeNodeListImpl.this.setAnimRotArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateRotationBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnimRot(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateRotationBehavior remove(final int i) {
                    final CTTLAnimateRotationBehavior old = CTTimeNodeListImpl.this.getAnimRotArray(i);
                    CTTimeNodeListImpl.this.removeAnimRot(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimRotArray();
                }
            }
            return new AnimRotList();
        }
    }
    
    @Override
    public CTTLAnimateRotationBehavior[] getAnimRotArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIMROT$14, new CTTLAnimateRotationBehavior[0]);
    }
    
    @Override
    public CTTLAnimateRotationBehavior getAnimRotArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateRotationBehavior target = null;
            target = (CTTLAnimateRotationBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIMROT$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimRotArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIMROT$14);
        }
    }
    
    @Override
    public void setAnimRotArray(final CTTLAnimateRotationBehavior[] animRotArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animRotArray, CTTimeNodeListImpl.ANIMROT$14);
    }
    
    @Override
    public void setAnimRotArray(final int i, final CTTLAnimateRotationBehavior animRot) {
        this.generatedSetterHelperImpl((XmlObject)animRot, CTTimeNodeListImpl.ANIMROT$14, i, (short)2);
    }
    
    @Override
    public CTTLAnimateRotationBehavior insertNewAnimRot(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateRotationBehavior target = null;
            target = (CTTLAnimateRotationBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIMROT$14, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateRotationBehavior addNewAnimRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateRotationBehavior target = null;
            target = (CTTLAnimateRotationBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIMROT$14);
            return target;
        }
    }
    
    @Override
    public void removeAnimRot(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIMROT$14, i);
        }
    }
    
    @Override
    public List<CTTLAnimateScaleBehavior> getAnimScaleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnimScaleList extends AbstractList<CTTLAnimateScaleBehavior>
            {
                @Override
                public CTTLAnimateScaleBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getAnimScaleArray(i);
                }
                
                @Override
                public CTTLAnimateScaleBehavior set(final int i, final CTTLAnimateScaleBehavior o) {
                    final CTTLAnimateScaleBehavior old = CTTimeNodeListImpl.this.getAnimScaleArray(i);
                    CTTimeNodeListImpl.this.setAnimScaleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLAnimateScaleBehavior o) {
                    CTTimeNodeListImpl.this.insertNewAnimScale(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLAnimateScaleBehavior remove(final int i) {
                    final CTTLAnimateScaleBehavior old = CTTimeNodeListImpl.this.getAnimScaleArray(i);
                    CTTimeNodeListImpl.this.removeAnimScale(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAnimScaleArray();
                }
            }
            return new AnimScaleList();
        }
    }
    
    @Override
    public CTTLAnimateScaleBehavior[] getAnimScaleArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.ANIMSCALE$16, new CTTLAnimateScaleBehavior[0]);
    }
    
    @Override
    public CTTLAnimateScaleBehavior getAnimScaleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateScaleBehavior target = null;
            target = (CTTLAnimateScaleBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.ANIMSCALE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnimScaleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.ANIMSCALE$16);
        }
    }
    
    @Override
    public void setAnimScaleArray(final CTTLAnimateScaleBehavior[] animScaleArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])animScaleArray, CTTimeNodeListImpl.ANIMSCALE$16);
    }
    
    @Override
    public void setAnimScaleArray(final int i, final CTTLAnimateScaleBehavior animScale) {
        this.generatedSetterHelperImpl((XmlObject)animScale, CTTimeNodeListImpl.ANIMSCALE$16, i, (short)2);
    }
    
    @Override
    public CTTLAnimateScaleBehavior insertNewAnimScale(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateScaleBehavior target = null;
            target = (CTTLAnimateScaleBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.ANIMSCALE$16, i);
            return target;
        }
    }
    
    @Override
    public CTTLAnimateScaleBehavior addNewAnimScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLAnimateScaleBehavior target = null;
            target = (CTTLAnimateScaleBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.ANIMSCALE$16);
            return target;
        }
    }
    
    @Override
    public void removeAnimScale(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.ANIMSCALE$16, i);
        }
    }
    
    @Override
    public List<CTTLCommandBehavior> getCmdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CmdList extends AbstractList<CTTLCommandBehavior>
            {
                @Override
                public CTTLCommandBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getCmdArray(i);
                }
                
                @Override
                public CTTLCommandBehavior set(final int i, final CTTLCommandBehavior o) {
                    final CTTLCommandBehavior old = CTTimeNodeListImpl.this.getCmdArray(i);
                    CTTimeNodeListImpl.this.setCmdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLCommandBehavior o) {
                    CTTimeNodeListImpl.this.insertNewCmd(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLCommandBehavior remove(final int i) {
                    final CTTLCommandBehavior old = CTTimeNodeListImpl.this.getCmdArray(i);
                    CTTimeNodeListImpl.this.removeCmd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfCmdArray();
                }
            }
            return new CmdList();
        }
    }
    
    @Override
    public CTTLCommandBehavior[] getCmdArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.CMD$18, new CTTLCommandBehavior[0]);
    }
    
    @Override
    public CTTLCommandBehavior getCmdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommandBehavior target = null;
            target = (CTTLCommandBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.CMD$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCmdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.CMD$18);
        }
    }
    
    @Override
    public void setCmdArray(final CTTLCommandBehavior[] cmdArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])cmdArray, CTTimeNodeListImpl.CMD$18);
    }
    
    @Override
    public void setCmdArray(final int i, final CTTLCommandBehavior cmd) {
        this.generatedSetterHelperImpl((XmlObject)cmd, CTTimeNodeListImpl.CMD$18, i, (short)2);
    }
    
    @Override
    public CTTLCommandBehavior insertNewCmd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommandBehavior target = null;
            target = (CTTLCommandBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.CMD$18, i);
            return target;
        }
    }
    
    @Override
    public CTTLCommandBehavior addNewCmd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommandBehavior target = null;
            target = (CTTLCommandBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.CMD$18);
            return target;
        }
    }
    
    @Override
    public void removeCmd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.CMD$18, i);
        }
    }
    
    @Override
    public List<CTTLSetBehavior> getSetList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SetList extends AbstractList<CTTLSetBehavior>
            {
                @Override
                public CTTLSetBehavior get(final int i) {
                    return CTTimeNodeListImpl.this.getSetArray(i);
                }
                
                @Override
                public CTTLSetBehavior set(final int i, final CTTLSetBehavior o) {
                    final CTTLSetBehavior old = CTTimeNodeListImpl.this.getSetArray(i);
                    CTTimeNodeListImpl.this.setSetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLSetBehavior o) {
                    CTTimeNodeListImpl.this.insertNewSet(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLSetBehavior remove(final int i) {
                    final CTTLSetBehavior old = CTTimeNodeListImpl.this.getSetArray(i);
                    CTTimeNodeListImpl.this.removeSet(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfSetArray();
                }
            }
            return new SetList();
        }
    }
    
    @Override
    public CTTLSetBehavior[] getSetArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.SET$20, new CTTLSetBehavior[0]);
    }
    
    @Override
    public CTTLSetBehavior getSetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSetBehavior target = null;
            target = (CTTLSetBehavior)this.get_store().find_element_user(CTTimeNodeListImpl.SET$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.SET$20);
        }
    }
    
    @Override
    public void setSetArray(final CTTLSetBehavior[] setArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])setArray, CTTimeNodeListImpl.SET$20);
    }
    
    @Override
    public void setSetArray(final int i, final CTTLSetBehavior set) {
        this.generatedSetterHelperImpl((XmlObject)set, CTTimeNodeListImpl.SET$20, i, (short)2);
    }
    
    @Override
    public CTTLSetBehavior insertNewSet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSetBehavior target = null;
            target = (CTTLSetBehavior)this.get_store().insert_element_user(CTTimeNodeListImpl.SET$20, i);
            return target;
        }
    }
    
    @Override
    public CTTLSetBehavior addNewSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSetBehavior target = null;
            target = (CTTLSetBehavior)this.get_store().add_element_user(CTTimeNodeListImpl.SET$20);
            return target;
        }
    }
    
    @Override
    public void removeSet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.SET$20, i);
        }
    }
    
    @Override
    public List<CTTLMediaNodeAudio> getAudioList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AudioList extends AbstractList<CTTLMediaNodeAudio>
            {
                @Override
                public CTTLMediaNodeAudio get(final int i) {
                    return CTTimeNodeListImpl.this.getAudioArray(i);
                }
                
                @Override
                public CTTLMediaNodeAudio set(final int i, final CTTLMediaNodeAudio o) {
                    final CTTLMediaNodeAudio old = CTTimeNodeListImpl.this.getAudioArray(i);
                    CTTimeNodeListImpl.this.setAudioArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLMediaNodeAudio o) {
                    CTTimeNodeListImpl.this.insertNewAudio(i).set((XmlObject)o);
                }
                
                @Override
                public CTTLMediaNodeAudio remove(final int i) {
                    final CTTLMediaNodeAudio old = CTTimeNodeListImpl.this.getAudioArray(i);
                    CTTimeNodeListImpl.this.removeAudio(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfAudioArray();
                }
            }
            return new AudioList();
        }
    }
    
    @Override
    public CTTLMediaNodeAudio[] getAudioArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.AUDIO$22, new CTTLMediaNodeAudio[0]);
    }
    
    @Override
    public CTTLMediaNodeAudio getAudioArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeAudio target = null;
            target = (CTTLMediaNodeAudio)this.get_store().find_element_user(CTTimeNodeListImpl.AUDIO$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAudioArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.AUDIO$22);
        }
    }
    
    @Override
    public void setAudioArray(final CTTLMediaNodeAudio[] audioArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])audioArray, CTTimeNodeListImpl.AUDIO$22);
    }
    
    @Override
    public void setAudioArray(final int i, final CTTLMediaNodeAudio audio) {
        this.generatedSetterHelperImpl((XmlObject)audio, CTTimeNodeListImpl.AUDIO$22, i, (short)2);
    }
    
    @Override
    public CTTLMediaNodeAudio insertNewAudio(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeAudio target = null;
            target = (CTTLMediaNodeAudio)this.get_store().insert_element_user(CTTimeNodeListImpl.AUDIO$22, i);
            return target;
        }
    }
    
    @Override
    public CTTLMediaNodeAudio addNewAudio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeAudio target = null;
            target = (CTTLMediaNodeAudio)this.get_store().add_element_user(CTTimeNodeListImpl.AUDIO$22);
            return target;
        }
    }
    
    @Override
    public void removeAudio(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.AUDIO$22, i);
        }
    }
    
    @Override
    public List<CTTLMediaNodeVideo> getVideoList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VideoList extends AbstractList<CTTLMediaNodeVideo>
            {
                @Override
                public CTTLMediaNodeVideo get(final int i) {
                    return CTTimeNodeListImpl.this.getVideoArray(i);
                }
                
                @Override
                public CTTLMediaNodeVideo set(final int i, final CTTLMediaNodeVideo o) {
                    final CTTLMediaNodeVideo old = CTTimeNodeListImpl.this.getVideoArray(i);
                    CTTimeNodeListImpl.this.setVideoArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTLMediaNodeVideo o) {
                    CTTimeNodeListImpl.this.insertNewVideo(i).set(o);
                }
                
                @Override
                public CTTLMediaNodeVideo remove(final int i) {
                    final CTTLMediaNodeVideo old = CTTimeNodeListImpl.this.getVideoArray(i);
                    CTTimeNodeListImpl.this.removeVideo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTimeNodeListImpl.this.sizeOfVideoArray();
                }
            }
            return new VideoList();
        }
    }
    
    @Override
    public CTTLMediaNodeVideo[] getVideoArray() {
        return this.getXmlObjectArray(CTTimeNodeListImpl.VIDEO$24, new CTTLMediaNodeVideo[0]);
    }
    
    @Override
    public CTTLMediaNodeVideo getVideoArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeVideo target = null;
            target = (CTTLMediaNodeVideo)this.get_store().find_element_user(CTTimeNodeListImpl.VIDEO$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVideoArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTimeNodeListImpl.VIDEO$24);
        }
    }
    
    @Override
    public void setVideoArray(final CTTLMediaNodeVideo[] videoArray) {
        this.check_orphaned();
        this.arraySetterHelper(videoArray, CTTimeNodeListImpl.VIDEO$24);
    }
    
    @Override
    public void setVideoArray(final int i, final CTTLMediaNodeVideo video) {
        this.generatedSetterHelperImpl(video, CTTimeNodeListImpl.VIDEO$24, i, (short)2);
    }
    
    @Override
    public CTTLMediaNodeVideo insertNewVideo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeVideo target = null;
            target = (CTTLMediaNodeVideo)this.get_store().insert_element_user(CTTimeNodeListImpl.VIDEO$24, i);
            return target;
        }
    }
    
    @Override
    public CTTLMediaNodeVideo addNewVideo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLMediaNodeVideo target = null;
            target = (CTTLMediaNodeVideo)this.get_store().add_element_user(CTTimeNodeListImpl.VIDEO$24);
            return target;
        }
    }
    
    @Override
    public void removeVideo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTimeNodeListImpl.VIDEO$24, i);
        }
    }
    
    static {
        PAR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "par");
        SEQ$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "seq");
        EXCL$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "excl");
        ANIM$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "anim");
        ANIMCLR$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "animClr");
        ANIMEFFECT$10 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "animEffect");
        ANIMMOTION$12 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "animMotion");
        ANIMROT$14 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "animRot");
        ANIMSCALE$16 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "animScale");
        CMD$18 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmd");
        SET$20 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "set");
        AUDIO$22 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "audio");
        VIDEO$24 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "video");
    }
}
