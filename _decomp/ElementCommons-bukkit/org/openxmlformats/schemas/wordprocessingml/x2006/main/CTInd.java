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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTInd extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctind4b93type");
    
    Object getStart();
    
    STSignedTwipsMeasure xgetStart();
    
    boolean isSetStart();
    
    void setStart(final Object p0);
    
    void xsetStart(final STSignedTwipsMeasure p0);
    
    void unsetStart();
    
    BigInteger getStartChars();
    
    STDecimalNumber xgetStartChars();
    
    boolean isSetStartChars();
    
    void setStartChars(final BigInteger p0);
    
    void xsetStartChars(final STDecimalNumber p0);
    
    void unsetStartChars();
    
    Object getEnd();
    
    STSignedTwipsMeasure xgetEnd();
    
    boolean isSetEnd();
    
    void setEnd(final Object p0);
    
    void xsetEnd(final STSignedTwipsMeasure p0);
    
    void unsetEnd();
    
    BigInteger getEndChars();
    
    STDecimalNumber xgetEndChars();
    
    boolean isSetEndChars();
    
    void setEndChars(final BigInteger p0);
    
    void xsetEndChars(final STDecimalNumber p0);
    
    void unsetEndChars();
    
    Object getLeft();
    
    STSignedTwipsMeasure xgetLeft();
    
    boolean isSetLeft();
    
    void setLeft(final Object p0);
    
    void xsetLeft(final STSignedTwipsMeasure p0);
    
    void unsetLeft();
    
    BigInteger getLeftChars();
    
    STDecimalNumber xgetLeftChars();
    
    boolean isSetLeftChars();
    
    void setLeftChars(final BigInteger p0);
    
    void xsetLeftChars(final STDecimalNumber p0);
    
    void unsetLeftChars();
    
    Object getRight();
    
    STSignedTwipsMeasure xgetRight();
    
    boolean isSetRight();
    
    void setRight(final Object p0);
    
    void xsetRight(final STSignedTwipsMeasure p0);
    
    void unsetRight();
    
    BigInteger getRightChars();
    
    STDecimalNumber xgetRightChars();
    
    boolean isSetRightChars();
    
    void setRightChars(final BigInteger p0);
    
    void xsetRightChars(final STDecimalNumber p0);
    
    void unsetRightChars();
    
    Object getHanging();
    
    STTwipsMeasure xgetHanging();
    
    boolean isSetHanging();
    
    void setHanging(final Object p0);
    
    void xsetHanging(final STTwipsMeasure p0);
    
    void unsetHanging();
    
    BigInteger getHangingChars();
    
    STDecimalNumber xgetHangingChars();
    
    boolean isSetHangingChars();
    
    void setHangingChars(final BigInteger p0);
    
    void xsetHangingChars(final STDecimalNumber p0);
    
    void unsetHangingChars();
    
    Object getFirstLine();
    
    STTwipsMeasure xgetFirstLine();
    
    boolean isSetFirstLine();
    
    void setFirstLine(final Object p0);
    
    void xsetFirstLine(final STTwipsMeasure p0);
    
    void unsetFirstLine();
    
    BigInteger getFirstLineChars();
    
    STDecimalNumber xgetFirstLineChars();
    
    boolean isSetFirstLineChars();
    
    void setFirstLineChars(final BigInteger p0);
    
    void xsetFirstLineChars(final STDecimalNumber p0);
    
    void unsetFirstLineChars();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTInd newInstance() {
            return (CTInd)getTypeLoader().newInstance(CTInd.type, null);
        }
        
        public static CTInd newInstance(final XmlOptions options) {
            return (CTInd)getTypeLoader().newInstance(CTInd.type, options);
        }
        
        public static CTInd parse(final String xmlAsString) throws XmlException {
            return (CTInd)getTypeLoader().parse(xmlAsString, CTInd.type, null);
        }
        
        public static CTInd parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTInd)getTypeLoader().parse(xmlAsString, CTInd.type, options);
        }
        
        public static CTInd parse(final File file) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(file, CTInd.type, null);
        }
        
        public static CTInd parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(file, CTInd.type, options);
        }
        
        public static CTInd parse(final URL u) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(u, CTInd.type, null);
        }
        
        public static CTInd parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(u, CTInd.type, options);
        }
        
        public static CTInd parse(final InputStream is) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(is, CTInd.type, null);
        }
        
        public static CTInd parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(is, CTInd.type, options);
        }
        
        public static CTInd parse(final Reader r) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(r, CTInd.type, null);
        }
        
        public static CTInd parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTInd)getTypeLoader().parse(r, CTInd.type, options);
        }
        
        public static CTInd parse(final XMLStreamReader sr) throws XmlException {
            return (CTInd)getTypeLoader().parse(sr, CTInd.type, null);
        }
        
        public static CTInd parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTInd)getTypeLoader().parse(sr, CTInd.type, options);
        }
        
        public static CTInd parse(final Node node) throws XmlException {
            return (CTInd)getTypeLoader().parse(node, CTInd.type, null);
        }
        
        public static CTInd parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTInd)getTypeLoader().parse(node, CTInd.type, options);
        }
        
        private Factory() {
        }
    }
}
