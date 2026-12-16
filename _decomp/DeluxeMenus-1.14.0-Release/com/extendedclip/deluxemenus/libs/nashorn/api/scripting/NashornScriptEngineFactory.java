// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.scripting;

import java.util.function.Supplier;
import java.security.Permission;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import javax.script.ScriptEngine;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.JSONParser;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Version;
import java.util.List;
import javax.script.ScriptEngineFactory;

public final class NashornScriptEngineFactory implements ScriptEngineFactory
{
    private static final String[] DEFAULT_OPTIONS;
    private static final List<String> names;
    private static final List<String> mimeTypes;
    private static final List<String> extensions;
    
    @Override
    public String getEngineName() {
        return "OpenJDK Nashorn";
    }
    
    @Override
    public String getEngineVersion() {
        return Version.version();
    }
    
    @Override
    public List<String> getExtensions() {
        return NashornScriptEngineFactory.extensions;
    }
    
    @Override
    public String getLanguageName() {
        return "ECMAScript";
    }
    
    @Override
    public String getLanguageVersion() {
        return "ECMA - 262 Edition 5.1";
    }
    
    @Override
    public String getMethodCallSyntax(final String obj, final String method, final String... args) {
        final StringBuilder sb = new StringBuilder().append(Objects.requireNonNull(obj)).append('.').append(Objects.requireNonNull(method)).append('(');
        final int len = args.length;
        if (len > 0) {
            sb.append(Objects.requireNonNull(args[0]));
        }
        for (int i = 1; i < len; ++i) {
            sb.append(',').append(Objects.requireNonNull(args[i]));
        }
        sb.append(')');
        return sb.toString();
    }
    
    @Override
    public List<String> getMimeTypes() {
        return NashornScriptEngineFactory.mimeTypes;
    }
    
    @Override
    public List<String> getNames() {
        return NashornScriptEngineFactory.names;
    }
    
    @Override
    public String getOutputStatement(final String toDisplay) {
        return "print(" + JSONParser.quote(toDisplay);
    }
    
    @Override
    public Object getParameter(final String key) {
        switch (key) {
            case "javax.script.name": {
                return "javascript";
            }
            case "javax.script.engine": {
                return this.getEngineName();
            }
            case "javax.script.engine_version": {
                return this.getEngineVersion();
            }
            case "javax.script.language": {
                return this.getLanguageName();
            }
            case "javax.script.language_version": {
                return this.getLanguageVersion();
            }
            case "THREADING": {
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public String getProgram(final String... statements) {
        Objects.requireNonNull(statements);
        final StringBuilder sb = new StringBuilder();
        for (final String statement : statements) {
            sb.append(Objects.requireNonNull(statement)).append(';');
        }
        return sb.toString();
    }
    
    @Override
    public ScriptEngine getScriptEngine() {
        try {
            return new NashornScriptEngine(this, NashornScriptEngineFactory.DEFAULT_OPTIONS, getAppClassLoader(), null);
        }
        catch (final RuntimeException e) {
            if (Context.DEBUG) {
                e.printStackTrace();
            }
            throw e;
        }
    }
    
    public ScriptEngine getScriptEngine(final ClassLoader appLoader) {
        return this.newEngine(NashornScriptEngineFactory.DEFAULT_OPTIONS, appLoader, null);
    }
    
    public ScriptEngine getScriptEngine(final ClassFilter classFilter) {
        return this.newEngine(NashornScriptEngineFactory.DEFAULT_OPTIONS, getAppClassLoader(), Objects.requireNonNull(classFilter));
    }
    
    public ScriptEngine getScriptEngine(final String... args) {
        return this.newEngine(Objects.requireNonNull(args), getAppClassLoader(), null);
    }
    
    public ScriptEngine getScriptEngine(final String[] args, final ClassLoader appLoader) {
        return this.newEngine(Objects.requireNonNull(args), appLoader, null);
    }
    
    public ScriptEngine getScriptEngine(final String[] args, final ClassLoader appLoader, final ClassFilter classFilter) {
        return this.newEngine(Objects.requireNonNull(args), appLoader, Objects.requireNonNull(classFilter));
    }
    
    private ScriptEngine newEngine(final String[] args, final ClassLoader appLoader, final ClassFilter classFilter) {
        checkConfigPermission();
        try {
            return new NashornScriptEngine(this, args, appLoader, classFilter);
        }
        catch (final RuntimeException e) {
            if (Context.DEBUG) {
                e.printStackTrace();
            }
            throw e;
        }
    }
    
    private static void checkConfigPermission() {
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("nashorn.setConfig"));
        }
    }
    
    private static ClassLoader getAppClassLoader() {
        final ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        final Class<NashornScriptEngineFactory> obj = NashornScriptEngineFactory.class;
        Objects.requireNonNull(obj);
        return Objects.requireNonNullElseGet(contextClassLoader, obj::getClassLoader);
    }
    
    static {
        DEFAULT_OPTIONS = new String[] { "-doe" };
        names = List.of("nashorn", "Nashorn", "js", "JS", "JavaScript", "javascript", "ECMAScript", "ecmascript");
        mimeTypes = List.of("application/javascript", "application/ecmascript", "text/javascript", "text/ecmascript");
        extensions = List.of("js");
    }
}
