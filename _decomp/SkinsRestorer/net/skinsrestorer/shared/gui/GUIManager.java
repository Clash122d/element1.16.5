// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.gui;

import java.util.Map;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shared.listeners.event.ClickEventInfo;
import java.util.function.Consumer;

public interface GUIManager<T>
{
    T createGUI(final Consumer<ClickEventInfo> callback, final SRForeign player, final int page, final Map<String, String> skins);
}
