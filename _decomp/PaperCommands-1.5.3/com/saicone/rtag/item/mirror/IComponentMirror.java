// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.util.function.Consumer;
import java.util.UUID;
import java.util.function.Function;
import java.util.HashMap;
import java.util.HashSet;
import com.saicone.rtag.util.OptionalType;
import java.util.Iterator;
import java.util.Set;
import com.saicone.rtag.tag.TagList;
import java.util.Collection;
import java.util.ArrayList;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.item.ItemData;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;
import com.saicone.rtag.item.ItemMirror;

@ApiStatus.Experimental
public class IComponentMirror implements ItemMirror
{
    private static final Map<String, Transformation> TRANSFORMATIONS;
    private static final List<String> HIDE_FLAGS;
    private static final Byte TRUE;
    private static final Byte FALSE;
    
    @Override
    public float getDeprecationVersion() {
        return 20.04f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final float from, final float to) {
        if (to < 20.04f) {
            return;
        }
        if (from <= 20.03f) {
            final Object count = TagCompound.get(compound, "Count");
            if (count != null) {
                TagCompound.remove(compound, "Count");
                TagCompound.set(compound, "count", TagBase.newTag(((Number)TagBase.getValue(count)).intValue()));
            }
            final Object tag = TagCompound.get(compound, "tag");
            if (tag == null) {
                return;
            }
            final Set<Object[]> paths = this.extractPaths(compound);
            TagCompound.remove(compound, "tag");
            TagCompound.set(compound, "components", tag);
            for (final Object[] path : paths) {
                if (path.length < 2) {
                    continue;
                }
                final Object[] componentPath = ItemData.getComponentPath(path);
                if (componentPath.length > 1 && componentPath[1].equals("minecraft:written_book_content") && id.equalsIgnoreCase("minecraft:writable_book")) {
                    componentPath[1] = "writable_book_content";
                }
                if (path[0].equals("tag")) {
                    path[0] = "components";
                }
                Rtag.INSTANCE.move(compound, path, componentPath, true);
            }
            final Map<String, Object> value = TagCompound.getValue(tag);
            for (final String key : new ArrayList(value.keySet())) {
                final Transformation transformation = IComponentMirror.TRANSFORMATIONS.get(key);
                if (transformation == null) {
                    continue;
                }
                final Object val = value.get(key);
                boolean result;
                if (TagCompound.isTagCompound(val)) {
                    result = transformation.upgradeComponent(tag, key, TagCompound.getValue(val));
                }
                else if (TagList.isTagList(val)) {
                    result = transformation.upgradeList(tag, key, TagList.getValue(val));
                }
                else {
                    result = transformation.upgradeObject(tag, key, TagBase.getValue(val));
                }
                if (result) {
                    continue;
                }
                value.remove(key);
            }
            this.upgradeHideFlags(tag, id);
        }
        final Object components = TagCompound.get(compound, "components");
        if (components == null) {
            return;
        }
        final Map<String, Object> value2 = TagCompound.getValue(components);
        for (final String key2 : new ArrayList(value2.keySet())) {
            final Transformation transformation2 = IComponentMirror.TRANSFORMATIONS.get(key2);
            if (transformation2 == null) {
                continue;
            }
            transformation2.upgrade(components, key2, value2.get(key2), from, to);
        }
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        this.upgrade(compound, id, from, to);
    }
    
