// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class ModuleInfo
{
    static final int MODULE = 32768;
    private static final int OPEN = 32;
    private final ClassInfo moduleInfoClass;
    private final DotName name;
    private final short flags;
    private final String version;
    private DotName mainClass;
    private List<RequiredModuleInfo> requires;
    private List<ExportedPackageInfo> exports;
    private List<OpenedPackageInfo> opens;
    private List<DotName> uses;
    private List<ProvidedServiceInfo> provides;
    private List<DotName> packages;
    
    ModuleInfo(final ClassInfo moduleInfoClass, final DotName name, final short flags, final String version) {
        this.moduleInfoClass = moduleInfoClass;
        this.name = name;
        this.flags = flags;
        this.version = version;
        this.packages = Collections.emptyList();
        moduleInfoClass.setModule(this);
    }
    
    @Override
    public String toString() {
        return this.name.toString();
    }
    
    public ClassInfo moduleInfoClass() {
        return this.moduleInfoClass;
    }
    
    public DotName name() {
        return this.name;
    }
    
    public short flags() {
        return this.flags;
    }
    
    public boolean isOpen() {
        return (this.flags & 0x20) != 0x0;
    }
    
    public String version() {
        return this.version;
    }
    
    public DotName mainClass() {
        return this.mainClass;
    }
    
    List<RequiredModuleInfo> requiresList() {
        return this.requires;
    }
    
    public List<RequiredModuleInfo> requires() {
        return Collections.unmodifiableList((List<? extends RequiredModuleInfo>)this.requires);
    }
    
    List<ExportedPackageInfo> exportsList() {
        return this.exports;
    }
    
    public List<ExportedPackageInfo> exports() {
        return Collections.unmodifiableList((List<? extends ExportedPackageInfo>)this.exports);
    }
    
    List<OpenedPackageInfo> opensList() {
        return this.opens;
    }
    
    public List<OpenedPackageInfo> opens() {
        return Collections.unmodifiableList((List<? extends OpenedPackageInfo>)this.opens);
    }
    
    List<DotName> usesList() {
        return this.uses;
    }
    
    public List<DotName> uses() {
        return Collections.unmodifiableList((List<? extends DotName>)this.uses);
    }
    
    List<ProvidedServiceInfo> providesList() {
        return this.provides;
    }
    
    public List<ProvidedServiceInfo> provides() {
        return Collections.unmodifiableList((List<? extends ProvidedServiceInfo>)this.provides);
    }
    
    List<DotName> packagesList() {
        return this.packages;
    }
    
    public List<DotName> packages() {
        return Collections.unmodifiableList((List<? extends DotName>)this.packages);
    }
    
    public final boolean hasAnnotation(final DotName name) {
        return this.moduleInfoClass.hasDeclaredAnnotation(name);
    }
    
    public final AnnotationInstance annotation(final DotName name) {
        return this.moduleInfoClass.declaredAnnotation(name);
    }
    
    public final List<AnnotationInstance> annotationsWithRepeatable(final DotName name, final IndexView index) {
        return this.moduleInfoClass.declaredAnnotationsWithRepeatable(name, index);
    }
    
    public final Collection<AnnotationInstance> annotations() {
        return this.moduleInfoClass.declaredAnnotations();
    }
    
    void setMainClass(final DotName mainClass) {
        this.mainClass = mainClass;
    }
    
    void setRequires(final List<RequiredModuleInfo> requires) {
        this.requires = requires;
    }
    
    void setExports(final List<ExportedPackageInfo> exports) {
        this.exports = exports;
    }
    
    void setOpens(final List<OpenedPackageInfo> opens) {
        this.opens = opens;
    }
    
    void setUses(final List<DotName> uses) {
        this.uses = uses;
    }
    
    void setProvides(final List<ProvidedServiceInfo> provides) {
        this.provides = provides;
    }
    
    void setPackages(final List<DotName> packages) {
        this.packages = packages;
    }
    
    public static final class RequiredModuleInfo
    {
        private static final int TRANSITIVE = 32;
        private static final int STATIC = 64;
        private final DotName name;
        private final int flags;
        private final String version;
        
        RequiredModuleInfo(final DotName name, final int flags, final String version) {
            this.name = name;
            this.flags = flags;
            this.version = version;
        }
        
        @Override
        public String toString() {
            final StringBuilder result = new StringBuilder("requires ");
            if (this.isStatic()) {
                result.append("static ");
            }
            if (this.isTransitive()) {
                result.append("transitive ");
            }
            result.append(this.name.toString());
            if (this.version != null) {
                result.append('@');
                result.append(this.version);
            }
            return result.toString();
        }
        
        public DotName name() {
            return this.name;
        }
        
        public int flags() {
            return this.flags;
        }
        
        public String version() {
            return this.version;
        }
        
        public boolean isStatic() {
            return (this.flags & 0x40) != 0x0;
        }
        
        public boolean isTransitive() {
            return (this.flags & 0x20) != 0x0;
        }
    }
    
    public static final class ExportedPackageInfo
    {
        private final DotName source;
        private final int flags;
        private final List<DotName> targets;
        
        ExportedPackageInfo(final DotName source, final int flags, final List<DotName> targets) {
            this.source = source;
            this.flags = flags;
            this.targets = targets;
        }
        
        @Override
        public String toString() {
            final StringBuilder result = new StringBuilder("exports ");
            result.append(this.source.toString());
            if (!this.targets.isEmpty()) {
                result.append(" to ");
                for (int i = 0, m = this.targets.size(); i < m; ++i) {
                    if (i > 0) {
                        result.append(", ");
                    }
                    result.append(this.targets.get(i));
                }
            }
            return result.toString();
        }
        
        public DotName source() {
            return this.source;
        }
        
        public int flags() {
            return this.flags;
        }
        
        public boolean isQualified() {
            return !this.targets.isEmpty();
        }
        
        List<DotName> targetsList() {
            return this.targets;
        }
        
        public List<DotName> targets() {
            return Collections.unmodifiableList((List<? extends DotName>)this.targets);
        }
    }
    
    public static final class OpenedPackageInfo
    {
        private final DotName source;
        private final int flags;
        private final List<DotName> targets;
        
        OpenedPackageInfo(final DotName source, final int flags, final List<DotName> targets) {
            this.source = source;
            this.flags = flags;
            this.targets = targets;
        }
        
        @Override
        public String toString() {
            final StringBuilder result = new StringBuilder("opens ");
            result.append(this.source.toString());
            if (!this.targets.isEmpty()) {
                result.append(" to ");
                for (int i = 0, m = this.targets.size(); i < m; ++i) {
                    if (i > 0) {
                        result.append(", ");
                    }
                    result.append(this.targets.get(i));
                }
            }
            return result.toString();
        }
        
        public DotName source() {
            return this.source;
        }
        
        public int flags() {
            return this.flags;
        }
        
        public boolean isQualified() {
            return !this.targets.isEmpty();
        }
        
        List<DotName> targetsList() {
            return this.targets;
        }
        
        public List<DotName> targets() {
            return Collections.unmodifiableList((List<? extends DotName>)this.targets);
        }
    }
    
    public static final class ProvidedServiceInfo
    {
        private final DotName service;
        private final List<DotName> providers;
        
        ProvidedServiceInfo(final DotName name, final List<DotName> providers) {
            this.service = name;
            this.providers = providers;
        }
        
        @Override
        public String toString() {
            final StringBuilder result = new StringBuilder("provides ");
            result.append(this.service.toString());
            if (!this.providers.isEmpty()) {
                result.append(" with ");
                for (int i = 0, m = this.providers.size(); i < m; ++i) {
                    if (i > 0) {
                        result.append(", ");
                    }
                    result.append(this.providers.get(i));
                }
            }
            return result.toString();
        }
        
        public DotName service() {
            return this.service;
        }
        
        List<DotName> providersList() {
            return this.providers;
        }
        
        public List<DotName> providers() {
            return Collections.unmodifiableList((List<? extends DotName>)this.providers);
        }
    }
}
