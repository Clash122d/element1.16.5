// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

import me.lucko.helper.external.hocon.ConfigException;

final class ConfigNodeComment extends ConfigNodeSingleToken
{
    ConfigNodeComment(final Token comment) {
        super(comment);
        if (!Tokens.isComment(super.token)) {
            throw new ConfigException.BugOrBroken("Tried to create a ConfigNodeComment from a non-comment token");
        }
    }
    
    protected String commentText() {
        return Tokens.getCommentText(super.token);
    }
}
