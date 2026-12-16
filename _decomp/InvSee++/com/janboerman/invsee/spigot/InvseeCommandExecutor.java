// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import java.util.concurrent.CompletionStage;
import com.janboerman.invsee.spigot.api.MainSpectatorInventoryView;
import com.janboerman.invsee.utils.Either;
import com.janboerman.invsee.spigot.api.InvseeAPI;
import com.janboerman.invsee.spigot.api.response.OfflineSupportDisabled;
import com.janboerman.invsee.spigot.api.response.ImplementationFault;
import com.janboerman.invsee.spigot.api.response.TargetHasExemptPermission;
import com.janboerman.invsee.spigot.api.response.UnknownTarget;
import com.janboerman.invsee.spigot.api.response.TargetDoesNotExist;
import com.janboerman.invsee.spigot.api.response.InventoryNotCreated;
import com.janboerman.invsee.spigot.api.response.InventoryOpenEventCancelled;
import java.util.logging.Level;
import com.janboerman.invsee.spigot.api.response.OpenResponse;
import com.janboerman.invsee.spigot.api.response.NotOpenedReason;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import com.janboerman.invsee.spigot.api.response.SpectateResponse;
import com.janboerman.invsee.spigot.api.response.NotCreatedReason;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.perworldinventory.ProfileId;
import java.util.concurrent.CompletableFuture;
import java.util.Optional;
import com.janboerman.invsee.spigot.perworldinventory.PwiCommandArgs;
import com.janboerman.invsee.utils.StringHelper;
import com.janboerman.invsee.spigot.perworldinventory.PerWorldInventorySeeApi;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.CreationOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.UUID;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;

public class InvseeCommandExecutor implements CommandExecutor
{
    private final InvseePlusPlus plugin;
    
