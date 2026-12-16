// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.io.OutputStream;

public class DefaultDSCHandler implements DSCHandler
{
    protected OutputStream out;
    protected PSGenerator gen;
    
    public DefaultDSCHandler(final OutputStream out) {
        this.out = out;
        this.gen = new PSGenerator(this.out);
    }
    
    @Override
    public void startDocument(final String header) throws IOException {
        this.gen.writeln(header);
    }
    
    @Override
    public void endDocument() throws IOException {
        this.gen.writeDSCComment("EOF");
    }
    
    @Override
    public void handleDSCComment(final DSCComment comment) throws IOException {
        comment.generate(this.gen);
    }
    
    @Override
    public void line(final String line) throws IOException {
        this.gen.writeln(line);
    }
    
    @Override
    public void comment(final String comment) throws IOException {
        this.gen.commentln("%" + comment);
    }
}
