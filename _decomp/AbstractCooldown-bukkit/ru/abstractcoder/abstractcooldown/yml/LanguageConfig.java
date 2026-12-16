// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.yml;

import java.text.MessageFormat;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.abstractcoder.abstractcooldown.util.ColorUtils;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Map;

public class LanguageConfig extends YmlConfig
{
    private Map<String, String> messageMap;
    
    public LanguageConfig(final JavaPlugin plugin) {
        super(plugin, "language", true);
        this.update();
    }
    
    @Override
    public void reload() {
        super.reload();
        this.update();
    }
    
    private void update() {
        final Stream stream = this.yml.getKeys(false).stream();
        final YamlConfiguration yml = this.yml;
        Objects.requireNonNull(yml);
        this.messageMap = (Map<String, String>)stream.filter(yml::isString).collect(Collectors.toMap((Function<? super Object, ?>)Function.identity(), s -> ColorUtils.color(this.yml.getString(s))));
    }
    
    public String getMsg(final String path, final boolean needPrefix, final String... replacements) {
        String msg = this.messageMap.get(path);
        if (replacements.length > 0) {
            msg = MessageFormat.format(msg, (Object[])replacements);
        }
        if (needPrefix) {
            msg = (String)this.messageMap.get("prefix") + msg;
        }
        return msg;
    }
}
