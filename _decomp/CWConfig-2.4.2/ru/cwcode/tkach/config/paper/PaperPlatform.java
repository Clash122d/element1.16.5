// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper;

import ru.cwcode.tkach.locale.paper.old.MiniLocaleOld;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.paper.modern.MiniLocaleNew;
import ru.cwcode.cwutils.server.PaperServerUtils;
import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.cwutils.l10n.L10nPlatform;
import ru.cwcode.cwutils.l10n.L10n;
import ru.cwcode.cwutils.l10n.PaperL10nPlatform;
import org.bukkit.plugin.java.JavaPlugin;

public final class PaperPlatform extends JavaPlugin
{
    public void onLoad() {
        ServerPlatform.l10n = new L10n((L10nPlatform)new PaperL10nPlatform((JavaPlugin)this, this.getFile()));
        if (PaperServerUtils.isVersionGreater("1.17.1")) {
            MiniLocale.setInstance(new MiniLocaleNew());
        }
        else {
            MiniLocale.setInstance(new MiniLocaleOld());
        }
    }
}
