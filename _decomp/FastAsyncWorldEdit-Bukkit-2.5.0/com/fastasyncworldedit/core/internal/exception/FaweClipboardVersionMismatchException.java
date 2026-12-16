// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.exception;

import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.configuration.Settings;
import java.io.File;
import com.fastasyncworldedit.core.Fawe;

public class FaweClipboardVersionMismatchException extends FaweException
{
    private final int expected;
    private final int version;
    
    @Deprecated(forRemoval = true, since = "2.3.0")
    public FaweClipboardVersionMismatchException() {
        this(2, -1);
    }
    
    public FaweClipboardVersionMismatchException(final int expected, final int version) {
        super(Caption.of("fawe.error.clipboard.on.disk.version.mismatch", expected, version, Fawe.platform().getDirectory().getName() + File.separator + Settings.settings().PATHS.CLIPBOARD), Type.CLIPBOARD);
        this.expected = expected;
        this.version = version;
    }
    
    public int getClipboardVersion() {
        return this.version;
    }
    
    public int getExpectedVersion() {
        return this.expected;
    }
}
