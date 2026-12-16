// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.StringReader;
import java.util.concurrent.Future;
import javax.script.CompiledScript;
import java.io.Reader;
import com.google.common.io.Closeables;
import com.google.common.base.Throwables;
import java.io.IOException;
import net.citizensnpcs.api.util.Messaging;
import java.util.Collection;
import java.util.concurrent.Callable;
import com.google.common.collect.MapMaker;
import java.lang.reflect.Method;
import javax.script.ScriptEngineFactory;
import javax.script.ScriptContext;
import javax.script.Bindings;
import javax.script.SimpleBindings;
import javax.script.SimpleScriptContext;
import javax.script.ScriptException;
import javax.script.Invocable;
import javax.script.Compilable;
import com.google.common.collect.Lists;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import com.google.common.collect.Maps;
import java.util.List;
import java.io.File;
import java.util.function.Function;
import java.util.concurrent.ExecutorService;
import javax.script.ScriptEngine;
import java.util.Map;
import javax.script.ScriptEngineManager;
import java.lang.ref.WeakReference;

public class ScriptCompiler
{
    private final WeakReference<ClassLoader> classLoader;
    private final ScriptEngineManager engineManager;
    private final Map<String, ScriptEngine> engines;
    private final ExecutorService executor;
    private final Function<File, ScriptSource> fileEngineConverter;
    private final List<ContextProvider> globalContextProviders;
    private static final Map<String, ScriptFactory> CACHE;
    
    public ScriptCompiler(final ClassLoader overrideClassLoader) {
        this.engines = Maps.newHashMap();
        this.executor = Executors.newCachedThreadPool(new ThreadFactory() {
            int n = 1;
            
            @Override
            public Thread newThread(final Runnable r) {
                final Thread created = new Thread(r, "Citizens Script Compiler #" + this.n++);
                return created;
            }
        });
        this.fileEngineConverter = (file -> {
            if (!file.isFile()) {
                return null;
            }
            else {
                final String fileName = file.getName();
                final String extension = fileName.substring(fileName.lastIndexOf(46) + 1);
                final ScriptEngine engine = this.loadEngine(extension);
                if (engine == null) {
                    return null;
                }
                else {
                    return new ScriptSource(file, engine);
                }
            }
        });
        this.globalContextProviders = Lists.newArrayList();
        this.engineManager = new ScriptEngineManager(overrideClassLoader);
        this.classLoader = new WeakReference<ClassLoader>(overrideClassLoader);
    }
    
    public boolean canCompile(final File file) {
        return this.fileEngineConverter.apply(file) != null;
    }
    
    public CompileTaskBuilder compile(final File file) {
        if (file == null) {
            throw new IllegalArgumentException("file should not be null");
        }
        final ScriptSource source = this.fileEngineConverter.apply(file);
        if (source == null) {
            throw new IllegalArgumentException("could not recognise file");
        }
        return new CompileTaskBuilder(source);
    }
    
    public CompileTaskBuilder compile(final String src, final String identifier, final String extension) {
        if (src == null) {
            throw new IllegalArgumentException("source must not be null");
        }
        return new CompileTaskBuilder(new ScriptSource(src, identifier, this.loadEngine(extension)));
    }
    
    public void interrupt() {
        this.executor.shutdownNow();
    }
    
    private ScriptEngine loadEngine(final String extension) {
        final ScriptEngine engine = this.engines.get(extension);
        if (engine != null) {
            return engine;
        }
        ScriptEngine search = null;
        if (extension.equals("js") || extension.equals("javascript")) {
            search = this.engineManager.getEngineByName("graal.js");
            if (search == null) {
                search = this.engineManager.getEngineByName("nashorn");
            }
        }
        if (search == null) {
            search = this.engineManager.getEngineByExtension(extension);
        }
        if (search != null && (!(search instanceof Compilable) || !(search instanceof Invocable))) {
            search = null;
        }
        else if (search != null) {
            search = this.tryUpdateClassLoader(search);
        }
        this.engines.put(extension, search);
        return search;
    }
    
    public void registerGlobalContextProvider(final ContextProvider provider) {
        if (!this.globalContextProviders.contains(provider)) {
            this.globalContextProviders.add(provider);
        }
    }
    
    public void run(final String code, final String extension) throws ScriptException {
        this.run(code, extension, null);
    }
    
