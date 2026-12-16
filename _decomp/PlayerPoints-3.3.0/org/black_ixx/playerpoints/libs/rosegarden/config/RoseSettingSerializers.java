// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.List;
import org.bukkit.Material;

public final class RoseSettingSerializers
{
    public static final RoseSettingSerializer<Boolean> BOOLEAN;
    public static final RoseSettingSerializer<Integer> INTEGER;
    public static final RoseSettingSerializer<Long> LONG;
    public static final RoseSettingSerializer<Short> SHORT;
    public static final RoseSettingSerializer<Byte> BYTE;
    public static final RoseSettingSerializer<Double> DOUBLE;
    public static final RoseSettingSerializer<Float> FLOAT;
    public static final RoseSettingSerializer<Character> CHAR;
    public static final RoseSettingSerializer<CommentedConfigurationSection> SECTION;
    public static final RoseSettingSerializer<String> STRING;
    public static final RoseSettingSerializer<Material> MATERIAL;
    public static final RoseSettingSerializer<List<Boolean>> BOOLEAN_LIST;
    public static final RoseSettingSerializer<List<Long>> LONG_LIST;
    public static final RoseSettingSerializer<List<Short>> SHORT_LIST;
    public static final RoseSettingSerializer<List<Byte>> BYTE_LIST;
    public static final RoseSettingSerializer<List<Double>> DOUBLE_LIST;
    public static final RoseSettingSerializer<List<Float>> FLOAT_LIST;
    public static final RoseSettingSerializer<List<Character>> CHAR_LIST;
    public static final RoseSettingSerializer<List<String>> STRING_LIST;
    public static final RoseSettingSerializer<List<Material>> MATERIAL_LIST;
    
    private RoseSettingSerializers() {
    }
    
    public static <T, M> RoseSettingSerializer<T> createMapped(final RoseSettingSerializer<M> baseSerializer, final Function<T, M> toMapped, final Function<M, T> fromMapped) {
        return new RoseSettingSerializer<T>() {
            @Override
            public T read(final CommentedConfigurationSection config, final String setting) {
                final M value = baseSerializer.read(config, setting);
                if (value == null) {
                    return null;
                }
                return fromMapped.apply(value);
            }
            
            @Override
            public void write(final CommentedConfigurationSection config, final String key, final T value, final String... comments) {
                final M toWrite = toMapped.apply(value);
                if (toWrite != null) {
                    config.set(key, toWrite, comments);
                }
            }
        };
    }
    
    static {
        BOOLEAN = CommentedConfigurationSection::getBoolean;
        INTEGER = CommentedConfigurationSection::getInt;
        LONG = CommentedConfigurationSection::getLong;
        SHORT = ((config, setting) -> Short.valueOf((short)config.getInt(setting)));
        BYTE = ((config, setting) -> Byte.valueOf((byte)config.getInt(setting)));
        DOUBLE = CommentedConfigurationSection::getDouble;
        FLOAT = ((config, setting) -> Float.valueOf((float)config.getDouble(setting)));
        CHAR = ((config, setting) -> {
            final String value = config.getString(setting);
            if (value == null || value.isEmpty()) {
                return Character.valueOf(' ');
            }
            else {
                return Character.valueOf(value.charAt(0));
            }
        });
        SECTION = new RoseSettingSerializer<CommentedConfigurationSection>() {
            @Override
            public CommentedConfigurationSection read(final CommentedConfigurationSection config, final String setting) {
                return config.getConfigurationSection(setting);
            }
            
            @Override
            public void write(final CommentedConfigurationSection config, final String key, final CommentedConfigurationSection value, final String... comments) {
                config.addPathedComments(key, comments);
            }
        };
        STRING = CommentedConfigurationSection::getString;
        MATERIAL = createMapped(RoseSettingSerializers.STRING, Enum::name, Material::matchMaterial);
        BOOLEAN_LIST = CommentedConfigurationSection::getBooleanList;
        LONG_LIST = CommentedConfigurationSection::getLongList;
        SHORT_LIST = CommentedConfigurationSection::getShortList;
        BYTE_LIST = CommentedConfigurationSection::getByteList;
        DOUBLE_LIST = CommentedConfigurationSection::getDoubleList;
        FLOAT_LIST = CommentedConfigurationSection::getFloatList;
        CHAR_LIST = CommentedConfigurationSection::getCharacterList;
        STRING_LIST = CommentedConfigurationSection::getStringList;
        MATERIAL_LIST = createMapped(RoseSettingSerializers.STRING_LIST, x -> x.stream().map(Enum::name).collect(Collectors.toList()), x -> x.stream().map(Material::matchMaterial).filter(Objects::nonNull).collect(Collectors.toList()));
    }
}
