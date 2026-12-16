// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core;

import java.util.stream.Stream;
import java.util.function.Function;

final class StackHelper
{
    private StackHelper() {
    }
    
    static String getCallerClassName() {
        return StackWalker.getInstance().walk(frames -> frames.map(StackWalker.StackFrame::getClassName).skip(2L).findFirst().get());
    }
}
