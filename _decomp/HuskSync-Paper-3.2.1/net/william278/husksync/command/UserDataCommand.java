// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.william278.husksync.data.Data;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.function.Function;
import java.util.logging.Level;
import net.william278.husksync.util.DataDumper;
import net.william278.husksync.data.DataSnapshot;
import java.util.UUID;
import net.william278.husksync.util.DataSnapshotList;
import net.william278.husksync.util.DataSnapshotOverview;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Optional;
import net.william278.husksync.user.User;
import java.util.Locale;
import net.william278.husksync.user.CommandUser;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;
import java.util.Map;

public class UserDataCommand extends Command implements TabProvider
{
    private static final Map<String, Boolean> SUB_COMMANDS;
    
    public UserDataCommand(@NotNull final HuskSync plugin) {
        super("userdata", List.of("playerdata"), String.format("<%s> [username] [version_uuid]", String.join("/", UserDataCommand.SUB_COMMANDS.keySet())), plugin);
        this.setOperatorCommand(true);
        this.addAdditionalPermissions(UserDataCommand.SUB_COMMANDS);
    }
    
    @Override
    public void execute(@NotNull final CommandUser executor, @NotNull final String[] args) {
        final String subCommand = this.parseStringArg(args, 0).orElse("view").toLowerCase(Locale.ENGLISH);
        final Optional<User> optionalUser = this.parseStringArg(args, 1).flatMap(name -> this.plugin.getDatabase().getUserByName(name)).or(() -> this.parseStringArg(args, 0).flatMap(name -> this.plugin.getDatabase().getUserByName(name))).or(() -> {
            Object o;
            if (args.length < 2 && executor instanceof User) {
                final User userExecutor = (User)executor;
                o = Optional.of(userExecutor);
            }
            else {
                o = Optional.empty();
            }
            return o;
        });
        final Optional<UUID> optionalUuid = this.parseUUIDArg(args, 2).or(() -> this.parseUUIDArg(args, 1));
        if (optionalUser.isEmpty()) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_invalid_player");
            Objects.requireNonNull(executor);
            locale.ifPresent(executor::sendMessage);
            return;
        }
        final User user = optionalUser.get();
        final String s = subCommand;
        switch (s) {
            case "view": {
                final UUID version;
                final DataSnapshot.Packed data;
                optionalUuid.ifPresentOrElse(version -> this.plugin.getDatabase().getSnapshot(user, version).ifPresentOrElse(data -> DataSnapshotOverview.of(data.unpack(this.plugin), data.getFileSize(this.plugin), user, this.plugin).show(executor), () -> {
                    this.plugin.getLocales().getLocale("error_invalid_version_uuid");
                    Objects.requireNonNull(executor);
                    final Optional<MineDown> optional;
                    optional.ifPresent(executor::sendMessage);
                }), () -> this.plugin.getDatabase().getLatestSnapshot(user).ifPresentOrElse(data -> DataSnapshotOverview.of(data.unpack(this.plugin), data.getFileSize(this.plugin), user, this.plugin).show(executor), () -> {
                    this.plugin.getLocales().getLocale("error_no_data_to_display");
                    Objects.requireNonNull(executor);
                    final Optional<MineDown> optional2;
                    optional2.ifPresent(executor::sendMessage);
                }));
                break;
            }
            case "list": {
                final List<DataSnapshot.Packed> dataList = this.plugin.getDatabase().getAllSnapshots(user);
                if (dataList.isEmpty()) {
                    final Optional<MineDown> locale2 = this.plugin.getLocales().getLocale("error_no_data_to_display");
                    Objects.requireNonNull(executor);
                    locale2.ifPresent(executor::sendMessage);
                    return;
                }
                DataSnapshotList.create(dataList, user, this.plugin).displayPage(executor, this.parseIntArg(args, 2).or(() -> this.parseIntArg(args, 1)).orElse(1));
                break;
            }
            case "delete": {
                if (optionalUuid.isEmpty()) {
                    final Optional<MineDown> locale3 = this.plugin.getLocales().getLocale("error_invalid_syntax", "/userdata delete <username> <version_uuid>");
                    Objects.requireNonNull(executor);
                    locale3.ifPresent(executor::sendMessage);
                    return;
                }
                final UUID version = optionalUuid.get();
                if (!this.plugin.getDatabase().deleteSnapshot(user, version)) {
                    final Optional<MineDown> locale4 = this.plugin.getLocales().getLocale("error_invalid_version_uuid");
                    Objects.requireNonNull(executor);
                    locale4.ifPresent(executor::sendMessage);
                    return;
                }
                final Optional<MineDown> locale5 = this.plugin.getLocales().getLocale("data_deleted", version.toString().split("-")[0], version.toString(), user.getUsername(), user.getUuid().toString());
                Objects.requireNonNull(executor);
                locale5.ifPresent(executor::sendMessage);
                break;
            }
            case "restore": {
                if (optionalUuid.isEmpty()) {
                    final Optional<MineDown> locale6 = this.plugin.getLocales().getLocale("error_invalid_syntax", "/userdata restore <username> <version_uuid>");
                    Objects.requireNonNull(executor);
                    locale6.ifPresent(executor::sendMessage);
                    return;
                }
                final Optional<DataSnapshot.Packed> optionalData = this.plugin.getDatabase().getSnapshot(user, optionalUuid.get());
                if (optionalData.isEmpty()) {
                    final Optional<MineDown> locale7 = this.plugin.getLocales().getLocale("error_invalid_version_uuid");
                    Objects.requireNonNull(executor);
                    locale7.ifPresent(executor::sendMessage);
                    return;
                }
                final DataSnapshot.Packed data = optionalData.get().copy();
                data.edit(this.plugin, unpacked -> {
                    unpacked.getHealth().ifPresent(status -> status.setHealth(Math.max(1.0, status.getHealth())));
                    unpacked.setSaveCause(DataSnapshot.SaveCause.BACKUP_RESTORE);
                    unpacked.setPinned(this.plugin.getSettings().doAutoPin(DataSnapshot.SaveCause.BACKUP_RESTORE));
                    return;
                });
                this.plugin.getDatabase().addSnapshot(user, data);
                this.plugin.getRedisManager().sendUserDataUpdate(user, data);
                final Optional<MineDown> locale8 = this.plugin.getLocales().getLocale("data_restored", user.getUsername(), user.getUuid().toString(), data.getShortId(), data.getId().toString());
                Objects.requireNonNull(executor);
                locale8.ifPresent(executor::sendMessage);
                break;
            }
            case "pin": {
                if (optionalUuid.isEmpty()) {
                    final Optional<MineDown> locale9 = this.plugin.getLocales().getLocale("error_invalid_syntax", "/userdata pin <username> <version_uuid>");
                    Objects.requireNonNull(executor);
                    locale9.ifPresent(executor::sendMessage);
                    return;
                }
                final Optional<DataSnapshot.Packed> optionalData = this.plugin.getDatabase().getSnapshot(user, optionalUuid.get());
                if (optionalData.isEmpty()) {
                    final Optional<MineDown> locale10 = this.plugin.getLocales().getLocale("error_invalid_version_uuid");
                    Objects.requireNonNull(executor);
                    locale10.ifPresent(executor::sendMessage);
                    return;
                }
                final DataSnapshot.Packed data = optionalData.get();
                if (data.isPinned()) {
                    this.plugin.getDatabase().unpinSnapshot(user, data.getId());
                }
                else {
                    this.plugin.getDatabase().pinSnapshot(user, data.getId());
                }
                final Optional<MineDown> locale11 = this.plugin.getLocales().getLocale(data.isPinned() ? "data_unpinned" : "data_pinned", data.getShortId(), data.getId().toString(), user.getUsername(), user.getUuid().toString());
                Objects.requireNonNull(executor);
                locale11.ifPresent(executor::sendMessage);
                break;
            }
            case "dump": {
                if (optionalUuid.isEmpty()) {
                    final Optional<MineDown> locale12 = this.plugin.getLocales().getLocale("error_invalid_syntax", "/userdata dump <username> <version_uuid>");
                    Objects.requireNonNull(executor);
                    locale12.ifPresent(executor::sendMessage);
                    return;
                }
                final boolean webDump = this.parseStringArg(args, 3).map(arg -> arg.equalsIgnoreCase("web")).orElse(false);
                final Optional<DataSnapshot.Packed> data2 = this.plugin.getDatabase().getSnapshot(user, optionalUuid.get());
                if (data2.isEmpty()) {
                    final Optional<MineDown> locale13 = this.plugin.getLocales().getLocale("error_invalid_version_uuid");
                    Objects.requireNonNull(executor);
                    locale13.ifPresent(executor::sendMessage);
                    return;
                }
                final DataSnapshot.Packed userData = data2.get();
                final DataDumper dumper = DataDumper.create(userData, user, this.plugin);
                try {
                    final Optional<MineDown> locale14 = this.plugin.getLocales().getLocale("data_dumped", userData.getShortId(), user.getUsername(), webDump ? dumper.toWeb() : dumper.toFile());
                    Objects.requireNonNull(executor);
                    locale14.ifPresent(executor::sendMessage);
                }
                catch (final Throwable e) {
                    this.plugin.log(Level.SEVERE, "Failed to dump user data", e);
                }
                break;
            }
            default: {
                final Optional<MineDown> locale15 = this.plugin.getLocales().getLocale("error_invalid_syntax", this.getUsage());
                Objects.requireNonNull(executor);
                locale15.ifPresent(executor::sendMessage);
                break;
            }
        }
    }
    
    @Nullable
    @Override
    public List<String> suggest(@NotNull final CommandUser executor, @NotNull final String[] args) {
        return switch (args.length) {
            case 0,  1 -> UserDataCommand.SUB_COMMANDS.keySet().stream().sorted().toList();
            case 2 -> this.plugin.getOnlineUsers().stream().map((Function<? super Object, ? extends String>)User::getUsername).toList();
            case 4 -> this.parseStringArg(args, 0).map(arg -> arg.equalsIgnoreCase("dump") ? List.of("web", "file") : null).orElse(null);
            default -> null;
        };
    }
    
    static {
        SUB_COMMANDS = Map.of("view", false, "list", false, "delete", true, "restore", true, "pin", true, "dump", true);
    }
}
