// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import javax.xml.stream.events.Characters;

public class CharactersEventImpl extends BaseEventImpl implements Characters
{
    final String mContent;
    final boolean mIsCData;
    final boolean mIgnorableWS;
    boolean mWhitespaceChecked;
    boolean mIsWhitespace;
    
    public CharactersEventImpl(final Location loc, final String content, final boolean cdata) {
        super(loc);
        this.mWhitespaceChecked = false;
        this.mIsWhitespace = false;
        this.mContent = content;
        this.mIsCData = cdata;
        this.mIgnorableWS = false;
    }
    
    private CharactersEventImpl(final Location loc, final String content, final boolean cdata, final boolean allWS, final boolean ignorableWS) {
        super(loc);
        this.mWhitespaceChecked = false;
        this.mIsWhitespace = false;
        this.mContent = content;
        this.mIsCData = cdata;
        this.mIsWhitespace = allWS;
        if (allWS) {
            this.mWhitespaceChecked = true;
            this.mIgnorableWS = ignorableWS;
        }
        else {
            this.mWhitespaceChecked = false;
            this.mIgnorableWS = false;
        }
    }
    
    public static final CharactersEventImpl createIgnorableWS(final Location loc, final String content) {
        return new CharactersEventImpl(loc, content, false, true, true);
    }
    
    public static final CharactersEventImpl createNonIgnorableWS(final Location loc, final String content) {
        return new CharactersEventImpl(loc, content, false, true, false);
    }
    
    @Override
    public Characters asCharacters() {
        return this;
    }
    
    @Override
    public int getEventType() {
        return this.mIsCData ? 12 : 4;
    }
    
    @Override
    public boolean isCharacters() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            if (this.mIsCData) {
                w.write("<![CDATA[");
                w.write(this.mContent);
                w.write("]]>");
            }
            else {
                writeEscapedXMLText(w, this.mContent);
            }
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        if (this.mIsCData) {
            w.writeCData(this.mContent);
        }
        else {
            w.writeCharacters(this.mContent);
        }
    }
    
    @Override
    public String getData() {
        return this.mContent;
    }
    
    @Override
    public boolean isCData() {
        return this.mIsCData;
    }
    
    @Override
    public boolean isIgnorableWhiteSpace() {
        return this.mIgnorableWS;
    }
    
    @Override
    public boolean isWhiteSpace() {
        if (!this.mWhitespaceChecked) {
            this.mWhitespaceChecked = true;
            String str;
            int i;
            int len;
            for (str = this.mContent, i = 0, len = str.length(); i < len && str.charAt(i) <= ' '; ++i) {}
            this.mIsWhitespace = (i == len);
        }
        return this.mIsWhitespace;
    }
    
    public void setWhitespaceStatus(final boolean status) {
        this.mWhitespaceChecked = true;
        this.mIsWhitespace = status;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof Characters)) {
            return false;
        }
        final Characters other = (Characters)o;
        return this.mContent.equals(other.getData()) && this.isCData() == other.isCData();
    }
    
    @Override
    public int hashCode() {
        return this.mContent.hashCode();
    }
    
    protected static void writeEscapedXMLText(final Writer w, final String text) throws IOException {
        for (int len = text.length(), i = 0; i < len; ++i) {
            final int start = i;
            char c = '\0';
            while (i < len) {
                c = text.charAt(i);
                if (c == '<') {
                    break;
                }
                if (c == '&') {
                    break;
                }
                if (c == '>' && i >= 2 && text.charAt(i - 1) == ']' && text.charAt(i - 2) == ']') {
                    break;
                }
                ++i;
            }
            final int outLen = i - start;
            if (outLen > 0) {
                w.write(text, start, outLen);
            }
            if (i < len) {
                if (c == '<') {
                    w.write("&lt;");
                }
                else if (c == '&') {
                    w.write("&amp;");
                }
                else if (c == '>') {
                    w.write("&gt;");
                }
            }
        }
    }
}
