// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.future;

import java.io.IOException;
import java.nio.channels.ClosedChannelException;

public class StackTraceInspector
{
    private static boolean exceptionInMethod(final Throwable t, final String className, final String methodName) {
        try {
            for (final StackTraceElement element : t.getStackTrace()) {
                if (element.getClassName().equals(className) && element.getMethodName().equals(methodName)) {
                    return true;
                }
            }
        }
        catch (final Throwable t2) {}
        return false;
    }
    
    private static boolean recoverOnConnectCloseException(final Throwable t) {
        return exceptionInMethod(t, "sun.nio.ch.SocketChannelImpl", "checkConnect") || (t.getCause() != null && recoverOnConnectCloseException(t.getCause()));
    }
    
    public static boolean recoverOnNettyDisconnectException(final Throwable t) {
        return t instanceof ClosedChannelException || exceptionInMethod(t, "io.netty.handler.ssl.SslHandler", "disconnect") || (t.getCause() != null && recoverOnConnectCloseException(t.getCause()));
    }
    
    public static boolean recoverOnReadOrWriteException(final Throwable t) {
        if (t instanceof IOException && "Connection reset by peer".equalsIgnoreCase(t.getMessage())) {
            return true;
        }
        try {
            for (final StackTraceElement element : t.getStackTrace()) {
                final String className = element.getClassName();
                final String methodName = element.getMethodName();
                if (className.equals("sun.nio.ch.SocketDispatcher") && (methodName.equals("read") || methodName.equals("write"))) {
                    return true;
                }
            }
        }
        catch (final Throwable t2) {}
        return t.getCause() != null && recoverOnReadOrWriteException(t.getCause());
    }
}
