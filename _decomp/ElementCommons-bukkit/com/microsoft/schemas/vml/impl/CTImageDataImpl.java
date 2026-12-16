// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlFloat;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTImageData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTImageDataImpl extends XmlComplexContentImpl implements CTImageData
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName SRC$2;
    private static final QName CROPLEFT$4;
    private static final QName CROPTOP$6;
    private static final QName CROPRIGHT$8;
    private static final QName CROPBOTTOM$10;
    private static final QName GAIN$12;
    private static final QName BLACKLEVEL$14;
    private static final QName GAMMA$16;
    private static final QName GRAYSCALE$18;
    private static final QName BILEVEL$20;
    private static final QName CHROMAKEY$22;
    private static final QName EMBOSSCOLOR$24;
    private static final QName RECOLORTARGET$26;
    private static final QName HREF$28;
    private static final QName ALTHREF$30;
    private static final QName TITLE$32;
    private static final QName OLEID$34;
    private static final QName DETECTMOUSECLICK$36;
    private static final QName MOVIE$38;
    private static final QName RELID$40;
    private static final QName ID2$42;
    private static final QName PICT$44;
    private static final QName HREF2$46;
    
    public CTImageDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.ID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.ID$0);
        }
    }
    
    @Override
    public String getSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.SRC$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.SRC$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.SRC$2) != null;
        }
    }
    
    @Override
    public void setSrc(final String src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.SRC$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.SRC$2);
            }
            target.setStringValue(src);
        }
    }
    
    @Override
    public void xsetSrc(final XmlString src) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.SRC$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.SRC$2);
            }
            target.set(src);
        }
    }
    
    @Override
    public void unsetSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.SRC$2);
        }
    }
    
    @Override
    public String getCropleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPLEFT$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCropleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPLEFT$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetCropleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.CROPLEFT$4) != null;
        }
    }
    
    @Override
    public void setCropleft(final String cropleft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPLEFT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.CROPLEFT$4);
            }
            target.setStringValue(cropleft);
        }
    }
    
    @Override
    public void xsetCropleft(final XmlString cropleft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPLEFT$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.CROPLEFT$4);
            }
            target.set(cropleft);
        }
    }
    
    @Override
    public void unsetCropleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.CROPLEFT$4);
        }
    }
    
    @Override
    public String getCroptop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPTOP$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCroptop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPTOP$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetCroptop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.CROPTOP$6) != null;
        }
    }
    
    @Override
    public void setCroptop(final String croptop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPTOP$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.CROPTOP$6);
            }
            target.setStringValue(croptop);
        }
    }
    
    @Override
    public void xsetCroptop(final XmlString croptop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPTOP$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.CROPTOP$6);
            }
            target.set(croptop);
        }
    }
    
    @Override
    public void unsetCroptop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.CROPTOP$6);
        }
    }
    
    @Override
    public String getCropright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCropright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetCropright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.CROPRIGHT$8) != null;
        }
    }
    
    @Override
    public void setCropright(final String cropright) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            }
            target.setStringValue(cropright);
        }
    }
    
    @Override
    public void xsetCropright(final XmlString cropright) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.CROPRIGHT$8);
            }
            target.set(cropright);
        }
    }
    
    @Override
    public void unsetCropright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.CROPRIGHT$8);
        }
    }
    
    @Override
    public String getCropbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCropbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetCropbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.CROPBOTTOM$10) != null;
        }
    }
    
    @Override
    public void setCropbottom(final String cropbottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            }
            target.setStringValue(cropbottom);
        }
    }
    
    @Override
    public void xsetCropbottom(final XmlString cropbottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.CROPBOTTOM$10);
            }
            target.set(cropbottom);
        }
    }
    
    @Override
    public void unsetCropbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.CROPBOTTOM$10);
        }
    }
    
    @Override
    public String getGain() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GAIN$12);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetGain() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.GAIN$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetGain() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.GAIN$12) != null;
        }
    }
    
    @Override
    public void setGain(final String gain) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GAIN$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.GAIN$12);
            }
            target.setStringValue(gain);
        }
    }
    
    @Override
    public void xsetGain(final XmlString gain) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.GAIN$12);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.GAIN$12);
            }
            target.set(gain);
        }
    }
    
    @Override
    public void unsetGain() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.GAIN$12);
        }
    }
    
    @Override
    public String getBlacklevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBlacklevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetBlacklevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.BLACKLEVEL$14) != null;
        }
    }
    
    @Override
    public void setBlacklevel(final String blacklevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            }
            target.setStringValue(blacklevel);
        }
    }
    
    @Override
    public void xsetBlacklevel(final XmlString blacklevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.BLACKLEVEL$14);
            }
            target.set(blacklevel);
        }
    }
    
    @Override
    public void unsetBlacklevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.BLACKLEVEL$14);
        }
    }
    
    @Override
    public String getGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GAMMA$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.GAMMA$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.GAMMA$16) != null;
        }
    }
    
    @Override
    public void setGamma(final String gamma) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GAMMA$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.GAMMA$16);
            }
            target.setStringValue(gamma);
        }
    }
    
    @Override
    public void xsetGamma(final XmlString gamma) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.GAMMA$16);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.GAMMA$16);
            }
            target.set(gamma);
        }
    }
    
    @Override
    public void unsetGamma() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.GAMMA$16);
        }
    }
    
    @Override
    public STTrueFalse.Enum getGrayscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetGrayscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetGrayscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.GRAYSCALE$18) != null;
        }
    }
    
    @Override
    public void setGrayscale(final STTrueFalse.Enum grayscale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            }
            target.setEnumValue(grayscale);
        }
    }
    
    @Override
    public void xsetGrayscale(final STTrueFalse grayscale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTImageDataImpl.GRAYSCALE$18);
            }
            target.set(grayscale);
        }
    }
    
    @Override
    public void unsetGrayscale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.GRAYSCALE$18);
        }
    }
    
    @Override
    public STTrueFalse.Enum getBilevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.BILEVEL$20);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetBilevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.BILEVEL$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetBilevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.BILEVEL$20) != null;
        }
    }
    
    @Override
    public void setBilevel(final STTrueFalse.Enum bilevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.BILEVEL$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.BILEVEL$20);
            }
            target.setEnumValue(bilevel);
        }
    }
    
    @Override
    public void xsetBilevel(final STTrueFalse bilevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.BILEVEL$20);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTImageDataImpl.BILEVEL$20);
            }
            target.set(bilevel);
        }
    }
    
    @Override
    public void unsetBilevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.BILEVEL$20);
        }
    }
    
    @Override
    public String getChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.CHROMAKEY$22) != null;
        }
    }
    
    @Override
    public void setChromakey(final String chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            }
            target.setStringValue(chromakey);
        }
    }
    
    @Override
    public void xsetChromakey(final STColorType chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTImageDataImpl.CHROMAKEY$22);
            }
            target.set(chromakey);
        }
    }
    
    @Override
    public void unsetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.CHROMAKEY$22);
        }
    }
    
    @Override
    public String getEmbosscolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetEmbosscolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbosscolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24) != null;
        }
    }
    
    @Override
    public void setEmbosscolor(final String embosscolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            }
            target.setStringValue(embosscolor);
        }
    }
    
    @Override
    public void xsetEmbosscolor(final STColorType embosscolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTImageDataImpl.EMBOSSCOLOR$24);
            }
            target.set(embosscolor);
        }
    }
    
    @Override
    public void unsetEmbosscolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.EMBOSSCOLOR$24);
        }
    }
    
    @Override
    public String getRecolortarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetRecolortarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetRecolortarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.RECOLORTARGET$26) != null;
        }
    }
    
    @Override
    public void setRecolortarget(final String recolortarget) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            }
            target.setStringValue(recolortarget);
        }
    }
    
    @Override
    public void xsetRecolortarget(final STColorType recolortarget) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTImageDataImpl.RECOLORTARGET$26);
            }
            target.set(recolortarget);
        }
    }
    
    @Override
    public void unsetRecolortarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.RECOLORTARGET$26);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.HREF$28);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.HREF$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.HREF$28) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.HREF$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.HREF$28);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.HREF$28);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.HREF$28);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.HREF$28);
        }
    }
    
    @Override
    public String getAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ALTHREF$30);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.ALTHREF$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.ALTHREF$30) != null;
        }
    }
    
    @Override
    public void setAlthref(final String althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ALTHREF$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.ALTHREF$30);
            }
            target.setStringValue(althref);
        }
    }
    
    @Override
    public void xsetAlthref(final XmlString althref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.ALTHREF$30);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.ALTHREF$30);
            }
            target.set(althref);
        }
    }
    
    @Override
    public void unsetAlthref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.ALTHREF$30);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.TITLE$32);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.TITLE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.TITLE$32) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.TITLE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.TITLE$32);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTImageDataImpl.TITLE$32);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTImageDataImpl.TITLE$32);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.TITLE$32);
        }
    }
    
    @Override
    public float getOleid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.OLEID$34);
            if (target == null) {
                return 0.0f;
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public XmlFloat xgetOleid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTImageDataImpl.OLEID$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetOleid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.OLEID$34) != null;
        }
    }
    
    @Override
    public void setOleid(final float oleid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.OLEID$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.OLEID$34);
            }
            target.setFloatValue(oleid);
        }
    }
    
    @Override
    public void xsetOleid(final XmlFloat oleid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTImageDataImpl.OLEID$34);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTImageDataImpl.OLEID$34);
            }
            target.set(oleid);
        }
    }
    
    @Override
    public void unsetOleid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.OLEID$34);
        }
    }
    
    @Override
    public STTrueFalse.Enum getDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36) != null;
        }
    }
    
    @Override
    public void setDetectmouseclick(final STTrueFalse.Enum detectmouseclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            }
            target.setEnumValue(detectmouseclick);
        }
    }
    
    @Override
    public void xsetDetectmouseclick(final STTrueFalse detectmouseclick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTImageDataImpl.DETECTMOUSECLICK$36);
            }
            target.set(detectmouseclick);
        }
    }
    
    @Override
    public void unsetDetectmouseclick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.DETECTMOUSECLICK$36);
        }
    }
    
    @Override
    public float getMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.MOVIE$38);
            if (target == null) {
                return 0.0f;
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public XmlFloat xgetMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTImageDataImpl.MOVIE$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.MOVIE$38) != null;
        }
    }
    
    @Override
    public void setMovie(final float movie) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.MOVIE$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.MOVIE$38);
            }
            target.setFloatValue(movie);
        }
    }
    
    @Override
    public void xsetMovie(final XmlFloat movie) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTImageDataImpl.MOVIE$38);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTImageDataImpl.MOVIE$38);
            }
            target.set(movie);
        }
    }
    
    @Override
    public void unsetMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.MOVIE$38);
        }
    }
    
    @Override
    public String getRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.RELID$40);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.RELID$40);
            return target;
        }
    }
    
    @Override
    public boolean isSetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.RELID$40) != null;
        }
    }
    
    @Override
    public void setRelid(final String relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.RELID$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.RELID$40);
            }
            target.setStringValue(relid);
        }
    }
    
    @Override
    public void xsetRelid(final STRelationshipId relid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.RELID$40);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTImageDataImpl.RELID$40);
            }
            target.set(relid);
        }
    }
    
    @Override
    public void unsetRelid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.RELID$40);
        }
    }
    
    @Override
    public String getId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ID2$42);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.ID2$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.ID2$42) != null;
        }
    }
    
    @Override
    public void setId2(final String id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.ID2$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.ID2$42);
            }
            target.setStringValue(id2);
        }
    }
    
    @Override
    public void xsetId2(final STRelationshipId id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.ID2$42);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTImageDataImpl.ID2$42);
            }
            target.set(id2);
        }
    }
    
    @Override
    public void unsetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.ID2$42);
        }
    }
    
    @Override
    public String getPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.PICT$44);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.PICT$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.PICT$44) != null;
        }
    }
    
    @Override
    public void setPict(final String pict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.PICT$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.PICT$44);
            }
            target.setStringValue(pict);
        }
    }
    
    @Override
    public void xsetPict(final STRelationshipId pict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.PICT$44);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTImageDataImpl.PICT$44);
            }
            target.set(pict);
        }
    }
    
    @Override
    public void unsetPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.PICT$44);
        }
    }
    
    @Override
    public String getHref2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.HREF2$46);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetHref2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.HREF2$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTImageDataImpl.HREF2$46) != null;
        }
    }
    
    @Override
    public void setHref2(final String href2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTImageDataImpl.HREF2$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTImageDataImpl.HREF2$46);
            }
            target.setStringValue(href2);
        }
    }
    
    @Override
    public void xsetHref2(final STRelationshipId href2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTImageDataImpl.HREF2$46);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTImageDataImpl.HREF2$46);
            }
            target.set(href2);
        }
    }
    
    @Override
    public void unsetHref2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTImageDataImpl.HREF2$46);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        SRC$2 = new QName("", "src");
        CROPLEFT$4 = new QName("", "cropleft");
        CROPTOP$6 = new QName("", "croptop");
        CROPRIGHT$8 = new QName("", "cropright");
        CROPBOTTOM$10 = new QName("", "cropbottom");
        GAIN$12 = new QName("", "gain");
        BLACKLEVEL$14 = new QName("", "blacklevel");
        GAMMA$16 = new QName("", "gamma");
        GRAYSCALE$18 = new QName("", "grayscale");
        BILEVEL$20 = new QName("", "bilevel");
        CHROMAKEY$22 = new QName("", "chromakey");
        EMBOSSCOLOR$24 = new QName("", "embosscolor");
        RECOLORTARGET$26 = new QName("", "recolortarget");
        HREF$28 = new QName("urn:schemas-microsoft-com:office:office", "href");
        ALTHREF$30 = new QName("urn:schemas-microsoft-com:office:office", "althref");
        TITLE$32 = new QName("urn:schemas-microsoft-com:office:office", "title");
        OLEID$34 = new QName("urn:schemas-microsoft-com:office:office", "oleid");
        DETECTMOUSECLICK$36 = new QName("urn:schemas-microsoft-com:office:office", "detectmouseclick");
        MOVIE$38 = new QName("urn:schemas-microsoft-com:office:office", "movie");
        RELID$40 = new QName("urn:schemas-microsoft-com:office:office", "relid");
        ID2$42 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        PICT$44 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "pict");
        HREF2$46 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "href");
    }
}
