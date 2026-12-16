// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface NamingStrategy
{
    public static final String BYTE_BUDDY_RENAME_PACKAGE = "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed";
    public static final String NO_PREFIX = "";
    
    String subclass(final TypeDescription.Generic p0);
    
    String redefine(final TypeDescription p0);
    
    String rebase(final TypeDescription p0);
    
    public abstract static class AbstractBase implements NamingStrategy
    {
        public String subclass(final TypeDescription.Generic superClass) {
            return this.name(superClass.asErasure());
        }
        
        protected abstract String name(final TypeDescription p0);
        
        public String redefine(final TypeDescription typeDescription) {
            return typeDescription.getName();
        }
        
        public String rebase(final TypeDescription typeDescription) {
            return typeDescription.getName();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Suffixing extends AbstractBase
    {
        private static final String JAVA_PACKAGE = "java.";
        private final String suffix;
        private final String javaLangPackagePrefix;
        private final BaseNameResolver baseNameResolver;
        
        public Suffixing(final String suffix) {
            this(suffix, BaseNameResolver.ForUnnamedType.INSTANCE);
        }
        
        public Suffixing(final String suffix, final String javaLangPackagePrefix) {
            this(suffix, BaseNameResolver.ForUnnamedType.INSTANCE, javaLangPackagePrefix);
        }
        
        public Suffixing(final String suffix, final BaseNameResolver baseNameResolver) {
            this(suffix, baseNameResolver, "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed");
        }
        
        public Suffixing(final String suffix, final BaseNameResolver baseNameResolver, final String javaLangPackagePrefix) {
            this.suffix = suffix;
            this.baseNameResolver = baseNameResolver;
            this.javaLangPackagePrefix = javaLangPackagePrefix;
        }
        
        @Override
        protected String name(final TypeDescription superClass) {
            String baseName = this.baseNameResolver.resolve(superClass);
            if (baseName.startsWith("java.") && !this.javaLangPackagePrefix.equals("")) {
                baseName = this.javaLangPackagePrefix + "." + baseName;
            }
            return baseName + "$" + this.suffix;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.suffix.equals(((Suffixing)o).suffix) && this.javaLangPackagePrefix.equals(((Suffixing)o).javaLangPackagePrefix) && this.baseNameResolver.equals(((Suffixing)o).baseNameResolver));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.suffix.hashCode()) * 31 + this.javaLangPackagePrefix.hashCode()) * 31 + this.baseNameResolver.hashCode();
        }
        
        public interface BaseNameResolver
        {
            String resolve(final TypeDescription p0);
            
            public enum ForUnnamedType implements BaseNameResolver
            {
                INSTANCE;
                
                public String resolve(final TypeDescription typeDescription) {
                    return typeDescription.getName();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForGivenType implements BaseNameResolver
            {
                private final TypeDescription typeDescription;
                
                public ForGivenType(final TypeDescription typeDescription) {
                    this.typeDescription = typeDescription;
                }
                
                public String resolve(final TypeDescription typeDescription) {
                    return this.typeDescription.getName();
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForGivenType)o).typeDescription));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFixedValue implements BaseNameResolver
            {
                private final String name;
                
                public ForFixedValue(final String name) {
                    this.name = name;
                }
                
                public String resolve(final TypeDescription typeDescription) {
                    return this.name;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((ForFixedValue)o).name));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.name.hashCode();
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class WithCallerSuffix implements BaseNameResolver
            {
                private final BaseNameResolver delegate;
                
                public WithCallerSuffix(final BaseNameResolver delegate) {
                    this.delegate = delegate;
                }
                
                public String resolve(final TypeDescription typeDescription) {
                    boolean matched = false;
                    String caller = null;
                    for (final StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                        if (stackTraceElement.getClassName().equals(ByteBuddy.class.getName())) {
                            matched = true;
                        }
                        else if (matched) {
                            caller = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
                            break;
                        }
                    }
                    if (caller == null) {
                        throw new IllegalStateException("Base name resolver not invoked via " + ByteBuddy.class);
                    }
                    return this.delegate.resolve(typeDescription) + "$" + caller.replace('.', '$');
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.delegate.equals(((WithCallerSuffix)o).delegate));
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class SuffixingRandom extends Suffixing
    {
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
        private final RandomString randomString;
        
        public SuffixingRandom(final String suffix) {
            this(suffix, Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE);
        }
        
        public SuffixingRandom(final String suffix, final String javaLangPackagePrefix) {
            this(suffix, Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, javaLangPackagePrefix);
        }
        
        @Deprecated
        public SuffixingRandom(final String suffix, final BaseNameResolver baseNameResolver) {
            this(suffix, (Suffixing.BaseNameResolver)baseNameResolver);
        }
        
        public SuffixingRandom(final String suffix, final Suffixing.BaseNameResolver baseNameResolver) {
            this(suffix, baseNameResolver, "ru.elementcraft.commons.__libraries__.net.bytebuddy.renamed");
        }
        
        @Deprecated
        public SuffixingRandom(final String suffix, final BaseNameResolver baseNameResolver, final String javaLangPackagePrefix) {
            this(suffix, (Suffixing.BaseNameResolver)baseNameResolver, javaLangPackagePrefix);
        }
        
        public SuffixingRandom(final String suffix, final Suffixing.BaseNameResolver baseNameResolver, final String javaLangPackagePrefix) {
            this(suffix, baseNameResolver, javaLangPackagePrefix, new RandomString());
        }
        
        @Deprecated
        public SuffixingRandom(final String suffix, final BaseNameResolver baseNameResolver, final String javaLangPackagePrefix, final RandomString randomString) {
            this(suffix, (Suffixing.BaseNameResolver)baseNameResolver, javaLangPackagePrefix, randomString);
        }
        
        public SuffixingRandom(final String suffix, final Suffixing.BaseNameResolver baseNameResolver, final String javaLangPackagePrefix, final RandomString randomString) {
            super(suffix, baseNameResolver, javaLangPackagePrefix);
            this.randomString = randomString;
        }
        
        @Override
        protected String name(final TypeDescription superClass) {
            return super.name(superClass) + "$" + this.randomString.nextString();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
        }
        
        @Override
        public int hashCode() {
            return super.hashCode();
        }
        
        @Deprecated
        public interface BaseNameResolver extends Suffixing.BaseNameResolver
        {
            @Deprecated
            public enum ForUnnamedType implements BaseNameResolver
            {
                INSTANCE;
                
                public String resolve(final TypeDescription typeDescription) {
                    return typeDescription.getName();
                }
            }
            
            @Deprecated
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForGivenType extends Suffixing.BaseNameResolver.ForGivenType implements SuffixingRandom.BaseNameResolver
            {
                public ForGivenType(final TypeDescription typeDescription) {
                    super(typeDescription);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode();
                }
            }
            
            @Deprecated
            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFixedValue extends Suffixing.BaseNameResolver.ForFixedValue implements SuffixingRandom.BaseNameResolver
            {
                public ForFixedValue(final String name) {
                    super(name);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return super.equals(o) && (this == o || (o != null && this.getClass() == o.getClass()));
                }
                
                @Override
                public int hashCode() {
                    return super.hashCode();
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class PrefixingRandom extends AbstractBase
    {
        private final String prefix;
        @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
        private final RandomString randomString;
        
        public PrefixingRandom(final String prefix) {
            this.prefix = prefix;
            this.randomString = new RandomString();
        }
        
        @Override
        protected String name(final TypeDescription superClass) {
            return this.prefix + "." + superClass.getName() + "$" + this.randomString.nextString();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.prefix.equals(((PrefixingRandom)o).prefix));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.prefix.hashCode();
        }
    }
}
