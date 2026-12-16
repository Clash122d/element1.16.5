// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLCommonTimeNodeData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttlcommontimenodedatac8e9type");
    
    CTTLTimeConditionList getStCondLst();
    
    boolean isSetStCondLst();
    
    void setStCondLst(final CTTLTimeConditionList p0);
    
    CTTLTimeConditionList addNewStCondLst();
    
    void unsetStCondLst();
    
    CTTLTimeConditionList getEndCondLst();
    
    boolean isSetEndCondLst();
    
    void setEndCondLst(final CTTLTimeConditionList p0);
    
    CTTLTimeConditionList addNewEndCondLst();
    
    void unsetEndCondLst();
    
    CTTLTimeCondition getEndSync();
    
    boolean isSetEndSync();
    
    void setEndSync(final CTTLTimeCondition p0);
    
    CTTLTimeCondition addNewEndSync();
    
    void unsetEndSync();
    
    CTTLIterateData getIterate();
    
    boolean isSetIterate();
    
    void setIterate(final CTTLIterateData p0);
    
    CTTLIterateData addNewIterate();
    
    void unsetIterate();
    
    CTTimeNodeList getChildTnLst();
    
    boolean isSetChildTnLst();
    
    void setChildTnLst(final CTTimeNodeList p0);
    
    CTTimeNodeList addNewChildTnLst();
    
    void unsetChildTnLst();
    
    CTTimeNodeList getSubTnLst();
    
    boolean isSetSubTnLst();
    
    void setSubTnLst(final CTTimeNodeList p0);
    
    CTTimeNodeList addNewSubTnLst();
    
    void unsetSubTnLst();
    
    long getId();
    
    STTLTimeNodeID xgetId();
    
    boolean isSetId();
    
    void setId(final long p0);
    
    void xsetId(final STTLTimeNodeID p0);
    
    void unsetId();
    
    int getPresetID();
    
    XmlInt xgetPresetID();
    
    boolean isSetPresetID();
    
    void setPresetID(final int p0);
    
    void xsetPresetID(final XmlInt p0);
    
    void unsetPresetID();
    
    STTLTimeNodePresetClassType.Enum getPresetClass();
    
    STTLTimeNodePresetClassType xgetPresetClass();
    
    boolean isSetPresetClass();
    
    void setPresetClass(final STTLTimeNodePresetClassType.Enum p0);
    
    void xsetPresetClass(final STTLTimeNodePresetClassType p0);
    
    void unsetPresetClass();
    
    int getPresetSubtype();
    
    XmlInt xgetPresetSubtype();
    
    boolean isSetPresetSubtype();
    
    void setPresetSubtype(final int p0);
    
    void xsetPresetSubtype(final XmlInt p0);
    
    void unsetPresetSubtype();
    
    Object getDur();
    
    STTLTime xgetDur();
    
    boolean isSetDur();
    
    void setDur(final Object p0);
    
    void xsetDur(final STTLTime p0);
    
    void unsetDur();
    
    Object getRepeatCount();
    
    STTLTime xgetRepeatCount();
    
    boolean isSetRepeatCount();
    
    void setRepeatCount(final Object p0);
    
    void xsetRepeatCount(final STTLTime p0);
    
    void unsetRepeatCount();
    
    Object getRepeatDur();
    
    STTLTime xgetRepeatDur();
    
    boolean isSetRepeatDur();
    
    void setRepeatDur(final Object p0);
    
    void xsetRepeatDur(final STTLTime p0);
    
    void unsetRepeatDur();
    
    Object getSpd();
    
    STPercentage xgetSpd();
    
    boolean isSetSpd();
    
    void setSpd(final Object p0);
    
    void xsetSpd(final STPercentage p0);
    
    void unsetSpd();
    
    Object getAccel();
    
    STPositiveFixedPercentage xgetAccel();
    
    boolean isSetAccel();
    
    void setAccel(final Object p0);
    
    void xsetAccel(final STPositiveFixedPercentage p0);
    
    void unsetAccel();
    
    Object getDecel();
    
    STPositiveFixedPercentage xgetDecel();
    
    boolean isSetDecel();
    
    void setDecel(final Object p0);
    
    void xsetDecel(final STPositiveFixedPercentage p0);
    
    void unsetDecel();
    
    boolean getAutoRev();
    
    XmlBoolean xgetAutoRev();
    
    boolean isSetAutoRev();
    
    void setAutoRev(final boolean p0);
    
    void xsetAutoRev(final XmlBoolean p0);
    
    void unsetAutoRev();
    
    STTLTimeNodeRestartType.Enum getRestart();
    
    STTLTimeNodeRestartType xgetRestart();
    
    boolean isSetRestart();
    
    void setRestart(final STTLTimeNodeRestartType.Enum p0);
    
    void xsetRestart(final STTLTimeNodeRestartType p0);
    
    void unsetRestart();
    
    STTLTimeNodeFillType.Enum getFill();
    
    STTLTimeNodeFillType xgetFill();
    
    boolean isSetFill();
    
    void setFill(final STTLTimeNodeFillType.Enum p0);
    
    void xsetFill(final STTLTimeNodeFillType p0);
    
    void unsetFill();
    
    STTLTimeNodeSyncType.Enum getSyncBehavior();
    
    STTLTimeNodeSyncType xgetSyncBehavior();
    
    boolean isSetSyncBehavior();
    
    void setSyncBehavior(final STTLTimeNodeSyncType.Enum p0);
    
    void xsetSyncBehavior(final STTLTimeNodeSyncType p0);
    
    void unsetSyncBehavior();
    
    String getTmFilter();
    
    XmlString xgetTmFilter();
    
    boolean isSetTmFilter();
    
    void setTmFilter(final String p0);
    
    void xsetTmFilter(final XmlString p0);
    
    void unsetTmFilter();
    
    String getEvtFilter();
    
    XmlString xgetEvtFilter();
    
    boolean isSetEvtFilter();
    
    void setEvtFilter(final String p0);
    
    void xsetEvtFilter(final XmlString p0);
    
    void unsetEvtFilter();
    
    boolean getDisplay();
    
    XmlBoolean xgetDisplay();
    
    boolean isSetDisplay();
    
    void setDisplay(final boolean p0);
    
    void xsetDisplay(final XmlBoolean p0);
    
    void unsetDisplay();
    
    STTLTimeNodeMasterRelation.Enum getMasterRel();
    
    STTLTimeNodeMasterRelation xgetMasterRel();
    
    boolean isSetMasterRel();
    
    void setMasterRel(final STTLTimeNodeMasterRelation.Enum p0);
    
    void xsetMasterRel(final STTLTimeNodeMasterRelation p0);
    
    void unsetMasterRel();
    
    int getBldLvl();
    
    XmlInt xgetBldLvl();
    
    boolean isSetBldLvl();
    
    void setBldLvl(final int p0);
    
    void xsetBldLvl(final XmlInt p0);
    
    void unsetBldLvl();
    
    long getGrpId();
    
    XmlUnsignedInt xgetGrpId();
    
    boolean isSetGrpId();
    
    void setGrpId(final long p0);
    
    void xsetGrpId(final XmlUnsignedInt p0);
    
    void unsetGrpId();
    
    boolean getAfterEffect();
    
    XmlBoolean xgetAfterEffect();
    
    boolean isSetAfterEffect();
    
    void setAfterEffect(final boolean p0);
    
    void xsetAfterEffect(final XmlBoolean p0);
    
    void unsetAfterEffect();
    
    STTLTimeNodeType.Enum getNodeType();
    
    STTLTimeNodeType xgetNodeType();
    
    boolean isSetNodeType();
    
    void setNodeType(final STTLTimeNodeType.Enum p0);
    
    void xsetNodeType(final STTLTimeNodeType p0);
    
    void unsetNodeType();
    
    boolean getNodePh();
    
    XmlBoolean xgetNodePh();
    
    boolean isSetNodePh();
    
    void setNodePh(final boolean p0);
    
    void xsetNodePh(final XmlBoolean p0);
    
    void unsetNodePh();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLCommonTimeNodeData newInstance() {
            return (CTTLCommonTimeNodeData)getTypeLoader().newInstance(CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData newInstance(final XmlOptions options) {
            return (CTTLCommonTimeNodeData)getTypeLoader().newInstance(CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final String xmlAsString) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(xmlAsString, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(xmlAsString, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final File file) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(file, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(file, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final URL u) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(u, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(u, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final InputStream is) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(is, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(is, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final Reader r) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(r, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(r, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(sr, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(sr, CTTLCommonTimeNodeData.type, options);
        }
        
        public static CTTLCommonTimeNodeData parse(final Node node) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(node, CTTLCommonTimeNodeData.type, null);
        }
        
        public static CTTLCommonTimeNodeData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLCommonTimeNodeData)getTypeLoader().parse(node, CTTLCommonTimeNodeData.type, options);
        }
        
        private Factory() {
        }
    }
}
