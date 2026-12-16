// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.io.ObjectInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.OptimisticTypesPersistence;
import java.security.PrivilegedActionException;
import java.security.AccessController;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.options.Options;
import java.io.File;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import java.io.Serializable;
import java.util.Map;
import java.io.IOException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.DebugLogger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Logger;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Loggable;

@Logger(name = "codestore")
public abstract class CodeStore implements Loggable
{
    private DebugLogger log;
    
    protected CodeStore() {
    }
    
    @Override
    public DebugLogger initLogger(final Context context) {
        return this.log = context.getLogger(this.getClass());
    }
    
    @Override
    public DebugLogger getLogger() {
        return this.log;
    }
    
    public static CodeStore newCodeStore(final Context context) {
        try {
            final CodeStore store = new DirectoryCodeStore(context);
            store.initLogger(context);
            return store;
        }
        catch (final IOException e) {
            context.getLogger(CodeStore.class).warning("failed to create cache directory ", e);
            return null;
        }
    }
    
    public StoredScript store(final String functionKey, final Source source, final String mainClassName, final Map<String, byte[]> classBytes, final Map<Integer, FunctionInitializer> initializers, final Object[] constants, final int compilationId) {
        return this.store(functionKey, source, this.storedScriptFor(source, mainClassName, classBytes, initializers, constants, compilationId));
    }
    
    public abstract StoredScript store(final String functionKey, final Source source, final StoredScript script);
    
    public abstract StoredScript load(final Source source, final String functionKey);
    
    public StoredScript storedScriptFor(final Source source, final String mainClassName, final Map<String, byte[]> classBytes, final Map<Integer, FunctionInitializer> initializers, final Object[] constants, final int compilationId) {
        for (final Object constant : constants) {
            if (!(constant instanceof Serializable)) {
                this.getLogger().warning("cannot store ", source, " non serializable constant ", constant);
                return null;
            }
        }
        return new StoredScript(compilationId, mainClassName, classBytes, initializers, constants);
    }
    
    public static String getCacheKey(final Object functionId, final Type[] paramTypes) {
        final StringBuilder b = new StringBuilder().append(functionId);
        if (paramTypes != null && paramTypes.length > 0) {
            b.append('-');
            for (final Type t : paramTypes) {
                b.append(Type.getShortSignatureDescriptor(t));
            }
        }
        return b.toString();
    }
    
    public static class DirectoryCodeStore extends CodeStore
    {
        private static final int DEFAULT_MIN_SIZE = 1000;
        private final File dir;
        private final boolean readOnly;
        private final int minSize;
        
        public DirectoryCodeStore(final Context context) throws IOException {
            this(context, Options.getStringProperty("nashorn.persistent.code.cache", "nashorn_code_cache"), false, 1000);
        }
        
        public DirectoryCodeStore(final Context context, final String path, final boolean readOnly, final int minSize) throws IOException {
            this.dir = checkDirectory(path, context.getEnv(), readOnly);
            this.readOnly = readOnly;
            this.minSize = minSize;
        }
        
        private static File checkDirectory(final String path, final ScriptEnvironment env, final boolean readOnly) throws IOException {
            try {
                return AccessController.doPrivileged(() -> {
                    final File dir = new File(path, getVersionDir(env)).getAbsoluteFile();
                    if (readOnly) {
                        if (!dir.exists() || !dir.isDirectory()) {
                            throw new IOException("Not a directory: " + dir.getPath());
                        }
                        else if (!dir.canRead()) {
                            throw new IOException("Directory not readable: " + dir.getPath());
                        }
                    }
                    else if (!dir.exists() && !dir.mkdirs()) {
                        throw new IOException("Could not create directory: " + dir.getPath());
                    }
                    else if (!dir.isDirectory()) {
                        throw new IOException("Not a directory: " + dir.getPath());
                    }
                    else if (!dir.canRead() || !dir.canWrite()) {
                        throw new IOException("Directory not readable or writable: " + dir.getPath());
                    }
                    return dir;
                });
            }
            catch (final PrivilegedActionException e) {
                throw (IOException)e.getException();
            }
        }
        
        private static String getVersionDir(final ScriptEnvironment env) throws IOException {
            try {
                final String versionDir = OptimisticTypesPersistence.getVersionDirName();
                return env._optimistic_types ? (versionDir + "_opt") : versionDir;
            }
            catch (final Exception e) {
                throw new IOException(e);
            }
        }
        
