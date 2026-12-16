// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

import com.google.common.base.Preconditions;

public class TargetMatcherParseException extends Exception
{
    public TargetMatcherParseException(final String message) {
        super((String)Preconditions.checkNotNull((Object)message));
    }
}
