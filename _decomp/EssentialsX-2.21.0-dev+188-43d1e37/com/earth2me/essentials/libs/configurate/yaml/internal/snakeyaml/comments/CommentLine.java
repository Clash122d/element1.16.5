// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.comments;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.events.CommentEvent;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.error.Mark;

public class CommentLine
{
    private final Mark startMark;
    private final Mark endMark;
    private final String value;
    private final CommentType commentType;
    
    public CommentLine(final CommentEvent event) {
        this(event.getStartMark(), event.getEndMark(), event.getValue(), event.getCommentType());
    }
    
    public CommentLine(final Mark startMark, final Mark endMark, final String value, final CommentType commentType) {
        this.startMark = startMark;
        this.endMark = endMark;
        this.value = value;
        this.commentType = commentType;
    }
    
    public Mark getEndMark() {
        return this.endMark;
    }
    
    public Mark getStartMark() {
        return this.startMark;
    }
    
    public CommentType getCommentType() {
        return this.commentType;
    }
    
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "<" + this.getClass().getName() + " (type=" + this.getCommentType() + ", value=" + this.getValue() + ")>";
    }
}
