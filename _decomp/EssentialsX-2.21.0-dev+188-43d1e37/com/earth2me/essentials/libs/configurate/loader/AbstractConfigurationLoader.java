// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.loader;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.function.UnaryOperator;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Objects;
import java.io.File;
import java.util.function.Consumer;
import com.earth2me.essentials.libs.kyori.option.value.ValueSource;
import com.earth2me.essentials.libs.kyori.option.OptionState;
import com.earth2me.essentials.libs.kyori.option.Option;
import com.earth2me.essentials.libs.kyori.option.OptionSchema;
import java.util.Iterator;
import java.io.Writer;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import com.google.errorprone.annotations.ForOverride;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.io.FileNotFoundException;
import com.earth2me.essentials.libs.configurate.ConfigurateException;
import com.earth2me.essentials.libs.configurate.reference.ConfigurationReference;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import java.util.List;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import com.earth2me.essentials.libs.configurate.ScopedConfigurationNode;

public abstract class AbstractConfigurationLoader<N extends ScopedConfigurationNode<N>> implements ConfigurationLoader<N>
{
    public static final String CONFIGURATE_LINE_SEPARATOR = "\n";
    public static final Pattern CONFIGURATE_LINE_PATTERN;
    protected static final String SYSTEM_LINE_SEPARATOR;
    protected final Callable<BufferedReader> source;
    protected final Callable<BufferedWriter> sink;
    private final List<CommentHandler> commentHandlers;
    private final HeaderMode headerMode;
    private final ConfigurationOptions defaultOptions;
    
    protected AbstractConfigurationLoader(final Builder<?, ?> builder, final CommentHandler[] commentHandlers) {
        this.source = builder.source();
        this.sink = builder.sink();
        this.headerMode = builder.optionState().value(Builder.HEADER_MODE);
        this.commentHandlers = UnmodifiableCollections.toList(commentHandlers);
        this.defaultOptions = builder.defaultOptions();
    }
    
    public CommentHandler defaultCommentHandler() {
        return this.commentHandlers.get(0);
    }
    
    @Override
    public ConfigurationReference<N> loadToReference() throws ConfigurateException {
        return ConfigurationReference.fixed((ConfigurationLoader<? extends N>)this);
    }
    
    @Override
    public N load(ConfigurationOptions options) throws ParsingException {
        if (this.source == null) {
            throw new ParsingException(-1, -1, "", "No source present to read from!", null);
        }
        try (final BufferedReader reader = this.source.call()) {
            if (this.headerMode == HeaderMode.PRESERVE || this.headerMode == HeaderMode.NONE) {
                final String comment = CommentHandlers.extractComment(reader, this.commentHandlers);
                if (comment != null && comment.length() > 0) {
                    options = options.header(comment);
                }
            }
            final N node = this.createNode(options);
            this.loadInternal(node, reader);
            final ScopedConfigurationNode<N> scopedConfigurationNode = node;
            return (N)scopedConfigurationNode;
        }
        catch (final ParsingException ex) {
            throw ex;
        }
        catch (final FileNotFoundException | NoSuchFileException e) {
            return this.createNode(options);
        }
        catch (final IOException e) {
            throw new ParsingException(-1, -1, options.header(), null, e);
        }
        catch (final Exception e2) {
            throw new ParsingException(-1, -1, options.header(), "Unknown error occurred while loading", e2);
        }
    }
    
    @ForOverride
    protected abstract void loadInternal(final N node, final BufferedReader reader) throws ParsingException;
    
    @Override
    public void save(final ConfigurationNode node) throws ConfigurateException {
        if (this.sink == null) {
            throw new ConfigurateException(node, "No sink present to write to!");
        }
        this.checkCanWrite(node);
        try (final Writer writer = this.sink.call()) {
            this.writeHeaderInternal(writer);
            if (this.headerMode != HeaderMode.NONE) {
                final String header = node.options().header();
                if (header != null && !header.isEmpty()) {
                    final Iterator<String> lines = this.defaultCommentHandler().toComment(AbstractConfigurationLoader.CONFIGURATE_LINE_PATTERN.splitAsStream(header)).iterator();
                    while (lines.hasNext()) {
                        writer.write(lines.next());
                        writer.write(AbstractConfigurationLoader.SYSTEM_LINE_SEPARATOR);
                    }
                    writer.write(AbstractConfigurationLoader.SYSTEM_LINE_SEPARATOR);
                }
            }
            this.saveInternal(node, writer);
        }
        catch (final ConfigurateException ex) {
            throw ex;
        }
        catch (final Exception ex2) {
            throw new ConfigurateException(node, ex2);
        }
    }
    
