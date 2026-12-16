// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface MappingTree extends MappingTreeView
{
    @Nullable
    String setSrcNamespace(final String p0);
    
    List<String> setDstNamespaces(final List<String> p0);
    
    List<? extends MetadataEntry> getMetadata();
    
    List<? extends MetadataEntry> getMetadata(final String p0);
    
    void addMetadata(final MetadataEntry p0);
    
    boolean removeMetadata(final String p0);
    
    Collection<? extends ClassMapping> getClasses();
    
    @Nullable
    ClassMapping getClass(final String p0);
    
    @Nullable
    default ClassMapping getClass(final String name, final int namespace) {
        return (ClassMapping)super.getClass(name, namespace);
    }
    
    ClassMapping addClass(final ClassMapping p0);
    
    @Nullable
    ClassMapping removeClass(final String p0);
    
    @Nullable
    default FieldMapping getField(final String srcClsName, final String srcName, @Nullable final String srcDesc) {
        return (FieldMapping)super.getField(srcClsName, srcName, srcDesc);
    }
    
    @Nullable
    default FieldMapping getField(final String clsName, final String name, @Nullable final String desc, final int namespace) {
        return (FieldMapping)super.getField(clsName, name, desc, namespace);
    }
    
    @Nullable
    default MethodMapping getMethod(final String srcClsName, final String srcName, @Nullable final String srcDesc) {
        return (MethodMapping)super.getMethod(srcClsName, srcName, srcDesc);
    }
    
    @Nullable
    default MethodMapping getMethod(final String clsName, final String name, @Nullable final String desc, final int namespace) {
        return (MethodMapping)super.getMethod(clsName, name, desc, namespace);
    }
    
    public interface ElementMapping extends ElementMappingView
    {
        MappingTree getTree();
        
        void setDstName(final String p0, final int p1);
        
        void setComment(final String p0);
    }
    
    public interface ClassMapping extends ElementMapping, ClassMappingView
    {
        Collection<? extends FieldMapping> getFields();
        
        @Nullable
        FieldMapping getField(final String p0, @Nullable final String p1);
        
        @Nullable
        default FieldMapping getField(final String name, @Nullable final String desc, final int namespace) {
            return (FieldMapping)super.getField(name, desc, namespace);
        }
        
        FieldMapping addField(final FieldMapping p0);
        
        @Nullable
        FieldMapping removeField(final String p0, @Nullable final String p1);
        
        Collection<? extends MethodMapping> getMethods();
        
        @Nullable
        MethodMapping getMethod(final String p0, @Nullable final String p1);
        
        @Nullable
        default MethodMapping getMethod(final String name, @Nullable final String desc, final int namespace) {
            return (MethodMapping)super.getMethod(name, desc, namespace);
        }
        
        MethodMapping addMethod(final MethodMapping p0);
        
        @Nullable
        MethodMapping removeMethod(final String p0, @Nullable final String p1);
    }
    
    public interface MemberMapping extends ElementMapping, MemberMappingView
    {
        ClassMapping getOwner();
        
        void setSrcDesc(final String p0);
    }
    
    public interface MethodMapping extends MemberMapping, MethodMappingView
    {
        Collection<? extends MethodArgMapping> getArgs();
        
        @Nullable
        MethodArgMapping getArg(final int p0, final int p1, @Nullable final String p2);
        
        MethodArgMapping addArg(final MethodArgMapping p0);
        
        @Nullable
        MethodArgMapping removeArg(final int p0, final int p1, @Nullable final String p2);
        
        Collection<? extends MethodVarMapping> getVars();
        
        @Nullable
        MethodVarMapping getVar(final int p0, final int p1, final int p2, final int p3, @Nullable final String p4);
        
        MethodVarMapping addVar(final MethodVarMapping p0);
        
        @Nullable
        MethodVarMapping removeVar(final int p0, final int p1, final int p2, final int p3, @Nullable final String p4);
    }
    
    public interface MethodArgMapping extends ElementMapping, MethodArgMappingView
    {
        MethodMapping getMethod();
        
        void setArgPosition(final int p0);
        
        void setLvIndex(final int p0);
    }
    
    public interface MethodVarMapping extends ElementMapping, MethodVarMappingView
    {
        MethodMapping getMethod();
        
        void setLvtRowIndex(final int p0);
        
        void setLvIndex(final int p0, final int p1, final int p2);
    }
    
    public interface FieldMapping extends MemberMapping, FieldMappingView
    {
    }
    
    public interface MetadataEntry extends MetadataEntryView
    {
    }
}
