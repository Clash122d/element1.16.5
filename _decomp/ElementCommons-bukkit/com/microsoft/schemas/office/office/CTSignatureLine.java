// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import com.microsoft.schemas.vml.STExt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSignatureLine extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsignaturelineec85type");
    
    STExt.Enum getExt();
    
    STExt xgetExt();
    
    boolean isSetExt();
    
    void setExt(final STExt.Enum p0);
    
    void xsetExt(final STExt p0);
    
    void unsetExt();
    
    STTrueFalse.Enum getIssignatureline();
    
    STTrueFalse xgetIssignatureline();
    
    boolean isSetIssignatureline();
    
    void setIssignatureline(final STTrueFalse.Enum p0);
    
    void xsetIssignatureline(final STTrueFalse p0);
    
    void unsetIssignatureline();
    
    String getId();
    
    STGuid xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STGuid p0);
    
    void unsetId();
    
    String getProvid();
    
    STGuid xgetProvid();
    
    boolean isSetProvid();
    
    void setProvid(final String p0);
    
    void xsetProvid(final STGuid p0);
    
    void unsetProvid();
    
    STTrueFalse.Enum getSigninginstructionsset();
    
    STTrueFalse xgetSigninginstructionsset();
    
    boolean isSetSigninginstructionsset();
    
    void setSigninginstructionsset(final STTrueFalse.Enum p0);
    
    void xsetSigninginstructionsset(final STTrueFalse p0);
    
    void unsetSigninginstructionsset();
    
    STTrueFalse.Enum getAllowcomments();
    
    STTrueFalse xgetAllowcomments();
    
    boolean isSetAllowcomments();
    
    void setAllowcomments(final STTrueFalse.Enum p0);
    
    void xsetAllowcomments(final STTrueFalse p0);
    
    void unsetAllowcomments();
    
    STTrueFalse.Enum getShowsigndate();
    
    STTrueFalse xgetShowsigndate();
    
    boolean isSetShowsigndate();
    
    void setShowsigndate(final STTrueFalse.Enum p0);
    
    void xsetShowsigndate(final STTrueFalse p0);
    
    void unsetShowsigndate();
    
    String getSuggestedsigner();
    
    XmlString xgetSuggestedsigner();
    
    boolean isSetSuggestedsigner();
    
    void setSuggestedsigner(final String p0);
    
    void xsetSuggestedsigner(final XmlString p0);
    
    void unsetSuggestedsigner();
    
    String getSuggestedsigner2();
    
    XmlString xgetSuggestedsigner2();
    
    boolean isSetSuggestedsigner2();
    
    void setSuggestedsigner2(final String p0);
    
    void xsetSuggestedsigner2(final XmlString p0);
    
    void unsetSuggestedsigner2();
    
    String getSuggestedsigneremail();
    
    XmlString xgetSuggestedsigneremail();
    
    boolean isSetSuggestedsigneremail();
    
    void setSuggestedsigneremail(final String p0);
    
    void xsetSuggestedsigneremail(final XmlString p0);
    
    void unsetSuggestedsigneremail();
    
    String getSigninginstructions();
    
    XmlString xgetSigninginstructions();
    
    boolean isSetSigninginstructions();
    
    void setSigninginstructions(final String p0);
    
    void xsetSigninginstructions(final XmlString p0);
    
    void unsetSigninginstructions();
    
    String getAddlxml();
    
    XmlString xgetAddlxml();
    
    boolean isSetAddlxml();
    
    void setAddlxml(final String p0);
    
    void xsetAddlxml(final XmlString p0);
    
    void unsetAddlxml();
    
    String getSigprovurl();
    
    XmlString xgetSigprovurl();
    
    boolean isSetSigprovurl();
    
    void setSigprovurl(final String p0);
    
    void xsetSigprovurl(final XmlString p0);
    
    void unsetSigprovurl();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSignatureLine newInstance() {
            return (CTSignatureLine)getTypeLoader().newInstance(CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine newInstance(final XmlOptions options) {
            return (CTSignatureLine)getTypeLoader().newInstance(CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final String xmlAsString) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(xmlAsString, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(xmlAsString, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final File file) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(file, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(file, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final URL u) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(u, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(u, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final InputStream is) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(is, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(is, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final Reader r) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(r, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureLine)getTypeLoader().parse(r, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final XMLStreamReader sr) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(sr, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(sr, CTSignatureLine.type, options);
        }
        
        public static CTSignatureLine parse(final Node node) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(node, CTSignatureLine.type, null);
        }
        
        public static CTSignatureLine parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSignatureLine)getTypeLoader().parse(node, CTSignatureLine.type, options);
        }
        
        private Factory() {
        }
    }
}
