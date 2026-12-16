// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.lang;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.io.IOException;
import java.io.File;
import me.yic.xconomy.adapter.comp.CConfig;

public class LanguagesManager
{
    public static CConfig messageFile;
    
    public static void compare(final String lang, final File f) {
        LanguagesManager.messageFile = new CConfig("/lang", "/" + lang.toLowerCase() + ".yml");
        final List<String> messages = index();
        for (final String message : messages) {
            boolean renew = false;
            if (!MessagesManager.messageFile.contains(message)) {
                renew = true;
                MessagesManager.messageFile.createSection(message);
                MessagesManager.messageFile.set(message, LanguagesManager.messageFile.getString(message));
            }
            try {
                if (!renew) {
                    continue;
                }
                MessagesManager.messageFile.save(f);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private static List<String> index() {
        final List<String> ll = new ArrayList<String>();
        ll.add("prefix");
        ll.add("balance");
        ll.add("balance_other");
        ll.add("top_title");
        ll.add("sum_text");
        ll.add("top_text");
        ll.add("top_subtitle");
        ll.add("top_nodata");
        ll.add("top_out");
        ll.add("top_hidden");
        ll.add("top_displayed");
        ll.add("pay");
        ll.add("pay_receive");
        ll.add("pay_fail");
        ll.add("pay_self");
        ll.add("paytoggle_true");
        ll.add("paytoggle_false");
        ll.add("paytoggle_other_true");
        ll.add("paytoggle_other_false");
        ll.add("no_account");
        ll.add("invalid_amount");
        ll.add("over_maxnumber");
        ll.add("over_maxnumber_receive");
        ll.add("money_give");
        ll.add("money_give_receive");
        ll.add("money_take");
        ll.add("money_take_fail");
        ll.add("money_take_receive");
        ll.add("money_set");
        ll.add("money_set_receive");
        ll.add("no_receive_permission");
        ll.add("no_permission");
        ll.add("no_data");
        ll.add("delete_data");
        ll.add("delete_data_admin");
        ll.add("global_permissions_change");
        ll.add("personal_permissions_change");
        ll.add("help_title_full");
        ll.add("help1");
        ll.add("help2");
        ll.add("help3");
        ll.add("help4");
        ll.add("help5");
        ll.add("help6");
        ll.add("help7");
        ll.add("help8");
        ll.add("help9");
        ll.add("help10");
        ll.add("help11");
        ll.add("help12");
        ll.add("help13");
        ll.add("help14");
        return ll;
    }
    
    public static void translateFile(final String string, final File file) {
        try {
            final FileOutputStream f = new FileOutputStream(file, true);
            f.write(string.getBytes());
            f.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void translatorName(final File file) {
        final String ta = LanguagesManager.messageFile.getString("translation_authors");
        if (!ta.equalsIgnoreCase("") && !ta.equalsIgnoreCase("none")) {
            translateFile("#========== Translation_authors - " + ta + " ==========", file);
        }
    }
}
