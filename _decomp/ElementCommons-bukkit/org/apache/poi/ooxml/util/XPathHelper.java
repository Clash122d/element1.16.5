// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ooxml.util;

import org.apache.poi.util.POILogFactory;
import com.microsoft.schemas.compatibility.AlternateContentDocument;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlException;
import java.util.Locale;
import org.apache.xmlbeans.impl.values.XmlAnyTypeImpl;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.xmlbeans.XmlObject;
import javax.xml.xpath.XPathFactory;
import javax.xml.namespace.QName;
import org.apache.poi.util.POILogger;

public final class XPathHelper
{
    private static final POILogger LOG;
    private static final String OSGI_ERROR = "Schemas (*.xsb) for <CLASS> can't be loaded - usually this happens when OSGI loading is used and the thread context classloader has no reference to the xmlbeans classes - please either verify if the <XSB>.xsb is on the classpath or alternatively try to use the poi-ooxml-full-x.x.jar";
    private static final String MC_NS = "http://schemas.openxmlformats.org/markup-compatibility/2006";
    private static final String MAC_DML_NS = "http://schemas.microsoft.com/office/mac/drawingml/2008/main";
    private static final QName ALTERNATE_CONTENT_TAG;
    static final XPathFactory xpathFactory;
    
    private XPathHelper() {
    }
    
    public static XPathFactory getFactory() {
        return XPathHelper.xpathFactory;
    }
    
    private static void trySetFeature(final XPathFactory xpf, final String feature, final boolean enabled) {
        try {
            xpf.setFeature(feature, enabled);
        }
        catch (final Exception e) {
            XPathHelper.LOG.log(5, "XPathFactory Feature unsupported", feature, e);
        }
        catch (final AbstractMethodError ame) {
            XPathHelper.LOG.log(5, "Cannot set XPathFactory feature because outdated XML parser in classpath", feature, ame);
        }
    }
    
    @Internal
    public static <T extends XmlObject> T selectProperty(final XmlObject startObject, final Class<T> resultClass, final XSLFShape.ReparseFactory<T> factory, final QName[]... path) throws XmlException {
        XmlObject xo = startObject;
        final XmlCursor cur = xo.newCursor();
        XmlCursor innerCur = null;
        try {
            innerCur = selectProperty(cur, path, 0, factory != null, false);
            if (innerCur == null) {
                return null;
            }
            xo = innerCur.getObject();
            if (xo instanceof XmlAnyTypeImpl) {
                final String errorTxt = "Schemas (*.xsb) for <CLASS> can't be loaded - usually this happens when OSGI loading is used and the thread context classloader has no reference to the xmlbeans classes - please either verify if the <XSB>.xsb is on the classpath or alternatively try to use the poi-ooxml-full-x.x.jar".replace("<CLASS>", resultClass.getSimpleName()).replace("<XSB>", resultClass.getSimpleName().toLowerCase(Locale.ROOT) + "*");
                if (factory == null) {
                    throw new XmlException(errorTxt);
                }
                xo = factory.parse(innerCur.newXMLStreamReader());
            }
            return (T)xo;
        }
        finally {
            cur.dispose();
            if (innerCur != null) {
                innerCur.dispose();
            }
        }
    }
    
    private static XmlCursor selectProperty(final XmlCursor cur, final QName[][] path, final int offset, final boolean reparseAlternate, final boolean isAlternate) throws XmlException {
        for (final QName qn : path[offset]) {
            for (boolean found = cur.toChild(qn); found; found = cur.toNextSibling(qn)) {
                if (offset == path.length - 1) {
                    return cur;
                }
                cur.push();
                final XmlCursor innerCur = selectProperty(cur, path, offset + 1, reparseAlternate, false);
                if (innerCur != null) {
                    return innerCur;
                }
                cur.pop();
            }
        }
        if (isAlternate || !cur.toChild(XPathHelper.ALTERNATE_CONTENT_TAG)) {
            return null;
        }
        final XmlObject xo = cur.getObject();
        AlternateContentDocument.AlternateContent alterCont;
        if (xo instanceof AlternateContentDocument.AlternateContent) {
            alterCont = (AlternateContentDocument.AlternateContent)xo;
        }
        else {
            if (!reparseAlternate) {
                throw new XmlException("Schemas (*.xsb) for <CLASS> can't be loaded - usually this happens when OSGI loading is used and the thread context classloader has no reference to the xmlbeans classes - please either verify if the <XSB>.xsb is on the classpath or alternatively try to use the poi-ooxml-full-x.x.jar".replace("<CLASS>", "AlternateContent").replace("<XSB>", "alternatecontentelement"));
            }
            try {
                final AlternateContentDocument acd = AlternateContentDocument.Factory.parse(cur.newXMLStreamReader());
                alterCont = acd.getAlternateContent();
            }
            catch (final XmlException e) {
                throw new XmlException("unable to parse AlternateContent element", e);
            }
        }
        for (int choices = alterCont.sizeOfChoiceArray(), i = 0; i < choices; ++i) {
            final AlternateContentDocument.AlternateContent.Choice choice = alterCont.getChoiceArray(i);
            final XmlCursor cCur = choice.newCursor();
            XmlCursor innerCur2 = null;
            try {
                final String requiresNS = cCur.namespaceForPrefix(choice.getRequires());
                if (!"http://schemas.microsoft.com/office/mac/drawingml/2008/main".equalsIgnoreCase(requiresNS)) {
                    innerCur2 = selectProperty(cCur, path, offset, reparseAlternate, true);
                    if (innerCur2 != null) {
                        return innerCur2;
                    }
                }
            }
            finally {
                if (innerCur2 != cCur) {
                    cCur.dispose();
                }
            }
        }
        if (!alterCont.isSetFallback()) {
            return null;
        }
        final XmlCursor fCur = alterCont.getFallback().newCursor();
        XmlCursor innerCur3 = null;
        try {
            innerCur3 = selectProperty(fCur, path, offset, reparseAlternate, true);
            return innerCur3;
        }
        finally {
            if (innerCur3 != fCur) {
                fCur.dispose();
            }
        }
    }
    
    static {
        LOG = POILogFactory.getLogger(XPathHelper.class);
        ALTERNATE_CONTENT_TAG = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "AlternateContent");
        trySetFeature(xpathFactory = XPathFactory.newInstance(), "http://javax.xml.XMLConstants/feature/secure-processing", true);
    }
}
