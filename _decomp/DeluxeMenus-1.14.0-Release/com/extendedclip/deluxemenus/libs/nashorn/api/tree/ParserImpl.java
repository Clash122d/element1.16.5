// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ParserException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ErrorManager;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import java.io.Reader;
import java.net.URL;
import java.nio.file.Path;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.NashornException;
import java.io.IOException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintWriter;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.options.Options;
import java.util.Arrays;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptEnvironment;

final class ParserImpl implements Parser
{
    private final ScriptEnvironment env;
    private final boolean moduleMode;
    
    ParserImpl(final String... args) throws IllegalArgumentException {
        Objects.requireNonNull(args);
        boolean seenModuleOption = false;
        for (int idx = 0; idx < args.length; ++idx) {
            final String opt = args[idx];
            if (opt.equals("--es6-module")) {
                seenModuleOption = true;
                args[idx] = "--language=es6";
                break;
            }
        }
        this.moduleMode = seenModuleOption;
        final String[] newArgs = Arrays.copyOf(args, args.length + 1, (Class<? extends String[]>)String[].class);
        newArgs[args.length] = "--parse-only";
        final Options options = new Options("nashorn");
        options.process(newArgs);
        this.env = new ScriptEnvironment(options, new PrintWriter(System.out), new PrintWriter(System.err));
    }
    
    @Override
    public CompilationUnitTree parse(final File file, final DiagnosticListener listener) throws IOException, NashornException {
        if (this.moduleMode) {
            return this.parseModule(file, listener);
        }
        final Source src = Source.sourceFor(Objects.requireNonNull(file).getName(), file);
        return translate(this.makeParser(src, listener).parse());
    }
    
    @Override
    public CompilationUnitTree parse(final Path path, final DiagnosticListener listener) throws IOException, NashornException {
        if (this.moduleMode) {
            return this.parseModule(path, listener);
        }
        final Source src = Source.sourceFor(Objects.requireNonNull(path).toString(), path);
        return translate(this.makeParser(src, listener).parse());
    }
    
    @Override
    public CompilationUnitTree parse(final URL url, final DiagnosticListener listener) throws IOException, NashornException {
        if (this.moduleMode) {
            return this.parseModule(url, listener);
        }
        final Source src = Source.sourceFor(url.toString(), url);
        return translate(this.makeParser(src, listener).parse());
    }
    
    @Override
    public CompilationUnitTree parse(final String name, final Reader reader, final DiagnosticListener listener) throws IOException, NashornException {
        if (this.moduleMode) {
            return this.parseModule(name, reader, listener);
        }
        final Source src = Source.sourceFor(Objects.requireNonNull(name), Objects.requireNonNull(reader));
        return translate(this.makeParser(src, listener).parse());
    }
    
    @Override
    public CompilationUnitTree parse(final String name, final String code, final DiagnosticListener listener) throws NashornException {
        if (this.moduleMode) {
            return this.parseModule(name, code, listener);
        }
        final Source src = Source.sourceFor(name, code);
        return translate(this.makeParser(src, listener).parse());
    }
    
    @Override
    public CompilationUnitTree parse(final ScriptObjectMirror scriptObj, final DiagnosticListener listener) throws NashornException {
        if (this.moduleMode) {
            return this.parseModule(scriptObj, listener);
        }
        final Map<?, ?> map = Objects.requireNonNull(scriptObj);
        if (map.containsKey("script") && map.containsKey("name")) {
            final String script = JSType.toString(map.get("script"));
            final String name = JSType.toString(map.get("name"));
            final Source src = Source.sourceFor(name, script);
            return translate(this.makeParser(src, listener).parse());
        }
        throw new IllegalArgumentException("can't find 'script' and 'name' properties");
    }
    
    private CompilationUnitTree parseModule(final File file, final DiagnosticListener listener) throws IOException, NashornException {
        final Source src = Source.sourceFor(Objects.requireNonNull(file).getName(), file);
        return this.makeModule(src, listener);
    }
    
    private CompilationUnitTree parseModule(final Path path, final DiagnosticListener listener) throws IOException, NashornException {
        final Source src = Source.sourceFor(Objects.requireNonNull(path).toString(), path);
        return this.makeModule(src, listener);
    }
    
    private CompilationUnitTree parseModule(final URL url, final DiagnosticListener listener) throws IOException, NashornException {
        final Source src = Source.sourceFor(url.toString(), url);
        return this.makeModule(src, listener);
    }
    
    private CompilationUnitTree parseModule(final String name, final Reader reader, final DiagnosticListener listener) throws IOException, NashornException {
        final Source src = Source.sourceFor(Objects.requireNonNull(name), Objects.requireNonNull(reader));
        return this.makeModule(src, listener);
    }
    
    private CompilationUnitTree parseModule(final String name, final String code, final DiagnosticListener listener) throws NashornException {
        final Source src = Source.sourceFor(name, code);
        return this.makeModule(src, listener);
    }
    
    private CompilationUnitTree parseModule(final ScriptObjectMirror scriptObj, final DiagnosticListener listener) throws NashornException {
        final Map<?, ?> map = Objects.requireNonNull(scriptObj);
        if (map.containsKey("script") && map.containsKey("name")) {
            final String script = JSType.toString(map.get("script"));
            final String name = JSType.toString(map.get("name"));
            final Source src = Source.sourceFor(name, script);
            return this.makeModule(src, listener);
        }
        throw new IllegalArgumentException("can't find 'script' and 'name' properties");
    }
    
    private CompilationUnitTree makeModule(final Source src, final DiagnosticListener listener) {
        final FunctionNode modFunc = this.makeParser(src, listener).parseModule(src.getName());
        return new IRTranslator().translate(modFunc);
    }
    
    private com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Parser makeParser(final Source source, final DiagnosticListener listener) {
        final ErrorManager errMgr = (listener != null) ? new ListenerErrorManager(listener) : new Context.ThrowErrorManager();
        return new com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Parser(this.env, source, errMgr);
    }
    
    private static CompilationUnitTree translate(final FunctionNode node) {
        return new IRTranslator().translate(node);
    }
    
    private static class ListenerErrorManager extends ErrorManager
    {
        private final DiagnosticListener listener;
        
        ListenerErrorManager(final DiagnosticListener listener) {
            listener.getClass();
            this.listener = listener;
        }
        
        @Override
        public void error(final String msg) {
            this.error(new ParserException(msg));
        }
        
        @Override
        public void error(final ParserException e) {
            this.listener.report(new DiagnosticImpl(e, Diagnostic.Kind.ERROR));
        }
        
        @Override
        public void warning(final String msg) {
            this.warning(new ParserException(msg));
        }
        
        @Override
        public void warning(final ParserException e) {
            this.listener.report(new DiagnosticImpl(e, Diagnostic.Kind.WARNING));
        }
    }
}
