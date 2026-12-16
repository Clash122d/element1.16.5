// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import net.william278.husksync.user.CommandUser;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;
import net.william278.husksync.HuskSync;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.paginedown.PaginatedList;

public class DataSnapshotList
{
    private static final String[] CIRCLED_NUMBER_ICONS;
    @NotNull
    private final PaginatedList paginatedList;
    
    private DataSnapshotList(@NotNull final List<DataSnapshot.Packed> snapshots, @NotNull final User dataOwner, @NotNull final HuskSync plugin) {
        final AtomicInteger snapshotNumber = new AtomicInteger(1);
        this.paginatedList = PaginatedList.of(snapshots.stream().map(snapshot -> plugin.getLocales().getRawLocale("data_list_item", getNumberIcon(snapshotNumber.getAndIncrement()), dataOwner.getUsername(), snapshot.getId().toString(), snapshot.getShortId(), snapshot.isPinned() ? "\u203b" : "  ", snapshot.getTimestamp().format(DateTimeFormatter.ofPattern("dd/MM/yyyy, HH:mm")), snapshot.getTimestamp().format(DateTimeFormatter.ofPattern("MMM dd yyyy, HH:mm:ss.SSS")), snapshot.getSaveCause().getLocale(plugin), String.format("%.2fKiB", snapshot.getFileSize(plugin) / 1024.0f)).orElse("\u2022 " + String.valueOf(snapshot.getId()))).toList(), plugin.getLocales().getBaseChatList(6).setHeaderFormat(plugin.getLocales().getRawLocale("data_list_title", dataOwner.getUsername(), "%first_item_on_page_index%", "%last_item_on_page_index%", "%total_items%").orElse("")).setCommand("/husksync:userdata list " + dataOwner.getUsername()).build());
    }
    
    @NotNull
    public static DataSnapshotList create(@NotNull final List<DataSnapshot.Packed> snapshots, @NotNull final User user, @NotNull final HuskSync plugin) {
        return new DataSnapshotList(snapshots, user, plugin);
    }
    
    private static String getNumberIcon(final int number) {
        if (number < 1 || number > 20) {
            return String.valueOf(number);
        }
        return DataSnapshotList.CIRCLED_NUMBER_ICONS[number - 1];
    }
    
    public void displayPage(@NotNull final CommandUser onlineUser, final int page) {
        onlineUser.sendMessage(this.paginatedList.getNearestValidPage(page));
    }
    
    static {
        CIRCLED_NUMBER_ICONS = "\u2460\u2461\u2462\u2463\u2464\u2465\u2466\u2467\u2468\u2469\u246a\u246b\u246c\u246d\u246e\u246f\u2470\u2471\u2472\u2473".split("");
    }
}
