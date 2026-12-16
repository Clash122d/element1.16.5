// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.build;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.commons.Remapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.commons.ClassRemapper;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.AsmVisitorWrapper;

@HashCodeAndEqualsPlugin.Enhance
public class RenamingPlugin extends AsmVisitorWrapper.AbstractBase implements Plugin
{
    private final Renaming renaming;
    private final ElementMatcher<? super TypeDescription> matcher;
    
    public RenamingPlugin(final String pattern, final String replacement) {
        this(new Renaming.ForPattern(Pattern.compile(pattern), replacement));
    }
    
    public RenamingPlugin(final String pattern, final String replacement, final String prefix) {
        this(new Renaming.ForPattern(Pattern.compile(pattern), replacement), ElementMatchers.nameStartsWith(prefix));
    }
    
    public RenamingPlugin(final Renaming renaming) {
        this(renaming, ElementMatchers.any());
    }
    
    public RenamingPlugin(final Renaming renaming, final ElementMatcher<? super TypeDescription> matcher) {
        this.renaming = renaming;
        this.matcher = matcher;
    }
    
    public DynamicType.Builder<?> apply(final DynamicType.Builder<?> builder, final TypeDescription typeDescription, final ClassFileLocator classFileLocator) {
        return builder.visit(this);
    }
    
    public boolean matches(final TypeDescription target) {
        return this.matcher.matches(target);
    }
    
    public void close() {
    }
    
    public ClassVisitor wrap(final TypeDescription instrumentedType, final ClassVisitor classVisitor, final Implementation.Context implementationContext, final TypePool typePool, final FieldList<FieldDescription.InDefinedShape> fields, final MethodList<?> methods, final int writerFlags, final int readerFlags) {
        return new ClassRemapper(classVisitor, new RenamingRemapper(this.renaming));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.renaming.equals(((RenamingPlugin)o).renaming) && this.matcher.equals(((RenamingPlugin)o).matcher));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.renaming.hashCode()) * 31 + this.matcher.hashCode();
    }
    
    protected static class RenamingRemapper extends Remapper
    {
        private final Renaming renaming;
        private final Map<String, String> cache;
        
        protected RenamingRemapper(final Renaming renaming) {
            this.cache = new HashMap<String, String>();
            this.renaming = renaming;
        }
        
        @Override
        public String map(final String internalName) {
            String renamed = this.cache.get(internalName);
            if (renamed != null) {
                return renamed;
            }
            renamed = this.renaming.apply(internalName.replace('/', '.')).replace('.', '/');
            this.cache.put(internalName, renamed);
            return renamed;
        }
    }
    
    public interface Renaming
    {
        String apply(final String p0);
        
        public enum NoOp implements Renaming
        {
            INSTANCE;
            
            public String apply(final String name) {
                return name;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForPattern implements Renaming
        {
            private final Pattern pattern;
            private final String replacement;
            
            public ForPattern(final Pattern pattern, final String replacement) {
                this.pattern = pattern;
                this.replacement = replacement;
            }
            
            public String apply(final String name) {
                final Matcher matcher = this.pattern.matcher(name);
                if (matcher.find()) {
                    final StringBuffer buffer = new StringBuffer();
                    do {
                        matcher.appendReplacement(buffer, this.replacement);
                    } while (matcher.find());
                    return matcher.appendTail(buffer).toString();
                }
                return name;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.replacement.equals(((ForPattern)o).replacement) && this.pattern.equals(((ForPattern)o).pattern));
            }
            
            @Override
            public int hashCode() {
                return (this.getClass().hashCode() * 31 + this.pattern.hashCode()) * 31 + this.replacement.hashCode();
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements Renaming
        {
            private final List<Renaming> renamings;
            
            public Compound(final Renaming... renaming) {
                this(Arrays.asList(renaming));
            }
            
            public Compound(final List<? extends Renaming> renamings) {
                this.renamings = new ArrayList<Renaming>(renamings.size());
                for (final Renaming remapping : renamings) {
                    if (remapping instanceof Compound) {
                        this.renamings.addAll(((Compound)remapping).renamings);
                    }
                    else {
                        if (remapping instanceof NoOp) {
                            continue;
                        }
                        this.renamings.add(remapping);
                    }
                }
            }
            
            public String apply(String name) {
                for (final Renaming remapping : this.renamings) {
                    name = remapping.apply(name);
                }
                return name;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.renamings.equals(((Compound)o).renamings));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.renamings.hashCode();
            }
        }
    }
}
