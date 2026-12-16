// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson.bindings;

import java.util.ArrayList;
import java.io.IOException;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.gson.JsonArray;
import java.util.Iterator;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.sentry.marshaller.gson.GsonMarshaller;
import java.util.Map;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryStackTraceElement;
import java.util.Collections;
import java.util.Collection;
import java.util.regex.Pattern;
import java.util.List;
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
    private static final String IN_APP_PARAMETER = "in_app";
    private static final String VARIABLES_PARAMETER = "vars";
    private static final String PLATFORM_PARAMTER = "platform";
    private static List<Pattern> inAppBlacklistRegexps;
    private Collection<String> inAppFrames;
    private boolean removeCommonFramesWithEnclosing;
    
    public StackTraceInterfaceBinding() {
        this.inAppFrames = (Collection<String>)Collections.emptyList();
        this.removeCommonFramesWithEnclosing = true;
    }
    
    private JsonObject writeFrame(final SentryStackTraceElement stackTraceElement, final boolean commonWithEnclosing) {
        final JsonObject generator = new JsonObject();
        generator.addProperty("filename", stackTraceElement.getFileName());
        generator.addProperty("module", stackTraceElement.getModule());
        final boolean inApp = (!this.removeCommonFramesWithEnclosing || !commonWithEnclosing) && this.isFrameInApp(stackTraceElement);
        generator.addProperty("in_app", inApp);
        generator.addProperty("function", stackTraceElement.getFunction());
        generator.addProperty("lineno", stackTraceElement.getLineno());
        if (stackTraceElement.getColno() != null) {
            generator.addProperty("colno", stackTraceElement.getColno());
        }
        if (stackTraceElement.getPlatform() != null) {
            generator.addProperty("platform", stackTraceElement.getPlatform());
        }
        if (stackTraceElement.getAbsPath() != null) {
            generator.addProperty("abs_path", stackTraceElement.getAbsPath());
        }
        if (stackTraceElement.getLocals() != null && !stackTraceElement.getLocals().isEmpty()) {
            final JsonObject vars = new JsonObject();
            for (final Map.Entry<String, Object> stringObjectEntry : stackTraceElement.getLocals().entrySet()) {
                GsonMarshaller.writeObject(vars, stringObjectEntry.getKey(), stringObjectEntry.getValue());
            }
            generator.add("vars", vars);
        }
        return generator;
    }
    
    private boolean isFrameInApp(final SentryStackTraceElement stackTraceElement) {
        for (final String inAppFrame : this.inAppFrames) {
            final String className = stackTraceElement.getModule();
            if (className.startsWith(inAppFrame) && !this.isBlacklistedFromInApp(className)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isBlacklistedFromInApp(final String className) {
        for (final Pattern inAppBlacklistRegexp : StackTraceInterfaceBinding.inAppBlacklistRegexps) {
            final boolean found = inAppBlacklistRegexp.matcher(className).find();
            if (found) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public JsonElement writeInterface(final StackTraceInterface stackTraceInterface) {
        final JsonObject generator = new JsonObject();
        final JsonArray frames = new JsonArray();
        final SentryStackTraceElement[] sentryStackTrace = stackTraceInterface.getStackTrace();
        int commonWithEnclosing = stackTraceInterface.getFramesCommonWithEnclosing();
        for (int i = sentryStackTrace.length - 1; i >= 0; --i) {
            frames.add(this.writeFrame(sentryStackTrace[i], commonWithEnclosing-- > 0));
        }
        generator.add("frames", frames);
        return generator;
    }
    
    public void setRemoveCommonFramesWithEnclosing(final boolean removeCommonFramesWithEnclosing) {
        this.removeCommonFramesWithEnclosing = removeCommonFramesWithEnclosing;
    }
    
    public void setInAppFrames(final Collection<String> inAppFrames) {
        this.inAppFrames = inAppFrames;
    }
    
    static {
        (StackTraceInterfaceBinding.inAppBlacklistRegexps = new ArrayList<Pattern>()).add(Pattern.compile("\\$\\$FastClass[a-zA-Z]*CGLIB\\$\\$"));
        StackTraceInterfaceBinding.inAppBlacklistRegexps.add(Pattern.compile("\\$\\$Enhancer[a-zA-Z]*CGLIB\\$\\$"));
    }
}