    private void upgradeHideFlags(final Object components, final String id) {
        final OptionalType optional = Rtag.INSTANCE.getOptional(components, "minecraft:custom_data", "HideFlags");
        if (optional.isEmpty()) {
            return;
        }
        Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "HideFlags");
        if (TagCompound.getValue(TagCompound.get(components, "minecraft:custom_data")).isEmpty()) {
            TagCompound.remove(components, "minecraft:custom_data");
        }
        final Set<Integer> flags = optional.asOrdinalSet(8);
        for (final Integer flag : flags) {
            if (flag == 5 && !id.equalsIgnoreCase("minecraft:enchanted_book")) {
                TagCompound.set(components, "minecraft:hide_additional_tooltip", TagCompound.newTag());
            }
            else {
                Rtag.INSTANCE.set(components, false, IComponentMirror.HIDE_FLAGS.get(flag), "show_in_tooltip");
            }
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final float from, final float to) {
        if (from < 20.04f) {
            return;
        }
        final Object components = TagCompound.get(compound, "components");
        if (components != null) {
            final Map<String, Object> value = TagCompound.getValue(components);
            for (final String key : new ArrayList(value.keySet())) {
                final Transformation transformation = IComponentMirror.TRANSFORMATIONS.get(key);
                if (transformation == null) {
                    continue;
                }
                transformation.downgrade(components, key, value.get(key), from, to);
            }
        }
        if (to <= 20.03f) {
            final Object count = TagCompound.get(compound, "count");
            if (count != null) {
                TagCompound.remove(compound, "count");
                TagCompound.set(compound, "Count", TagBase.newTag((byte)Math.min((int)TagBase.getValue(count), 127)));
            }
            else {
                TagCompound.set(compound, "Count", TagBase.newTag(1));
            }
            if (components == null) {
                return;
            }
            TagCompound.remove(compound, "components");
            TagCompound.set(compound, "tag", components);
            final Map<String, Object> value2 = TagCompound.getValue(components);
            for (final String key2 : new ArrayList(value2.keySet())) {
                final Transformation transformation2 = IComponentMirror.TRANSFORMATIONS.get(key2);
                if (transformation2 == null) {
                    continue;
                }
                final Object val = value2.get(key2);
                boolean result;
                if (TagCompound.isTagCompound(val)) {
                    result = transformation2.downgradeComponent(components, key2, TagCompound.getValue(val));
                }
                else if (TagList.isTagList(val)) {
                    result = transformation2.downgradeList(components, key2, TagList.getValue(val));
                }
                else {
                    result = transformation2.downgradeObject(components, key2, TagBase.getValue(val));
                }
                if (result) {
                    continue;
                }
                value2.remove(key2);
            }
            for (final Object[] path : this.extractPaths(compound)) {
                if (path.length < 2) {
                    continue;
                }
                final Object[] tagPath = ItemData.getTagPath(path);
                if (tagPath.length <= 1) {
                    continue;
                }
                Rtag.INSTANCE.move(compound, path, tagPath, true);
            }
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        this.downgrade(compound, id, from, to);
    }
    
    private Set<Object[]> extractPaths(final Object compound) {
        final Map<String, Object> value = TagCompound.getValue(compound);
        if (value.isEmpty()) {
            return Set.of();
        }
        final Set<Object[]> paths = new HashSet<Object[]>();
        for (final Map.Entry<String, Object> entry : value.entrySet()) {
            if (TagCompound.isTagCompound(entry.getValue())) {
                for (final Object[] path : this.extractPaths(entry.getValue())) {
                    final Object[] subPath = new Object[path.length + 1];
                    subPath[0] = entry.getKey();
                    System.arraycopy(path, 0, subPath, 1, path.length);
                    paths.add(subPath);
                }
            }
            else {
                paths.add(new Object[] { entry.getKey() });
            }
        }
        return paths;
    }
    
    static {
        TRANSFORMATIONS = new HashMap<String, Transformation>();
        HIDE_FLAGS = List.of("minecraft:enchantments", "minecraft:attribute_modifiers", "minecraft:unbreakable", "minecraft:can_break", "minecraft:can_place_on", "minecraft:stored_enchantments", "minecraft:dyed_color", "minecraft:trim");
        TRUE = 1;
        FALSE = 0;
        IComponentMirror.TRANSFORMATIONS.put("minecraft:unbreakable", new Unbreakable());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:enchantments", new Enchantments(0));
        IComponentMirror.TRANSFORMATIONS.put("minecraft:stored_enchantments", new Enchantments(5));
        IComponentMirror.TRANSFORMATIONS.put("minecraft:can_break", new CanBuild(3));
        IComponentMirror.TRANSFORMATIONS.put("minecraft:can_place_on", new CanBuild(4));
        IComponentMirror.TRANSFORMATIONS.put("minecraft:dyed_color", new DyedColor());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:attribute_modifiers", new AttributeModifiers());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:charged_projectiles", new ChargedProjectiles());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:map_decorations", new MapDecorations());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:writable_book_content", new BookContents());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:written_book_content", new BookContents());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:trim", new TooltipDowngrade(7));
        IComponentMirror.TRANSFORMATIONS.put("minecraft:hide_additional_tooltip", new Transformation() {
            @Override
            public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
                this.setFlag(components, 5);
                return false;
            }
        });
        IComponentMirror.TRANSFORMATIONS.put("minecraft:firework_explosion", new FireworkExplosion());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:fireworks", new Fireworks());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:profile", new Profile());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:base_color", new BaseColor());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:banner_patterns", new BannerPatterns());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:container", new Container());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:bees", new Bees());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:food", new Food());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:consumable", new Food());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:use_remainder", new Food());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:fire_resistant", new DamageResistant());
        IComponentMirror.TRANSFORMATIONS.put("minecraft:damage_resistant", new DamageResistant());
    }
    
    public interface Transformation
    {
        default void upgrade(final Object components, final String id, final Object component, final float from, final float to) {
        }
        
        default boolean upgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            return true;
        }
        
        default boolean upgradeList(final Object components, final String id, final List<Object> value) {
            return true;
        }
        
        default boolean upgradeObject(final Object components, final String id, final Object value) {
            return true;
        }
        
        default void downgrade(final Object components, final String id, final Object component, final float from, final float to) {
        }
        
        default boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            return true;
        }
        
        default boolean downgradeList(final Object components, final String id, final List<Object> value) {
            return true;
        }
        
        default boolean downgradeObject(final Object components, final String id, final Object value) {
            return true;
        }
        
        default void move(final Map<String, Object> map, final String fromKey, final String toKey) {
            this.move(map, fromKey, toKey, null);
        }
        
        default boolean move(final Map<String, Object> map, final String fromKey, final String toKey, final Function<Object, Object> transformation) {
            Object value = map.get(fromKey);
            map.remove(fromKey);
            if (value != null && transformation != null) {
                value = transformation.apply(TagBase.getValue(value));
                if (value == null) {
                    return false;
                }
                value = TagBase.newTag(value);
            }
            if (value != null) {
                map.put(toKey, value);
                return true;
            }
            return false;
        }
        
        default void setFlag(final Object components, final int ordinal) {
            int bitField = Rtag.INSTANCE.getOptional(components, "minecraft:custom_data", "HideFlags").asInt(0);
            final byte bit = (byte)(1 << ordinal);
            bitField |= bit;
            Rtag.INSTANCE.set(components, bitField, "minecraft:custom_data", "HideFlags");
        }
    }
    
    public static class TooltipDowngrade implements Transformation
    {
        private final int ordinal;
        
        public TooltipDowngrade(final int ordinal) {
            this.ordinal = ordinal;
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.downgradeTooltip(components, value);
            return true;
        }
        
        public void downgradeTooltip(final Object components, final Map<String, Object> value) {
            if (IComponentMirror.FALSE.equals(TagBase.getValue(value.get("show_in_tooltip")))) {
                this.setFlag(components, this.ordinal);
            }
            value.remove("show_in_tooltip");
        }
    }
    
    public static class Unbreakable extends TooltipDowngrade
    {
        public Unbreakable() {
            super(2);
        }
        
        @Override
        public boolean upgradeObject(final Object components, final String id, final Object value) {
            return IComponentMirror.TRUE.equals(value) && Rtag.INSTANCE.set(components, Map.of("show_in_tooltip", true), id);
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.downgradeTooltip(components, value);
            return Rtag.INSTANCE.set(components, true, id);
        }
    }
    
    public static class Enchantments extends TooltipDowngrade
    {
        public Enchantments(final int ordinal) {
            super(ordinal);
        }
        
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            final Map<String, Integer> levels = new HashMap<String, Integer>();
            for (final Object enchantment : value) {
                String key = (String)TagBase.getValue(TagCompound.get(enchantment, "id"));
                Number level = (Number)TagBase.getValue(TagCompound.get(enchantment, "lvl"));
                if (key == null) {
                    continue;
                }
                if (key.equals("minecraft:sweeping")) {
                    key = "minecraft:sweeping_edge";
                }
                if (level == null) {
                    level = 1;
                }
                levels.put(key, level.intValue());
            }
            TagCompound.remove(components, id);
            return Rtag.INSTANCE.set(components, levels, id, "levels");
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.downgradeTooltip(components, value);
            if (value.containsKey("levels")) {
                final List<Object> enchantments = new ArrayList<Object>();
                for (final Map.Entry<String, Object> entry : TagCompound.getValue(value.get("levels")).entrySet()) {
                    String key = entry.getKey();
                    if (key.equals("minecraft:sweeping_edge")) {
                        key = "minecraft:sweeping";
                    }
                    final int level = (int)TagBase.getValue(entry.getValue());
                    enchantments.add(TagCompound.newTag(Map.of("id", TagBase.newTag(key), "lvl", TagBase.newTag((short)((level > 32767) ? 32767 : ((short)level))))));
                }
                return Rtag.INSTANCE.set(components, enchantments, id);
            }
            return false;
        }
    }
    
    public static class CanBuild extends TooltipDowngrade
    {
        public CanBuild(final int ordinal) {
            super(ordinal);
        }
        
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            final Object saved = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedPredicates");
            List<Object> predicates;
            if (saved != null) {
                Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "savedPredicates");
                predicates = TagList.getValue(saved);
            }
            else {
                predicates = new ArrayList<Object>();
            }
            for (final Object block : value) {
                final Map<String, Object> predicate = new HashMap<String, Object>();
                predicate.put("blocks", block);
                predicates.add(TagCompound.newTag(predicate));
            }
            final Map<String, Object> component = new HashMap<String, Object>();
            component.put("predicates", TagList.newTag(predicates));
            return Rtag.INSTANCE.set(components, TagCompound.newTag(component), id);
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.downgradeTooltip(components, value);
            final List<Object> blocks = new ArrayList<Object>();
            if (value.containsKey("predicates")) {
                final List<Object> predicates = TagList.getValue(value.get("predicates"));
                final Iterator<Object> iterator = predicates.iterator();
                while (iterator.hasNext()) {
                    final Map<String, Object> predicate = TagCompound.getValue(iterator.next());
                    if (predicate.containsKey("blocks") && predicate.size() == 1) {
                        blocks.add(predicate.get("blocks"));
                        iterator.remove();
                    }
                }
                if (!predicates.isEmpty()) {
                    Rtag.INSTANCE.set(components, value.get("predicates"), "minecraft:custom_data", "savedPredicates");
                }
            }
            return Rtag.INSTANCE.set(components, blocks, id);
        }
    }
    
    public static class DyedColor extends TooltipDowngrade
    {
        public DyedColor() {
            super(6);
        }
        
        @Override
        public boolean upgradeObject(final Object components, final String id, final Object value) {
            TagCompound.remove(components, id);
            return Rtag.INSTANCE.set(components, value, id, "rgb");
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.downgradeTooltip(components, value);
            return value.containsKey("rgb") && Rtag.INSTANCE.set(components, value.get("rgb"), id);
        }
    }
    
    public static class AttributeModifiers extends TooltipDowngrade
    {
        private static final Set<String> PLAYER;
        private static final String ZOMBIE = "spawn_reinforcements";
        
        public AttributeModifiers() {
            super(1);
        }
        
        @Override
        public void upgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (to >= 21.0f && from < 21.0f) {
                modifiers(component, map -> {
                    final Object name = map.remove("name");
                    if (name != null) {
                        final String nameValue = (String)TagBase.getValue(name);
                        if (nameValue.indexOf(58) > 0) {
                            map.put("id", name);
                            map.remove("uuid");
                            return;
                        }
                    }
                    final Object uuid = map.remove("uuid");
                    if (uuid != null) {
                        map.put("id", TagBase.newTag("minecraft:" + TagBase.getValue(uuid)));
                    }
                    else {
                        map.put("id", TagBase.newTag("minecraft:" + UUID.randomUUID()));
                    }
                    return;
                });
            }
            if (to >= 21.02f && from < 21.02f) {
                modifiers(component, map -> {
                    final Object type = map.remove("type");
                    if (type != null) {
                        map.put("type", TagBase.newTag(IAttributeMirror.rename(((String)TagBase.getValue(type)).toLowerCase(), typeValue -> {
                            if (typeValue.startsWith("generic.") || typeValue.startsWith("player.") || typeValue.startsWith("zombie.")) {
                                return typeValue.substring(typeValue.indexOf(46) + 1);
                            }
                            else {
                                return typeValue;
                            }
                        })));
                    }
                });
            }
        }
        
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
            //     6: astore          4
            //     8: aload           4
            //    10: invokeinterface java/util/Iterator.hasNext:()Z
            //    15: ifeq            109
            //    18: aload           4
            //    20: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    25: astore          modifier
            //    27: aload           modifier
            //    29: invokestatic    com/saicone/rtag/tag/TagCompound.getValue:(Ljava/lang/Object;)Ljava/util/Map;
            //    32: astore          map
            //    34: aload_0         /* this */
            //    35: aload           map
            //    37: ldc             "AttributeName"
            //    39: ldc             "type"
            //    41: invokedynamic   BootstrapMethod #2, apply:()Ljava/util/function/Function;
            //    46: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/function/Function;)Z
            //    49: pop            
            //    50: aload_0         /* this */
            //    51: aload           map
            //    53: ldc             "Slot"
            //    55: ldc             "slot"
            //    57: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
            //    60: aload_0         /* this */
            //    61: aload           map
            //    63: ldc             "UUID"
            //    65: ldc             "uuid"
            //    67: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
            //    70: aload_0         /* this */
            //    71: aload           map
            //    73: ldc             "Name"
            //    75: ldc             "name"
            //    77: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
            //    80: aload_0         /* this */
            //    81: aload           map
            //    83: ldc             "Amount"
            //    85: ldc             "amount"
            //    87: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
            //    90: aload_0         /* this */
            //    91: aload           map
            //    93: ldc             "Operation"
            //    95: ldc             "operation"
            //    97: invokedynamic   BootstrapMethod #3, apply:()Ljava/util/function/Function;
            //   102: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.move:(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/function/Function;)Z
            //   105: pop            
            //   106: goto            8
            //   109: aload_1         /* components */
            //   110: aload_2         /* id */
            //   111: invokestatic    com/saicone/rtag/tag/TagCompound.remove:(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
            //   114: pop            
            //   115: getstatic       com/saicone/rtag/Rtag.INSTANCE:Lcom/saicone/rtag/Rtag;
            //   118: aload_1         /* components */
            //   119: aload_3         /* value */
            //   120: iconst_2       
            //   121: anewarray       Ljava/lang/Object;
            //   124: dup            
            //   125: iconst_0       
            //   126: aload_2         /* id */
            //   127: aastore        
            //   128: dup            
            //   129: iconst_1       
            //   130: ldc             "modifiers"
            //   132: aastore        
            //   133: invokevirtual   com/saicone/rtag/Rtag.set:(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Z
            //   136: ireturn        
            //    Signature:
            //  (Ljava/lang/Object;Ljava/lang/String;Ljava/util/List<Ljava/lang/Object;>;)Z
            //    StackMapTable: 00 02 FC 00 08 07 00 1B FA 00 64
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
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
        
        @Override
        public void downgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (to < 21.02f && from >= 21.02f) {
                modifiers(component, map -> {
                    final Object type2 = map.remove("type");
                    if (type2 != null) {
                        map.put("type", TagBase.newTag(IAttributeMirror.rename(((String)TagBase.getValue(type2)).toLowerCase(), typeValue -> {
                            if (!typeValue.contains(".")) {
                                if (AttributeModifiers.PLAYER.contains(typeValue)) {
                                    return "player." + typeValue;
                                }
                                else if ("spawn_reinforcements".equals(typeValue)) {
                                    return "zombie." + typeValue;
                                }
                                else {
                                    return "generic." + typeValue;
                                }
                            }
                            else {
                                return typeValue;
                            }
                        })));
                    }
                    return;
                });
            }
            if (to < 21.0f && from >= 21.0f) {
                modifiers(component, map -> {
                    final Object key = map.remove("id");
                    if (key != null) {
                        map.put("name", key);
                    }
                    else {
                        map.put("name", TagBase.newTag(UUID.randomUUID()));
                    }
                    map.put("uuid", TagBase.newTag(UUID.randomUUID()));
                });
            }
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* components */
            //     2: aload_3         /* value */
            //     3: invokevirtual   com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.downgradeTooltip:(Ljava/lang/Object;Ljava/util/Map;)V
            //     6: aload_3         /* value */
            //     7: aload_0         /* this */
            //     8: invokedynamic   BootstrapMethod #6, accept:(Lcom/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers;)Ljava/util/function/Consumer;
            //    13: invokestatic    com/saicone/rtag/item/mirror/IComponentMirror$AttributeModifiers.modifiers:(Ljava/lang/Object;Ljava/util/function/Consumer;)Ljava/lang/Object;
            //    16: astore          modifiers
            //    18: aload           modifiers
            //    20: ifnull          47
            //    23: getstatic       com/saicone/rtag/Rtag.INSTANCE:Lcom/saicone/rtag/Rtag;
            //    26: aload_1         /* components */
            //    27: aload           modifiers
            //    29: iconst_1       
            //    30: anewarray       Ljava/lang/Object;
            //    33: dup            
            //    34: iconst_0       
            //    35: aload_2         /* id */
            //    36: aastore        
            //    37: invokevirtual   com/saicone/rtag/Rtag.set:(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Z
            //    40: ifeq            47
            //    43: iconst_1       
            //    44: goto            48
            //    47: iconst_0       
            //    48: ireturn        
            //    Signature:
            //  (Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)Z
            //    StackMapTable: 00 02 FC 00 2F 07 00 58 40 01
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
            //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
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
        
        private static Object modifiers(final Object value, final Consumer<Map<String, Object>> consumer) {
            final Object modifiers2 = (value instanceof Map) ? ((Map)value).get("modifiers") : TagCompound.get(value, "modifiers");
            if (modifiers2 != null) {
                for (final Object modifier2 : TagList.getValue(modifiers2)) {
                    final Map<String, Object> map2 = TagCompound.getValue(modifier2);
                    consumer.accept(map2);
                }
            }
            return modifiers2;
        }
        
        static {
            PLAYER = Set.of("block_interaction_range", "entity_interaction_range", "block_break_speed", "mining_efficiency", "sneaking_speed", "submerged_mining_speed", "sweeping_damage_ratio");
        }
    }
    
    public static class ChargedProjectiles implements Transformation
    {
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "Charged");
            return true;
        }
        
        @Override
        public boolean downgradeList(final Object components, final String id, final List<Object> value) {
            return Rtag.INSTANCE.set(components, !value.isEmpty(), "minecraft:custom_data", "Charged");
        }
    }
    
    public static class MapDecorations implements Transformation
    {
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            final Map<String, Object> decorations = new HashMap<String, Object>();
            for (final Object decoration : value) {
                final Map<String, Object> map2 = TagCompound.getValue(decoration);
                final String key = (String)TagBase.getValue(map2.remove("id"));
                if (key == null) {
                    continue;
                }
                this.move(map2, "type", "type", type -> Type.VALUES[(int)(byte)type].name().toLowerCase());
                this.move(map2, "rot", "rotation", rot -> Double.valueOf((double)rot).floatValue());
                decorations.put(key, decoration);
            }
            final Object saved = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedDecorations");
            if (saved != null) {
                Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "savedDecorations");
                decorations.putAll(TagCompound.getValue(saved));
            }
            return Rtag.INSTANCE.set(components, decorations, id);
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            final List<Object> decorations = new ArrayList<Object>();
            final Map<String, Object> saved = new HashMap<String, Object>();
            for (final Map.Entry<String, Object> decoration : value.entrySet()) {
                final Map<String, Object> map2 = TagCompound.getValue(decoration.getValue());
                final String type2 = (String)TagBase.getValue(map2.get("type"));
                if (Type.ORDINALS.containsKey(type2)) {
                    map2.put("id", TagBase.newTag(decoration.getKey()));
                    map2.put("type", TagBase.newTag(Type.ORDINALS.get(type2)));
                    this.move(map2, "rot", "rotation", rot -> Double.valueOf((double)rot));
                    decorations.add(decoration.getValue());
                }
                else {
                    saved.put(decoration.getKey(), decoration.getValue());
                }
            }
            if (!saved.isEmpty()) {
                Rtag.INSTANCE.set(components, saved, "minecraft:custom_data", "savedDecorations");
            }
            return Rtag.INSTANCE.set(components, decorations, id);
        }
        
        private enum Type
        {
            PLAYER, 
            FRAME, 
            RED_MARKER, 
            BLUE_MARKER, 
            TARGET_X, 
            TARGET_POINT, 
            PLAYER_OFF_MAP, 
            PLAYER_OFF_LIMITS, 
            MANSION, 
            MONUMENT, 
            BANNER_WHITE, 
            BANNER_ORANGE, 
            BANNER_MAGENTA, 
            BANNER_LIGHT_BLUE, 
            BANNER_YELLOW, 
            BANNER_LIME, 
            BANNER_PINK, 
            BANNER_GRAY, 
            BANNER_LIGHT_GRAY, 
            BANNER_CYAN, 
            BANNER_PURPLE, 
            BANNER_BLUE, 
            BANNER_BROWN, 
            BANNER_GREEN, 
            BANNER_RED, 
            BANNER_BLACK, 
            RED_X, 
            VILLAGE_DESERT, 
            VILLAGE_PLAINS, 
            VILLAGE_SAVANNA, 
            VILLAGE_SNOWY, 
            VILLAGE_TAIGA, 
            JUNGLE_TEMPLE, 
            SWAMP_HUT;
            
            static final Type[] VALUES;
            static final Map<String, Byte> ORDINALS;
            
            static {
                VALUES = values();
                ORDINALS = new HashMap<String, Byte>();
                for (final Type value2 : Type.VALUES) {
                    Type.ORDINALS.put(value2.name().toLowerCase(), (byte)value2.ordinal());
                }
            }
        }
    }
    
    public static class BookContents implements Transformation
    {
        @Override
        public boolean upgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            if (value.containsKey("pages")) {
                final List<Object> pages = new ArrayList<Object>();
                Map<String, Object> filtered_pages;
                if (value.containsKey("filtered_pages")) {
                    filtered_pages = TagCompound.getValue(value.get("filtered_pages"));
                    value.remove("filtered_pages");
                }
                else {
                    filtered_pages = Map.of();
                }
                int index = 0;
                for (final Object text : TagList.getValue(value.get("pages"))) {
                    final Map<String, Object> page = new HashMap<String, Object>();
                    page.put("text", text);
                    final Object filtered = filtered_pages.get(String.valueOf(index));
                    if (filtered != null) {
                        page.put("filtered", filtered);
                    }
                    pages.add(TagCompound.newTag(page));
                    ++index;
                }
                value.put("pages", TagList.newTag(pages));
            }
            else {
                value.remove("filtered_pages");
            }
            if (value.containsKey("title")) {
                final Map<String, Object> title = new HashMap<String, Object>();
                title.put("text", value.get("title"));
                if (value.containsKey("filtered_title")) {
                    title.put("filtered", value.get("filtered_title"));
                }
                value.put("title", TagCompound.getValue(title));
            }
            else {
                value.remove("filtered_title");
            }
            return true;
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            if (value.containsKey("pages")) {
                final List<Object> pages = new ArrayList<Object>();
                final Map<String, Object> filtered_pages = new HashMap<String, Object>();
                int index = 0;
                for (final Object page : TagList.getValue(value.get("pages"))) {
                    final Map<String, Object> map2 = TagCompound.getValue(page);
                    pages.add(map2.get("text"));
                    if (map2.containsKey("filtered")) {
                        filtered_pages.put(String.valueOf(index), map2.get("filtered"));
                    }
                    ++index;
                }
                value.put("pages", TagList.newTag(pages));
                if (!filtered_pages.isEmpty()) {
                    value.put("filtered_pages", TagCompound.newTag(filtered_pages));
                }
            }
            if (value.containsKey("title")) {
                final Map<String, Object> title = TagCompound.getValue(value.get("title"));
                value.put("title", title.get("text"));
                if (title.containsKey("filtered")) {
                    value.put("filtered_title", title.get("filtered"));
                }
            }
            return true;
        }
    }
    
    public static class FireworkExplosion implements Transformation
    {
        @Override
        public boolean upgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            this.upgradeExplosion(value, false);
            final Object saved = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedExplosion");
            if (saved != null) {
                Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "savedExplosion");
                value.put("shape", saved);
            }
            return true;
        }
        
        public void upgradeExplosion(final Map<String, Object> explosion, final boolean move) {
            if (move) {
                final Object shape;
                this.move(explosion, "Type", "shape", shape -> Shape.VALUES[(int)shape].name().toLowerCase());
                this.move(explosion, "Colors", "colors");
                this.move(explosion, "FadeColors", "fade_colors");
                this.move(explosion, "Trail", "has_trail");
                this.move(explosion, "Flicker", "has_twinkle");
            }
            else {
                final Object shape = TagBase.getValue(explosion.get("shape"));
                if (shape != null) {
                    explosion.put("shape", TagBase.newTag(Shape.VALUES[(int)shape].name().toLowerCase()));
                }
            }
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            final Object saved = this.downgradeExplosion(value, true, false);
            if (saved != null) {
                Rtag.INSTANCE.set(components, saved, "minecraft:custom_data", "savedExplosion");
            }
            return true;
        }
        
        public Object downgradeExplosion(final Map<String, Object> explosion, final boolean continueOnFail, final boolean move) {
            final Object name = explosion.get("shape");
            final boolean contains = Shape.ORDINALS.containsKey(TagBase.getValue(name));
            if (contains || continueOnFail) {
                if (move) {
                    final Object shape;
                    this.move(explosion, "shape", "Type", shape -> Byte.valueOf((byte)(contains ? ((byte)Shape.ORDINALS.get(shape)) : 0)));
                    this.move(explosion, "colors", "Colors");
                    this.move(explosion, "fade_colors", "FadeColors");
                    this.move(explosion, "has_trail", "Trail");
                    this.move(explosion, "has_twinkle", "Flicker");
                }
                else {
                    final Object shape = TagBase.getValue(explosion.get("shape"));
                    if (shape != null) {
                        explosion.put("shape", TagBase.newTag((byte)(contains ? ((byte)Shape.ORDINALS.get(shape)) : 0)));
                    }
                }
            }
            return contains ? null : name;
        }
        
        private enum Shape
        {
            SMALL_BALL, 
            LARGE_BALL, 
            STAR, 
            CREEPER, 
            BURST;
            
            static final Shape[] VALUES;
            static final Map<String, Byte> ORDINALS;
            
            static {
                VALUES = values();
                ORDINALS = new HashMap<String, Byte>();
                for (final Shape value2 : Shape.VALUES) {
                    Shape.ORDINALS.put(value2.name().toLowerCase(), (byte)value2.ordinal());
                }
            }
        }
    }
    
    public static class Fireworks extends FireworkExplosion
    {
        @Override
        public boolean upgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            List<Object> explosions;
            if (value.containsKey("explosions")) {
                explosions = TagList.getValue(value.get("explosions"));
            }
            else {
                explosions = new ArrayList<Object>();
            }
            for (final Object explosion : explosions) {
                this.upgradeExplosion(TagCompound.getValue(explosion), true);
            }
            final Object saved = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedExplosions");
            if (saved != null) {
                Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "savedExplosions");
                explosions.addAll(TagList.getValue(saved));
            }
            return true;
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            final List<Object> saved = new ArrayList<Object>();
            final List<Object> explosions = TagList.getValue(value.get("explosions"));
            final Iterator<Object> iterator2 = explosions.iterator();
            while (iterator2.hasNext()) {
                final Object explosion = iterator2.next();
                final Object result = this.downgradeExplosion(TagCompound.getValue(explosion), false, true);
                if (result != null) {
                    saved.add(explosion);
                    iterator2.remove();
                }
            }
            if (!saved.isEmpty()) {
                Rtag.INSTANCE.set(components, saved, "minecraft:custom_data", "savedExplosions");
            }
            return true;
        }
    }
    
    public static class Profile implements Transformation
    {
        @Override
        public boolean upgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            if (!value.containsKey("name") || ((String)TagBase.getValue(value.get("name"))).isBlank()) {
                value.put("name", TagBase.newTag("null"));
            }
            if (value.containsKey("properties")) {
                final List<Object> list = new ArrayList<Object>();
                final Map<String, Object> properties = TagCompound.getValue(value.get("properties"));
                for (final Map.Entry<String, Object> entry : properties.entrySet()) {
                    final boolean textures = entry.getKey().equals("textures");
                    for (final Object property : TagList.getValue(entry.getValue())) {
                        final Map<String, Object> propertyMap = TagCompound.getValue(property);
                        propertyMap.put("name", TagBase.newTag(entry.getKey()));
                        if (textures) {
                            this.move(propertyMap, "Value", "value");
                            this.move(propertyMap, "Signature", "signature");
                        }
                        list.add(property);
                    }
                }
                if (!list.isEmpty()) {
                    value.put("properties", TagList.newTag(list));
                }
                else {
                    value.remove("properties");
                }
            }
            return true;
        }
        
        @Override
        public boolean downgradeComponent(final Object components, final String id, final Map<String, Object> value) {
            if (value.containsKey("properties")) {
                final Map<String, Object> map2 = new HashMap<String, Object>();
                final List<Object> properties = TagList.getValue(value.get("properties"));
                final Iterator<Object> iterator2 = properties.iterator();
                while (iterator2.hasNext()) {
                    final Object property = iterator2.next();
                    final Map<String, Object> propertyMap = TagCompound.getValue(property);
                    final String name = (String)TagBase.getValue(propertyMap.get("name"));
                    propertyMap.remove("name");
                    if (name.equals("textures")) {
                        this.move(propertyMap, "value", "Value");
                        this.move(propertyMap, "signature", "Signature");
                    }
                    else {
                        Object list = map2.get(name);
                        if (list == null) {
                            list = TagList.newTag();
                            map2.put(name, list);
                        }
                        TagList.add(list, property);
                        iterator2.remove();
                    }
                }
                if (!properties.isEmpty()) {
                    map2.put("textures", value.get("properties"));
                }
                if (!map2.isEmpty()) {
                    value.put("properties", TagCompound.newTag(map2));
                }
                else {
                    value.remove("properties");
                }
            }
            return true;
        }
    }
    
    public static class BaseColor implements Transformation
    {
        @Override
        public boolean upgradeObject(final Object components, final String id, final Object value) {
            return Rtag.INSTANCE.set(components, Color.VALUES[(int)value].name().toLowerCase(), id);
        }
        
        @Override
        public boolean downgradeObject(final Object components, final String id, final Object value) {
            return Rtag.INSTANCE.set(components, Color.ORDINALS.get(value), id);
        }
    }
    
    public static class BannerPatterns implements Transformation
    {
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            for (final Object compound : value) {
                final Map<String, Object> map2 = TagCompound.getValue(compound);
                this.move(map2, "Pattern", "pattern", pattern -> Pattern.NAMES.get(pattern));
                this.move(map2, "Color", "color", color -> Color.VALUES[(int)color].name().toLowerCase());
            }
            final Object saved = Rtag.INSTANCE.getExact(components, "minecraft:custom_data", "savedPatterns");
            if (saved != null) {
                Rtag.INSTANCE.set(components, null, "minecraft:custom_data", "savedPatterns");
                value.addAll(TagList.getValue(saved));
            }
            return true;
        }
        
        @Override
        public boolean downgradeList(final Object components, final String id, final List<Object> value) {
            final List<Object> saved = new ArrayList<Object>();
            for (final Object compound : value) {
                final Map<String, Object> map2 = TagCompound.getValue(compound);
                final String name = (String)TagBase.getValue(map2.get("pattern"));
                if (Pattern.SHORT_NAMES.containsKey(name)) {
                    this.move(map2, "pattern", "Pattern", pattern -> Pattern.SHORT_NAMES.get(pattern));
                    this.move(map2, "color", "Color", color -> Color.ORDINALS.get(color));
                }
                else {
                    saved.add(compound);
                }
            }
            if (!saved.isEmpty()) {
                Rtag.INSTANCE.set(components, saved, "minecraft:custom_data", "savedPatterns");
            }
            return true;
        }
        
        private enum Pattern
        {
            BASE("b"), 
            SQUARE_BOTTOM_LEFT("bl"), 
            SQUARE_BOTTOM_RIGHT("br"), 
            SQUARE_TOP_LEFT("tl"), 
            SQUARE_TOP_RIGHT("tr"), 
            STRIPE_BOTTOM("bs"), 
            STRIPE_TOP("ts"), 
            STRIPE_LEFT("ls"), 
            STRIPE_RIGHT("rs"), 
            STRIPE_CENTER("cs"), 
            STRIPE_MIDDLE("ms"), 
            STRIPE_DOWNRIGHT("drs"), 
            STRIPE_DOWNLEFT("dls"), 
            SMALL_STRIPES("ss"), 
            CROSS("cr"), 
            STRAIGHT_CROSS("sc"), 
            TRIANGLE_BOTTOM("bt"), 
            TRIANGLE_TOP("tt"), 
            TRIANGLES_BOTTOM("bts"), 
            TRIANGLES_TOP("tts"), 
            DIAGONAL_LEFT("ld"), 
            DIAGONAL_UP_RIGHT("rd"), 
            DIAGONAL_UP_LEFT("lud"), 
            DIAGONAL_RIGHT("rud"), 
            CIRCLE("mc"), 
            RHOMBUS("mr"), 
            HALF_VERTICAL("vh"), 
            HALF_HORIZONTAL("hh"), 
            HALF_VERTICAL_RIGHT("vhr"), 
            HALF_HORIZONTAL_BOTTOM("hhb"), 
            BORDER("bo"), 
            CURLY_BORDER("cbo"), 
            GRADIENT("gra"), 
            GRADIENT_UP("gru"), 
            BRICKS("bri"), 
            GLOBE("glb"), 
            CREEPER("cre"), 
            SKULL("sku"), 
            FLOWER("flo"), 
            MOJANG("moj"), 
            PIGLIN("pig");
            
            static final Map<String, String> NAMES;
            static final Map<String, String> SHORT_NAMES;
            private final String shortName;
            
            private Pattern(final String shortName) {
                this.shortName = shortName;
            }
            
            public String getShortName() {
                return this.shortName;
            }
            
            static {
                NAMES = new HashMap<String, String>();
                SHORT_NAMES = new HashMap<String, String>();
                final Pattern[] values = values();
                for (int length = values.length, i = 0; i < length; ++i) {
                    final Pattern value2 = values[i];
                    final String name = "minecraft:" + value2.name().toLowerCase();
                    Pattern.NAMES.put(value2.getShortName(), name);
                    Pattern.SHORT_NAMES.put(name, value2.getShortName());
                }
            }
        }
    }
    
    public static class Container implements Transformation
    {
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            for (int i = 0; i < value.size(); ++i) {
                final Object item = value.get(i);
                final Map<String, Object> itemValue = TagCompound.getValue(item);
                final Map<String, Object> slot = new HashMap<String, Object>();
                final Number itemSlot = (Number)TagBase.getValue(itemValue.get("Slot"));
                if (itemSlot == null) {
                    value.remove(i);
                    ++i;
                }
                else {
                    slot.put("slot", TagBase.newTag(itemSlot.intValue()));
                    itemValue.remove("Slot");
                    slot.put("item", item);
                    value.set(i, TagCompound.newTag(slot));
                }
            }
            return true;
        }
        
        @Override
        public boolean downgradeList(final Object components, final String id, final List<Object> value) {
            for (int i = 0; i < value.size(); ++i) {
                final Object slot = value.get(i);
                final Map<String, Object> slotValue = TagCompound.getValue(slot);
                final Object item = slotValue.get("item");
                TagCompound.set(item, "Slot", TagBase.newTag(Integer.valueOf((int)TagBase.getValue(slotValue.get("slot"))).byteValue()));
                value.set(i, item);
            }
            return true;
        }
    }
    
    public static class Bees implements Transformation
    {
        @Override
        public boolean upgradeList(final Object components, final String id, final List<Object> value) {
            for (final Object bee : value) {
                final Map<String, Object> map2 = TagCompound.getValue(bee);
                this.move(map2, "EntityData", "entity_data");
                this.move(map2, "TicksInHive", "ticks_in_hive");
                this.move(map2, "MinOccupationTicks", "min_ticks_in_hive");
            }
            return true;
        }
        
        @Override
        public boolean downgradeList(final Object components, final String id, final List<Object> value) {
            for (final Object bee : value) {
                final Map<String, Object> map2 = TagCompound.getValue(bee);
                this.move(map2, "entity_data", "EntityData");
                this.move(map2, "ticks_in_hive", "TicksInHive");
                this.move(map2, "min_ticks_in_hive", "MinOccupationTicks");
            }
            return true;
        }
    }
    
    public static class Food implements Transformation
    {
        @Override
        public void upgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (to >= 21.02f && from < 21.02f && id.equals("minecraft:food")) {
                final Map<String, Object> food = TagCompound.getValue(component);
                final Object eatSeconds = food.remove("eat_seconds");
                if (eatSeconds != null) {
                    Rtag.INSTANCE.set(components, eatSeconds, "minecraft:consumable", "consume_seconds");
                }
                final Object usingConvertsTo = food.remove("using_converts_to");
                if (usingConvertsTo != null) {
                    TagCompound.set(components, "minecraft:use_remainder", usingConvertsTo);
                }
                final Object effects = food.remove("effects");
                if (effects != null) {
                    for (final Object effect : TagList.getValue(effects)) {
                        TagCompound.set(effect, "type", TagBase.newTag("apply_effects"));
                        Rtag.INSTANCE.add(effect, TagCompound.remove(effect, "effect"), "effects");
                    }
                    Rtag.INSTANCE.set(components, effects, "minecraft:consumable", "on_consume_effects");
                }
            }
        }
        
        @Override
        public void downgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (from >= 21.02f && to < 21.02f) {
                if (id.equals("minecraft:consumable")) {
                    final Map<String, Object> consumable = TagCompound.getValue(component);
                    final Object consumeSeconds = consumable.remove("consume_seconds");
                    if (consumeSeconds != null) {
                        Rtag.INSTANCE.set(components, consumeSeconds, "minecraft:food", "eat_seconds");
                    }
                    final Object onConsumeEffects = consumable.get("on_consume_effects");
                    if (onConsumeEffects != null) {
                        final Iterator<Object> iterator2 = TagList.getValue(onConsumeEffects).iterator();
                        while (iterator2.hasNext()) {
                            final Map<String, Object> effect = TagCompound.getValue(iterator2.next());
                            if (TagBase.getValue(effect.get("type")).equals("apply_effects")) {
                                iterator2.remove();
                                final Object probability = effect.get("probability");
                                for (final Object value2 : TagList.getValue(effect.get("effects"))) {
                                    Rtag.INSTANCE.add(components, Map.of(probability, Map.of("effect", value2)), "minecraft:food", "apply_effects");
                                }
                            }
                        }
                    }
                }
                if (id.equals("minecraft:use_remainder")) {
                    TagCompound.remove(components, id);
                    Rtag.INSTANCE.set(components, component, "minecraft:food", "using_converts_to");
                }
            }
        }
    }
    
    public static class DamageResistant implements Transformation
    {
        @Override
        public void upgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (to >= 21.02f && from < 21.02f && id.equals("minecraft:fire_resistant")) {
                TagCompound.remove(components, "minecraft:fire_resistant");
                Rtag.INSTANCE.set(components, "#minecraft:is_fire", "minecraft:damage_resistant", "types");
            }
        }
        
        @Override
        public void downgrade(final Object components, final String id, final Object component, final float from, final float to) {
            if (from >= 21.02f && to < 21.02f && id.equals("minecraft:damage_resistant") && "#minecraft:is_fire".equals(TagBase.getValue(TagCompound.get(component, "types")))) {
                TagCompound.remove(components, "minecraft:damage_resistant");
                TagCompound.set(components, "minecraft:fire_resistant", TagCompound.newTag());
            }
        }
    }
    
    private enum Color
    {
        WHITE, 
        ORANGE, 
        MAGENTA, 
        LIGHT_BLUE, 
        YELLOW, 
        LIME, 
        PINK, 
        GRAY, 
        LIGHT_GRAY, 
        CYAN, 
        PURPLE, 
        BLUE, 
        BROWN, 
        GREEN, 
        RED, 
        BLACK;
        
        static final Color[] VALUES;
        static final Map<String, Byte> ORDINALS;
        
        static {
            VALUES = values();
            ORDINALS = new HashMap<String, Byte>();
            for (final Color value2 : Color.VALUES) {
                Color.ORDINALS.put(value2.name().toLowerCase(), (byte)value2.ordinal());
            }
        }
    }
}
