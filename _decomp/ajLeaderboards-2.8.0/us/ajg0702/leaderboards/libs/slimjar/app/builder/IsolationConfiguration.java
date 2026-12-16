// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.builder;

import us.ajg0702.leaderboards.libs.slimjar.app.module.TemporaryModuleExtractor;
import java.net.URISyntaxException;
import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.util.Modules;
import java.util.HashSet;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.app.module.ModuleExtractor;
import java.util.Collection;

public final class IsolationConfiguration
{
    private final String applicationClass;
    private final Collection<String> modules;
    private final ClassLoader parentClassloader;
    private final ModuleExtractor moduleExtractor;
    
    public IsolationConfiguration(final String applicationClass, final Collection<String> modules, final ClassLoader parentClassloader, final ModuleExtractor moduleExtractor) {
        this.applicationClass = applicationClass;
        this.modules = Collections.unmodifiableCollection((Collection<? extends String>)modules);
        this.parentClassloader = parentClassloader;
        this.moduleExtractor = moduleExtractor;
    }
    
    public String getApplicationClass() {
        return this.applicationClass;
    }
    
    public Collection<String> getModules() {
        return this.modules;
    }
    
    public ClassLoader getParentClassloader() {
        return this.parentClassloader;
    }
    
    public ModuleExtractor getModuleExtractor() {
        return this.moduleExtractor;
    }
    
    public static Builder builder(final String applicationClass) {
        return new Builder().applicationClass(applicationClass);
    }
    
    public static final class Builder
    {
        private String applicationClass;
        private Collection<String> modules;
        private ClassLoader parentClassloader;
        private ModuleExtractor moduleExtractor;
        
        public Builder() {
            this.modules = new HashSet<String>();
        }
        
        public Builder applicationClass(final String applicationClass) {
            this.applicationClass = applicationClass;
            return this;
        }
        
        public Builder modules(final Collection<String> modules) {
            final Collection<String> mod = new HashSet<String>(modules);
            mod.addAll(modules);
            this.modules = mod;
            return this;
        }
        
        public Builder module(final String module) {
            this.modules.add(module);
            return this;
        }
        
        public Builder parentClassLoader(final ClassLoader classLoader) {
            this.parentClassloader = classLoader;
            return this;
        }
        
        public Builder moduleExtractor(final ModuleExtractor moduleExtractor) {
            this.moduleExtractor = moduleExtractor;
            return this;
        }
        
        String getApplicationClass() {
            if (this.applicationClass == null) {
                throw new AssertionError((Object)"Application Class not Provided!");
            }
            return this.applicationClass;
        }
        
        Collection<String> getModules() throws IOException, URISyntaxException {
            if (this.modules == null || this.modules.isEmpty()) {
                this.modules = Modules.findLocalModules();
            }
            return this.modules;
        }
        
        ClassLoader getParentClassloader() {
            if (this.parentClassloader == null) {
                this.parentClassloader = ClassLoader.getSystemClassLoader().getParent();
            }
            return this.parentClassloader;
        }
        
        ModuleExtractor getModuleExtractor() {
            if (this.moduleExtractor == null) {
                this.moduleExtractor = new TemporaryModuleExtractor();
            }
            return this.moduleExtractor;
        }
        
        public IsolationConfiguration build() throws IOException, URISyntaxException {
            return new IsolationConfiguration(this.getApplicationClass(), this.getModules(), this.getParentClassloader(), this.getModuleExtractor());
        }
    }
}
