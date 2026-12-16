// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import java.util.UUID;
import java.util.Optional;
import java.util.StringJoiner;
import net.william278.husksync.libraries.annotations.NotNull;
import java.util.List;
import net.william278.husksync.HuskSync;

public abstract class Node implements Executable
{
    protected static final String PERMISSION_PREFIX = "husksync.command";
    protected final HuskSync plugin;
    private final String name;
    private final List<String> aliases;
    private boolean operatorCommand;
    
    protected Node(@NotNull final String name, @NotNull final List<String> aliases, @NotNull final HuskSync plugin) {
        this.operatorCommand = false;
        if (name.isBlank()) {
            throw new IllegalArgumentException("Command name cannot be blank");
        }
        this.name = name;
        this.aliases = aliases;
        this.plugin = plugin;
    }
    
    @NotNull
    public String getName() {
        return this.name;
    }
    
    @NotNull
    public List<String> getAliases() {
        return this.aliases;
    }
    
    @NotNull
    public String getPermission(@NotNull final String... child) {
        final StringJoiner joiner = new StringJoiner(".").add("husksync.command").add(this.getName());
        for (final String node : child) {
            joiner.add(node);
        }
        return joiner.toString().trim();
    }
    
    public boolean isOperatorCommand() {
        return this.operatorCommand;
    }
    
    public void setOperatorCommand(final boolean operatorCommand) {
        this.operatorCommand = operatorCommand;
    }
    
    protected Optional<String> parseStringArg(@NotNull final String[] args, final int index) {
        if (args.length > index) {
            return Optional.of(args[index]);
        }
        return Optional.empty();
    }
    
    protected Optional<Integer> parseIntArg(@NotNull final String[] args, final int index) {
        return this.parseStringArg(args, index).flatMap(arg -> {
            try {
                return Optional.of(Integer.parseInt(arg));
            }
            catch (final NumberFormatException e) {
                return Optional.empty();
            }
        });
    }
    
    protected Optional<UUID> parseUUIDArg(@NotNull final String[] args, final int index) {
        return this.parseStringArg(args, index).flatMap(arg -> {
            try {
                return Optional.of(UUID.fromString(arg));
            }
            catch (final IllegalArgumentException e) {
                return Optional.empty();
            }
        });
    }
}
