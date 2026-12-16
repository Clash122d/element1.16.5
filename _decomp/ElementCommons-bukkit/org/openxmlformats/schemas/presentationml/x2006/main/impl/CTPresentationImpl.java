// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STConformanceClass;
import org.openxmlformats.schemas.presentationml.x2006.main.STBookmarkIdSeed;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTModifyVerifier;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.openxmlformats.schemas.presentationml.x2006.main.CTKinsoku;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomerDataList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPhotoAlbum;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomShowList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmbeddedFontList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSmartTags;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideSize;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHandoutMasterIdList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMasterIdList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterIdList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPresentation;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPresentationImpl extends XmlComplexContentImpl implements CTPresentation
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDMASTERIDLST$0;
    private static final QName NOTESMASTERIDLST$2;
    private static final QName HANDOUTMASTERIDLST$4;
    private static final QName SLDIDLST$6;
    private static final QName SLDSZ$8;
    private static final QName NOTESSZ$10;
    private static final QName SMARTTAGS$12;
    private static final QName EMBEDDEDFONTLST$14;
    private static final QName CUSTSHOWLST$16;
    private static final QName PHOTOALBUM$18;
    private static final QName CUSTDATALST$20;
    private static final QName KINSOKU$22;
    private static final QName DEFAULTTEXTSTYLE$24;
    private static final QName MODIFYVERIFIER$26;
    private static final QName EXTLST$28;
    private static final QName SERVERZOOM$30;
    private static final QName FIRSTSLIDENUM$32;
    private static final QName SHOWSPECIALPLSONTITLESLD$34;
    private static final QName RTL$36;
    private static final QName REMOVEPERSONALINFOONSAVE$38;
    private static final QName COMPATMODE$40;
    private static final QName STRICTFIRSTANDLASTCHARS$42;
    private static final QName EMBEDTRUETYPEFONTS$44;
    private static final QName SAVESUBSETFONTS$46;
    private static final QName AUTOCOMPRESSPICTURES$48;
    private static final QName BOOKMARKIDSEED$50;
    private static final QName CONFORMANCE$52;
    
    public CTPresentationImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSlideMasterIdList getSldMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterIdList target = null;
            target = (CTSlideMasterIdList)this.get_store().find_element_user(CTPresentationImpl.SLDMASTERIDLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.SLDMASTERIDLST$0) != 0;
        }
    }
    
    @Override
    public void setSldMasterIdLst(final CTSlideMasterIdList sldMasterIdLst) {
        this.generatedSetterHelperImpl(sldMasterIdLst, CTPresentationImpl.SLDMASTERIDLST$0, 0, (short)1);
    }
    
    @Override
    public CTSlideMasterIdList addNewSldMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterIdList target = null;
            target = (CTSlideMasterIdList)this.get_store().add_element_user(CTPresentationImpl.SLDMASTERIDLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetSldMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.SLDMASTERIDLST$0, 0);
        }
    }
    
    @Override
    public CTNotesMasterIdList getNotesMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesMasterIdList target = null;
            target = (CTNotesMasterIdList)this.get_store().find_element_user(CTPresentationImpl.NOTESMASTERIDLST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNotesMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.NOTESMASTERIDLST$2) != 0;
        }
    }
    
    @Override
    public void setNotesMasterIdLst(final CTNotesMasterIdList notesMasterIdLst) {
        this.generatedSetterHelperImpl(notesMasterIdLst, CTPresentationImpl.NOTESMASTERIDLST$2, 0, (short)1);
    }
    
    @Override
    public CTNotesMasterIdList addNewNotesMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNotesMasterIdList target = null;
            target = (CTNotesMasterIdList)this.get_store().add_element_user(CTPresentationImpl.NOTESMASTERIDLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetNotesMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.NOTESMASTERIDLST$2, 0);
        }
    }
    
    @Override
    public CTHandoutMasterIdList getHandoutMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandoutMasterIdList target = null;
            target = (CTHandoutMasterIdList)this.get_store().find_element_user(CTPresentationImpl.HANDOUTMASTERIDLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHandoutMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.HANDOUTMASTERIDLST$4) != 0;
        }
    }
    
    @Override
    public void setHandoutMasterIdLst(final CTHandoutMasterIdList handoutMasterIdLst) {
        this.generatedSetterHelperImpl((XmlObject)handoutMasterIdLst, CTPresentationImpl.HANDOUTMASTERIDLST$4, 0, (short)1);
    }
    
    @Override
    public CTHandoutMasterIdList addNewHandoutMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandoutMasterIdList target = null;
            target = (CTHandoutMasterIdList)this.get_store().add_element_user(CTPresentationImpl.HANDOUTMASTERIDLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetHandoutMasterIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.HANDOUTMASTERIDLST$4, 0);
        }
    }
    
    @Override
    public CTSlideIdList getSldIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideIdList target = null;
            target = (CTSlideIdList)this.get_store().find_element_user(CTPresentationImpl.SLDIDLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.SLDIDLST$6) != 0;
        }
    }
    
    @Override
    public void setSldIdLst(final CTSlideIdList sldIdLst) {
        this.generatedSetterHelperImpl(sldIdLst, CTPresentationImpl.SLDIDLST$6, 0, (short)1);
    }
    
    @Override
    public CTSlideIdList addNewSldIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideIdList target = null;
            target = (CTSlideIdList)this.get_store().add_element_user(CTPresentationImpl.SLDIDLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetSldIdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.SLDIDLST$6, 0);
        }
    }
    
    @Override
    public CTSlideSize getSldSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideSize target = null;
            target = (CTSlideSize)this.get_store().find_element_user(CTPresentationImpl.SLDSZ$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.SLDSZ$8) != 0;
        }
    }
    
    @Override
    public void setSldSz(final CTSlideSize sldSz) {
        this.generatedSetterHelperImpl(sldSz, CTPresentationImpl.SLDSZ$8, 0, (short)1);
    }
    
    @Override
    public CTSlideSize addNewSldSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideSize target = null;
            target = (CTSlideSize)this.get_store().add_element_user(CTPresentationImpl.SLDSZ$8);
            return target;
        }
    }
    
    @Override
    public void unsetSldSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.SLDSZ$8, 0);
        }
    }
    
    @Override
    public CTPositiveSize2D getNotesSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTPresentationImpl.NOTESSZ$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNotesSz(final CTPositiveSize2D notesSz) {
        this.generatedSetterHelperImpl(notesSz, CTPresentationImpl.NOTESSZ$10, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewNotesSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTPresentationImpl.NOTESSZ$10);
            return target;
        }
    }
    
    @Override
    public CTSmartTags getSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTags target = null;
            target = (CTSmartTags)this.get_store().find_element_user(CTPresentationImpl.SMARTTAGS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.SMARTTAGS$12) != 0;
        }
    }
    
    @Override
    public void setSmartTags(final CTSmartTags smartTags) {
        this.generatedSetterHelperImpl((XmlObject)smartTags, CTPresentationImpl.SMARTTAGS$12, 0, (short)1);
    }
    
    @Override
    public CTSmartTags addNewSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSmartTags target = null;
            target = (CTSmartTags)this.get_store().add_element_user(CTPresentationImpl.SMARTTAGS$12);
            return target;
        }
    }
    
    @Override
    public void unsetSmartTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.SMARTTAGS$12, 0);
        }
    }
    
    @Override
    public CTEmbeddedFontList getEmbeddedFontLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontList target = null;
            target = (CTEmbeddedFontList)this.get_store().find_element_user(CTPresentationImpl.EMBEDDEDFONTLST$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbeddedFontLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.EMBEDDEDFONTLST$14) != 0;
        }
    }
    
    @Override
    public void setEmbeddedFontLst(final CTEmbeddedFontList embeddedFontLst) {
        this.generatedSetterHelperImpl(embeddedFontLst, CTPresentationImpl.EMBEDDEDFONTLST$14, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedFontList addNewEmbeddedFontLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontList target = null;
            target = (CTEmbeddedFontList)this.get_store().add_element_user(CTPresentationImpl.EMBEDDEDFONTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetEmbeddedFontLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.EMBEDDEDFONTLST$14, 0);
        }
    }
    
    @Override
    public CTCustomShowList getCustShowLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomShowList target = null;
            target = (CTCustomShowList)this.get_store().find_element_user(CTPresentationImpl.CUSTSHOWLST$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustShowLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.CUSTSHOWLST$16) != 0;
        }
    }
    
    @Override
    public void setCustShowLst(final CTCustomShowList custShowLst) {
        this.generatedSetterHelperImpl((XmlObject)custShowLst, CTPresentationImpl.CUSTSHOWLST$16, 0, (short)1);
    }
    
    @Override
    public CTCustomShowList addNewCustShowLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomShowList target = null;
            target = (CTCustomShowList)this.get_store().add_element_user(CTPresentationImpl.CUSTSHOWLST$16);
            return target;
        }
    }
    
    @Override
    public void unsetCustShowLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.CUSTSHOWLST$16, 0);
        }
    }
    
    @Override
    public CTPhotoAlbum getPhotoAlbum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhotoAlbum target = null;
            target = (CTPhotoAlbum)this.get_store().find_element_user(CTPresentationImpl.PHOTOALBUM$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPhotoAlbum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.PHOTOALBUM$18) != 0;
        }
    }
    
    @Override
    public void setPhotoAlbum(final CTPhotoAlbum photoAlbum) {
        this.generatedSetterHelperImpl((XmlObject)photoAlbum, CTPresentationImpl.PHOTOALBUM$18, 0, (short)1);
    }
    
    @Override
    public CTPhotoAlbum addNewPhotoAlbum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhotoAlbum target = null;
            target = (CTPhotoAlbum)this.get_store().add_element_user(CTPresentationImpl.PHOTOALBUM$18);
            return target;
        }
    }
    
    @Override
    public void unsetPhotoAlbum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.PHOTOALBUM$18, 0);
        }
    }
    
    @Override
    public CTCustomerDataList getCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().find_element_user(CTPresentationImpl.CUSTDATALST$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.CUSTDATALST$20) != 0;
        }
    }
    
    @Override
    public void setCustDataLst(final CTCustomerDataList custDataLst) {
        this.generatedSetterHelperImpl(custDataLst, CTPresentationImpl.CUSTDATALST$20, 0, (short)1);
    }
    
    @Override
    public CTCustomerDataList addNewCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().add_element_user(CTPresentationImpl.CUSTDATALST$20);
            return target;
        }
    }
    
    @Override
    public void unsetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.CUSTDATALST$20, 0);
        }
    }
    
    @Override
    public CTKinsoku getKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().find_element_user(CTPresentationImpl.KINSOKU$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.KINSOKU$22) != 0;
        }
    }
    
    @Override
    public void setKinsoku(final CTKinsoku kinsoku) {
        this.generatedSetterHelperImpl((XmlObject)kinsoku, CTPresentationImpl.KINSOKU$22, 0, (short)1);
    }
    
    @Override
    public CTKinsoku addNewKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTKinsoku target = null;
            target = (CTKinsoku)this.get_store().add_element_user(CTPresentationImpl.KINSOKU$22);
            return target;
        }
    }
    
    @Override
    public void unsetKinsoku() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.KINSOKU$22, 0);
        }
    }
    
    @Override
    public CTTextListStyle getDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTPresentationImpl.DEFAULTTEXTSTYLE$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.DEFAULTTEXTSTYLE$24) != 0;
        }
    }
    
    @Override
    public void setDefaultTextStyle(final CTTextListStyle defaultTextStyle) {
        this.generatedSetterHelperImpl(defaultTextStyle, CTPresentationImpl.DEFAULTTEXTSTYLE$24, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTPresentationImpl.DEFAULTTEXTSTYLE$24);
            return target;
        }
    }
    
    @Override
    public void unsetDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.DEFAULTTEXTSTYLE$24, 0);
        }
    }
    
    @Override
    public CTModifyVerifier getModifyVerifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTModifyVerifier target = null;
            target = (CTModifyVerifier)this.get_store().find_element_user(CTPresentationImpl.MODIFYVERIFIER$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetModifyVerifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPresentationImpl.MODIFYVERIFIER$26) != 0;
        }
    }
    
    @Override
    public void setModifyVerifier(final CTModifyVerifier modifyVerifier) {
        this.generatedSetterHelperImpl((XmlObject)modifyVerifier, CTPresentationImpl.MODIFYVERIFIER$26, 0, (short)1);
    }
    
    @Override
    public CTModifyVerifier addNewModifyVerifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTModifyVerifier target = null;
            target = (CTModifyVerifier)this.get_store().add_element_user(CTPresentationImpl.MODIFYVERIFIER$26);
            return target;
        }
    }
    
    @Override
    public void unsetModifyVerifier() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.MODIFYVERIFIER$26, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPresentationImpl.EXTLST$28, 0);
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
            return this.get_store().count_elements(CTPresentationImpl.EXTLST$28) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTPresentationImpl.EXTLST$28, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPresentationImpl.EXTLST$28);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPresentationImpl.EXTLST$28, 0);
        }
    }
    
    @Override
    public Object getServerZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.SERVERZOOM$30);
            }
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetServerZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            if (target == null) {
                target = (STPercentage)this.get_default_attribute_value(CTPresentationImpl.SERVERZOOM$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetServerZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.SERVERZOOM$30) != null;
        }
    }
    
    @Override
    public void setServerZoom(final Object serverZoom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            }
            target.setObjectValue(serverZoom);
        }
    }
    
    @Override
    public void xsetServerZoom(final STPercentage serverZoom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTPresentationImpl.SERVERZOOM$30);
            }
            target.set(serverZoom);
        }
    }
    
    @Override
    public void unsetServerZoom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.SERVERZOOM$30);
        }
    }
    
    @Override
    public int getFirstSlideNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.FIRSTSLIDENUM$32);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetFirstSlideNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTPresentationImpl.FIRSTSLIDENUM$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstSlideNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32) != null;
        }
    }
    
    @Override
    public void setFirstSlideNum(final int firstSlideNum) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            }
            target.setIntValue(firstSlideNum);
        }
    }
    
    @Override
    public void xsetFirstSlideNum(final XmlInt firstSlideNum) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTPresentationImpl.FIRSTSLIDENUM$32);
            }
            target.set(firstSlideNum);
        }
    }
    
    @Override
    public void unsetFirstSlideNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.FIRSTSLIDENUM$32);
        }
    }
    
    @Override
    public boolean getShowSpecialPlsOnTitleSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowSpecialPlsOnTitleSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowSpecialPlsOnTitleSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34) != null;
        }
    }
    
    @Override
    public void setShowSpecialPlsOnTitleSld(final boolean showSpecialPlsOnTitleSld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            }
            target.setBooleanValue(showSpecialPlsOnTitleSld);
        }
    }
    
    @Override
    public void xsetShowSpecialPlsOnTitleSld(final XmlBoolean showSpecialPlsOnTitleSld) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
            }
            target.set(showSpecialPlsOnTitleSld);
        }
    }
    
    @Override
    public void unsetShowSpecialPlsOnTitleSld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.SHOWSPECIALPLSONTITLESLD$34);
        }
    }
    
    @Override
    public boolean getRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.RTL$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.RTL$36);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.RTL$36);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.RTL$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.RTL$36) != null;
        }
    }
    
    @Override
    public void setRtl(final boolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.RTL$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.RTL$36);
            }
            target.setBooleanValue(rtl);
        }
    }
    
    @Override
    public void xsetRtl(final XmlBoolean rtl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.RTL$36);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.RTL$36);
            }
            target.set(rtl);
        }
    }
    
    @Override
    public void unsetRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.RTL$36);
        }
    }
    
    @Override
    public boolean getRemovePersonalInfoOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRemovePersonalInfoOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRemovePersonalInfoOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38) != null;
        }
    }
    
    @Override
    public void setRemovePersonalInfoOnSave(final boolean removePersonalInfoOnSave) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            }
            target.setBooleanValue(removePersonalInfoOnSave);
        }
    }
    
    @Override
    public void xsetRemovePersonalInfoOnSave(final XmlBoolean removePersonalInfoOnSave) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
            }
            target.set(removePersonalInfoOnSave);
        }
    }
    
    @Override
    public void unsetRemovePersonalInfoOnSave() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.REMOVEPERSONALINFOONSAVE$38);
        }
    }
    
    @Override
    public boolean getCompatMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.COMPATMODE$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.COMPATMODE$40);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCompatMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.COMPATMODE$40);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.COMPATMODE$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCompatMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.COMPATMODE$40) != null;
        }
    }
    
    @Override
    public void setCompatMode(final boolean compatMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.COMPATMODE$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.COMPATMODE$40);
            }
            target.setBooleanValue(compatMode);
        }
    }
    
    @Override
    public void xsetCompatMode(final XmlBoolean compatMode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.COMPATMODE$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.COMPATMODE$40);
            }
            target.set(compatMode);
        }
    }
    
    @Override
    public void unsetCompatMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.COMPATMODE$40);
        }
    }
    
    @Override
    public boolean getStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42) != null;
        }
    }
    
    @Override
    public void setStrictFirstAndLastChars(final boolean strictFirstAndLastChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            }
            target.setBooleanValue(strictFirstAndLastChars);
        }
    }
    
    @Override
    public void xsetStrictFirstAndLastChars(final XmlBoolean strictFirstAndLastChars) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
            }
            target.set(strictFirstAndLastChars);
        }
    }
    
    @Override
    public void unsetStrictFirstAndLastChars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.STRICTFIRSTANDLASTCHARS$42);
        }
    }
    
    @Override
    public boolean getEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44) != null;
        }
    }
    
    @Override
    public void setEmbedTrueTypeFonts(final boolean embedTrueTypeFonts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            }
            target.setBooleanValue(embedTrueTypeFonts);
        }
    }
    
    @Override
    public void xsetEmbedTrueTypeFonts(final XmlBoolean embedTrueTypeFonts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
            }
            target.set(embedTrueTypeFonts);
        }
    }
    
    @Override
    public void unsetEmbedTrueTypeFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.EMBEDTRUETYPEFONTS$44);
        }
    }
    
    @Override
    public boolean getSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.SAVESUBSETFONTS$46);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.SAVESUBSETFONTS$46);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46) != null;
        }
    }
    
    @Override
    public void setSaveSubsetFonts(final boolean saveSubsetFonts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            }
            target.setBooleanValue(saveSubsetFonts);
        }
    }
    
    @Override
    public void xsetSaveSubsetFonts(final XmlBoolean saveSubsetFonts) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.SAVESUBSETFONTS$46);
            }
            target.set(saveSubsetFonts);
        }
    }
    
    @Override
    public void unsetSaveSubsetFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.SAVESUBSETFONTS$46);
        }
    }
    
    @Override
    public boolean getAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48) != null;
        }
    }
    
    @Override
    public void setAutoCompressPictures(final boolean autoCompressPictures) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            }
            target.setBooleanValue(autoCompressPictures);
        }
    }
    
    @Override
    public void xsetAutoCompressPictures(final XmlBoolean autoCompressPictures) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
            }
            target.set(autoCompressPictures);
        }
    }
    
    @Override
    public void unsetAutoCompressPictures() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.AUTOCOMPRESSPICTURES$48);
        }
    }
    
    @Override
    public long getBookmarkIdSeed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPresentationImpl.BOOKMARKIDSEED$50);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STBookmarkIdSeed xgetBookmarkIdSeed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBookmarkIdSeed target = null;
            target = (STBookmarkIdSeed)this.get_store().find_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            if (target == null) {
                target = (STBookmarkIdSeed)this.get_default_attribute_value(CTPresentationImpl.BOOKMARKIDSEED$50);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBookmarkIdSeed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50) != null;
        }
    }
    
    @Override
    public void setBookmarkIdSeed(final long bookmarkIdSeed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            }
            target.setLongValue(bookmarkIdSeed);
        }
    }
    
    @Override
    public void xsetBookmarkIdSeed(final STBookmarkIdSeed bookmarkIdSeed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBookmarkIdSeed target = null;
            target = (STBookmarkIdSeed)this.get_store().find_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            if (target == null) {
                target = (STBookmarkIdSeed)this.get_store().add_attribute_user(CTPresentationImpl.BOOKMARKIDSEED$50);
            }
            target.set((XmlObject)bookmarkIdSeed);
        }
    }
    
    @Override
    public void unsetBookmarkIdSeed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.BOOKMARKIDSEED$50);
        }
    }
    
    @Override
    public STConformanceClass.Enum getConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            if (target == null) {
                return null;
            }
            return (STConformanceClass.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConformanceClass xgetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPresentationImpl.CONFORMANCE$52) != null;
        }
    }
    
    @Override
    public void setConformance(final STConformanceClass.Enum conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            }
            target.setEnumValue((StringEnumAbstractBase)conformance);
        }
    }
    
    @Override
    public void xsetConformance(final STConformanceClass conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            if (target == null) {
                target = (STConformanceClass)this.get_store().add_attribute_user(CTPresentationImpl.CONFORMANCE$52);
            }
            target.set((XmlObject)conformance);
        }
    }
    
    @Override
    public void unsetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPresentationImpl.CONFORMANCE$52);
        }
    }
    
    static {
        SLDMASTERIDLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldMasterIdLst");
        NOTESMASTERIDLST$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notesMasterIdLst");
        HANDOUTMASTERIDLST$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "handoutMasterIdLst");
        SLDIDLST$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldIdLst");
        SLDSZ$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldSz");
        NOTESSZ$10 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notesSz");
        SMARTTAGS$12 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "smartTags");
        EMBEDDEDFONTLST$14 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "embeddedFontLst");
        CUSTSHOWLST$16 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "custShowLst");
        PHOTOALBUM$18 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "photoAlbum");
        CUSTDATALST$20 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "custDataLst");
        KINSOKU$22 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "kinsoku");
        DEFAULTTEXTSTYLE$24 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "defaultTextStyle");
        MODIFYVERIFIER$26 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "modifyVerifier");
        EXTLST$28 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SERVERZOOM$30 = new QName("", "serverZoom");
        FIRSTSLIDENUM$32 = new QName("", "firstSlideNum");
        SHOWSPECIALPLSONTITLESLD$34 = new QName("", "showSpecialPlsOnTitleSld");
        RTL$36 = new QName("", "rtl");
        REMOVEPERSONALINFOONSAVE$38 = new QName("", "removePersonalInfoOnSave");
        COMPATMODE$40 = new QName("", "compatMode");
        STRICTFIRSTANDLASTCHARS$42 = new QName("", "strictFirstAndLastChars");
        EMBEDTRUETYPEFONTS$44 = new QName("", "embedTrueTypeFonts");
        SAVESUBSETFONTS$46 = new QName("", "saveSubsetFonts");
        AUTOCOMPRESSPICTURES$48 = new QName("", "autoCompressPictures");
        BOOKMARKIDSEED$50 = new QName("", "bookmarkIdSeed");
        CONFORMANCE$52 = new QName("", "conformance");
    }
}
