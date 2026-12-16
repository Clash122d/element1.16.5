// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu;

import ru.cwcode.tkach.locale.platform.MiniLocale;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.wrapper.adventure.MiniMessageWrapper;
import ru.cwcode.tkach.locale.platform.MessagePreprocessor;

public class Utils
{
    public static final MessagePreprocessor MESSAGE_PREPROCESSOR;
    public static final MiniMessageWrapper MINI_MESSAGE_WRAPPER;
    
    public static Component deserialize(final String string, final Placeholders placeholders, final Audience viewer, final boolean disableItalic) {
        return Utils.MINI_MESSAGE_WRAPPER.deserialize(Utils.MESSAGE_PREPROCESSOR.preprocess(string, viewer), placeholders, disableItalic);
    }
    
    public static List<Component> deserialize(final List<String> strings, final Placeholders placeholders, final Audience viewer, final boolean disableItalic) {
        return Utils.MINI_MESSAGE_WRAPPER.deserialize(Utils.MESSAGE_PREPROCESSOR.preprocess((List)strings, viewer), placeholders, disableItalic);
    }
    
    static {
        MESSAGE_PREPROCESSOR = MiniLocale.getInstance().messagePreprocessor();
        MINI_MESSAGE_WRAPPER = MiniLocale.getInstance().miniMessageWrapper();
    }
}
