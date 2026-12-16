// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryStackTraceElement;
import com.fasterxml.jackson.core.JsonGenerator;
import java.util.Collections;
import java.util.Collection;
import java.util.regex.Pattern;
import de.Keyle.MyPet.util.sentry.event.interfaces.StackTraceInterface;

public class StackTraceInterfaceBinding implements InterfaceBinding<StackTraceInterface>
{
    private static final String FRAMES_PARAMETER = "frames";
    private static final String FILENAME_PARAMETER = "filename";
    private static final String FUNCTION_PARAMETER = "function";
    private static final String MODULE_PARAMETER = "module";
    private static final String LINE_NO_PARAMETER = "lineno";
    private static final String COL_NO_PARAMETER = "colno";
    private static final String ABSOLUTE_PATH_PARAMETER = "abs_path";
    private static final String CONTEXT_LINE_PARAMETER = "context_line";
    private static final String PRE_CONTEXT_PARAMETER = "pre_context";
    private static final String POST_CONTEXT_PARAMETER = "post_context";
    private static final String IN_APP_PARAMETER = "in_app";
    private static final String VARIABLES_PARAMETER = "vars";
    private static final String PLATFORM_PARAMTER = "platform";
    private static final Pattern IN_APP_BLACKLIST;
    private Collection<String> inAppFrames;
    private boolean removeCommonFramesWithEnclosing;
    
    public StackTraceInterfaceBinding() {
        this.inAppFrames = (Collection<String>)Collections.emptyList();
        this.removeCommonFramesWithEnclosing = true;
    }
    
    private void writeFrame(final JsonGenerator generator, final SentryStackTraceElement stackTraceElement, final boolean commonWithEnclosing) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("filename", stackTraceElement.getFileName());
        generator.writeStringField("module", stackTraceElement.getModule());
        final boolean inApp = (!this.removeCommonFramesWithEnclosing || !commonWithEnclosing) && this.isFrameInApp(stackTraceElement);
        generator.writeBooleanField("in_app", inApp);
        generator.writeStringField("function", stackTraceElement.getFunction());
        generator.writeNumberField("lineno", stackTraceElement.getLineno());
        if (stackTraceElement.getColno() != null) {
            generator.writeNumberField("colno", (int)stackTraceElement.getColno());
        }
        if (stackTraceElement.getPlatform() != null) {
            generator.writeStringField("platform", stackTraceElement.getPlatform());
        }
        if (stackTraceElement.getAbsPath() != null) {
            generator.writeStringField("abs_path", stackTraceElement.getAbsPath());
        }
        if (stackTraceElement.getLocals() != null && !stackTraceElement.getLocals().isEmpty()) {
            generator.writeObjectFieldStart("vars");
            for (final Map.Entry<String, Object> varEntry : stackTraceElement.getLocals().entrySet()) {
                generator.writeFieldName((String)varEntry.getKey());
                generator.writeObject(varEntry.getValue());
            }
            generator.writeEndObject();
        }
        generator.writeEndObject();
    }
    
    private boolean isFrameInApp(final SentryStackTraceElement stackTraceElement) {
        final String className = stackTraceElement.getModule();
        if (this.classIsBlacklisted(className)) {
            return false;
        }
        for (final String inAppFrame : this.inAppFrames) {
            if (className.startsWith(inAppFrame)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean classIsBlacklisted(final String className) {
        return (className.contains("$$EnhancerBy") || className.contains("$$FastClassBy") || className.contains("$Hibernate")) && StackTraceInterfaceBinding.IN_APP_BLACKLIST.matcher(className).find();
    }
    
    @Override
    public void writeInterface(final JsonGenerator generator, final StackTraceInterface stackTraceInterface) throws IOException {
        generator.writeStartObject();
        generator.writeArrayFieldStart("frames");
        final SentryStackTraceElement[] sentryStackTrace = stackTraceInterface.getStackTrace();
        int commonWithEnclosing = stackTraceInterface.getFramesCommonWithEnclosing();
        for (int i = sentryStackTrace.length - 1; i >= 0; --i) {
            this.writeFrame(generator, sentryStackTrace[i], commonWithEnclosing-- > 0);
        }
        generator.writeEndArray();
        generator.writeEndObject();
    }
    
    public void setRemoveCommonFramesWithEnclosing(final boolean removeCommonFramesWithEnclosing) {
        this.removeCommonFramesWithEnclosing = removeCommonFramesWithEnclosing;
    }
    
    public void setInAppFrames(final Collection<String> inAppFrames) {
        this.inAppFrames = inAppFrames;
    }
    
    static {
        IN_APP_BLACKLIST = Pattern.compile("\\$+(?:(?:EnhancerBy[a-zA-Z]*)|(?:FastClassBy[a-zA-Z]*)|(?:HibernateProxy))\\$+");
    }
}
