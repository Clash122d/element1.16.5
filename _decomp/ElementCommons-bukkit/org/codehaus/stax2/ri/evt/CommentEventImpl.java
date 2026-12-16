// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import javax.xml.stream.events.Comment;

public class CommentEventImpl extends BaseEventImpl implements Comment
{
    final String mContent;
    
    public CommentEventImpl(final Location loc, final String content) {
        super(loc);
        this.mContent = content;
    }
    
    @Override
    public String getText() {
        return this.mContent;
    }
    
    @Override
    public int getEventType() {
        return 5;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write("<!--");
            w.write(this.mContent);
            w.write("-->");
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        w.writeComment(this.mContent);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof Comment)) {
            return false;
        }
        final Comment other = (Comment)o;
        return this.mContent.equals(other.getText());
    }
    
    @Override
    public int hashCode() {
        return this.mContent.hashCode();
    }
}
