// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTMergeCells extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmergecells1242type");
    
    List<CTMergeCell> getMergeCellList();
    
    CTMergeCell[] getMergeCellArray();
    
    CTMergeCell getMergeCellArray(final int p0);
    
    int sizeOfMergeCellArray();
    
    void setMergeCellArray(final CTMergeCell[] p0);
    
    void setMergeCellArray(final int p0, final CTMergeCell p1);
    
    CTMergeCell insertNewMergeCell(final int p0);
    
    CTMergeCell addNewMergeCell();
    
    void removeMergeCell(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMergeCells newInstance() {
            return (CTMergeCells)getTypeLoader().newInstance(CTMergeCells.type, null);
        }
        
        public static CTMergeCells newInstance(final XmlOptions options) {
            return (CTMergeCells)getTypeLoader().newInstance(CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final String xmlAsString) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(xmlAsString, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(xmlAsString, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final File file) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(file, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(file, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final URL u) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(u, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(u, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final InputStream is) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(is, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(is, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final Reader r) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(r, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCells)getTypeLoader().parse(r, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final XMLStreamReader sr) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(sr, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(sr, CTMergeCells.type, options);
        }
        
        public static CTMergeCells parse(final Node node) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(node, CTMergeCells.type, null);
        }
        
        public static CTMergeCells parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMergeCells)getTypeLoader().parse(node, CTMergeCells.type, options);
        }
        
        private Factory() {
        }
    }
}
