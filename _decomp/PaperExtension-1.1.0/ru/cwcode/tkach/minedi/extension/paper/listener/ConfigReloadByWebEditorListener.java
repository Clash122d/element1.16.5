// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.listener;

import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;
import ru.cwcode.tkach.config.webeditor.PaperStarter;
import ru.cwcode.tkach.minedi.DiApplication;

public class ConfigReloadByWebEditorListener
{
    public ConfigReloadByWebEditorListener(final DiApplication application) {
        PaperStarter.INSTANCE.addReloadListener((previous, newConfig) -> {
            application.getLogger().info("%s updated by web editor".formatted(previous.getClass()));
            application.getContainer().recreate(previous.getClass(), newConfig);
        });
    }
}
