// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;

public interface CTTcPrInner extends CTTcPrBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttcprinnerc56dtype");
    
    CTTrackChange getCellIns();
    
    boolean isSetCellIns();
    
    void setCellIns(final CTTrackChange p0);
    
    CTTrackChange addNewCellIns();
    
    void unsetCellIns();
    
    CTTrackChange getCellDel();
    
    boolean isSetCellDel();
    
    void setCellDel(final CTTrackChange p0);
    
    CTTrackChange addNewCellDel();
    
    void unsetCellDel();
    
    CTCellMergeTrackChange getCellMerge();
    
    boolean isSetCellMerge();
    
    void setCellMerge(final CTCellMergeTrackChange p0);
    
    CTCellMergeTrackChange addNewCellMerge();
    
    void unsetCellMerge();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTcPrInner newInstance() {
            return (CTTcPrInner)getTypeLoader().newInstance(CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner newInstance(final XmlOptions options) {
            return (CTTcPrInner)getTypeLoader().newInstance(CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final String xmlAsString) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(xmlAsString, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(xmlAsString, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final File file) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(file, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(file, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final URL u) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(u, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(u, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final InputStream is) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(is, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(is, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final Reader r) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(r, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTcPrInner)getTypeLoader().parse(r, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final XMLStreamReader sr) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(sr, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(sr, CTTcPrInner.type, options);
        }
        
        public static CTTcPrInner parse(final Node node) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(node, CTTcPrInner.type, null);
        }
        
        public static CTTcPrInner parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTcPrInner)getTypeLoader().parse(node, CTTcPrInner.type, options);
        }
        
        private Factory() {
        }
    }
}
