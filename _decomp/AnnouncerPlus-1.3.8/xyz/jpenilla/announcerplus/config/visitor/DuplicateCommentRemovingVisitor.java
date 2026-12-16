// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config.visitor;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationVisitor;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0003j\u0002`\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/config/visitor/DuplicateCommentRemovingVisitor;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationVisitor$Stateless;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "Ljava/lang/Exception;", "<init>", "()V", "knownComments", "Ljava/util/HashSet;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "", "", "enterNode", "", "node", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "AnnouncerPlus" })
public final class DuplicateCommentRemovingVisitor implements ConfigurationVisitor.Stateless<Exception>
{
    @NotNull
    private final HashSet<Pair<Object, String>> knownComments;
    
    public DuplicateCommentRemovingVisitor() {
        this.knownComments = new HashSet<Pair<Object, String>>();
    }
    
    @Override
    public void enterNode(@NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        final CommentedConfigurationNode commentedConfigurationNode = (node instanceof CommentedConfigurationNode) ? ((CommentedConfigurationNode)node) : null;
        if (commentedConfigurationNode == null) {
            return;
        }
        final CommentedConfigurationNode commented = commentedConfigurationNode;
        final Object key = commented.key();
        if (key == null) {
            return;
        }
        final String comment = commented.comment();
        if (comment == null) {
            return;
        }
        final Pair pair = new Pair(key, comment);
        if (this.knownComments.contains(pair)) {
            commented.comment(null);
        }
        else {
            this.knownComments.add(pair);
        }
    }
}
