// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.servlet;

import javax.servlet.ServletException;
import javax.servlet.ServletContext;
import java.util.Set;
import javax.servlet.ServletContainerInitializer;

public class SentryServletContainerInitializer implements ServletContainerInitializer
{
    public void onStartup(final Set<Class<?>> c, final ServletContext ctx) throws ServletException {
        ctx.addListener((Class)SentryServletRequestListener.class);
    }
}
