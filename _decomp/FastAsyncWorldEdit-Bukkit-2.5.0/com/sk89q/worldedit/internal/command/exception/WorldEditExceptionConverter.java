// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command.exception;

import com.fastasyncworldedit.core.internal.exception.FaweException;
import org.enginehub.piston.exception.UsageException;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.io.file.FileSelectionAbortedException;
import com.sk89q.worldedit.command.tool.InvalidToolBindException;
import com.sk89q.worldedit.util.io.file.FilenameResolutionException;
import com.sk89q.worldedit.util.io.file.InvalidFilenameException;
import com.sk89q.worldedit.EmptyClipboardException;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.command.InsufficientArgumentsException;
import com.sk89q.worldedit.UnknownDirectionException;
import com.sk89q.worldedit.MaxRadiusException;
import com.sk89q.worldedit.MaxBrushRadiusException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.DisallowedItemException;
import com.sk89q.worldedit.InvalidItemException;
import com.sk89q.worldedit.UnknownItemException;
import com.sk89q.worldedit.MissingWorldException;
import com.sk89q.worldedit.IncompleteRegionException;
import java.util.regex.Matcher;
import com.fastasyncworldedit.core.configuration.Caption;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.exception.CommandException;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.WorldEdit;
import java.util.regex.Pattern;

public class WorldEditExceptionConverter extends ExceptionConverterHelper
{
    private static final Pattern numberFormat;
    private final WorldEdit worldEdit;
    
    public WorldEditExceptionConverter(final WorldEdit worldEdit) {
        Preconditions.checkNotNull((Object)worldEdit);
        this.worldEdit = worldEdit;
    }
    
    private CommandException newCommandException(final String message, final Throwable cause) {
        return this.newCommandException(TextComponent.of(String.valueOf(message)), cause);
    }
    
    private CommandException newCommandException(final Component message, final Throwable cause) {
        return new CommandException(message, cause, (ImmutableList<Command>)ImmutableList.of());
    }
    
    @ExceptionMatch
    public void convert(final NumberFormatException e) throws CommandException {
        final Matcher matcher = WorldEditExceptionConverter.numberFormat.matcher(e.getMessage());
        if (matcher.matches()) {
            throw this.newCommandException(Caption.of("worldedit.error.invalid-number.matches", TextComponent.of(matcher.group(1))), e);
        }
        throw this.newCommandException(Caption.of("worldedit.error.invalid-number", new Object[0]), e);
    }
    
    @ExceptionMatch
    public void convert(final IncompleteRegionException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.incomplete-region", new Object[0]), e);
    }
    
    @ExceptionMatch
    public void convert(final MissingWorldException e) throws CommandException {
        throw this.newCommandException(e.getRichMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final UnknownItemException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.unknown-block", TextComponent.of(e.getID())), e);
    }
    
    @Deprecated
    @ExceptionMatch
    public void convert(final InvalidItemException e) throws CommandException {
        throw this.newCommandException(e.getMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final DisallowedItemException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.disallowed-block", TextComponent.of(e.getID())), e);
    }
    
    @ExceptionMatch
    public void convert(final MaxChangedBlocksException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.max-changes", TextComponent.of(e.getBlockLimit())), e);
    }
    
    @ExceptionMatch
    public void convert(final MaxBrushRadiusException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.max-brush-radius", TextComponent.of(this.worldEdit.getConfiguration().maxBrushRadius)), e);
    }
    
    @ExceptionMatch
    public void convert(final MaxRadiusException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.max-radius", TextComponent.of(this.worldEdit.getConfiguration().maxRadius)), e);
    }
    
    @ExceptionMatch
    public void convert(final UnknownDirectionException e) throws CommandException {
        throw this.newCommandException(e.getRichMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final InsufficientArgumentsException e) throws CommandException {
        throw this.newCommandException(e.getRichMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final RegionOperationException e) throws CommandException {
        throw this.newCommandException(e.getRichMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final ExpressionException e) throws CommandException {
        throw this.newCommandException(e.getMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final EmptyClipboardException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.empty-clipboard", new Object[0]), e);
    }
    
    @ExceptionMatch
    public void convert(final InvalidFilenameException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.invalid-filename", TextComponent.of(e.getFilename()), e.getRichMessage()), e);
    }
    
    @ExceptionMatch
    public void convert(final FilenameResolutionException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.file-resolution", TextComponent.of(e.getFilename()), e.getRichMessage()), e);
    }
    
    @ExceptionMatch
    public void convert(final InvalidToolBindException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.tool.error.cannot-bind", e.getItemType().getRichName(), e.getRichMessage()), e);
    }
    
    @ExceptionMatch
    public void convert(final FileSelectionAbortedException e) throws CommandException {
        throw this.newCommandException(Caption.of("worldedit.error.file-aborted", new Object[0]), e);
    }
    
    @ExceptionMatch
    public void convert(final WorldEditException e) throws CommandException {
        throw this.newCommandException(e.getRichMessage(), e);
    }
    
    @ExceptionMatch
    public void convert(final UsageException e) throws CommandException {
        throw e;
    }
    
    @ExceptionMatch
    public void convert(final FaweException e) throws CommandException {
        throw this.newCommandException(e.getComponent(), e);
    }
    
    static {
        numberFormat = Pattern.compile("^For input string: \"(.*)\"$");
    }
}
