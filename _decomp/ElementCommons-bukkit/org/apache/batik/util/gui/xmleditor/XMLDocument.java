// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.xmleditor;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.Element;
import javax.swing.text.PlainDocument;

public class XMLDocument extends PlainDocument
{
    protected XMLScanner lexer;
    protected XMLContext context;
    protected XMLToken cacheToken;
    
    public XMLDocument() {
        this(new XMLContext());
    }
    
    public XMLDocument(final XMLContext context) {
        this.cacheToken = null;
        this.context = context;
        this.lexer = new XMLScanner();
    }
    
    public XMLToken getScannerStart(final int pos) throws BadLocationException {
        int ctx = 3;
        int offset = 0;
        int tokenOffset = 0;
        if (this.cacheToken != null) {
            if (this.cacheToken.getStartOffset() > pos) {
                this.cacheToken = null;
            }
            else {
                ctx = this.cacheToken.getContext();
                offset = (tokenOffset = this.cacheToken.getStartOffset());
                final Element element = this.getDefaultRootElement();
                final int line1 = element.getElementIndex(pos);
                final int line2 = element.getElementIndex(offset);
                if (line1 - line2 < 50) {
                    return this.cacheToken;
                }
            }
        }
        final String str = this.getText(offset, pos - offset);
        this.lexer.setString(str);
        this.lexer.reset();
        int lastCtx = ctx;
        int lastOffset = offset;
        while (offset < pos) {
            lastOffset = offset;
            lastCtx = ctx;
            offset = this.lexer.scan(ctx) + tokenOffset;
            ctx = this.lexer.getScanValue();
        }
        return this.cacheToken = new XMLToken(lastCtx, lastOffset, offset);
    }
    
    @Override
    public void insertString(final int offset, final String str, final AttributeSet a) throws BadLocationException {
        super.insertString(offset, str, a);
        if (this.cacheToken != null && this.cacheToken.getStartOffset() >= offset) {
            this.cacheToken = null;
        }
    }
    
    @Override
    public void remove(final int offs, final int len) throws BadLocationException {
        super.remove(offs, len);
        if (this.cacheToken != null && this.cacheToken.getStartOffset() >= offs) {
            this.cacheToken = null;
        }
    }
    
    public int find(String str, final int fromIndex, final boolean caseSensitive) throws BadLocationException {
        int offset = -1;
        int startOffset = -1;
        int len = 0;
        int charIndex = 0;
        final Element rootElement = this.getDefaultRootElement();
        final int elementIndex = rootElement.getElementIndex(fromIndex);
        if (elementIndex < 0) {
            return offset;
        }
        charIndex = fromIndex - rootElement.getElement(elementIndex).getStartOffset();
        for (int i = elementIndex; i < rootElement.getElementCount(); ++i) {
            final Element element = rootElement.getElement(i);
            startOffset = element.getStartOffset();
            if (element.getEndOffset() > this.getLength()) {
                len = this.getLength() - startOffset;
            }
            else {
                len = element.getEndOffset() - startOffset;
            }
            String text = this.getText(startOffset, len);
            if (!caseSensitive) {
                text = text.toLowerCase();
                str = str.toLowerCase();
            }
            charIndex = text.indexOf(str, charIndex);
            if (charIndex != -1) {
                offset = startOffset + charIndex;
                break;
            }
            charIndex = 0;
        }
        return offset;
    }
}
