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
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTWorkbookProtection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctworkbookprotection56bctype");
    
    byte[] getWorkbookPassword();
    
    STUnsignedShortHex xgetWorkbookPassword();
    
    boolean isSetWorkbookPassword();
    
    void setWorkbookPassword(final byte[] p0);
    
    void xsetWorkbookPassword(final STUnsignedShortHex p0);
    
    void unsetWorkbookPassword();
    
    String getWorkbookPasswordCharacterSet();
    
    XmlString xgetWorkbookPasswordCharacterSet();
    
    boolean isSetWorkbookPasswordCharacterSet();
    
    void setWorkbookPasswordCharacterSet(final String p0);
    
    void xsetWorkbookPasswordCharacterSet(final XmlString p0);
    
    void unsetWorkbookPasswordCharacterSet();
    
    byte[] getRevisionsPassword();
    
    STUnsignedShortHex xgetRevisionsPassword();
    
    boolean isSetRevisionsPassword();
    
    void setRevisionsPassword(final byte[] p0);
    
    void xsetRevisionsPassword(final STUnsignedShortHex p0);
    
    void unsetRevisionsPassword();
    
    String getRevisionsPasswordCharacterSet();
    
    XmlString xgetRevisionsPasswordCharacterSet();
    
    boolean isSetRevisionsPasswordCharacterSet();
    
    void setRevisionsPasswordCharacterSet(final String p0);
    
    void xsetRevisionsPasswordCharacterSet(final XmlString p0);
    
    void unsetRevisionsPasswordCharacterSet();
    
    boolean getLockStructure();
    
    XmlBoolean xgetLockStructure();
    
    boolean isSetLockStructure();
    
    void setLockStructure(final boolean p0);
    
    void xsetLockStructure(final XmlBoolean p0);
    
    void unsetLockStructure();
    
    boolean getLockWindows();
    
    XmlBoolean xgetLockWindows();
    
    boolean isSetLockWindows();
    
    void setLockWindows(final boolean p0);
    
    void xsetLockWindows(final XmlBoolean p0);
    
    void unsetLockWindows();
    
    boolean getLockRevision();
    
    XmlBoolean xgetLockRevision();
    
    boolean isSetLockRevision();
    
    void setLockRevision(final boolean p0);
    
    void xsetLockRevision(final XmlBoolean p0);
    
    void unsetLockRevision();
    
    String getRevisionsAlgorithmName();
    
    STXstring xgetRevisionsAlgorithmName();
    
    boolean isSetRevisionsAlgorithmName();
    
    void setRevisionsAlgorithmName(final String p0);
    
    void xsetRevisionsAlgorithmName(final STXstring p0);
    
    void unsetRevisionsAlgorithmName();
    
    byte[] getRevisionsHashValue();
    
    XmlBase64Binary xgetRevisionsHashValue();
    
    boolean isSetRevisionsHashValue();
    
    void setRevisionsHashValue(final byte[] p0);
    
    void xsetRevisionsHashValue(final XmlBase64Binary p0);
    
    void unsetRevisionsHashValue();
    
    byte[] getRevisionsSaltValue();
    
    XmlBase64Binary xgetRevisionsSaltValue();
    
    boolean isSetRevisionsSaltValue();
    
    void setRevisionsSaltValue(final byte[] p0);
    
    void xsetRevisionsSaltValue(final XmlBase64Binary p0);
    
    void unsetRevisionsSaltValue();
    
    long getRevisionsSpinCount();
    
    XmlUnsignedInt xgetRevisionsSpinCount();
    
    boolean isSetRevisionsSpinCount();
    
    void setRevisionsSpinCount(final long p0);
    
    void xsetRevisionsSpinCount(final XmlUnsignedInt p0);
    
    void unsetRevisionsSpinCount();
    
    String getWorkbookAlgorithmName();
    
    STXstring xgetWorkbookAlgorithmName();
    
    boolean isSetWorkbookAlgorithmName();
    
    void setWorkbookAlgorithmName(final String p0);
    
    void xsetWorkbookAlgorithmName(final STXstring p0);
    
    void unsetWorkbookAlgorithmName();
    
    byte[] getWorkbookHashValue();
    
    XmlBase64Binary xgetWorkbookHashValue();
    
    boolean isSetWorkbookHashValue();
    
    void setWorkbookHashValue(final byte[] p0);
    
    void xsetWorkbookHashValue(final XmlBase64Binary p0);
    
    void unsetWorkbookHashValue();
    
    byte[] getWorkbookSaltValue();
    
    XmlBase64Binary xgetWorkbookSaltValue();
    
    boolean isSetWorkbookSaltValue();
    
    void setWorkbookSaltValue(final byte[] p0);
    
    void xsetWorkbookSaltValue(final XmlBase64Binary p0);
    
    void unsetWorkbookSaltValue();
    
    long getWorkbookSpinCount();
    
    XmlUnsignedInt xgetWorkbookSpinCount();
    
    boolean isSetWorkbookSpinCount();
    
    void setWorkbookSpinCount(final long p0);
    
    void xsetWorkbookSpinCount(final XmlUnsignedInt p0);
    
    void unsetWorkbookSpinCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTWorkbookProtection newInstance() {
            return (CTWorkbookProtection)getTypeLoader().newInstance(CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection newInstance(final XmlOptions options) {
            return (CTWorkbookProtection)getTypeLoader().newInstance(CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final String xmlAsString) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(xmlAsString, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(xmlAsString, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final File file) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(file, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(file, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final URL u) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(u, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(u, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final InputStream is) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(is, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(is, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final Reader r) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(r, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTWorkbookProtection)getTypeLoader().parse(r, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final XMLStreamReader sr) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(sr, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(sr, CTWorkbookProtection.type, options);
        }
        
        public static CTWorkbookProtection parse(final Node node) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(node, CTWorkbookProtection.type, null);
        }
        
        public static CTWorkbookProtection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTWorkbookProtection)getTypeLoader().parse(node, CTWorkbookProtection.type, options);
        }
        
        private Factory() {
        }
    }
}
