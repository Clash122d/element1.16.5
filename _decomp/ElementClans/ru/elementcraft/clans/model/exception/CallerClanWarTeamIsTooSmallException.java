// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.exception;

import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010	¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/clans/model/exception/CallerClanWarTeamIsTooSmallException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "currentSize", "", "minSize", "<init>", "(II)V", "getCurrentSize", "()I", "getMinSize", "element-clans" })
public final class CallerClanWarTeamIsTooSmallException extends Exception
{
    private final int currentSize;
    private final int minSize;
    
    public CallerClanWarTeamIsTooSmallException(final int currentSize, final int minSize) {
        this.currentSize = currentSize;
        this.minSize = minSize;
    }
    
    public final int getCurrentSize() {
        return this.currentSize;
    }
    
    public final int getMinSize() {
        return this.minSize;
    }
}
