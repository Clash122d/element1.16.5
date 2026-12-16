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
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedPercentage;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLCommonMediaNodeData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttlcommonmedianodedatab6c2type");
    
    CTTLCommonTimeNodeData getCTn();
    
    void setCTn(final CTTLCommonTimeNodeData p0);
    
    CTTLCommonTimeNodeData addNewCTn();
    
    CTTLTimeTargetElement getTgtEl();
    
    void setTgtEl(final CTTLTimeTargetElement p0);
    
    CTTLTimeTargetElement addNewTgtEl();
    
    Object getVol();
    
    STPositiveFixedPercentage xgetVol();
    
    boolean isSetVol();
    
    void setVol(final Object p0);
    
    void xsetVol(final STPositiveFixedPercentage p0);
    
    void unsetVol();
    
    boolean getMute();
    
    XmlBoolean xgetMute();
    
    boolean isSetMute();
    
    void setMute(final boolean p0);
    
    void xsetMute(final XmlBoolean p0);
    
    void unsetMute();
    
    long getNumSld();
    
    XmlUnsignedInt xgetNumSld();
    
    boolean isSetNumSld();
    
    void setNumSld(final long p0);
    
    void xsetNumSld(final XmlUnsignedInt p0);
    
    void unsetNumSld();
    
    boolean getShowWhenStopped();
    
    XmlBoolean xgetShowWhenStopped();
    
    boolean isSetShowWhenStopped();
    
    void setShowWhenStopped(final boolean p0);
    
    void xsetShowWhenStopped(final XmlBoolean p0);
    
    void unsetShowWhenStopped();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLCommonMediaNodeData newInstance() {
            return (CTTLCommonMediaNodeData)getTypeLoader().newInstance(CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData newInstance(final XmlOptions options) {
            return (CTTLCommonMediaNodeData)getTypeLoader().newInstance(CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final String xmlAsString) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(xmlAsString, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(xmlAsString, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final File file) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(file, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(file, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final URL u) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(u, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(u, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final InputStream is) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(is, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(is, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final Reader r) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(r, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(r, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(sr, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(sr, CTTLCommonMediaNodeData.type, options);
        }
        
        public static CTTLCommonMediaNodeData parse(final Node node) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(node, CTTLCommonMediaNodeData.type, null);
        }
        
        public static CTTLCommonMediaNodeData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLCommonMediaNodeData)getTypeLoader().parse(node, CTTLCommonMediaNodeData.type, options);
        }
        
        private Factory() {
        }
    }
}
