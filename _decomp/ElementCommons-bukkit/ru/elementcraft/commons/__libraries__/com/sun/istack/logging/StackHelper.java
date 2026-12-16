// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack.logging;

import java.util.stream.Stream;
import java.util.function.Function;

class StackHelper
{
    static String getCallerMethodName() {
        return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).walk(frames -> frames.dropWhile(f -> !Logger.class.equals(f.getDeclaringClass())).dropWhile(f -> Logger.class.equals(f.getDeclaringClass())).findFirst().map((Function<? super Object, ? extends String>)StackWalker.StackFrame::getMethodName).orElse("UNKNOWN METHOD"));
    }
}
