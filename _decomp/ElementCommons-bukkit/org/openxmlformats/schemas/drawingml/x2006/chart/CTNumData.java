// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import java.util.List;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumData extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumdata4f16type");
    
    String getFormatCode();
    
    STXstring xgetFormatCode();
    
    boolean isSetFormatCode();
    
    void setFormatCode(final String p0);
    
    void xsetFormatCode(final STXstring p0);
    
    void unsetFormatCode();
    
    CTUnsignedInt getPtCount();
    
    boolean isSetPtCount();
    
    void setPtCount(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewPtCount();
    
    void unsetPtCount();
    
    List<CTNumVal> getPtList();
    
    CTNumVal[] getPtArray();
    
    CTNumVal getPtArray(final int p0);
    
    int sizeOfPtArray();
    
    void setPtArray(final CTNumVal[] p0);
    
    void setPtArray(final int p0, final CTNumVal p1);
    
    CTNumVal insertNewPt(final int p0);
    
    CTNumVal addNewPt();
    
    void removePt(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumData newInstance() {
            return (CTNumData)getTypeLoader().newInstance(CTNumData.type, null);
        }
        
        public static CTNumData newInstance(final XmlOptions options) {
            return (CTNumData)getTypeLoader().newInstance(CTNumData.type, options);
        }
        
        public static CTNumData parse(final String xmlAsString) throws XmlException {
            return (CTNumData)getTypeLoader().parse(xmlAsString, CTNumData.type, null);
        }
        
        public static CTNumData parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumData)getTypeLoader().parse(xmlAsString, CTNumData.type, options);
        }
        
        public static CTNumData parse(final File file) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(file, CTNumData.type, null);
        }
        
        public static CTNumData parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(file, CTNumData.type, options);
        }
        
        public static CTNumData parse(final URL u) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(u, CTNumData.type, null);
        }
        
        public static CTNumData parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(u, CTNumData.type, options);
        }
        
        public static CTNumData parse(final InputStream is) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(is, CTNumData.type, null);
        }
        
        public static CTNumData parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(is, CTNumData.type, options);
        }
        
        public static CTNumData parse(final Reader r) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(r, CTNumData.type, null);
        }
        
        public static CTNumData parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumData)getTypeLoader().parse(r, CTNumData.type, options);
        }
        
        public static CTNumData parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumData)getTypeLoader().parse(sr, CTNumData.type, null);
        }
        
        public static CTNumData parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumData)getTypeLoader().parse(sr, CTNumData.type, options);
        }
        
        public static CTNumData parse(final Node node) throws XmlException {
            return (CTNumData)getTypeLoader().parse(node, CTNumData.type, null);
        }
        
        public static CTNumData parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumData)getTypeLoader().parse(node, CTNumData.type, options);
        }
        
        private Factory() {
        }
    }
}
