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
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLsdException extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlsdexceptiona296type");
    
    String getName();
    
    STString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STString p0);
    
    Object getLocked();
    
    STOnOff xgetLocked();
    
    boolean isSetLocked();
    
    void setLocked(final Object p0);
    
    void xsetLocked(final STOnOff p0);
    
    void unsetLocked();
    
    BigInteger getUiPriority();
    
    STDecimalNumber xgetUiPriority();
    
    boolean isSetUiPriority();
    
    void setUiPriority(final BigInteger p0);
    
    void xsetUiPriority(final STDecimalNumber p0);
    
    void unsetUiPriority();
    
    Object getSemiHidden();
    
    STOnOff xgetSemiHidden();
    
    boolean isSetSemiHidden();
    
    void setSemiHidden(final Object p0);
    
    void xsetSemiHidden(final STOnOff p0);
    
    void unsetSemiHidden();
    
    Object getUnhideWhenUsed();
    
    STOnOff xgetUnhideWhenUsed();
    
    boolean isSetUnhideWhenUsed();
    
    void setUnhideWhenUsed(final Object p0);
    
    void xsetUnhideWhenUsed(final STOnOff p0);
    
    void unsetUnhideWhenUsed();
    
    Object getQFormat();
    
    STOnOff xgetQFormat();
    
    boolean isSetQFormat();
    
    void setQFormat(final Object p0);
    
    void xsetQFormat(final STOnOff p0);
    
    void unsetQFormat();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLsdException newInstance() {
            return (CTLsdException)getTypeLoader().newInstance(CTLsdException.type, null);
        }
        
        public static CTLsdException newInstance(final XmlOptions options) {
            return (CTLsdException)getTypeLoader().newInstance(CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final String xmlAsString) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(xmlAsString, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(xmlAsString, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final File file) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(file, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(file, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final URL u) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(u, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(u, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final InputStream is) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(is, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(is, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final Reader r) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(r, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLsdException)getTypeLoader().parse(r, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final XMLStreamReader sr) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(sr, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(sr, CTLsdException.type, options);
        }
        
        public static CTLsdException parse(final Node node) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(node, CTLsdException.type, null);
        }
        
        public static CTLsdException parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLsdException)getTypeLoader().parse(node, CTLsdException.type, options);
        }
        
        private Factory() {
        }
    }
}
