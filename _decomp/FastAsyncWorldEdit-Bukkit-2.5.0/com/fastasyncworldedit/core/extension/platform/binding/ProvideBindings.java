// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.platform.binding;

import com.fastasyncworldedit.core.util.image.ImageUtil;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.util.Optional;
import org.enginehub.piston.util.ValueProvider;
import org.enginehub.piston.inject.InjectedValueStore;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.command.util.annotation.AllowedRegion;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.fastasyncworldedit.core.database.DBHandler;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.session.request.Request;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.EditSession;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;

public class ProvideBindings extends Bindings
{
    public ProvideBindings(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Binding
    public Player getPlayer(final Actor actor) {
        if (actor.isPlayer()) {
            return (Player)actor;
        }
        throw new InputParseException(Caption.of("worldedit.command.player-only", new Object[0]));
    }
    
    @Binding
    public LocalSession getLocalSession(final Actor actor) {
        return this.getWorldEdit().getSessionManager().get(actor);
    }
    
    @Binding
    public EditSession editSession(final LocalSession localSession, final Actor actor, final InjectedValueAccess context) {
        final Arguments arguments = context.injectedValue((Key<Arguments>)Key.of((Class<T>)Arguments.class)).orElse(null);
        final String command = (arguments == null) ? null : arguments.get();
        final EditSession editSession = localSession.createEditSession(actor, command);
        editSession.enableStandardMode();
        Request.request().setEditSession(editSession);
        return editSession;
    }
    
    @Selection
    @Binding
    public Region selection(final LocalSession localSession) {
        return localSession.getSelection();
    }
    
    @Binding
    public RollbackDatabase database(final World world) {
        return DBHandler.dbHandler().getDatabase(world);
    }
    
    @AllowedRegion(FaweMaskManager.MaskType.OWNER)
    @Binding
    public Region[] regionsOwner(final Player player) {
        return this.regions(player, FaweMaskManager.MaskType.OWNER);
    }
    
    @AllowedRegion(FaweMaskManager.MaskType.MEMBER)
    @Binding
    public Region[] regionsMember(final Player player) {
        return this.regions(player, FaweMaskManager.MaskType.MEMBER);
    }
    
    private Region[] regions(final Player player, final FaweMaskManager.MaskType type) {
        final Region[] regions = player.getAllowedRegions(type);
        if (regions == null) {
            throw new IllegalArgumentException(Caption.toString(Caption.of("fawe.error.no.region", new Object[0])));
        }
        return regions;
    }
    
    @Binding
    public TextureUtil getTexture(final LocalSession session) {
        return session.getTextureUtil();
    }
    
    @Binding
    public Extent getExtent(final Actor actor, final InjectedValueAccess access) {
        final Optional<EditSession> editSessionOpt = access.injectedValue((Key<EditSession>)Key.of((Class<T>)EditSession.class));
        if (editSessionOpt.isPresent()) {
            return editSessionOpt.get();
        }
        final Extent extent = Request.request().getExtent();
        if (extent != null) {
            return extent;
        }
        final EditSession editSession = this.editSession(this.getLocalSession(actor), actor, access);
        if (access instanceof final InjectedValueStore store) {
            store.injectValue((Key<Object>)Key.of((Class<T>)EditSession.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)editSession));
        }
        return editSession;
    }
    
    public static class ImageUri
    {
        public final URI uri;
        private BufferedImage image;
        
        ImageUri(final URI uri) {
            this.uri = uri;
        }
        
        public BufferedImage load() {
            if (this.image != null) {
                return this.image;
            }
            return this.image = ImageUtil.load(this.uri);
        }
    }
}