    @ForOverride
    protected void checkCanWrite(final ConfigurationNode node) throws ConfigurateException {
    }
    
    @ForOverride
    protected void writeHeaderInternal(final Writer writer) throws IOException {
    }
    
    @ForOverride
    protected abstract void saveInternal(final ConfigurationNode node, final Writer writer) throws ConfigurateException;
    
    @Override
    public ConfigurationOptions defaultOptions() {
        return this.defaultOptions;
    }
    
    @Override
    public final boolean canLoad() {
        return this.source != null;
    }
    
    @Override
    public final boolean canSave() {
        return this.sink != null;
    }
    
    static {
        CONFIGURATE_LINE_PATTERN = Pattern.compile("\n");
        SYSTEM_LINE_SEPARATOR = System.lineSeparator();
    }
    
    public abstract static class Builder<T extends Builder<T, L>, L extends AbstractConfigurationLoader<?>>
    {
        private static final String CONFIGURATE_PREFIX = "configurate";
        private static final OptionSchema.Mutable UNSAFE_SCHEMA;
        protected static final OptionSchema SCHEMA;
        public static final Option<HeaderMode> HEADER_MODE;
        @Deprecated
        protected HeaderMode headerMode;
        private OptionState.Builder optionBuilder;
        private OptionState optionState;
        protected Callable<BufferedReader> source;
        protected Callable<BufferedWriter> sink;
        protected ConfigurationOptions defaultOptions;
        
        protected Builder() {
            this.defaultOptions = ConfigurationOptions.defaults();
        }
        
        protected OptionState.Builder optionStateBuilder() {
            if (this.optionBuilder == null) {
                this.optionState = null;
                this.optionBuilder = this.optionSchema().stateBuilder().values(ValueSource.systemProperty("configurate")).values(ValueSource.environmentVariable("configurate"));
            }
            return this.optionBuilder;
        }
        
        public OptionState optionState() {
            if (this.optionState == null) {
                this.optionState = this.optionStateBuilder().build();
            }
            return this.optionState;
        }
        
        public T optionState(final OptionState state) {
            this.optionBuilder = this.optionSchema().stateBuilder().values(state);
            this.optionState = null;
            return this.self();
        }
        
        public T editOptions(final Consumer<OptionState.Builder> builderConsumer) {
            this.optionState = null;
            builderConsumer.accept(this.optionStateBuilder());
            return this.self();
        }
        
        @ForOverride
        protected OptionSchema optionSchema() {
            return Builder.SCHEMA;
        }
        
        private T self() {
            return (T)this;
        }
        
        public T file(final File file) {
            return this.path(Objects.requireNonNull(file, "file").toPath());
        }
        
        public T path(final Path path) {
            final Path absPath = Objects.requireNonNull(path, "path").toAbsolutePath();
            this.source = (() -> Files.newBufferedReader(absPath, StandardCharsets.UTF_8));
            this.sink = AtomicFiles.atomicWriterFactory(absPath, StandardCharsets.UTF_8);
            return this.self();
        }
        
        public T url(final URL url) {
            Objects.requireNonNull(url, "url");
            this.source = (Callable<BufferedReader>)(() -> {
                new BufferedReader(new InputStreamReader(url.openConnection().getInputStream(), StandardCharsets.UTF_8));
                return;
            });
            return this.self();
        }
        
        public T source(final Callable<BufferedReader> source) {
            this.source = source;
            return this.self();
        }
        
        public Callable<BufferedReader> source() {
            return this.source;
        }
        
        public T sink(final Callable<BufferedWriter> sink) {
            this.sink = sink;
            return this.self();
        }
        
        public Callable<BufferedWriter> sink() {
            return this.sink;
        }
        
        public T headerMode(final HeaderMode mode) {
            this.optionStateBuilder().value(Builder.HEADER_MODE, mode);
            return this.self();
        }
        
