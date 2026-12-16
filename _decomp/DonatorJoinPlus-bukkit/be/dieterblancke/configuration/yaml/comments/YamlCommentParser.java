// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.yaml.comments;

import java.io.IOException;
import java.io.Reader;

public class YamlCommentParser extends YamlCommentReader
{
    private StringBuilder currentComment;
    
    public YamlCommentParser(final Reader reader) {
        super(reader);
    }
    
    public void parse() throws IOException {
        while (this.nextLine()) {
            if (this.isBlank() || this.isComment()) {
                this.appendLine();
            }
            else {
                this.trackComment();
            }
        }
        this.trackComment();
        this.reader.close();
    }
    
    private void appendLine() {
        if (this.currentComment == null) {
            this.currentComment = new StringBuilder(this.currentLine);
        }
        else {
            this.currentComment.append(this.currentLine);
        }
        this.currentComment.append('\n');
    }
    
    private void trackComment() {
        final KeyTree.Node node = this.track();
        if (this.currentComment != null) {
            node.setComment(this.currentComment.toString());
            this.currentComment = null;
        }
    }
}
