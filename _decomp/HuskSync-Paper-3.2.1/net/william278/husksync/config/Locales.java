// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.config;

import java.util.HashMap;
import net.william278.husksync.libraries.paginedown.ListOptions;
import java.util.Arrays;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Function;
import net.william278.husksync.libraries.commons.text.StringEscapeUtils;
import java.util.Optional;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.Map;
import net.william278.husksync.libraries.annotaml.YamlFile;

@YamlFile(rootedMap = true, header = """
                                     \u250f\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2513
                                     \u2503       HuskSync Locales       \u2503
                                     \u2503    Developed by William278   \u2503
                                     \u2523\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u251b
                                     \u2523\u2578 See plugin about menu for international locale credits
                                     \u2523\u2578 Formatted in MineDown: https://github.com/Phoenix616/MineDown
                                     \u2517\u2578 Translate HuskSync: https://william278.net/docs/husksync/translations""")
public class Locales
{
    @NotNull
    public Map<String, String> rawLocales;
    
    public Optional<String> getRawLocale(@NotNull final String localeId) {
        return Optional.ofNullable(this.rawLocales.get(localeId)).map((Function<? super String, ? extends String>)StringEscapeUtils::unescapeJava);
    }
    
    public Optional<String> getRawLocale(@NotNull final String localeId, @NotNull final String... replacements) {
        return this.getRawLocale(localeId).map(locale -> this.applyReplacements(locale, replacements));
    }
    
    public Optional<MineDown> getLocale(@NotNull final String localeId) {
        return this.getRawLocale(localeId).map((Function<? super String, ? extends MineDown>)MineDown::new);
    }
    
    public Optional<MineDown> getLocale(@NotNull final String localeId, @NotNull final String... replacements) {
        return this.getRawLocale(localeId, (String[])Arrays.stream(replacements).map((Function<? super String, ?>)Locales::escapeMineDown).toArray(String[]::new)).map((Function<? super String, ? extends MineDown>)MineDown::new);
    }
    
    @NotNull
    private String applyReplacements(@NotNull String rawLocale, @NotNull final String... replacements) {
        int replacementIndexer = 1;
        for (int length = replacements.length, i = 0; i < length; ++i) {
            final String replacement = replacements[i];
            final String replacementString = "%" + replacementIndexer;
            rawLocale = rawLocale.replace(replacementString, replacement);
            ++replacementIndexer;
        }
        return rawLocale;
    }
    
    @NotNull
    public static String escapeMineDown(@NotNull final String string) {
        final StringBuilder value = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            final char c = string.charAt(i);
            final boolean isEscape = c == '\\';
            final boolean isColorCode = i + 1 < string.length() && (c == '§' || c == '&');
            final boolean isEvent = c == '[' || c == ']' || c == '(' || c == ')';
            if (isEscape || isColorCode || isEvent) {
                value.append('\\');
            }
            value.append(c);
        }
        return value.toString();
    }
    
    @NotNull
    public static String truncate(@NotNull final String string, final int length) {
        if (string.length() > length) {
            return string.substring(0, length);
        }
        return string;
    }
    
    @NotNull
    public ListOptions.Builder getBaseChatList(final int itemsPerPage) {
        return new ListOptions.Builder().setFooterFormat(this.getRawLocale("list_footer", "%previous_page_button%", "%current_page%", "%total_pages%", "%next_page_button%", "%page_jumpers%").orElse("")).setNextButtonFormat(this.getRawLocale("list_next_page_button", "%next_page_index%", "%command%").orElse("")).setPreviousButtonFormat(this.getRawLocale("list_previous_page_button", "%previous_page_index%", "%command%").orElse("")).setPageJumpersFormat(this.getRawLocale("list_page_jumpers", "%page_jump_buttons%").orElse("")).setPageJumperPageFormat(this.getRawLocale("list_page_jumper_button", "%target_page_index%", "%command%").orElse("")).setPageJumperCurrentPageFormat(this.getRawLocale("list_page_jumper_current_page", "%current_page%").orElse("")).setPageJumperPageSeparator(this.getRawLocale("list_page_jumper_separator").orElse("")).setPageJumperGroupSeparator(this.getRawLocale("list_page_jumper_group_separator").orElse("")).setItemsPerPage(itemsPerPage).setEscapeItemsMineDown(false).setSpaceAfterHeader(false).setSpaceBeforeFooter(false);
    }
    
    public Locales() {
        this.rawLocales = new HashMap<String, String>();
    }
    
    public enum NotificationSlot
    {
        ACTION_BAR, 
        CHAT, 
        TOAST, 
        NONE;
    }
}
