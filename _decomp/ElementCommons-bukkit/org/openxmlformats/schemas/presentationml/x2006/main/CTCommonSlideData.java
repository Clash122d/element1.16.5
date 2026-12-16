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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCommonSlideData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcommonslidedata8c7ftype");
    
    CTBackground getBg();
    
    boolean isSetBg();
    
    void setBg(final CTBackground p0);
    
    CTBackground addNewBg();
    
    void unsetBg();
    
    CTGroupShape getSpTree();
    
    void setSpTree(final CTGroupShape p0);
    
    CTGroupShape addNewSpTree();
    
    CTCustomerDataList getCustDataLst();
    
    boolean isSetCustDataLst();
    
    void setCustDataLst(final CTCustomerDataList p0);
    
    CTCustomerDataList addNewCustDataLst();
    
    void unsetCustDataLst();
    
    CTControlList getControls();
    
    boolean isSetControls();
    
    void setControls(final CTControlList p0);
    
    CTControlList addNewControls();
    
    void unsetControls();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCommonSlideData newInstance() {
            return (CTCommonSlideData)getTypeLoader().newInstance(CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData newInstance(final XmlOptions options) {
            return (CTCommonSlideData)getTypeLoader().newInstance(CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final String xmlAsString) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(xmlAsString, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(xmlAsString, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final File file) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(file, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(file, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final URL u) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(u, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(u, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final InputStream is) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(is, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(is, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final Reader r) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(r, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCommonSlideData)getTypeLoader().parse(r, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final XMLStreamReader sr) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(sr, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(sr, CTCommonSlideData.type, options);
        }
        
        public static CTCommonSlideData parse(final Node node) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(node, CTCommonSlideData.type, null);
        }
        
        public static CTCommonSlideData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCommonSlideData)getTypeLoader().parse(node, CTCommonSlideData.type, options);
        }
        
        private Factory() {
        }
    }
}
