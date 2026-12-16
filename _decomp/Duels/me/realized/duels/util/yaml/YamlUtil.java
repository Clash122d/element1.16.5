// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.yaml;

import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.nodes.Tag;
import org.bukkit.configuration.file.YamlConstructor;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.constructor.BaseConstructor;
import org.bukkit.configuration.file.YamlRepresenter;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

public final class YamlUtil
{
    private static final Yaml BUKKIT_YAML;
    private static final Yaml YAML;
    
    private YamlUtil() {
    }
    
    public static String yamlDump(final Object object) {
        return YamlUtil.YAML.dump(object);
    }
    
    public static String bukkitYamlDump(final Object object) {
        return YamlUtil.BUKKIT_YAML.dump(object);
    }
    
    public static <T> T yamlLoad(final String yaml) {
        return (T)YamlUtil.YAML.load(yaml);
    }
    
    public static <T> T bukkitYamlLoad(final String yaml) {
        return (T)YamlUtil.BUKKIT_YAML.load(yaml);
    }
    
    public static <T> T yamlLoadAs(final String yaml, final Class<T> type) {
        return (T)YamlUtil.YAML.loadAs(yaml, (Class)type);
    }
    
    public static <T> T bukkitYamlLoadAs(final String yaml, final Class<T> type) {
        return (T)YamlUtil.BUKKIT_YAML.loadAs(yaml, (Class)type);
    }
    
    static {
        final DumperOptions options = new DumperOptions();
        options.setIndent(2);
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        final Representer yamlRepresenter = (Representer)new YamlRepresenter();
        yamlRepresenter.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        BUKKIT_YAML = new Yaml((BaseConstructor)new YamlBukkitConstructor(), yamlRepresenter, options);
        YAML = new Yaml(options);
    }
    
    private static class YamlBukkitConstructor extends YamlConstructor
    {
        public YamlBukkitConstructor() {
            this.yamlConstructors.put(new Tag("tag:yaml.org,2002:org.bukkit.inventory.ItemStack"), this.yamlConstructors.get(Tag.MAP));
        }
    }
}
