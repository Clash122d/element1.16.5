// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments;

public interface Commentable
{
    void setComment(final String p0, final String p1, final CommentType p2);
    
    default void setComment(final String path, final String comment) {
        this.setComment(path, comment, CommentType.BLOCK);
    }
    
    String getComment(final String p0, final CommentType p1);
    
    default String getComment(final String path) {
        return this.getComment(path, CommentType.BLOCK);
    }
}
