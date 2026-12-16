// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.NamedElement;

public interface PackageDescription extends NamedElement.WithRuntimeName, AnnotationSource
{
    public static final PackageDescription DEFAULT = new Simple("");
    public static final String PACKAGE_CLASS_NAME = "package-info";
    public static final int PACKAGE_MODIFIERS = 5632;
    @AlwaysNull
    public static final PackageDescription UNDEFINED = null;
    
    boolean contains(final TypeDescription p0);
    
    boolean isDefault();
    
    public abstract static class AbstractBase implements PackageDescription
    {
        public String getInternalName() {
            return this.getName().replace('.', '/');
        }
        
        public String getActualName() {
            return this.getName();
        }
        
        public boolean contains(final TypeDescription typeDescription) {
            return this.equals(typeDescription.getPackage());
        }
        
        public boolean isDefault() {
            return this.getName().equals("");
        }
        
        @Override
        public int hashCode() {
            return this.getName().hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            return this == other || (other instanceof PackageDescription && this.getName().equals(((PackageDescription)other).getName()));
        }
        
        @Override
        public String toString() {
            return "package " + this.getName();
        }
    }
    
    public static class Simple extends AbstractBase
    {
        private final String name;
        
        public Simple(final String name) {
            this.name = name;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Empty();
        }
        
        public String getName() {
            return this.name;
        }
    }
    
    public static class ForLoadedPackage extends AbstractBase
    {
        private final Package aPackage;
        
        public ForLoadedPackage(final Package aPackage) {
            this.aPackage = aPackage;
        }
        
        public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.ForLoadedAnnotations(this.aPackage.getDeclaredAnnotations());
        }
        
        public String getName() {
            return this.aPackage.getName();
        }
    }
}
