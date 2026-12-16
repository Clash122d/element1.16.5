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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLatentStyles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlatentstyles2e3atype");
    
    List<CTLsdException> getLsdExceptionList();
    
    CTLsdException[] getLsdExceptionArray();
    
    CTLsdException getLsdExceptionArray(final int p0);
    
    int sizeOfLsdExceptionArray();
    
    void setLsdExceptionArray(final CTLsdException[] p0);
    
    void setLsdExceptionArray(final int p0, final CTLsdException p1);
    
    CTLsdException insertNewLsdException(final int p0);
    
    CTLsdException addNewLsdException();
    
    void removeLsdException(final int p0);
    
    Object getDefLockedState();
    
    STOnOff xgetDefLockedState();
    
    boolean isSetDefLockedState();
    
    void setDefLockedState(final Object p0);
    
    void xsetDefLockedState(final STOnOff p0);
    
    void unsetDefLockedState();
    
    BigInteger getDefUIPriority();
    
    STDecimalNumber xgetDefUIPriority();
    
    boolean isSetDefUIPriority();
    
    void setDefUIPriority(final BigInteger p0);
    
    void xsetDefUIPriority(final STDecimalNumber p0);
    
    void unsetDefUIPriority();
    
    Object getDefSemiHidden();
    
    STOnOff xgetDefSemiHidden();
    
    boolean isSetDefSemiHidden();
    
    void setDefSemiHidden(final Object p0);
    
    void xsetDefSemiHidden(final STOnOff p0);
    
    void unsetDefSemiHidden();
    
    Object getDefUnhideWhenUsed();
    
    STOnOff xgetDefUnhideWhenUsed();
    
    boolean isSetDefUnhideWhenUsed();
    
    void setDefUnhideWhenUsed(final Object p0);
    
    void xsetDefUnhideWhenUsed(final STOnOff p0);
    
    void unsetDefUnhideWhenUsed();
    
    Object getDefQFormat();
    
    STOnOff xgetDefQFormat();
    
    boolean isSetDefQFormat();
    
    void setDefQFormat(final Object p0);
    
    void xsetDefQFormat(final STOnOff p0);
    
    void unsetDefQFormat();
    
    BigInteger getCount();
    
    STDecimalNumber xgetCount();
    
    boolean isSetCount();
    
    void setCount(final BigInteger p0);
    
    void xsetCount(final STDecimalNumber p0);
    
    void unsetCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLatentStyles newInstance() {
            return (CTLatentStyles)getTypeLoader().newInstance(CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles newInstance(final XmlOptions options) {
            return (CTLatentStyles)getTypeLoader().newInstance(CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final String xmlAsString) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(xmlAsString, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(xmlAsString, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final File file) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(file, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(file, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final URL u) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(u, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(u, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final InputStream is) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(is, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(is, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final Reader r) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(r, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLatentStyles)getTypeLoader().parse(r, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final XMLStreamReader sr) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(sr, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(sr, CTLatentStyles.type, options);
        }
        
        public static CTLatentStyles parse(final Node node) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(node, CTLatentStyles.type, null);
        }
        
        public static CTLatentStyles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLatentStyles)getTypeLoader().parse(node, CTLatentStyles.type, options);
        }
        
        private Factory() {
        }
    }
}