    public void run(final String code, final String extension, final Map<String, Object> vars) throws ScriptException {
        final ScriptEngine engine = this.loadEngine(extension);
        if (engine == null) {
            throw new ScriptException("Couldn't load engine with extension " + extension);
        }
        final ScriptContext context = new SimpleScriptContext();
        if (vars != null) {
            context.setBindings(new SimpleBindings(vars), 100);
        }
        engine.eval(extension, context);
    }
    
    private ScriptEngine tryUpdateClassLoader(final ScriptEngine search) {
        final ScriptEngineFactory factory = search.getFactory();
        try {
            final Method method = factory.getClass().getMethod("getScriptEngine", ClassLoader.class);
            final ClassLoader loader = this.classLoader.get();
            if (loader == null) {
                return search;
            }
            return (ScriptEngine)method.invoke(factory, this.classLoader.get());
        }
        catch (final Exception e) {
            return search;
        }
    }
    
    static {
        CACHE = new MapMaker().weakValues().makeMap();
    }
    
    private class CompileTask implements Callable<ScriptFactory>
    {
        private final boolean cache;
        private final CompileCallback[] callbacks;
        private final ContextProvider[] contextProviders;
        private final ScriptSource engine;
        
        public CompileTask(final CompileTaskBuilder builder) {
            final List<ContextProvider> copy = Lists.newArrayList((Iterable)builder.contextProviders);
            copy.addAll(ScriptCompiler.this.globalContextProviders);
            this.contextProviders = copy.toArray(new ContextProvider[copy.size()]);
            this.callbacks = builder.callbacks.toArray(new CompileCallback[builder.callbacks.size()]);
            this.engine = builder.engine;
            this.cache = builder.cache;
        }
        
        @Override
        public ScriptFactory call() {
            if (this.cache && ScriptCompiler.CACHE.containsKey(this.engine.getIdentifier())) {
                return ScriptCompiler.CACHE.get(this.engine.getIdentifier());
            }
            final Compilable compiler = (Compilable)this.engine.engine;
            Reader reader = null;
            try {
                final CompiledScript src = compiler.compile(reader = this.engine.getReader());
                final ScriptFactory compiled = new SimpleScriptFactory(src, this.contextProviders);
                if (this.cache) {
                    ScriptCompiler.CACHE.put(this.engine.getIdentifier(), compiled);
                }
                for (final CompileCallback callback : this.callbacks) {
                    callback.onScriptCompiled(this.engine.getIdentifier(), compiled);
                }
                return compiled;
            }
            catch (final IOException e) {
                Messaging.severe("IO error while reading a file for scripting.");
                e.printStackTrace();
            }
            catch (final ScriptException e2) {
                Messaging.severe("Compile error while parsing script.");
                Throwables.getRootCause((Throwable)e2).printStackTrace();
            }
            catch (final Throwable t) {
                Messaging.severe("Unexpected error while parsing script.");
                t.printStackTrace();
            }
            finally {
                Closeables.closeQuietly(reader);
            }
            return null;
        }
    }
    
    public class CompileTaskBuilder
    {
        private boolean cache;
        private final List<CompileCallback> callbacks;
        private final List<ContextProvider> contextProviders;
        private final ScriptSource engine;
        
        private CompileTaskBuilder(final ScriptSource engine) {
            this.callbacks = Lists.newArrayList();
            this.contextProviders = Lists.newArrayList();
            this.engine = engine;
        }
        
        public Future<ScriptFactory> beginWithFuture() {
            final CompileTask task = new CompileTask(this);
            return ScriptCompiler.this.executor.submit((Callable<ScriptFactory>)task);
        }
        
        public CompileTaskBuilder cache(final boolean cache) {
            this.cache = cache;
            return this;
        }
        
        public CompileTaskBuilder withCallback(final CompileCallback callback) {
            this.callbacks.add(callback);
            return this;
        }
        
        public CompileTaskBuilder withContextProvider(final ContextProvider provider) {
            this.contextProviders.add(provider);
            return this;
        }
    }
    
    private static class ScriptSource
    {
        private final ScriptEngine engine;
        private final File file;
        private final String identifier;
        private final String src;
        
        private ScriptSource(final File file, final ScriptEngine engine) {
            this.file = file;
            this.identifier = file.getAbsolutePath();
            this.engine = engine;
            this.src = null;
        }
        
        private ScriptSource(final String src, final String identifier, final ScriptEngine engine) {
            this.src = src;
            this.identifier = identifier;
            this.engine = engine;
            this.file = null;
        }
        
        public String getIdentifier() {
            return this.identifier;
        }
        
        public Reader getReader() throws FileNotFoundException {
            return (this.file == null) ? new StringReader(this.src) : new FileReader(this.file);
        }
    }
}