        @Override
        public StoredScript load(final Source source, final String functionKey) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* source */
            //     2: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.belowThreshold:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;)Z
            //     5: ifeq            10
            //     8: aconst_null    
            //     9: areturn        
            //    10: aload_0         /* this */
            //    11: aload_1         /* source */
            //    12: aload_2         /* functionKey */
            //    13: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.getCacheFile:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;Ljava/lang/String;)Ljava/io/File;
            //    16: astore_3        /* file */
            //    17: aload_0         /* this */
            //    18: aload_3         /* file */
            //    19: aload_1         /* source */
            //    20: aload_2         /* functionKey */
            //    21: invokedynamic   BootstrapMethod #2, run:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore;Ljava/io/File;Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;Ljava/lang/String;)Ljava/security/PrivilegedExceptionAction;
            //    26: invokestatic    java/security/AccessController.doPrivileged:(Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;
            //    29: checkcast       Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/StoredScript;
            //    32: areturn        
            //    33: astore          e
            //    35: aload_0         /* this */
            //    36: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.getLogger:()Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/logging/DebugLogger;
            //    39: bipush          6
            //    41: anewarray       Ljava/lang/Object;
            //    44: dup            
            //    45: iconst_0       
            //    46: ldc             "failed to load "
            //    48: aastore        
            //    49: dup            
            //    50: iconst_1       
            //    51: aload_1         /* source */
            //    52: aastore        
            //    53: dup            
            //    54: iconst_2       
            //    55: ldc             "-"
            //    57: aastore        
            //    58: dup            
            //    59: iconst_3       
            //    60: aload_2         /* functionKey */
            //    61: aastore        
            //    62: dup            
            //    63: iconst_4       
            //    64: ldc             ": "
            //    66: aastore        
            //    67: dup            
            //    68: iconst_5       
            //    69: aload           e
            //    71: invokevirtual   java/security/PrivilegedActionException.getException:()Ljava/lang/Exception;
            //    74: aastore        
            //    75: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/logging/DebugLogger.warning:([Ljava/lang/Object;)V
            //    78: aconst_null    
            //    79: areturn        
            //    MethodParameters:
            //  Name         Flags  
            //  -----------  -----
            //  source       FINAL
            //  functionKey  FINAL
            //    StackMapTable: 00 02 0A FF 00 16 00 04 07 00 02 07 00 9E 07 00 7F 07 00 5B 00 01 07 00 40
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                                     
            //  -----  -----  -----  -----  -----------------------------------------
            //  17     32     33     80     Ljava/security/PrivilegedActionException;
            // 
            // The error that occurred was:
            // 
            // java.lang.IllegalStateException: Could not infer any expression.
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public StoredScript store(final String functionKey, final Source source, final StoredScript script) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.readOnly:Z
            //     4: ifne            19
            //     7: aload_3         /* script */
            //     8: ifnull          19
            //    11: aload_0         /* this */
            //    12: aload_2         /* source */
            //    13: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.belowThreshold:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;)Z
            //    16: ifeq            21
            //    19: aconst_null    
            //    20: areturn        
            //    21: aload_0         /* this */
            //    22: aload_2         /* source */
            //    23: aload_1         /* functionKey */
            //    24: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.getCacheFile:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;Ljava/lang/String;)Ljava/io/File;
            //    27: astore          file
            //    29: aload_0         /* this */
            //    30: aload           file
            //    32: aload_3         /* script */
            //    33: aload_2         /* source */
            //    34: aload_1         /* functionKey */
            //    35: invokedynamic   BootstrapMethod #3, run:(Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore;Ljava/io/File;Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/StoredScript;Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/Source;Ljava/lang/String;)Ljava/security/PrivilegedExceptionAction;
            //    40: invokestatic    java/security/AccessController.doPrivileged:(Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;
            //    43: checkcast       Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/StoredScript;
            //    46: areturn        
            //    47: astore          e
            //    49: aload_0         /* this */
            //    50: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/CodeStore$DirectoryCodeStore.getLogger:()Lcom/extendedclip/deluxemenus/libs/nashorn/internal/runtime/logging/DebugLogger;
            //    53: bipush          6
            //    55: anewarray       Ljava/lang/Object;
            //    58: dup            
            //    59: iconst_0       
            //    60: ldc             "failed to store "
            //    62: aastore        
            //    63: dup            
            //    64: iconst_1       
            //    65: aload_3         /* script */
            //    66: aastore        
            //    67: dup            
            //    68: iconst_2       
            //    69: ldc             "-"
            //    71: aastore        
            //    72: dup            
            //    73: iconst_3       
            //    74: aload_1         /* functionKey */
            //    75: aastore        
            //    76: dup            
            //    77: iconst_4       
            //    78: ldc             ": "
            //    80: aastore        
            //    81: dup            
            //    82: iconst_5       
            //    83: aload           e
            //    85: invokevirtual   java/security/PrivilegedActionException.getException:()Ljava/lang/Exception;
            //    88: aastore        
            //    89: invokevirtual   com/extendedclip/deluxemenus/libs/nashorn/internal/runtime/logging/DebugLogger.warning:([Ljava/lang/Object;)V
            //    92: aconst_null    
            //    93: areturn        
            //    MethodParameters:
            //  Name         Flags  
            //  -----------  -----
            //  functionKey  FINAL
            //  source       FINAL
            //  script       FINAL
            //    StackMapTable: 00 03 13 01 FF 00 19 00 05 07 00 02 07 00 7F 07 00 9E 07 00 9C 07 00 5B 00 01 07 00 40
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type                                     
            //  -----  -----  -----  -----  -----------------------------------------
            //  29     46     47     94     Ljava/security/PrivilegedActionException;
            // 
            // The error that occurred was:
            // 
            // java.lang.IllegalStateException: Could not infer any expression.
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:382)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:344)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private File getCacheFile(final Source source, final String functionKey) {
            return new File(this.dir, source.getDigest() + "-" + functionKey);
        }
        
        private boolean belowThreshold(final Source source) {
            if (source.getLength() < this.minSize) {
                this.getLogger().info("below size threshold ", source);
                return true;
            }
            return false;
        }
    }
}
