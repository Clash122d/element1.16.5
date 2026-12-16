// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import java.io.IOException;
import java.util.Iterator;
import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.util.ArrayList;
import java.util.List;

public class EventRecorder implements DSCHandler
{
    private List events;
    
    public EventRecorder() {
        this.events = new ArrayList();
    }
    
    public void replay(final DSCHandler handler) throws IOException {
        for (final Object obj : this.events) {
            if (obj instanceof PSLine) {
                handler.line(((PSLine)obj).getLine());
            }
            else if (obj instanceof PSComment) {
                handler.comment(((PSComment)obj).getComment());
            }
            else {
                if (!(obj instanceof DSCComment)) {
                    throw new IllegalStateException("Unsupported class type");
                }
                handler.handleDSCComment((DSCComment)obj);
            }
        }
    }
    
    @Override
    public void comment(final String comment) throws IOException {
        this.events.add(new PSComment(comment));
    }
    
    @Override
    public void handleDSCComment(final DSCComment comment) throws IOException {
        this.events.add(comment);
    }
    
    @Override
    public void line(final String line) throws IOException {
        this.events.add(new PSLine(line));
    }
    
    @Override
    public void startDocument(final String header) throws IOException {
        throw new UnsupportedOperationException(this.getClass().getName() + " is only used to handle parts of a document");
    }
    
    @Override
    public void endDocument() throws IOException {
        throw new UnsupportedOperationException(this.getClass().getName() + " is only used to handle parts of a document");
    }
    
    private static class PSComment
    {
        private String comment;
        
        public PSComment(final String comment) {
            this.comment = comment;
        }
        
        public String getComment() {
            return this.comment;
        }
    }
    
    private static class PSLine
    {
        private String line;
        
        public PSLine(final String line) {
            this.line = line;
        }
        
        public String getLine() {
            return this.line;
        }
    }
}
