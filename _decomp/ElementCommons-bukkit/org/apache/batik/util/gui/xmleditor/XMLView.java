// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.xmleditor;

import javax.swing.text.BadLocationException;
import javax.swing.text.Segment;
import javax.swing.text.TabExpander;
import javax.swing.text.Utilities;
import java.awt.Graphics;
import javax.swing.text.Element;
import javax.swing.text.PlainView;

public class XMLView extends PlainView
{
    protected XMLContext context;
    protected XMLScanner lexer;
    protected int tabSize;
    
    public XMLView(final XMLContext context, final Element elem) {
        super(elem);
        this.context = null;
        this.lexer = new XMLScanner();
        this.tabSize = 4;
        this.context = context;
    }
    
    public int getTabSize() {
        return this.tabSize;
    }
    
    @Override
    protected int drawUnselectedText(final Graphics g, int x, final int y, final int p0, final int p1) throws BadLocationException {
        final XMLDocument doc = (XMLDocument)this.getDocument();
        final XMLToken token = doc.getScannerStart(p0);
        final String str = doc.getText(token.getStartOffset(), p1 - token.getStartOffset() + 1);
        this.lexer.setString(str);
        this.lexer.reset();
        int pos;
        int lastCtx;
        int ctx;
        for (pos = token.getStartOffset(), ctx = (lastCtx = token.getContext()); pos < p0; pos = this.lexer.scan(ctx) + token.getStartOffset(), lastCtx = ctx, ctx = this.lexer.getScanValue()) {}
        int mark = p0;
        while (pos < p1) {
            if (lastCtx != ctx) {
                g.setColor(this.context.getSyntaxForeground(lastCtx));
                g.setFont(this.context.getSyntaxFont(lastCtx));
                final Segment text = this.getLineBuffer();
                doc.getText(mark, pos - mark, text);
                x = Utilities.drawTabbedText(text, x, y, g, this, mark);
                mark = pos;
            }
            pos = this.lexer.scan(ctx) + token.getStartOffset();
            lastCtx = ctx;
            ctx = this.lexer.getScanValue();
        }
        g.setColor(this.context.getSyntaxForeground(lastCtx));
        g.setFont(this.context.getSyntaxFont(lastCtx));
        final Segment text = this.getLineBuffer();
        doc.getText(mark, p1 - mark, text);
        x = Utilities.drawTabbedText(text, x, y, g, this, mark);
        return x;
    }
}