        public HeaderMode headerMode() {
            if (this.headerMode != null) {
                this.optionStateBuilder().value(Builder.HEADER_MODE, this.headerMode);
                this.headerMode = null;
            }
            return this.optionState().value(Builder.HEADER_MODE);
        }
        
        public T defaultOptions(final ConfigurationOptions defaultOptions) {
            this.defaultOptions = Objects.requireNonNull(defaultOptions, "defaultOptions");
            return this.self();
        }
        
        public T defaultOptions(final UnaryOperator<ConfigurationOptions> defaultOptions) {
            this.defaultOptions = Objects.requireNonNull(defaultOptions.apply(this.defaultOptions), "defaultOptions (updated)");
            return this.self();
        }
        
        public ConfigurationOptions defaultOptions() {
            return this.defaultOptions;
        }
        
        public abstract L build();
        
        public ConfigurationNode buildAndLoadString(final String input) throws ConfigurateException {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* input */
            //     2: invokedynamic   BootstrapMethod #2, call:(Ljava/lang/String;)Ljava/util/concurrent/Callable;
            //     7: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder.source:(Ljava/util/concurrent/Callable;)Lcom/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder;
            //    10: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder.build:()Lcom/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader;
            //    13: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader.load:()Lcom/earth2me/essentials/libs/configurate/ConfigurationNode;
            //    16: areturn        
            //    Exceptions:
            //  throws com.earth2me.essentials.libs.configurate.ConfigurateException
            //    MethodParameters:
            //  Name   Flags  
            //  -----  -----
            //  input  FINAL
            // 
            // The error that occurred was:
            // 
            // java.lang.UnsupportedOperationException: The requested operation is not supported.
            //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
            //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1670)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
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
        
        public String buildAndSaveString(final ConfigurationNode output) throws ConfigurateException {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc_w           "output"
            //     4: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
            //     7: pop            
            //     8: new             Ljava/io/StringWriter;
            //    11: dup            
            //    12: invokespecial   java/io/StringWriter.<init>:()V
            //    15: astore_2        /* writer */
            //    16: aload_0         /* this */
            //    17: aload_2         /* writer */
            //    18: invokedynamic   BootstrapMethod #3, call:(Ljava/io/StringWriter;)Ljava/util/concurrent/Callable;
            //    23: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder.sink:(Ljava/util/concurrent/Callable;)Lcom/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder;
            //    26: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader$Builder.build:()Lcom/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader;
            //    29: aload_1         /* output */
            //    30: invokevirtual   com/earth2me/essentials/libs/configurate/loader/AbstractConfigurationLoader.save:(Lcom/earth2me/essentials/libs/configurate/ConfigurationNode;)V
            //    33: aload_2         /* writer */
            //    34: invokevirtual   java/io/StringWriter.toString:()Ljava/lang/String;
            //    37: areturn        
            //    Exceptions:
            //  throws com.earth2me.essentials.libs.configurate.ConfigurateException
            //    MethodParameters:
            //  Name    Flags  
            //  ------  -----
            //  output  FINAL
            // 
            // The error that occurred was:
            // 
            // java.lang.UnsupportedOperationException: The requested operation is not supported.
            //     at com.strobel.util.ContractUtils.unsupported(ContractUtils.java:27)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:284)
            //     at com.strobel.assembler.metadata.TypeReference.getRawType(TypeReference.java:279)
            //     at com.strobel.assembler.metadata.TypeReference.makeGenericType(TypeReference.java:154)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:225)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:211)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitParameterizedType(TypeSubstitutionVisitor.java:25)
            //     at com.strobel.assembler.metadata.ParameterizedType.accept(ParameterizedType.java:103)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visit(TypeSubstitutionVisitor.java:40)
            //     at com.strobel.assembler.metadata.TypeSubstitutionVisitor.visitMethod(TypeSubstitutionVisitor.java:314)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2611)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:790)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferCall(TypeAnalysis.java:2689)
            //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1040)
            //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
            //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
            //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
            //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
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
        
        static {
            UNSAFE_SCHEMA = OptionSchema.emptySchema();
            SCHEMA = Builder.UNSAFE_SCHEMA.frozenView();
            HEADER_MODE = Builder.UNSAFE_SCHEMA.enumOption("header", HeaderMode.class, HeaderMode.PRESERVE);
        }
    }
}
