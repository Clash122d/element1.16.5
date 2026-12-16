// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import java.io.OutputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.apache.pdfbox.cos.COSStream;
import org.w3c.dom.Document;
import javax.xml.xpath.XPath;
import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.util.XMLUtil;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.util.Hex;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFAnnotationStamp extends FDFAnnotation
{
    private static final Log LOG;
    public static final String SUBTYPE = "Stamp";
    
    public FDFAnnotationStamp() {
        this.annot.setName(COSName.SUBTYPE, "Stamp");
    }
    
    public FDFAnnotationStamp(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationStamp(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Stamp");
        final XPath xpath = XPathFactory.newInstance().newXPath();
        FDFAnnotationStamp.LOG.debug("Get the DOM Document for the stamp appearance");
        String base64EncodedAppearance;
        try {
            base64EncodedAppearance = xpath.evaluate("appearance", element);
        }
        catch (final XPathExpressionException e) {
            FDFAnnotationStamp.LOG.error("Error while evaluating XPath expression for appearance: " + e);
            return;
        }
        byte[] decodedAppearanceXML;
        try {
            decodedAppearanceXML = Hex.decodeBase64(base64EncodedAppearance);
        }
        catch (final IllegalArgumentException ex) {
            FDFAnnotationStamp.LOG.error("Bad base64 encoded appearance ignored", ex);
            return;
        }
        if (base64EncodedAppearance != null && !base64EncodedAppearance.isEmpty()) {
            FDFAnnotationStamp.LOG.debug("Decoded XML: " + new String(decodedAppearanceXML));
            final Document stampAppearance = XMLUtil.parse(new ByteArrayInputStream(decodedAppearanceXML));
            final Element appearanceEl = stampAppearance.getDocumentElement();
            if (!"dict".equalsIgnoreCase(appearanceEl.getNodeName())) {
                throw new IOException("Error while reading stamp document, root should be 'dict' and not '" + appearanceEl.getNodeName() + "'");
            }
            FDFAnnotationStamp.LOG.debug("Generate and set the appearance dictionary to the stamp annotation");
            this.annot.setItem(COSName.AP, this.parseStampAnnotationAppearanceXML(appearanceEl));
        }
    }
    
    private COSDictionary parseStampAnnotationAppearanceXML(final Element appearanceXML) throws IOException {
        final COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.N, new COSStream());
        FDFAnnotationStamp.LOG.debug("Build dictionary for Appearance based on the appearanceXML");
        final NodeList nodeList = appearanceXML.getChildNodes();
        final String parentAttrKey = appearanceXML.getAttribute("KEY");
        FDFAnnotationStamp.LOG.debug("Appearance Root - tag: " + appearanceXML.getTagName() + ", name: " + appearanceXML.getNodeName() + ", key: " + parentAttrKey + ", children: " + nodeList.getLength());
        if (!"AP".equals(appearanceXML.getAttribute("KEY"))) {
            FDFAnnotationStamp.LOG.warn(parentAttrKey + " => Not handling element: " + appearanceXML.getTagName() + " with key: " + appearanceXML.getAttribute("KEY"));
            return dictionary;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            if (node instanceof Element) {
                final Element child = (Element)node;
                if ("STREAM".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Process " + child.getAttribute("KEY") + " item in the dictionary after processing the " + child.getTagName());
                    dictionary.setItem(child.getAttribute("KEY"), this.parseStreamElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + child.getAttribute("KEY"));
                }
                else {
                    FDFAnnotationStamp.LOG.warn(parentAttrKey + " => Not handling element: " + child.getTagName());
                }
            }
        }
        return dictionary;
    }
    
    private COSStream parseStreamElement(final Element streamEl) throws IOException {
        FDFAnnotationStamp.LOG.debug("Parse " + streamEl.getAttribute("KEY") + " Stream");
        final COSStream stream = new COSStream();
        final NodeList nodeList = streamEl.getChildNodes();
        final String parentAttrKey = streamEl.getAttribute("KEY");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            if (node instanceof Element) {
                final Element child = (Element)node;
                final String childAttrKey = child.getAttribute("KEY");
                final String childAttrVal = child.getAttribute("VAL");
                FDFAnnotationStamp.LOG.debug(parentAttrKey + " => reading child: " + child.getTagName() + " with key: " + childAttrKey);
                if ("INT".equalsIgnoreCase(child.getTagName())) {
                    if (!"Length".equals(childAttrKey)) {
                        stream.setInt(COSName.getPDFName(childAttrKey), Integer.parseInt(childAttrVal));
                        FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                    }
                }
                else if ("FIXED".equalsIgnoreCase(child.getTagName())) {
                    stream.setFloat(COSName.getPDFName(childAttrKey), Float.parseFloat(childAttrVal));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                }
                else if ("NAME".equalsIgnoreCase(child.getTagName())) {
                    stream.setName(COSName.getPDFName(childAttrKey), childAttrVal);
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                }
                else if ("BOOL".equalsIgnoreCase(child.getTagName())) {
                    stream.setBoolean(COSName.getPDFName(childAttrKey), Boolean.parseBoolean(childAttrVal));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrVal);
                }
                else if ("ARRAY".equalsIgnoreCase(child.getTagName())) {
                    stream.setItem(COSName.getPDFName(childAttrKey), this.parseArrayElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey);
                }
                else if ("DICT".equalsIgnoreCase(child.getTagName())) {
                    stream.setItem(COSName.getPDFName(childAttrKey), this.parseDictElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey);
                }
                else if ("STREAM".equalsIgnoreCase(child.getTagName())) {
                    stream.setItem(COSName.getPDFName(childAttrKey), this.parseStreamElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey);
                }
                else if ("DATA".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Handling DATA with encoding: " + child.getAttribute("ENCODING"));
                    if ("HEX".equals(child.getAttribute("ENCODING"))) {
                        OutputStream os = null;
                        try {
                            os = stream.createRawOutputStream();
                            os.write(Hex.decodeHex(child.getTextContent()));
                            FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Data was streamed");
                        }
                        finally {
                            IOUtils.closeQuietly(os);
                        }
                    }
                    else if ("ASCII".equals(child.getAttribute("ENCODING"))) {
                        OutputStream os = null;
                        try {
                            os = stream.createOutputStream();
                            os.write(child.getTextContent().getBytes());
                            FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Data was streamed");
                        }
                        finally {
                            IOUtils.closeQuietly(os);
                        }
                    }
                    else {
                        FDFAnnotationStamp.LOG.warn(parentAttrKey + " => Not handling element DATA encoding: " + child.getAttribute("ENCODING"));
                    }
                }
                else {
                    FDFAnnotationStamp.LOG.warn(parentAttrKey + " => Not handling child element: " + child.getTagName());
                }
            }
        }
        return stream;
    }
    
    private COSArray parseArrayElement(final Element arrayEl) throws IOException {
        FDFAnnotationStamp.LOG.debug("Parse " + arrayEl.getAttribute("KEY") + " Array");
        final COSArray array = new COSArray();
        final NodeList nodeList = arrayEl.getChildNodes();
        final String parentAttrKey = arrayEl.getAttribute("KEY");
        if ("BBox".equals(parentAttrKey) && nodeList.getLength() < 4) {
            throw new IOException("BBox does not have enough coordinates, only has: " + nodeList.getLength());
        }
        if ("Matrix".equals(parentAttrKey) && nodeList.getLength() < 6) {
            throw new IOException("Matrix does not have enough coordinates, only has: " + nodeList.getLength());
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            if (node instanceof Element) {
                final Element child = (Element)node;
                final String childAttrKey = child.getAttribute("KEY");
                final String childAttrVal = child.getAttribute("VAL");
                FDFAnnotationStamp.LOG.debug(parentAttrKey + " => reading child: " + child.getTagName() + " with key: " + childAttrKey);
                if ("INT".equalsIgnoreCase(child.getTagName()) || "FIXED".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(COSNumber.get(childAttrVal));
                }
                else if ("NAME".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(COSName.getPDFName(childAttrVal));
                }
                else if ("BOOL".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(COSBoolean.getBoolean(Boolean.parseBoolean(childAttrVal)));
                }
                else if ("DICT".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(this.parseDictElement(child));
                }
                else if ("STREAM".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(this.parseStreamElement(child));
                }
                else if ("ARRAY".equalsIgnoreCase(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " value(" + i + "): " + childAttrVal);
                    array.add(this.parseArrayElement(child));
                }
                else {
                    FDFAnnotationStamp.LOG.warn(parentAttrKey + " => Not handling child element: " + child.getTagName());
                }
            }
        }
        return array;
    }
    
    private COSDictionary parseDictElement(final Element dictEl) throws IOException {
        FDFAnnotationStamp.LOG.debug("Parse " + dictEl.getAttribute("KEY") + " Dictionary");
        final COSDictionary dict = new COSDictionary();
        final NodeList nodeList = dictEl.getChildNodes();
        final String parentAttrKey = dictEl.getAttribute("KEY");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            final Node node = nodeList.item(i);
            if (node instanceof Element) {
                final Element child = (Element)node;
                final String childAttrKey = child.getAttribute("KEY");
                final String childAttrVal = child.getAttribute("VAL");
                if ("DICT".equals(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Handling DICT element with key: " + childAttrKey);
                    dict.setItem(COSName.getPDFName(childAttrKey), this.parseDictElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey);
                }
                else if ("STREAM".equals(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Handling STREAM element with key: " + childAttrKey);
                    dict.setItem(COSName.getPDFName(childAttrKey), this.parseStreamElement(child));
                }
                else if ("NAME".equals(child.getTagName())) {
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Handling NAME element with key: " + childAttrKey);
                    dict.setName(COSName.getPDFName(childAttrKey), childAttrVal);
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                }
                else if ("INT".equalsIgnoreCase(child.getTagName())) {
                    dict.setInt(COSName.getPDFName(childAttrKey), Integer.parseInt(childAttrVal));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                }
                else if ("FIXED".equalsIgnoreCase(child.getTagName())) {
                    dict.setFloat(COSName.getPDFName(childAttrKey), Float.parseFloat(childAttrVal));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey + ": " + childAttrVal);
                }
                else if ("BOOL".equalsIgnoreCase(child.getTagName())) {
                    dict.setBoolean(COSName.getPDFName(childAttrKey), Boolean.parseBoolean(childAttrVal));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrVal);
                }
                else if ("ARRAY".equalsIgnoreCase(child.getTagName())) {
                    dict.setItem(COSName.getPDFName(childAttrKey), this.parseArrayElement(child));
                    FDFAnnotationStamp.LOG.debug(parentAttrKey + " => Set " + childAttrKey);
                }
                else {
                    FDFAnnotationStamp.LOG.warn(parentAttrKey + " => NOT handling child element: " + child.getTagName());
                }
            }
        }
        return dict;
    }
    
    static {
        LOG = LogFactory.getLog(FDFAnnotationStamp.class);
    }
}
