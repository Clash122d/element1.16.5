// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Table;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import ru.abstractcoder.abstractcooldown.handle.ProcessableCommand;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.HashBasedTable;
import java.lang.reflect.Type;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.reflect.TypeToken;
import ru.elementcraft.commons.__libraries__.com.google.gson.GsonBuilder;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.io.File;
import ru.abstractcoder.abstractcooldown.yml.MainConfig;

public class CooldownRepository
{
    private final CooldownStorage cooldownStorage;
    private final MainConfig mainConfig;
    private final File cdFile;
    private final Gson gson;
    
    CooldownRepository(final CooldownStorage cooldownStorage, final MainConfig mainConfig, final File cdFile) {
        this.gson = new GsonBuilder().create();
        this.cooldownStorage = cooldownStorage;
        this.mainConfig = mainConfig;
        this.cdFile = cdFile;
        if (cdFile.length() == 0L) {
            return;
        }
        final Type type = new TypeToken<Map<UUID, Map<String, Long>>>() {}.getType();
        Map<UUID, Map<String, Long>> tempMap;
        try {
            tempMap = (Map)this.gson.fromJson(new String(Files.readAllBytes(cdFile.toPath())), type);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return;
        }
        tempMap.forEach((uuid, map) -> map.forEach((cmd, time) -> cooldownStorage.getCooldownTable().put((Object)uuid, (Object)cmd, (Object)new CooldownImpl(time + System.currentTimeMillis()))));
    }
    
    public void saveRequiredCooldowns() {
        final Table<UUID, String, Long> saveRequiredTable = (Table<UUID, String, Long>)HashBasedTable.create();
        final Map<String, Map<UUID, Cooldown>> columnMap = this.cooldownStorage.getCooldownTable().columnMap();
        final Stream<Object> map = this.mainConfig.getProcessableCommandSet().stream().filter(ProcessableCommand::isSaveOnStop).map((Function<? super Object, ?>)ProcessableCommand::getLabel);
        final Map<String, Map<UUID, Cooldown>> obj = columnMap;
        Objects.requireNonNull(obj);
        map.filter(obj::containsKey).forEach(cmd -> columnMap.get(cmd).forEach((uuid, cooldown) -> {
            if (!cooldown.isExpire()) {
                saveRequiredTable.put((Object)uuid, (Object)cmd, (Object)cooldown.getTimeLeft());
            }
        }));
        try {
            Files.write(this.cdFile.toPath(), this.gson.toJson((Object)saveRequiredTable.rowMap()).getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
}
