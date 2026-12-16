// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.schemas;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.function.Function;
import blib.com.mojang.datafixers.types.templates.TaggedChoice;
import blib.com.mojang.datafixers.types.templates.RecursivePoint;
import java.util.Set;
import java.util.Iterator;
import blib.com.mojang.datafixers.types.families.TypeFamily;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import blib.com.mojang.datafixers.types.families.RecursiveTypeFamily;
import blib.com.mojang.datafixers.DSL;
import com.google.common.collect.Lists;
import blib.com.mojang.datafixers.DataFixUtils;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import blib.com.mojang.datafixers.types.Type;
import blib.com.mojang.datafixers.types.templates.TypeTemplate;
import java.util.function.Supplier;
import java.util.Map;
import it.unimi.dsi.fastutil.objects.Object2IntMap;

public class Schema
{
    protected final Object2IntMap<String> RECURSIVE_TYPES;
    private final Map<String, Supplier<TypeTemplate>> TYPE_TEMPLATES;
    private final Map<String, Type<?>> TYPES;
    private final int versionKey;
    private final String name;
    protected final Schema parent;
    
    public Schema(final int versionKey, final Schema parent) {
        this.RECURSIVE_TYPES = (Object2IntMap<String>)new Object2IntOpenHashMap();
        this.TYPE_TEMPLATES = Maps.newHashMap();
        this.versionKey = versionKey;
        final int subVersion = DataFixUtils.getSubVersion(versionKey);
        this.name = "V" + DataFixUtils.getVersion(versionKey) + ((subVersion == 0) ? "" : /* invokedynamic(!) */ProcyonInvokeDynamicHelper_2.invoke(subVersion));
        this.parent = parent;
        this.registerTypes(this, this.registerEntities(this), this.registerBlockEntities(this));
        this.TYPES = this.buildTypes();
    }
    
    protected Map<String, Type<?>> buildTypes() {
        final Map<String, Type<?>> types = Maps.newHashMap();
        final List<TypeTemplate> templates = Lists.newArrayList();
        for (final Object2IntMap.Entry<String> entry : this.RECURSIVE_TYPES.object2IntEntrySet()) {
            templates.add(DSL.check((String)entry.getKey(), entry.getIntValue(), this.getTemplate((String)entry.getKey())));
        }
        final TypeTemplate choice = templates.stream().reduce(DSL::or).get();
        final TypeFamily family = new RecursiveTypeFamily(this.name, choice);
        for (final String name : this.TYPE_TEMPLATES.keySet()) {
            final int recurseId = this.RECURSIVE_TYPES.getOrDefault((Object)name, -1);
            Type<?> type;
            if (recurseId != -1) {
                type = family.apply(recurseId);
            }
            else {
                type = this.getTemplate(name).apply(family).apply(-1);
            }
            types.put(name, type);
        }
        return types;
    }
    
    public Set<String> types() {
        return this.TYPES.keySet();
    }
    
    public Type<?> getTypeRaw(final DSL.TypeReference type) {
        final String name = type.typeName();
        return this.TYPES.computeIfAbsent(name, key -> {
            throw new IllegalArgumentException("Unknown type: " + name);
        });
    }
    
    public Type<?> getType(final DSL.TypeReference type) {
        final String name = type.typeName();
        final Type<?> type2 = this.TYPES.computeIfAbsent(name, key -> {
            throw new IllegalArgumentException("Unknown type: " + name);
        });
        if (type2 instanceof RecursivePoint.RecursivePointType) {
            return type2.findCheckedType(-1).orElseThrow(() -> new IllegalStateException("Could not find choice type in the recursive type"));
        }
        return type2;
    }
    
    public TypeTemplate resolveTemplate(final String name) {
        return this.TYPE_TEMPLATES.getOrDefault(name, () -> {
            throw new IllegalArgumentException("Unknown type: " + name);
        }).get();
    }
    
    public TypeTemplate id(final String name) {
        final int id = this.RECURSIVE_TYPES.getOrDefault((Object)name, -1);
        if (id != -1) {
            return DSL.id(id);
        }
        return this.getTemplate(name);
    }
    
    protected TypeTemplate getTemplate(final String name) {
        return DSL.named(name, this.resolveTemplate(name));
    }
    
    public Type<?> getChoiceType(final DSL.TypeReference type, final String choiceName) {
        final TaggedChoice.TaggedChoiceType<?> choiceType = this.findChoiceType(type);
        if (!choiceType.types().containsKey(choiceName)) {
            throw new IllegalArgumentException("Data fixer not registered for: " + choiceName + " in " + type.typeName());
        }
        return choiceType.types().get(choiceName);
    }
    
    public TaggedChoice.TaggedChoiceType<?> findChoiceType(final DSL.TypeReference type) {
        return this.getType(type).findChoiceType("id", -1).orElseThrow(() -> new IllegalArgumentException("Not a choice type"));
    }
    
    public void registerTypes(final Schema schema, final Map<String, Supplier<TypeTemplate>> entityTypes, final Map<String, Supplier<TypeTemplate>> blockEntityTypes) {
        this.parent.registerTypes(schema, entityTypes, blockEntityTypes);
    }
    
    public Map<String, Supplier<TypeTemplate>> registerEntities(final Schema schema) {
        return this.parent.registerEntities(schema);
    }
    
    public Map<String, Supplier<TypeTemplate>> registerBlockEntities(final Schema schema) {
        return this.parent.registerBlockEntities(schema);
    }
    
    public void registerSimple(final Map<String, Supplier<TypeTemplate>> map, final String name) {
        this.register(map, name, DSL::remainder);
    }
    
    public void register(final Map<String, Supplier<TypeTemplate>> map, final String name, final Function<String, TypeTemplate> template) {
        this.register(map, name, () -> template.apply(name));
    }
    
    public void register(final Map<String, Supplier<TypeTemplate>> map, final String name, final Supplier<TypeTemplate> template) {
        map.put(name, template);
    }
    
    public void registerType(final boolean recursive, final DSL.TypeReference type, final Supplier<TypeTemplate> template) {
        this.TYPE_TEMPLATES.put(type.typeName(), template);
        if (recursive && !this.RECURSIVE_TYPES.containsKey((Object)type.typeName())) {
            this.RECURSIVE_TYPES.put((Object)type.typeName(), this.RECURSIVE_TYPES.size());
        }
    }
    
    public int getVersionKey() {
        return this.versionKey;
    }
    
    public Schema getParent() {
        return this.parent;
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_2
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_2.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_2.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_2.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, int.class), ".\u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_2.fence = 1;
                ProcyonInvokeDynamicHelper_2.handle = handle;
                ProcyonInvokeDynamicHelper_2.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(int p0) {
            try {
                return ProcyonInvokeDynamicHelper_2.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
