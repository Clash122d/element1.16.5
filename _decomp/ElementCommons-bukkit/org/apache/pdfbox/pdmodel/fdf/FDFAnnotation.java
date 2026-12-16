// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.w3c.dom.CDATASection;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import java.util.Calendar;
import javax.xml.xpath.XPath;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderEffectDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import javax.xml.xpath.XPathConstants;
import org.w3c.dom.Node;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.apache.pdfbox.util.DateConverter;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSArray;
import java.awt.Color;
import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class FDFAnnotation implements COSObjectable
{
    private static final Log LOG;
    private static final int FLAG_INVISIBLE = 1;
    private static final int FLAG_HIDDEN = 2;
    private static final int FLAG_PRINTED = 4;
    private static final int FLAG_NO_ZOOM = 8;
    private static final int FLAG_NO_ROTATE = 16;
    private static final int FLAG_NO_VIEW = 32;
    private static final int FLAG_READ_ONLY = 64;
    private static final int FLAG_LOCKED = 128;
    private static final int FLAG_TOGGLE_NO_VIEW = 256;
    private static final int FLAG_LOCKED_CONTENTS = 512;
    protected COSDictionary annot;
    
    public FDFAnnotation() {
        (this.annot = new COSDictionary()).setItem(COSName.TYPE, COSName.ANNOT);
    }
    
    public FDFAnnotation(final COSDictionary a) {
        this.annot = a;
    }
    
    public FDFAnnotation(final Element element) throws IOException {
        this();
        final String page = element.getAttribute("page");
        if (page == null || page.isEmpty()) {
            throw new IOException("Error: missing required attribute 'page'");
        }
        this.setPage(Integer.parseInt(page));
        final String color = element.getAttribute("color");
        if (color != null && color.length() == 7 && color.charAt(0) == '#') {
            final int colorValue = Integer.parseInt(color.substring(1, 7), 16);
            this.setColor(new Color(colorValue));
        }
        this.setDate(element.getAttribute("date"));
        final String flags = element.getAttribute("flags");
        if (flags != null) {
            final String[] split;
            final String[] flagTokens = split = flags.split(",");
            for (final String flagToken : split) {
                if (flagToken.equals("invisible")) {
                    this.setInvisible(true);
                }
                else if (flagToken.equals("hidden")) {
                    this.setHidden(true);
                }
                else if (flagToken.equals("print")) {
                    this.setPrinted(true);
                }
                else if (flagToken.equals("nozoom")) {
                    this.setNoZoom(true);
                }
                else if (flagToken.equals("norotate")) {
                    this.setNoRotate(true);
                }
                else if (flagToken.equals("noview")) {
                    this.setNoView(true);
                }
                else if (flagToken.equals("readonly")) {
                    this.setReadOnly(true);
                }
                else if (flagToken.equals("locked")) {
                    this.setLocked(true);
                }
                else if (flagToken.equals("togglenoview")) {
                    this.setToggleNoView(true);
                }
            }
        }
        this.setName(element.getAttribute("name"));
        final String rect = element.getAttribute("rect");
        if (rect == null) {
            throw new IOException("Error: missing attribute 'rect'");
        }
        final String[] rectValues = rect.split(",");
        if (rectValues.length != 4) {
            throw new IOException("Error: wrong amount of numbers in attribute 'rect'");
        }
        final float[] values = new float[4];
        for (int i = 0; i < 4; ++i) {
            values[i] = Float.parseFloat(rectValues[i]);
        }
        final COSArray array = new COSArray();
        array.setFloatArray(values);
        this.setRectangle(new PDRectangle(array));
        this.setTitle(element.getAttribute("title"));
        this.setCreationDate(DateConverter.toCalendar(element.getAttribute("creationdate")));
        final String opac = element.getAttribute("opacity");
        if (opac != null && !opac.isEmpty()) {
            this.setOpacity(Float.parseFloat(opac));
        }
        this.setSubject(element.getAttribute("subject"));
        String intent = element.getAttribute("intent");
        if (intent.isEmpty()) {
            intent = element.getAttribute("IT");
        }
        this.setIntent(intent);
        final XPath xpath = XPathFactory.newInstance().newXPath();
        try {
            this.setContents(xpath.evaluate("contents[1]", element));
        }
        catch (final XPathExpressionException e) {
            FDFAnnotation.LOG.debug("Error while evaluating XPath expression for richtext contents");
        }
        try {
            final Node richContents = (Node)xpath.evaluate("contents-richtext[1]", element, XPathConstants.NODE);
            if (richContents != null) {
                this.setRichContents(this.richContentsToString(richContents, true));
                this.setContents(richContents.getTextContent().trim());
            }
        }
        catch (final XPathExpressionException e) {
            FDFAnnotation.LOG.debug("Error while evaluating XPath expression for richtext contents");
        }
        final PDBorderStyleDictionary borderStyle = new PDBorderStyleDictionary();
        final String width = element.getAttribute("width");
        if (width != null && !width.isEmpty()) {
            borderStyle.setWidth(Float.parseFloat(width));
        }
        if (borderStyle.getWidth() > 0.0f) {
            final String style = element.getAttribute("style");
            if (style != null && !style.isEmpty()) {
                if (style.equals("dash")) {
                    borderStyle.setStyle("D");
                }
                else if (style.equals("bevelled")) {
                    borderStyle.setStyle("B");
                }
                else if (style.equals("inset")) {
                    borderStyle.setStyle("I");
                }
                else if (style.equals("underline")) {
                    borderStyle.setStyle("U");
                }
                else if (style.equals("cloudy")) {
                    borderStyle.setStyle("S");
                    final PDBorderEffectDictionary borderEffect = new PDBorderEffectDictionary();
                    borderEffect.setStyle("C");
                    final String intensity = element.getAttribute("intensity");
                    if (intensity != null && !intensity.isEmpty()) {
                        borderEffect.setIntensity(Float.parseFloat(element.getAttribute("intensity")));
                    }
                    this.setBorderEffect(borderEffect);
                }
                else {
                    borderStyle.setStyle("S");
                }
            }
            final String dashes = element.getAttribute("dashes");
            if (dashes != null && !dashes.isEmpty()) {
                final String[] dashesValues = dashes.split(",");
                final COSArray dashPattern = new COSArray();
                for (final String dashesValue : dashesValues) {
                    dashPattern.add(COSNumber.get(dashesValue));
                }
                borderStyle.setDashStyle(dashPattern);
            }
            this.setBorderStyle(borderStyle);
        }
    }
    
    public static FDFAnnotation create(final COSDictionary fdfDic) throws IOException {
        FDFAnnotation retval = null;
        if (fdfDic != null) {
            if ("Text".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationText(fdfDic);
            }
            else if ("Caret".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationCaret(fdfDic);
            }
            else if ("FreeText".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationFreeText(fdfDic);
            }
            else if ("FileAttachment".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationFileAttachment(fdfDic);
            }
            else if ("Highlight".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationHighlight(fdfDic);
            }
            else if ("Ink".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationInk(fdfDic);
            }
            else if ("Line".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationLine(fdfDic);
            }
            else if ("Link".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationLink(fdfDic);
            }
            else if ("Circle".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationCircle(fdfDic);
            }
            else if ("Square".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationSquare(fdfDic);
            }
            else if ("Polygon".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationPolygon(fdfDic);
            }
            else if ("Polyline".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationPolyline(fdfDic);
            }
            else if ("Sound".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationSound(fdfDic);
            }
            else if ("Squiggly".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationSquiggly(fdfDic);
            }
            else if ("Stamp".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationStamp(fdfDic);
            }
            else if ("StrikeOut".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationStrikeOut(fdfDic);
            }
            else if ("Underline".equals(fdfDic.getNameAsString(COSName.SUBTYPE))) {
                retval = new FDFAnnotationUnderline(fdfDic);
            }
            else {
                FDFAnnotation.LOG.warn("Unknown or unsupported annotation type '" + fdfDic.getNameAsString(COSName.SUBTYPE) + "'");
            }
        }
        return retval;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.annot;
    }
    
    public Integer getPage() {
        Integer retval = null;
        final COSNumber page = (COSNumber)this.annot.getDictionaryObject(COSName.PAGE);
        if (page != null) {
            retval = page.intValue();
        }
        return retval;
    }
    
    public final void setPage(final int page) {
        this.annot.setInt(COSName.PAGE, page);
    }
    
    public Color getColor() {
        Color retval = null;
        final COSArray array = (COSArray)this.annot.getDictionaryObject(COSName.C);
        if (array != null) {
            final float[] rgb = array.toFloatArray();
            if (rgb.length >= 3) {
                retval = new Color(rgb[0], rgb[1], rgb[2]);
            }
        }
        return retval;
    }
    
    public final void setColor(final Color c) {
        COSArray color = null;
        if (c != null) {
            final float[] colors = c.getRGBColorComponents(null);
            color = new COSArray();
            color.setFloatArray(colors);
        }
        this.annot.setItem(COSName.C, color);
    }
    
    public String getDate() {
        return this.annot.getString(COSName.M);
    }
    
    public final void setDate(final String date) {
        this.annot.setString(COSName.M, date);
    }
    
    public boolean isInvisible() {
        return this.annot.getFlag(COSName.F, 1);
    }
    
    public final void setInvisible(final boolean invisible) {
        this.annot.setFlag(COSName.F, 1, invisible);
    }
    
    public boolean isHidden() {
        return this.annot.getFlag(COSName.F, 2);
    }
    
    public final void setHidden(final boolean hidden) {
        this.annot.setFlag(COSName.F, 2, hidden);
    }
    
    public boolean isPrinted() {
        return this.annot.getFlag(COSName.F, 4);
    }
    
    public final void setPrinted(final boolean printed) {
        this.annot.setFlag(COSName.F, 4, printed);
    }
    
    public boolean isNoZoom() {
        return this.annot.getFlag(COSName.F, 8);
    }
    
    public final void setNoZoom(final boolean noZoom) {
        this.annot.setFlag(COSName.F, 8, noZoom);
    }
    
    public boolean isNoRotate() {
        return this.annot.getFlag(COSName.F, 16);
    }
    
    public final void setNoRotate(final boolean noRotate) {
        this.annot.setFlag(COSName.F, 16, noRotate);
    }
    
    public boolean isNoView() {
        return this.annot.getFlag(COSName.F, 32);
    }
    
    public final void setNoView(final boolean noView) {
        this.annot.setFlag(COSName.F, 32, noView);
    }
    
    public boolean isReadOnly() {
        return this.annot.getFlag(COSName.F, 64);
    }
    
    public final void setReadOnly(final boolean readOnly) {
        this.annot.setFlag(COSName.F, 64, readOnly);
    }
    
    public boolean isLocked() {
        return this.annot.getFlag(COSName.F, 128);
    }
    
    public final void setLocked(final boolean locked) {
        this.annot.setFlag(COSName.F, 128, locked);
    }
    
    public boolean isToggleNoView() {
        return this.annot.getFlag(COSName.F, 256);
    }
    
    public final void setToggleNoView(final boolean toggleNoView) {
        this.annot.setFlag(COSName.F, 256, toggleNoView);
    }
    
    public boolean isLockedContents() {
        return this.annot.getFlag(COSName.F, 512);
    }
    
    public void setLockedContents(final boolean lockedContents) {
        this.annot.setFlag(COSName.F, 512, lockedContents);
    }
    
    public final void setName(final String name) {
        this.annot.setString(COSName.NM, name);
    }
    
    public String getName() {
        return this.annot.getString(COSName.NM);
    }
    
    public final void setRectangle(final PDRectangle rectangle) {
        this.annot.setItem(COSName.RECT, rectangle);
    }
    
    public PDRectangle getRectangle() {
        PDRectangle retval = null;
        final COSArray rectArray = (COSArray)this.annot.getDictionaryObject(COSName.RECT);
        if (rectArray != null) {
            retval = new PDRectangle(rectArray);
        }
        return retval;
    }
    
    public final void setContents(final String contents) {
        this.annot.setString(COSName.CONTENTS, contents);
    }
    
    public String getContents() {
        return this.annot.getString(COSName.CONTENTS);
    }
    
    public final void setTitle(final String title) {
        this.annot.setString(COSName.T, title);
    }
    
    public String getTitle() {
        return this.annot.getString(COSName.T);
    }
    
    public Calendar getCreationDate() throws IOException {
        return this.annot.getDate(COSName.CREATION_DATE);
    }
    
    public final void setCreationDate(final Calendar date) {
        this.annot.setDate(COSName.CREATION_DATE, date);
    }
    
    public final void setOpacity(final float opacity) {
        this.annot.setFloat(COSName.CA, opacity);
    }
    
    public float getOpacity() {
        return this.annot.getFloat(COSName.CA, 1.0f);
    }
    
    public final void setSubject(final String subject) {
        this.annot.setString(COSName.SUBJ, subject);
    }
    
    public String getSubject() {
        return this.annot.getString(COSName.SUBJ);
    }
    
    public final void setIntent(final String intent) {
        this.annot.setName(COSName.IT, intent);
    }
    
    public String getIntent() {
        return this.annot.getNameAsString(COSName.IT);
    }
    
    public String getRichContents() {
        return this.getStringOrStream(this.annot.getDictionaryObject(COSName.RC));
    }
    
    public final void setRichContents(final String rc) {
        this.annot.setItem(COSName.RC, new COSString(rc));
    }
    
    public final void setBorderStyle(final PDBorderStyleDictionary bs) {
        this.annot.setItem(COSName.BS, bs);
    }
    
    public PDBorderStyleDictionary getBorderStyle() {
        final COSDictionary bs = (COSDictionary)this.annot.getDictionaryObject(COSName.BS);
        if (bs != null) {
            return new PDBorderStyleDictionary(bs);
        }
        return null;
    }
    
    public final void setBorderEffect(final PDBorderEffectDictionary be) {
        this.annot.setItem(COSName.BE, be);
    }
    
    public PDBorderEffectDictionary getBorderEffect() {
        final COSDictionary be = (COSDictionary)this.annot.getDictionaryObject(COSName.BE);
        if (be != null) {
            return new PDBorderEffectDictionary(be);
        }
        return null;
    }
    
    protected final String getStringOrStream(final COSBase base) {
        if (base == null) {
            return "";
        }
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return "";
    }
    
    private String richContentsToString(final Node node, final boolean root) {
        String subString = "";
        final NodeList nodelist = node.getChildNodes();
        for (int i = 0; i < nodelist.getLength(); ++i) {
            final Node child = nodelist.item(i);
            if (child instanceof Element) {
                subString += this.richContentsToString(child, false);
            }
            else if (child instanceof CDATASection) {
                subString = subString + "<![CDATA[" + ((CDATASection)child).getData() + "]]>";
            }
            else if (child instanceof Text) {
                String cdata = ((Text)child).getData();
                if (cdata != null) {
                    cdata = cdata.replace("&", "&amp;").replace("<", "&lt;");
                }
                subString += cdata;
            }
        }
        if (root) {
            return subString;
        }
        final NamedNodeMap attributes = node.getAttributes();
        final StringBuilder builder = new StringBuilder();
        for (int j = 0; j < attributes.getLength(); ++j) {
            final Node attribute = attributes.item(j);
            String attributeNodeValue = attribute.getNodeValue();
            if (attributeNodeValue != null) {
                attributeNodeValue = attributeNodeValue.replace("\"", "&quot;");
            }
            builder.append(String.format(" %s=\"%s\"", attribute.getNodeName(), attributeNodeValue));
        }
        return String.format("<%s%s>%s</%s>", node.getNodeName(), builder.toString(), subString, node.getNodeName());
    }
    
    static {
        LOG = LogFactory.getLog(FDFAnnotation.class);
    }
}
