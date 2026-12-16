// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import org.apache.batik.dom.util.DOMUtilities;
import java.util.HashMap;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Element;
import org.w3c.dom.Attr;
import org.w3c.dom.svg.SVGDocument;
import javax.xml.transform.Transformer;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import java.io.Reader;
import java.io.StringReader;
import org.apache.batik.anim.dom.SAXSVGDocumentFactory;
import org.apache.batik.util.XMLResourceDescriptor;
import javax.xml.transform.Result;
import org.w3c.dom.Node;
import javax.xml.transform.dom.DOMSource;
import java.io.Writer;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import javax.xml.transform.URIResolver;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import org.apache.batik.util.ParsedURL;
import java.io.File;

public class XMLInputHandler implements SquiggleInputHandler
{
    public static final String[] XVG_MIME_TYPES;
    public static final String[] XVG_FILE_EXTENSIONS;
    public static final String ERROR_NO_XML_STYLESHEET_PROCESSING_INSTRUCTION = "XMLInputHandler.error.no.xml.stylesheet.processing.instruction";
    public static final String ERROR_TRANSFORM_OUTPUT_NOT_SVG = "XMLInputHandler.error.transform.output.not.svg";
    public static final String ERROR_TRANSFORM_PRODUCED_NO_CONTENT = "XMLInputHandler.error.transform.produced.no.content";
    public static final String ERROR_TRANSFORM_OUTPUT_WRONG_NS = "XMLInputHandler.error.transform.output.wrong.ns";
    public static final String ERROR_RESULT_GENERATED_EXCEPTION = "XMLInputHandler.error.result.generated.exception";
    public static final String XSL_PROCESSING_INSTRUCTION_TYPE = "text/xsl";
    public static final String PSEUDO_ATTRIBUTE_TYPE = "type";
    public static final String PSEUDO_ATTRIBUTE_HREF = "href";
    
    @Override
    public String[] getHandledMimeTypes() {
        return XMLInputHandler.XVG_MIME_TYPES;
    }
    
    @Override
    public String[] getHandledExtensions() {
        return XMLInputHandler.XVG_FILE_EXTENSIONS;
    }
    
    @Override
    public String getDescription() {
        return "";
    }
    
    @Override
    public boolean accept(final File f) {
        return f.isFile() && this.accept(f.getPath());
    }
    
    @Override
    public boolean accept(final ParsedURL purl) {
        if (purl == null) {
            return false;
        }
        final String path = purl.getPath();
        return this.accept(path);
    }
    
    public boolean accept(final String path) {
        if (path == null) {
            return false;
        }
        for (final String XVG_FILE_EXTENSION : XMLInputHandler.XVG_FILE_EXTENSIONS) {
            if (path.endsWith(XVG_FILE_EXTENSION)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void handle(final ParsedURL purl, final JSVGViewerFrame svgViewerFrame) throws Exception {
        final String uri = purl.toString();
        final TransformerFactory tFactory = TransformerFactory.newInstance();
        final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setValidating(false);
        dbf.setNamespaceAware(true);
        final DocumentBuilder db = dbf.newDocumentBuilder();
        final Document inDoc = db.parse(uri);
        String xslStyleSheetURI = this.extractXSLProcessingInstruction(inDoc);
        if (xslStyleSheetURI == null) {
            xslStyleSheetURI = uri;
        }
        final ParsedURL parsedXSLStyleSheetURI = new ParsedURL(uri, xslStyleSheetURI);
        final Transformer transformer = tFactory.newTransformer(new StreamSource(parsedXSLStyleSheetURI.toString()));
        transformer.setURIResolver(new DocumentURIResolver(parsedXSLStyleSheetURI.toString()));
        final StringWriter sw = new StringWriter();
        final StreamResult result = new StreamResult(sw);
        transformer.transform(new DOMSource(inDoc), result);
        sw.flush();
        sw.close();
        final String parser = XMLResourceDescriptor.getXMLParserClassName();
        final SAXSVGDocumentFactory f = new SAXSVGDocumentFactory(parser);
        SVGDocument outDoc = null;
        try {
            outDoc = f.createSVGDocument(uri, new StringReader(sw.toString()));
        }
        catch (final Exception e) {
            System.err.println("======================================");
            System.err.println(sw.toString());
            System.err.println("======================================");
            throw new IllegalArgumentException(Resources.getString("XMLInputHandler.error.result.generated.exception"));
        }
        svgViewerFrame.getJSVGCanvas().setSVGDocument(outDoc);
        svgViewerFrame.setSVGDocument(outDoc, uri, outDoc.getTitle());
    }
    
    protected void checkAndPatch(final Document doc) {
        final Element root = doc.getDocumentElement();
        final Node realRoot = root.getFirstChild();
        final String svgNS = "http://www.w3.org/2000/svg";
        if (realRoot == null) {
            throw new IllegalArgumentException(Resources.getString("XMLInputHandler.error.transform.produced.no.content"));
        }
        if (realRoot.getNodeType() != 1 || !"svg".equals(realRoot.getLocalName())) {
            throw new IllegalArgumentException(Resources.getString("XMLInputHandler.error.transform.output.not.svg"));
        }
        if (!svgNS.equals(realRoot.getNamespaceURI())) {
            throw new IllegalArgumentException(Resources.getString("XMLInputHandler.error.transform.output.wrong.ns"));
        }
        for (Node child = realRoot.getFirstChild(); child != null; child = realRoot.getFirstChild()) {
            root.appendChild(child);
        }
        final NamedNodeMap attrs = realRoot.getAttributes();
        for (int n = attrs.getLength(), i = 0; i < n; ++i) {
            root.setAttributeNode((Attr)attrs.item(i));
        }
        root.removeChild(realRoot);
    }
    
    protected String extractXSLProcessingInstruction(final Document doc) {
        for (Node child = doc.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getNodeType() == 7) {
                final ProcessingInstruction pi = (ProcessingInstruction)child;
                final HashMap<String, String> table = new HashMap<String, String>();
                DOMUtilities.parseStyleSheetPIData(pi.getData(), table);
                final Object type = table.get("type");
                if ("text/xsl".equals(type)) {
                    final Object href = table.get("href");
                    if (href != null) {
                        return href.toString();
                    }
                    return null;
                }
            }
        }
        return null;
    }
    
    static {
        XVG_MIME_TYPES = new String[] { "image/xml+xsl+svg" };
        XVG_FILE_EXTENSIONS = new String[] { ".xml", ".xsl" };
    }
    
    public static class DocumentURIResolver implements URIResolver
    {
        String documentURI;
        
        public DocumentURIResolver(final String documentURI) {
            this.documentURI = documentURI;
        }
        
        @Override
        public Source resolve(final String href, String base) {
            if (base == null || "".equals(base)) {
                base = this.documentURI;
            }
            final ParsedURL purl = new ParsedURL(base, href);
            return new StreamSource(purl.toString());
        }
    }
}