    public InvseeCommandExecutor(final InvseePlusPlus plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (args.length == 0) {
            return false;
        }
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "This command can only be used by players!");
            return true;
        }
        final Player player = (Player)sender;
        final String playerNameOrUUID = args[0];
        UUID uuid = null;
        boolean isUuid;
        try {
            uuid = UUID.fromString(playerNameOrUUID);
            isUuid = true;
        }
        catch (final IllegalArgumentException e) {
            isUuid = false;
        }
        final boolean finalIsUuid = isUuid;
        final InvseeAPI api = this.plugin.getApi();
        final Target target = isUuid ? Target.byUniqueId(uuid) : Target.byUsername(playerNameOrUUID);
        final CreationOptions<PlayerInventorySlot> creationOptions = CreationOptions.defaultMainInventory((Plugin)this.plugin).withTitle(this.plugin.getTitleForInventory()).withMirror(this.plugin.getInventoryMirror()).withOfflinePlayerSupport(this.plugin.offlinePlayerSupport()).withUnknownPlayerSupport(this.plugin.unknownPlayerSupport()).withBypassExemptedPlayers(player.hasPermission("invseeplusplus.bypass-exempt.invsee")).withLogOptions(this.plugin.getLogOptions()).withPlaceholderPalette(this.plugin.getPlaceholderPalette());
        CompletableFuture<SpectateResponse<MainSpectatorInventory>> pwiFuture = null;
        if (args.length > 1 && api instanceof PerWorldInventorySeeApi) {
            final String pwiArgument = StringHelper.joinArray(" ", 1, args);
            final PerWorldInventorySeeApi pwiApi = (PerWorldInventorySeeApi)api;
            final Either<String, PwiCommandArgs> either = PwiCommandArgs.parse(pwiArgument, pwiApi.getHook());
            if (either.isLeft()) {
                player.sendMessage(ChatColor.RED + either.getLeft());
                return true;
            }
            final PwiCommandArgs pwiOptions = either.getRight();
            final CompletableFuture<Optional<UUID>> uuidFuture = isUuid ? CompletableFuture.completedFuture(Optional.of(uuid)) : pwiApi.fetchUniqueId(playerNameOrUUID);
            pwiFuture = uuidFuture.thenCompose(optId -> {
                if (optId.isPresent()) {
                    final UUID uniqueId = optId.get();
                    final ProfileId profileId = new ProfileId(pwiApi.getHook(), pwiOptions, uniqueId);
                    final CompletableFuture<String> userNameFuture = finalIsUuid ? api.fetchUserName(uniqueId).thenApply(o -> o.orElse("InvSee++ Player")).exceptionally(t -> "InvSee++ Player") : CompletableFuture.completedFuture(playerNameOrUUID);
                    return userNameFuture.thenCompose(playerName -> pwiApi.spectateInventory(uniqueId, playerName, creationOptions, profileId));
                }
                else {
                    return (CompletableFuture<Object>)CompletableFuture.completedFuture(SpectateResponse.fail(NotCreatedReason.targetDoesNotExists(target)));
                }
            });
        }
        CompletableFuture<OpenResponse<MainSpectatorInventoryView>> fut;
        if (pwiFuture != null) {
            fut = pwiFuture.thenApply(response -> response.isSuccess() ? ((PerWorldInventorySeeApi)api).openMainSpectatorInventory(player, response.getInventory(), creationOptions) : OpenResponse.closed(NotOpenedReason.notCreated(response.getReason())));
        }
        else if (isUuid) {
            final UUID finalUuid = uuid;
            fut = api.fetchUserName(uuid).thenApply(o -> o.orElse("InvSee++ Player")).exceptionally(t -> "InvSee++ Player").thenCompose(userName -> api.spectateInventory(player, finalUuid, userName, creationOptions));
        }
        else {
            fut = api.spectateInventory(player, playerNameOrUUID, creationOptions);
        }
        fut.whenComplete((response, throwable) -> {
            if (throwable != null) {
                player.sendMessage(ChatColor.RED + "An error occurred while trying to open " + playerNameOrUUID + "'s inventory.");
                this.plugin.getLogger().log(Level.SEVERE, "Error while trying to create main-inventory spectator inventory", throwable);
            }
            else if (!response.isOpen()) {
                final NotOpenedReason notOpenedReason = response.getReason();
                if (notOpenedReason instanceof InventoryOpenEventCancelled) {
                    player.sendMessage(ChatColor.RED + "Another plugin prevented you from spectating " + playerNameOrUUID + "'s inventory");
                }
                else if (notOpenedReason instanceof InventoryNotCreated) {
                    final NotCreatedReason notCreatedReason = ((InventoryNotCreated)notOpenedReason).getNotCreatedReason();
                    if (notCreatedReason instanceof TargetDoesNotExist) {
                        player.sendMessage(ChatColor.RED + "Player " + playerNameOrUUID + " does not exist.");
                    }
                    else if (notCreatedReason instanceof UnknownTarget) {
                        player.sendMessage(ChatColor.RED + "Player " + playerNameOrUUID + " has not logged onto the server yet.");
                    }
                    else if (notCreatedReason instanceof TargetHasExemptPermission) {
                        player.sendMessage(ChatColor.RED + "Player " + playerNameOrUUID + " is exempted from being spectated.");
                    }
                    else if (notCreatedReason instanceof ImplementationFault) {
                        player.sendMessage(ChatColor.RED + "An internal fault occurred when trying to load " + playerNameOrUUID + "'s inventory.");
                    }
                    else if (notCreatedReason instanceof OfflineSupportDisabled) {
                        player.sendMessage(ChatColor.RED + "Spectating offline players' inventories is disabled.");
                    }
                    else {
                        player.sendMessage(ChatColor.RED + "Could not create " + playerNameOrUUID + "'s inventory for an unknown reason.");
                    }
                }
                else {
                    player.sendMessage(ChatColor.RED + "Could not open " + playerNameOrUUID + "'s inventory for an unknown reason.");
                }
            }
            return;
        });
        return true;
    }
}
