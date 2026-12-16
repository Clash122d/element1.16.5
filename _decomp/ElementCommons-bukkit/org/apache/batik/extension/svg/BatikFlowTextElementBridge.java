// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.extension.svg;

import org.apache.batik.bridge.UserAgent;
import org.apache.batik.bridge.TextUtilities;
import org.apache.batik.dom.util.XLinkSupport;
import org.w3c.dom.events.EventListener;
import org.apache.batik.bridge.SVGAElementBridge;
import org.apache.batik.bridge.CursorManager;
import org.apache.batik.dom.events.NodeEventTarget;
import java.awt.font.TextAttribute;
import org.apache.batik.gvt.text.TextPath;
import java.util.HashMap;
import org.apache.batik.dom.util.XMLSupport;
import org.apache.batik.bridge.CSSUtilities;
import org.apache.batik.bridge.SVGUtilities;
import org.apache.batik.bridge.BridgeException;
import org.apache.batik.bridge.UnitProcessor;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.ArrayList;
import java.awt.Color;
import org.apache.batik.gvt.text.TextPaintInfo;
import org.apache.batik.bridge.TextNode;
import java.util.List;
import java.text.AttributedString;
import org.w3c.dom.Node;
import org.apache.batik.dom.svg.SVGContext;
import org.apache.batik.anim.dom.SVGOMElement;
import java.awt.geom.Point2D;
import org.w3c.dom.Element;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.gvt.GraphicsNode;
import org.apache.batik.bridge.Bridge;
import org.apache.batik.gvt.text.GVTAttributedCharacterIterator;
import java.text.AttributedCharacterIterator;
import org.apache.batik.bridge.SVGTextElementBridge;

public class BatikFlowTextElementBridge extends SVGTextElementBridge implements BatikExtConstants
{
    public static final AttributedCharacterIterator.Attribute FLOW_PARAGRAPH;
    public static final AttributedCharacterIterator.Attribute FLOW_EMPTY_PARAGRAPH;
    public static final AttributedCharacterIterator.Attribute FLOW_LINE_BREAK;
    public static final AttributedCharacterIterator.Attribute FLOW_REGIONS;
    public static final AttributedCharacterIterator.Attribute PREFORMATTED;
    protected static final GVTAttributedCharacterIterator.TextAttribute TEXTPATH;
    protected static final GVTAttributedCharacterIterator.TextAttribute ANCHOR_TYPE;
    protected static final GVTAttributedCharacterIterator.TextAttribute LETTER_SPACING;
    protected static final GVTAttributedCharacterIterator.TextAttribute WORD_SPACING;
    protected static final GVTAttributedCharacterIterator.TextAttribute KERNING;
    
    @Override
    public String getNamespaceURI() {
        return "http://xml.apache.org/batik/ext";
    }
    
    @Override
    public String getLocalName() {
        return "flowText";
    }
    
    @Override
    public Bridge getInstance() {
        return new BatikFlowTextElementBridge();
    }
    
    @Override
    public boolean isComposite() {
        return false;
    }
    
    @Override
    protected GraphicsNode instantiateGraphicsNode() {
        return new FlowExtTextNode();
    }
    
    @Override
    protected Point2D getLocation(final BridgeContext ctx, final Element e) {
        return new Point2D.Float(0.0f, 0.0f);
    }
    
    @Override
    protected void addContextToChild(final BridgeContext ctx, final Element e) {
        if (this.getNamespaceURI().equals(e.getNamespaceURI())) {
            final String ln = e.getLocalName();
            if (ln.equals("flowPara") || ln.equals("flowRegionBreak") || ln.equals("flowLine") || ln.equals("flowSpan") || ln.equals("a") || ln.equals("tref")) {
                ((SVGOMElement)e).setSVGContext(new BatikFlowContentBridge(ctx, this, e));
            }
        }
        for (Node child = this.getFirstChild(e); child != null; child = this.getNextSibling(child)) {
            if (child.getNodeType() == 1) {
                this.addContextToChild(ctx, (Element)child);
            }
        }
    }
    
