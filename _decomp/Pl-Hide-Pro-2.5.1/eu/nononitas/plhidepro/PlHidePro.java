// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro;

import eu.nononitas.plhidepro.api.PlHideAPI;
import java.util.Iterator;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import eu.nononitas.plhidepro.a.a;

public class PlHidePro
{
    public static final String a = "§3Pl§7-§3Hide§7-§6Pro §8\u258e §r";
    private static final a b;
    public static String NONCE;
    public static String USER;
    public static String RESOURCE_ID;
    private static b c;
    
    public static a a() {
        return PlHidePro.b;
    }
    
    public static String a(String replace) {
        final Pattern compile = Pattern.compile("#[a-fA-F0-9]{6}");
        for (Matcher matcher = compile.matcher(replace); matcher.find(); matcher = compile.matcher(replace)) {
            final String substring = replace.substring(matcher.start(), matcher.end());
            final char[] charArray = substring.replace("#", "§x").toCharArray();
            final StringBuilder sb = new StringBuilder();
            final char[] array = charArray;
            for (int length = array.length, i = 0; i < length; ++i) {
                sb.append("§").append(array[i]);
            }
            replace = replace.replace(substring, sb.toString());
        }
        final char[] charArray2 = replace.toCharArray();
        for (int j = 0; j < charArray2.length - 1; ++j) {
            if (charArray2[j] == '&' && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(charArray2[j + 1]) > -1) {
                charArray2[j] = '§';
                charArray2[j + 1] = Character.toLowerCase(charArray2[j + 1]);
            }
        }
        return new String(charArray2);
    }
    
    public static RootCommandNode<?> a(final RootCommandNode<?> rootCommandNode) {
        final RootCommandNode rootCommandNode2 = new RootCommandNode();
        final Iterator iterator = rootCommandNode.getChildren().iterator();
        while (iterator.hasNext()) {
            rootCommandNode2.addChild((CommandNode)iterator.next());
        }
        return (RootCommandNode<?>)rootCommandNode2;
    }
    
    public static b b() {
        return PlHidePro.c;
    }
    
    public static void a(final b c) {
        PlHidePro.c = c;
    }
    
    static {
        b = (a)PlHideAPI.getPlayerManager();
        PlHidePro.NONCE = "-868846686";
        PlHidePro.USER = "1132902";
        PlHidePro.RESOURCE_ID = "77112";
    }
}
