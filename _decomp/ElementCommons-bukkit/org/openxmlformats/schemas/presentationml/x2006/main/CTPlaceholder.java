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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPlaceholder extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctplaceholder9efctype");
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    STPlaceholderType.Enum getType();
    
    STPlaceholderType xgetType();
    
    boolean isSetType();
    
    void setType(final STPlaceholderType.Enum p0);
    
    void xsetType(final STPlaceholderType p0);
    
    void unsetType();
    
    STDirection.Enum getOrient();
    
    STDirection xgetOrient();
    
    boolean isSetOrient();
    
    void setOrient(final STDirection.Enum p0);
    
    void xsetOrient(final STDirection p0);
    
    void unsetOrient();
    
    STPlaceholderSize.Enum getSz();
    
    STPlaceholderSize xgetSz();
    
    boolean isSetSz();
    
    void setSz(final STPlaceholderSize.Enum p0);
    
    void xsetSz(final STPlaceholderSize p0);
    
    void unsetSz();
    
    long getIdx();
    
    XmlUnsignedInt xgetIdx();
    
    boolean isSetIdx();
    
    void setIdx(final long p0);
    
    void xsetIdx(final XmlUnsignedInt p0);
    
    void unsetIdx();
    
    boolean getHasCustomPrompt();
    
    XmlBoolean xgetHasCustomPrompt();
    
    boolean isSetHasCustomPrompt();
    
    void setHasCustomPrompt(final boolean p0);
    
    void xsetHasCustomPrompt(final XmlBoolean p0);
    
    void unsetHasCustomPrompt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPlaceholder newInstance() {
            return (CTPlaceholder)getTypeLoader().newInstance(CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder newInstance(final XmlOptions options) {
            return (CTPlaceholder)getTypeLoader().newInstance(CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final String xmlAsString) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(xmlAsString, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(xmlAsString, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final File file) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(file, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(file, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final URL u) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(u, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(u, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final InputStream is) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(is, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(is, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final Reader r) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(r, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPlaceholder)getTypeLoader().parse(r, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final XMLStreamReader sr) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(sr, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(sr, CTPlaceholder.type, options);
        }
        
        public static CTPlaceholder parse(final Node node) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(node, CTPlaceholder.type, null);
        }
        
        public static CTPlaceholder parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPlaceholder)getTypeLoader().parse(node, CTPlaceholder.type, options);
        }
        
        private Factory() {
        }
    }
}
