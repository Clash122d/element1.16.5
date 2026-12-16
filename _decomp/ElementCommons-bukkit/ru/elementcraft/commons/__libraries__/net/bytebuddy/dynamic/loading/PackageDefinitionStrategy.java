// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.loading;

import java.net.MalformedURLException;
import java.net.URI;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Map;
import java.io.InputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.jar.Manifest;
import java.util.jar.Attributes;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

public interface PackageDefinitionStrategy
{
    Definition define(final ClassLoader p0, final String p1, final String p2);
    
    public enum NoOp implements PackageDefinitionStrategy
    {
        INSTANCE;
        
        public Definition define(final ClassLoader classLoader, final String packageName, final String typeName) {
            return Definition.Undefined.INSTANCE;
        }
    }
    
    public enum Trivial implements PackageDefinitionStrategy
    {
        INSTANCE;
        
        public Definition define(final ClassLoader classLoader, final String packageName, final String typeName) {
            return Definition.Trivial.INSTANCE;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ManifestReading implements PackageDefinitionStrategy
    {
        @AlwaysNull
        private static final URL NOT_SEALED;
        private static final Attributes.Name[] ATTRIBUTE_NAMES;
        private final SealBaseLocator sealBaseLocator;
        
        public ManifestReading() {
            this(new SealBaseLocator.ForTypeResourceUrl());
        }
        
        public ManifestReading(final SealBaseLocator sealBaseLocator) {
            this.sealBaseLocator = sealBaseLocator;
        }
        
        public Definition define(final ClassLoader classLoader, final String packageName, final String typeName) {
            final InputStream inputStream = classLoader.getResourceAsStream("META-INF/MANIFEST.MF");
            if (inputStream != null) {
                try {
                    try {
                        final Manifest manifest = new Manifest(inputStream);
                        final Map<Attributes.Name, String> values = new HashMap<Attributes.Name, String>();
                        final Attributes mainAttributes = manifest.getMainAttributes();
                        if (mainAttributes != null) {
                            for (final Attributes.Name attributeName : ManifestReading.ATTRIBUTE_NAMES) {
                                values.put(attributeName, mainAttributes.getValue(attributeName));
                            }
                        }
                        final Attributes attributes = manifest.getAttributes(packageName.replace('.', '/').concat("/"));
                        if (attributes != null) {
                            for (final Attributes.Name attributeName2 : ManifestReading.ATTRIBUTE_NAMES) {
                                final String value = attributes.getValue(attributeName2);
                                if (value != null) {
                                    values.put(attributeName2, value);
                                }
                            }
                        }
                        return new Definition.Simple(values.get(Attributes.Name.SPECIFICATION_TITLE), values.get(Attributes.Name.SPECIFICATION_VERSION), values.get(Attributes.Name.SPECIFICATION_VENDOR), values.get(Attributes.Name.IMPLEMENTATION_TITLE), values.get(Attributes.Name.IMPLEMENTATION_VERSION), values.get(Attributes.Name.IMPLEMENTATION_VENDOR), Boolean.parseBoolean(values.get(Attributes.Name.SEALED)) ? this.sealBaseLocator.findSealBase(classLoader, typeName) : ManifestReading.NOT_SEALED);
                    }
                    finally {
                        inputStream.close();
                    }
                }
                catch (final IOException exception) {
                    throw new IllegalStateException("Error while reading manifest file", exception);
                }
            }
            return Definition.Trivial.INSTANCE;
        }
        
        static {
            NOT_SEALED = null;
            ATTRIBUTE_NAMES = new Attributes.Name[] { Attributes.Name.SPECIFICATION_TITLE, Attributes.Name.SPECIFICATION_VERSION, Attributes.Name.SPECIFICATION_VENDOR, Attributes.Name.IMPLEMENTATION_TITLE, Attributes.Name.IMPLEMENTATION_VERSION, Attributes.Name.IMPLEMENTATION_VENDOR, Attributes.Name.SEALED };
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.sealBaseLocator.equals(((ManifestReading)o).sealBaseLocator));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.sealBaseLocator.hashCode();
        }
        
        public interface SealBaseLocator
        {
            @MaybeNull
            URL findSealBase(final ClassLoader p0, final String p1);
            
            public enum NonSealing implements SealBaseLocator
            {
                INSTANCE;
                
                @MaybeNull
                public URL findSealBase(final ClassLoader classLoader, final String typeName) {
                    return ManifestReading.NOT_SEALED;
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFixedValue implements SealBaseLocator
            {
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final URL sealBase;
                
                public ForFixedValue(@MaybeNull final URL sealBase) {
                    this.sealBase = sealBase;
                }
                
                @MaybeNull
                public URL findSealBase(final ClassLoader classLoader, final String typeName) {
                    return this.sealBase;
                }
                
                @SuppressFBWarnings(value = { "DMI_BLOCKING_METHODS_ON_URL" }, justification = "Package sealing relies on URL equality.")
                @Override
                public int hashCode() {
                    return (this.sealBase == null) ? 17 : this.sealBase.hashCode();
                }
                
                @SuppressFBWarnings(value = { "DMI_BLOCKING_METHODS_ON_URL" }, justification = "Package sealing relies on URL equality.")
                @Override
                public boolean equals(@MaybeNull final Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (other == null || this.getClass() != other.getClass()) {
                        return false;
                    }
                    final ForFixedValue forFixedValue = (ForFixedValue)other;
                    return (this.sealBase == null) ? (forFixedValue.sealBase == null) : this.sealBase.equals(forFixedValue.sealBase);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTypeResourceUrl implements SealBaseLocator
            {
                private static final int EXCLUDE_INITIAL_SLASH = 1;
                private static final String CLASS_FILE_EXTENSION = ".class";
                private static final String JAR_FILE = "jar";
                private static final String FILE_SYSTEM = "file";
                private static final String RUNTIME_IMAGE = "jrt";
                private final SealBaseLocator fallback;
                
                public ForTypeResourceUrl() {
                    this(NonSealing.INSTANCE);
                }
                
                public ForTypeResourceUrl(final SealBaseLocator fallback) {
                    this.fallback = fallback;
                }
                
                @MaybeNull
                public URL findSealBase(final ClassLoader classLoader, final String typeName) {
                    final URL url = classLoader.getResource(typeName.replace('.', '/') + ".class");
                    if (url != null) {
                        try {
                            if (url.getProtocol().equals("jar")) {
                                return URI.create(url.getPath().substring(0, url.getPath().indexOf(33))).toURL();
                            }
                            if (url.getProtocol().equals("file")) {
                                return url;
                            }
                            if (url.getProtocol().equals("jrt")) {
                                final String path = url.getPath();
                                final int modulePathIndex = path.indexOf(47, 1);
                                return (modulePathIndex == -1) ? url : URI.create("jrt:" + path.substring(0, modulePathIndex)).toURL();
                            }
                        }
                        catch (final MalformedURLException exception) {
                            throw new IllegalStateException("Unexpected URL: " + url, exception);
                        }
                    }
                    return this.fallback.findSealBase(classLoader, typeName);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.fallback.equals(((ForTypeResourceUrl)o).fallback));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.fallback.hashCode();
                }
            }
        }
    }
    
    public interface Definition
    {
        boolean isDefined();
        
        @MaybeNull
        String getSpecificationTitle();
        
        @MaybeNull
        String getSpecificationVersion();
        
        @MaybeNull
        String getSpecificationVendor();
        
        @MaybeNull
        String getImplementationTitle();
        
        @MaybeNull
        String getImplementationVersion();
        
        @MaybeNull
        String getImplementationVendor();
        
        @MaybeNull
        URL getSealBase();
        
        boolean isCompatibleTo(final Package p0);
        
        public enum Undefined implements Definition
        {
            INSTANCE;
            
            public boolean isDefined() {
                return false;
            }
            
            public String getSpecificationTitle() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public String getSpecificationVersion() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public String getSpecificationVendor() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public String getImplementationTitle() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public String getImplementationVersion() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public String getImplementationVendor() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public URL getSealBase() {
                throw new IllegalStateException("Cannot read property of undefined package");
            }
            
            public boolean isCompatibleTo(final Package definedPackage) {
                throw new IllegalStateException("Cannot check compatibility to undefined package");
            }
        }
        
        public enum Trivial implements Definition
        {
            INSTANCE;
            
            @AlwaysNull
            private static final String NO_VALUE;
            @AlwaysNull
            private static final URL NOT_SEALED;
            
            public boolean isDefined() {
                return true;
            }
            
            @MaybeNull
            public String getSpecificationTitle() {
                return Trivial.NO_VALUE;
            }
            
            @MaybeNull
            public String getSpecificationVersion() {
                return Trivial.NO_VALUE;
            }
            
            @MaybeNull
            public String getSpecificationVendor() {
                return Trivial.NO_VALUE;
            }
            
            @MaybeNull
            public String getImplementationTitle() {
                return Trivial.NO_VALUE;
            }
            
            @MaybeNull
            public String getImplementationVersion() {
                return Trivial.NO_VALUE;
            }
            
            public String getImplementationVendor() {
                return Trivial.NO_VALUE;
            }
            
            @MaybeNull
            public URL getSealBase() {
                return Trivial.NOT_SEALED;
            }
            
            public boolean isCompatibleTo(final Package definedPackage) {
                return true;
            }
            
            static {
                NO_VALUE = null;
                NOT_SEALED = null;
            }
        }
        
        public static class Simple implements Definition
        {
            @MaybeNull
            protected final URL sealBase;
            @MaybeNull
            private final String specificationTitle;
            @MaybeNull
            private final String specificationVersion;
            @MaybeNull
            private final String specificationVendor;
            @MaybeNull
            private final String implementationTitle;
            @MaybeNull
            private final String implementationVersion;
            @MaybeNull
            private final String implementationVendor;
            
            public Simple(@MaybeNull final String specificationTitle, @MaybeNull final String specificationVersion, @MaybeNull final String specificationVendor, @MaybeNull final String implementationTitle, @MaybeNull final String implementationVersion, @MaybeNull final String implementationVendor, @MaybeNull final URL sealBase) {
                this.specificationTitle = specificationTitle;
                this.specificationVersion = specificationVersion;
                this.specificationVendor = specificationVendor;
                this.implementationTitle = implementationTitle;
                this.implementationVersion = implementationVersion;
                this.implementationVendor = implementationVendor;
                this.sealBase = sealBase;
            }
            
            public boolean isDefined() {
                return true;
            }
            
            @MaybeNull
            public String getSpecificationTitle() {
                return this.specificationTitle;
            }
            
            @MaybeNull
            public String getSpecificationVersion() {
                return this.specificationVersion;
            }
            
            @MaybeNull
            public String getSpecificationVendor() {
                return this.specificationVendor;
            }
            
            @MaybeNull
            public String getImplementationTitle() {
                return this.implementationTitle;
            }
            
            @MaybeNull
            public String getImplementationVersion() {
                return this.implementationVersion;
            }
            
            @MaybeNull
            public String getImplementationVendor() {
                return this.implementationVendor;
            }
            
            @MaybeNull
            public URL getSealBase() {
                return this.sealBase;
            }
            
            public boolean isCompatibleTo(final Package definedPackage) {
                if (this.sealBase == null) {
                    return !definedPackage.isSealed();
                }
                return definedPackage.isSealed(this.sealBase);
            }
            
            @SuppressFBWarnings(value = { "DMI_BLOCKING_METHODS_ON_URL" }, justification = "Package sealing relies on URL equality.")
            @Override
            public int hashCode() {
                int result = (this.specificationTitle != null) ? this.specificationTitle.hashCode() : 0;
                result = 31 * result + ((this.specificationVersion != null) ? this.specificationVersion.hashCode() : 0);
                result = 31 * result + ((this.specificationVendor != null) ? this.specificationVendor.hashCode() : 0);
                result = 31 * result + ((this.implementationTitle != null) ? this.implementationTitle.hashCode() : 0);
                result = 31 * result + ((this.implementationVersion != null) ? this.implementationVersion.hashCode() : 0);
                result = 31 * result + ((this.implementationVendor != null) ? this.implementationVendor.hashCode() : 0);
                result = 31 * result + ((this.sealBase != null) ? this.sealBase.hashCode() : 0);
                return result;
            }
            
            @SuppressFBWarnings(value = { "DMI_BLOCKING_METHODS_ON_URL" }, justification = "Package sealing relies on URL equality.")
            @Override
            public boolean equals(@MaybeNull final Object other) {
                if (this == other) {
                    return true;
                }
                if (other == null || this.getClass() != other.getClass()) {
                    return false;
                }
                final Simple simple = (Simple)other;
                if (this.specificationTitle != null) {
                    if (!this.specificationTitle.equals(simple.specificationTitle)) {
                        return false;
                    }
                }
                else if (simple.specificationTitle != null) {
                    return false;
                }
                if (this.specificationVersion != null) {
                    if (!this.specificationVersion.equals(simple.specificationVersion)) {
                        return false;
                    }
                }
                else if (simple.specificationVersion != null) {
                    return false;
                }
                if (this.specificationVendor != null) {
                    if (!this.specificationVendor.equals(simple.specificationVendor)) {
                        return false;
                    }
                }
                else if (simple.specificationVendor != null) {
                    return false;
                }
                if (this.implementationTitle != null) {
                    if (!this.implementationTitle.equals(simple.implementationTitle)) {
                        return false;
                    }
                }
                else if (simple.implementationTitle != null) {
                    return false;
                }
                if (this.implementationVersion != null) {
                    if (!this.implementationVersion.equals(simple.implementationVersion)) {
                        return false;
                    }
                }
                else if (simple.implementationVersion != null) {
                    return false;
                }
                if (this.implementationVendor != null) {
                    if (!this.implementationVendor.equals(simple.implementationVendor)) {
                        return false;
                    }
                }
                else if (simple.implementationVendor != null) {
                    return false;
                }
                if (this.sealBase != null) {
                    if (!this.sealBase.equals(simple.sealBase)) {
                        return false;
                    }
                }
                else if (simple.sealBase != null) {
                    return false;
                }
                return true;
                b = false;
                return b;
            }
        }
    }
}
