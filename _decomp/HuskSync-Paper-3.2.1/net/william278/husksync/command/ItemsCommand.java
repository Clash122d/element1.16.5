// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.william278.husksync.libraries.annotations.Nullable;
import java.util.function.Function;
import net.william278.husksync.data.DataSnapshot;
import java.util.UUID;
import java.util.Optional;
import net.william278.husksync.user.User;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.user.CommandUser;
import java.util.Map;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class ItemsCommand extends Command implements TabProvider
{
    protected ItemsCommand(@NotNull final HuskSync plugin, @NotNull final List<String> aliases) {
        super(aliases.get(0), aliases.subList(1, aliases.size()), "<player> [version_uuid]", plugin);
        this.setOperatorCommand(true);
        this.addAdditionalPermissions(Map.of("edit", true));
    }
    
    @Override
    public void execute(@NotNull final CommandUser executor, @NotNull final String[] args) {
        if (!(executor instanceof OnlineUser)) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_in_game_command_only");
            Objects.requireNonNull(executor);
            locale.ifPresent(executor::sendMessage);
            return;
        }
        final OnlineUser player = (OnlineUser)executor;
        final Optional<User> optionalUser = this.parseStringArg(args, 0).flatMap(name -> this.plugin.getDatabase().getUserByName(name));
        if (optionalUser.isEmpty()) {
            final Optional<MineDown> locale2 = this.plugin.getLocales().getLocale((args.length >= 1) ? "error_invalid_player" : "error_invalid_syntax", this.getUsage());
            final OnlineUser obj = player;
            Objects.requireNonNull(obj);
            locale2.ifPresent(obj::sendMessage);
            return;
        }
        final User user = optionalUser.get();
        this.parseUUIDArg(args, 1).ifPresentOrElse(version -> this.showSnapshotItems(player, user, version), () -> this.showLatestItems(player, user));
    }
    
    private void showLatestItems(@NotNull final OnlineUser viewer, @NotNull final User user) {
        this.plugin.getRedisManager().getUserData(user.getUuid(), user).thenAccept(data -> data.or(() -> this.plugin.getDatabase().getLatestSnapshot(user)).ifPresentOrElse(snapshot -> this.showItems(viewer, snapshot.unpack(this.plugin), user, viewer.hasPermission(this.getPermission("edit"))), () -> {
            this.plugin.getLocales().getLocale("error_no_data_to_display");
            Objects.requireNonNull(viewer);
            final Optional<MineDown> optional;
            optional.ifPresent(viewer::sendMessage);
        }));
    }
    
    private void showSnapshotItems(@NotNull final OnlineUser viewer, @NotNull final User user, @NotNull final UUID version) {
        this.plugin.getDatabase().getSnapshot(user, version).ifPresentOrElse(snapshot -> this.showItems(viewer, snapshot.unpack(this.plugin), user, false), () -> {
            this.plugin.getLocales().getLocale("error_invalid_version_uuid");
            Objects.requireNonNull(viewer);
            final Optional<MineDown> optional;
            optional.ifPresent(viewer::sendMessage);
        });
    }
    
    protected abstract void showItems(@NotNull final OnlineUser p0, @NotNull final DataSnapshot.Unpacked p1, @NotNull final User p2, final boolean p3);
    
    @Nullable
    @Override
    public List<String> suggest(@NotNull final CommandUser executor, @NotNull final String[] args) {
        return switch (args.length) {
            case 0,  1 -> this.plugin.getOnlineUsers().stream().map((Function<? super Object, ? extends String>)User::getUsername).toList();
            default -> null;
        };
    }
}
