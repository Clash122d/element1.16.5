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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSpacing extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctspacingff2ftype");
    
    Object getBefore();
    
    STTwipsMeasure xgetBefore();
    
    boolean isSetBefore();
    
    void setBefore(final Object p0);
    
    void xsetBefore(final STTwipsMeasure p0);
    
    void unsetBefore();
    
    BigInteger getBeforeLines();
    
    STDecimalNumber xgetBeforeLines();
    
    boolean isSetBeforeLines();
    
    void setBeforeLines(final BigInteger p0);
    
    void xsetBeforeLines(final STDecimalNumber p0);
    
    void unsetBeforeLines();
    
    Object getBeforeAutospacing();
    
    STOnOff xgetBeforeAutospacing();
    
    boolean isSetBeforeAutospacing();
    
    void setBeforeAutospacing(final Object p0);
    
    void xsetBeforeAutospacing(final STOnOff p0);
    
    void unsetBeforeAutospacing();
    
    Object getAfter();
    
    STTwipsMeasure xgetAfter();
    
    boolean isSetAfter();
    
    void setAfter(final Object p0);
    
    void xsetAfter(final STTwipsMeasure p0);
    
    void unsetAfter();
    
    BigInteger getAfterLines();
    
    STDecimalNumber xgetAfterLines();
    
    boolean isSetAfterLines();
    
    void setAfterLines(final BigInteger p0);
    
    void xsetAfterLines(final STDecimalNumber p0);
    
    void unsetAfterLines();
    
    Object getAfterAutospacing();
    
    STOnOff xgetAfterAutospacing();
    
    boolean isSetAfterAutospacing();
    
    void setAfterAutospacing(final Object p0);
    
    void xsetAfterAutospacing(final STOnOff p0);
    
    void unsetAfterAutospacing();
    
    Object getLine();
    
    STSignedTwipsMeasure xgetLine();
    
    boolean isSetLine();
    
    void setLine(final Object p0);
    
    void xsetLine(final STSignedTwipsMeasure p0);
    
    void unsetLine();
    
    STLineSpacingRule.Enum getLineRule();
    
    STLineSpacingRule xgetLineRule();
    
    boolean isSetLineRule();
    
    void setLineRule(final STLineSpacingRule.Enum p0);
    
    void xsetLineRule(final STLineSpacingRule p0);
    
    void unsetLineRule();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSpacing newInstance() {
            return (CTSpacing)getTypeLoader().newInstance(CTSpacing.type, null);
        }
        
        public static CTSpacing newInstance(final XmlOptions options) {
            return (CTSpacing)getTypeLoader().newInstance(CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final String xmlAsString) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(xmlAsString, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(xmlAsString, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final File file) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(file, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(file, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final URL u) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(u, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(u, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final InputStream is) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(is, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(is, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final Reader r) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(r, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSpacing)getTypeLoader().parse(r, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final XMLStreamReader sr) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(sr, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(sr, CTSpacing.type, options);
        }
        
        public static CTSpacing parse(final Node node) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(node, CTSpacing.type, null);
        }
        
        public static CTSpacing parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSpacing)getTypeLoader().parse(node, CTSpacing.type, options);
        }
        
        private Factory() {
        }
    }
}