    @Override
    protected AttributedString buildAttributedString(final BridgeContext ctx, final Element element) {
        final List rgns = this.getRegions(ctx, element);
        final AttributedString ret = this.getFlowDiv(ctx, element);
        if (ret == null) {
            return ret;
        }
        ret.addAttribute(BatikFlowTextElementBridge.FLOW_REGIONS, rgns, 0, 1);
        return ret;
    }
    
    @Override
    protected void addGlyphPositionAttributes(final AttributedString as, final Element element, final BridgeContext ctx) {
        if (element.getNodeType() != 1) {
            return;
        }
        final String eNS = element.getNamespaceURI();
        if (!eNS.equals(this.getNamespaceURI()) && !eNS.equals("http://www.w3.org/2000/svg")) {
            return;
        }
        if (element.getLocalName() != "flowText") {
            super.addGlyphPositionAttributes(as, element, ctx);
            return;
        }
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                final String nNS = n.getNamespaceURI();
                if (this.getNamespaceURI().equals(nNS) || "http://www.w3.org/2000/svg".equals(nNS)) {
                    final Element e = (Element)n;
                    final String ln = e.getLocalName();
                    if (ln.equals("flowDiv")) {
                        super.addGlyphPositionAttributes(as, e, ctx);
                        return;
                    }
                }
            }
        }
    }
    
    @Override
    protected void addChildGlyphPositionAttributes(final AttributedString as, final Element element, final BridgeContext ctx) {
        for (Node child = element.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getNodeType() == 1) {
                final String cNS = child.getNamespaceURI();
                if (this.getNamespaceURI().equals(cNS) || "http://www.w3.org/2000/svg".equals(cNS)) {
                    final String ln = child.getLocalName();
                    if (ln.equals("flowPara") || ln.equals("flowRegionBreak") || ln.equals("flowLine") || ln.equals("flowSpan") || ln.equals("a") || ln.equals("tref")) {
                        this.addGlyphPositionAttributes(as, (Element)child, ctx);
                    }
                }
            }
        }
    }
    
    @Override
    protected void addPaintAttributes(final AttributedString as, final Element element, final TextNode node, final TextPaintInfo parentPI, final BridgeContext ctx) {
        if (element.getNodeType() != 1) {
            return;
        }
        final String eNS = element.getNamespaceURI();
        if (!eNS.equals(this.getNamespaceURI()) && !eNS.equals("http://www.w3.org/2000/svg")) {
            return;
        }
        if (element.getLocalName() != "flowText") {
            super.addPaintAttributes(as, element, node, parentPI, ctx);
            return;
        }
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                if (this.getNamespaceURI().equals(n.getNamespaceURI())) {
                    final Element e = (Element)n;
                    final String ln = e.getLocalName();
                    if (ln.equals("flowDiv")) {
                        super.addPaintAttributes(as, e, node, parentPI, ctx);
                        return;
                    }
                }
            }
        }
    }
    
    @Override
    protected void addChildPaintAttributes(final AttributedString as, final Element element, final TextNode node, final TextPaintInfo parentPI, final BridgeContext ctx) {
        for (Node child = element.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child.getNodeType() == 1) {
                final String cNS = child.getNamespaceURI();
                if (this.getNamespaceURI().equals(cNS) || "http://www.w3.org/2000/svg".equals(cNS)) {
                    final String ln = child.getLocalName();
                    if (ln.equals("flowPara") || ln.equals("flowRegionBreak") || ln.equals("flowLine") || ln.equals("flowSpan") || ln.equals("a") || ln.equals("tref")) {
                        final Element childElement = (Element)child;
                        final TextPaintInfo pi = this.getTextPaintInfo(childElement, node, parentPI, ctx);
                        this.addPaintAttributes(as, childElement, node, pi, ctx);
                    }
                }
            }
        }
    }
    
    protected AttributedString getFlowDiv(final BridgeContext ctx, final Element element) {
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                if (this.getNamespaceURI().equals(n.getNamespaceURI())) {
                    final Element e = (Element)n;
                    final String ln = n.getLocalName();
                    if (ln.equals("flowDiv")) {
                        return this.gatherFlowPara(ctx, e);
                    }
                }
            }
        }
        return null;
    }
    
    protected AttributedString gatherFlowPara(final BridgeContext ctx, final Element div) {
        final TextPaintInfo divTPI = new TextPaintInfo();
        divTPI.visible = true;
        divTPI.fillPaint = Color.black;
        this.elemTPI.put(div, divTPI);
        final AttributedStringBuffer asb = new AttributedStringBuffer();
        final List paraEnds = new ArrayList();
        final List paraElems = new ArrayList();
        final List lnLocs = new ArrayList();
        for (Node n = div.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                if (this.getNamespaceURI().equals(n.getNamespaceURI())) {
                    final Element e = (Element)n;
                    final String ln = e.getLocalName();
                    if (ln.equals("flowPara")) {
                        this.fillAttributedStringBuffer(ctx, e, true, null, null, asb, lnLocs);
                        paraElems.add(e);
                        paraEnds.add(asb.length());
                    }
                    else if (ln.equals("flowRegionBreak")) {
                        this.fillAttributedStringBuffer(ctx, e, true, null, null, asb, lnLocs);
                        paraElems.add(e);
                        paraEnds.add(asb.length());
                    }
                }
            }
        }
        divTPI.startChar = 0;
        divTPI.endChar = asb.length() - 1;
        final AttributedString ret = asb.toAttributedString();
        int prevLN = 0;
        for (final Object lnLoc : lnLocs) {
            final int nextLN = (int)lnLoc;
            if (nextLN == prevLN) {
                continue;
            }
            ret.addAttribute(BatikFlowTextElementBridge.FLOW_LINE_BREAK, new Object(), prevLN, nextLN);
            prevLN = nextLN;
        }
        int start = 0;
        List emptyPara = null;
        int end;
        for (int i = 0; i < paraElems.size(); ++i, start = end) {
            final Element elem = paraElems.get(i);
            end = paraEnds.get(i);
            if (start == end) {
                if (emptyPara == null) {
                    emptyPara = new LinkedList();
                }
                emptyPara.add(this.makeMarginInfo(elem));
            }
            else {
                ret.addAttribute(BatikFlowTextElementBridge.FLOW_PARAGRAPH, this.makeMarginInfo(elem), start, end);
                if (emptyPara != null) {
                    ret.addAttribute(BatikFlowTextElementBridge.FLOW_EMPTY_PARAGRAPH, emptyPara, start, end);
                    emptyPara = null;
                }
            }
        }
        return ret;
    }
    
    protected List getRegions(final BridgeContext ctx, final Element element) {
        final List ret = new LinkedList();
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                if (this.getNamespaceURI().equals(n.getNamespaceURI())) {
                    final Element e = (Element)n;
                    final String ln = e.getLocalName();
                    if ("flowRegion".equals(ln)) {
                        float verticalAlignment = 0.0f;
                        final String verticalAlignmentAttribute = e.getAttribute("vertical-align");
                        if (verticalAlignmentAttribute != null && verticalAlignmentAttribute.length() > 0) {
                            if ("top".equals(verticalAlignmentAttribute)) {
                                verticalAlignment = 0.0f;
                            }
                            else if ("middle".equals(verticalAlignmentAttribute)) {
                                verticalAlignment = 0.5f;
                            }
                            else if ("bottom".equals(verticalAlignmentAttribute)) {
                                verticalAlignment = 1.0f;
                            }
                        }
                        this.gatherRegionInfo(ctx, e, verticalAlignment, ret);
                    }
                }
            }
        }
        return ret;
    }
    
    protected void gatherRegionInfo(final BridgeContext ctx, final Element rgn, final float verticalAlign, final List regions) {
        for (Node n = rgn.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == 1) {
                if (this.getNamespaceURI().equals(n.getNamespaceURI())) {
                    final Element e = (Element)n;
                    final String ln = n.getLocalName();
                    if (ln.equals("rect")) {
                        final org.apache.batik.parser.UnitProcessor.Context uctx = UnitProcessor.createContext(ctx, e);
                        final RegionInfo ri = this.buildRegion(uctx, e, verticalAlign);
                        if (ri != null) {
                            regions.add(ri);
                        }
                    }
                }
            }
        }
    }
    
    protected RegionInfo buildRegion(final org.apache.batik.parser.UnitProcessor.Context uctx, final Element e, final float verticalAlignment) {
        String s = e.getAttribute("x");
        float x = 0.0f;
        if (s.length() != 0) {
            x = UnitProcessor.svgHorizontalCoordinateToUserSpace(s, "x", uctx);
        }
        s = e.getAttribute("y");
        float y = 0.0f;
        if (s.length() != 0) {
            y = UnitProcessor.svgVerticalCoordinateToUserSpace(s, "y", uctx);
        }
        s = e.getAttribute("width");
        if (s.length() == 0) {
            throw new BridgeException(this.ctx, e, "attribute.missing", new Object[] { "width", s });
        }
        final float w = UnitProcessor.svgHorizontalLengthToUserSpace(s, "width", uctx);
        if (w == 0.0f) {
            return null;
        }
        s = e.getAttribute("height");
        if (s.length() == 0) {
            throw new BridgeException(this.ctx, e, "attribute.missing", new Object[] { "height", s });
        }
        final float h = UnitProcessor.svgVerticalLengthToUserSpace(s, "height", uctx);
        if (h == 0.0f) {
            return null;
        }
        return new RegionInfo(x, y, w, h, verticalAlignment);
    }
    
    protected void fillAttributedStringBuffer(final BridgeContext ctx, final Element element, final boolean top, final Integer bidiLevel, Map initialAttributes, final AttributedStringBuffer asb, final List lnLocs) {
        if (!SVGUtilities.matchUserAgent(element, ctx.getUserAgent()) || !CSSUtilities.convertDisplay(element)) {
            return;
        }
        String s = XMLSupport.getXMLSpace(element);
        final boolean preserve = s.equals("preserve");
        Element nodeElement = element;
        final int elementStartChar = asb.length();
        if (top) {
            this.endLimit = 0;
        }
        if (preserve) {
            this.endLimit = asb.length();
        }
        final Map map = (initialAttributes == null) ? new HashMap() : new HashMap(initialAttributes);
        initialAttributes = this.getAttributeMap(ctx, element, null, bidiLevel, map);
        final Object o = map.get(TextAttribute.BIDI_EMBEDDING);
        Integer subBidiLevel = bidiLevel;
        if (o != null) {
            subBidiLevel = (Integer)o;
        }
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            final boolean prevEndsWithSpace = !preserve && (asb.length() == 0 || asb.getLastChar() == 32);
            switch (n.getNodeType()) {
                case 1: {
                    if (!this.getNamespaceURI().equals(n.getNamespaceURI()) && !"http://www.w3.org/2000/svg".equals(n.getNamespaceURI())) {
                        break;
                    }
                    nodeElement = (Element)n;
                    final String ln = n.getLocalName();
                    if (ln.equals("flowLine")) {
                        final int before = asb.length();
                        this.fillAttributedStringBuffer(ctx, nodeElement, false, subBidiLevel, initialAttributes, asb, lnLocs);
                        lnLocs.add(asb.length());
                        if (asb.length() != before) {
                            initialAttributes = null;
                        }
                        break;
                    }
                    if (ln.equals("flowSpan") || ln.equals("altGlyph")) {
                        final int before = asb.length();
                        this.fillAttributedStringBuffer(ctx, nodeElement, false, subBidiLevel, initialAttributes, asb, lnLocs);
                        if (asb.length() != before) {
                            initialAttributes = null;
                        }
                        break;
                    }
                    if (ln.equals("a")) {
                        if (ctx.isInteractive()) {
                            final NodeEventTarget target = (NodeEventTarget)nodeElement;
                            final UserAgent ua = ctx.getUserAgent();
                            final SVGAElementBridge.CursorHolder ch = new SVGAElementBridge.CursorHolder(CursorManager.DEFAULT_CURSOR);
                            target.addEventListenerNS("http://www.w3.org/2001/xml-events", "click", new SVGAElementBridge.AnchorListener(ua, ch), false, null);
                            target.addEventListenerNS("http://www.w3.org/2001/xml-events", "mouseover", new SVGAElementBridge.CursorMouseOverListener(ua, ch), false, null);
                            target.addEventListenerNS("http://www.w3.org/2001/xml-events", "mouseout", new SVGAElementBridge.CursorMouseOutListener(ua, ch), false, null);
                        }
                        final int before = asb.length();
                        this.fillAttributedStringBuffer(ctx, nodeElement, false, subBidiLevel, initialAttributes, asb, lnLocs);
                        if (asb.length() != before) {
                            initialAttributes = null;
                        }
                        break;
                    }
                    if (ln.equals("tref")) {
                        final String uriStr = XLinkSupport.getXLinkHref((Element)n);
                        final Element ref = ctx.getReferencedElement((Element)n, uriStr);
                        s = TextUtilities.getElementContent(ref);
                        s = this.normalizeString(s, preserve, prevEndsWithSpace);
                        if (s.length() != 0) {
                            final int trefStart = asb.length();
                            final HashMap m = (initialAttributes == null) ? new HashMap() : new HashMap(initialAttributes);
                            this.getAttributeMap(ctx, nodeElement, null, bidiLevel, m);
                            asb.append(s, m);
                            final int trefEnd = asb.length() - 1;
                            final TextPaintInfo tpi = this.elemTPI.get(nodeElement);
                            tpi.startChar = trefStart;
                            tpi.endChar = trefEnd;
                            initialAttributes = null;
                        }
                        break;
                    }
                    break;
                }
                case 3:
                case 4: {
                    s = n.getNodeValue();
                    s = this.normalizeString(s, preserve, prevEndsWithSpace);
                    if (s.length() != 0) {
                        asb.append(s, map);
                        if (preserve) {
                            this.endLimit = asb.length();
                        }
                        initialAttributes = null;
                        break;
                    }
                    break;
                }
            }
        }
        if (top) {
            boolean strippedSome = false;
            while (this.endLimit < asb.length() && asb.getLastChar() == 32) {
                asb.stripLast();
                strippedSome = true;
            }
            if (strippedSome) {
                for (final Object o2 : this.elemTPI.values()) {
                    final TextPaintInfo tpi2 = (TextPaintInfo)o2;
                    if (tpi2.endChar >= asb.length()) {
                        tpi2.endChar = asb.length() - 1;
                        if (tpi2.startChar <= tpi2.endChar) {
                            continue;
                        }
                        tpi2.startChar = tpi2.endChar;
                    }
                }
            }
        }
        final int elementEndChar = asb.length() - 1;
        final TextPaintInfo tpi3 = this.elemTPI.get(element);
        tpi3.startChar = elementStartChar;
        tpi3.endChar = elementEndChar;
    }
    
    @Override
    protected Map getAttributeMap(final BridgeContext ctx, final Element element, final TextPath textPath, final Integer bidiLevel, final Map result) {
        final Map initialMap = super.getAttributeMap(ctx, element, textPath, bidiLevel, result);
        final String s = element.getAttribute("preformatted");
        if (s.length() != 0 && s.equals("true")) {
            result.put(BatikFlowTextElementBridge.PREFORMATTED, Boolean.TRUE);
        }
        return initialMap;
    }
    
    protected void checkMap(final Map attrs) {
        if (attrs.containsKey(BatikFlowTextElementBridge.TEXTPATH)) {
            return;
        }
        if (attrs.containsKey(BatikFlowTextElementBridge.ANCHOR_TYPE)) {
            return;
        }
        if (attrs.containsKey(BatikFlowTextElementBridge.LETTER_SPACING)) {
            return;
        }
        if (attrs.containsKey(BatikFlowTextElementBridge.WORD_SPACING)) {
            return;
        }
        if (attrs.containsKey(BatikFlowTextElementBridge.KERNING)) {
            return;
        }
    }
    
    public MarginInfo makeMarginInfo(final Element e) {
        float top = 0.0f;
        float right = 0.0f;
        float bottom = 0.0f;
        float left = 0.0f;
        String s = e.getAttribute("margin");
        try {
            if (s.length() != 0) {
                final float f = Float.parseFloat(s);
                right = (top = (bottom = (left = f)));
            }
        }
        catch (final NumberFormatException ex) {}
        s = e.getAttribute("top-margin");
        try {
            if (s.length() != 0) {
                final float f = top = Float.parseFloat(s);
            }
        }
        catch (final NumberFormatException ex2) {}
        s = e.getAttribute("right-margin");
        try {
            if (s.length() != 0) {
                final float f = right = Float.parseFloat(s);
            }
        }
        catch (final NumberFormatException ex3) {}
        s = e.getAttribute("bottom-margin");
        try {
            if (s.length() != 0) {
                final float f = bottom = Float.parseFloat(s);
            }
        }
        catch (final NumberFormatException ex4) {}
        s = e.getAttribute("left-margin");
        try {
            if (s.length() != 0) {
                final float f = left = Float.parseFloat(s);
            }
        }
        catch (final NumberFormatException ex5) {}
        float indent = 0.0f;
        s = e.getAttribute("indent");
        try {
            if (s.length() != 0) {
                final float f2 = indent = Float.parseFloat(s);
            }
        }
        catch (final NumberFormatException ex6) {}
        int justification = 0;
        s = e.getAttribute("justification");
        try {
            if (s.length() != 0) {
                if ("start".equals(s)) {
                    justification = 0;
                }
                else if ("middle".equals(s)) {
                    justification = 1;
                }
                else if ("end".equals(s)) {
                    justification = 2;
                }
                else if ("full".equals(s)) {
                    justification = 3;
                }
            }
        }
        catch (final NumberFormatException ex7) {}
        final String ln = e.getLocalName();
        final boolean rgnBr = ln.equals("flowRegionBreak");
        return new MarginInfo(top, right, bottom, left, indent, justification, rgnBr);
    }
    
    static {
        FLOW_PARAGRAPH = GVTAttributedCharacterIterator.TextAttribute.FLOW_PARAGRAPH;
        FLOW_EMPTY_PARAGRAPH = GVTAttributedCharacterIterator.TextAttribute.FLOW_EMPTY_PARAGRAPH;
        FLOW_LINE_BREAK = GVTAttributedCharacterIterator.TextAttribute.FLOW_LINE_BREAK;
        FLOW_REGIONS = GVTAttributedCharacterIterator.TextAttribute.FLOW_REGIONS;
        PREFORMATTED = GVTAttributedCharacterIterator.TextAttribute.PREFORMATTED;
        TEXTPATH = GVTAttributedCharacterIterator.TextAttribute.TEXTPATH;
        ANCHOR_TYPE = GVTAttributedCharacterIterator.TextAttribute.ANCHOR_TYPE;
        LETTER_SPACING = GVTAttributedCharacterIterator.TextAttribute.LETTER_SPACING;
        WORD_SPACING = GVTAttributedCharacterIterator.TextAttribute.WORD_SPACING;
        KERNING = GVTAttributedCharacterIterator.TextAttribute.KERNING;
    }
    
    public static class LineBreakInfo
    {
        int breakIdx;
        float lineAdvAdj;
        boolean relative;
        
        public LineBreakInfo(final int breakIdx, final float lineAdvAdj, final boolean relative) {
            this.breakIdx = breakIdx;
            this.lineAdvAdj = lineAdvAdj;
            this.relative = relative;
        }
        
        public int getBreakIdx() {
            return this.breakIdx;
        }
        
        public boolean isRelative() {
            return this.relative;
        }
        
        public float getLineAdvAdj() {
            return this.lineAdvAdj;
        }
    }
    
    protected class BatikFlowContentBridge extends AbstractTextChildTextContent
    {
        public BatikFlowContentBridge(final BridgeContext ctx, final SVGTextElementBridge parent, final Element e) {
            super(ctx, parent, e);
        }
    }
}
