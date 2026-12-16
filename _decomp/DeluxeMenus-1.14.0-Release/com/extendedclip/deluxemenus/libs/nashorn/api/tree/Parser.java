// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import java.io.Reader;
import java.net.URL;
import java.nio.file.Path;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.NashornException;
import java.io.IOException;
import java.io.File;

public interface Parser
{
    CompilationUnitTree parse(final File file, final DiagnosticListener listener) throws IOException, NashornException;
    
    CompilationUnitTree parse(final Path path, final DiagnosticListener listener) throws IOException, NashornException;
    
    CompilationUnitTree parse(final URL url, final DiagnosticListener listener) throws IOException, NashornException;
    
    CompilationUnitTree parse(final String name, final Reader reader, final DiagnosticListener listener) throws IOException, NashornException;
    
    CompilationUnitTree parse(final String name, final String code, final DiagnosticListener listener) throws NashornException;
    
    CompilationUnitTree parse(final ScriptObjectMirror scriptObj, final DiagnosticListener listener) throws NashornException;
    
    default Parser create(final String... options) throws IllegalArgumentException {
        options.getClass();
        final int length = options.length;
        int i = 0;
        while (i < length) {
            final String s;
            final String opt = s = options[i];
            switch (s) {
                case "--const-as-var":
                case "-dump-on-error":
                case "-doe":
                case "--empty-statements":
                case "--no-syntax-extensions":
                case "-nse":
                case "-scripting":
                case "-strict":
                case "--language=es6":
                case "--es6-module": {
                    ++i;
                    continue;
                }
                default: {
                    throw new IllegalArgumentException(opt);
                }
            }
        }
        return new ParserImpl(options);
    }
}
