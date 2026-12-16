// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.configuration.comments;

import com.loohp.imageframe.libs.org.simpleyaml.utils.StringUtils;
import java.io.IOException;
import java.io.Writer;
import java.io.StringWriter;
import java.io.BufferedWriter;
import com.loohp.imageframe.libs.org.simpleyaml.utils.DumperBus;

public class YamlCommentDumper extends YamlCommentReader
{
    protected final YamlCommentMapper yamlCommentMapper;
    protected final DumperBus bus;
    protected BufferedWriter writer;
    protected StringWriter explicitBlock;
    protected KeyTree.Node commentNode;
    protected KeyTree.Node commentNodeFallback;
    protected KeyTree.Node firstListMapElement;
    
    public YamlCommentDumper(final YamlCommentMapper yamlCommentMapper, final DumperBus.Dumper source, final Writer writer) {
        super(yamlCommentMapper.options());
        this.yamlCommentMapper = yamlCommentMapper;
        this.writer = (BufferedWriter)((writer instanceof BufferedWriter) ? writer : new BufferedWriter(writer));
        this.bus = new DumperBus(source);
    }
    
    public void dump() throws IOException {
        this.bus.dump();
        while (this.nextLine()) {
            this.processLine();
            this.writer.newLine();
        }
        this.clearSection();
        this.commentNode = this.getNode(null);
        this.appendBlockComment();
        this.close();
    }
    
    @Override
    protected String readLine() throws IOException {
        return this.bus.await();
    }
    
    @Override
    protected void processLine() throws IOException {
        this.clearSection();
        this.getCommentNode(this.track());
        this.appendBlockComment();
        this.writer.write(this.currentLine);
        this.appendSideComment();
    }
    
    protected void clearSection() {
        final KeyTree.Node commentNode = null;
        this.firstListMapElement = commentNode;
        this.commentNodeFallback = commentNode;
        this.commentNode = commentNode;
        if (this.isSectionEnd()) {
            this.clearCurrentNode();
        }
    }
    
    public void getCommentNode(final KeyTree.Node readerNode) {
        if (readerNode != null) {
            this.commentNode = this.getNode(readerNode.getPath());
            if (this.commentNode != null && this.commentNode.parent != null && this.commentNode.parent.isList && this.commentNode.size() == 1) {
                this.checkFirstListMapElement(this.commentNode, readerNode);
            }
            if ((this.commentNode == null || (readerNode.name != null && (this.commentNode.comment == null || this.commentNode.sideComment == null))) && readerNode.parent != null && readerNode.parent.isList && readerNode.elementIndex != null) {
                this.commentNodeFallback = this.getNode(readerNode.getPathWithName());
            }
        }
    }
    
    protected void checkFirstListMapElement(final KeyTree.Node commentNode, final KeyTree.Node readerNode) {
        final KeyTree.Node child = commentNode.getFirst();
        final Integer elementIndex = child.getElementIndex();
        if (elementIndex == null) {
            final String childName = child.getName();
            if (childName != null && childName.equals(readerNode.getName())) {
                this.firstListMapElement = child;
            }
        }
        else if (elementIndex == 0) {
            this.firstListMapElement = child;
        }
    }
    
    @Override
    public KeyTree.Node getNode(final String path) {
        return this.yamlCommentMapper.getPriorityNode(path);
    }
    
    protected void appendBlockComment() throws IOException {
        String blockComment = null;
        if (this.commentNode != null) {
            blockComment = this.commentNode.getComment();
        }
        if (blockComment == null && this.commentNodeFallback != null) {
            blockComment = this.commentNodeFallback.getComment();
        }
        this.appendBlockComment(blockComment);
        if (this.firstListMapElement != null) {
            this.appendBlockComment(this.firstListMapElement.getComment());
        }
        if (this.explicitBlock != null) {
            this.writer.write(this.explicitBlock.toString());
            this.writer.newLine();
            this.explicitBlock = null;
        }
    }
    
    protected void appendBlockComment(final String comment) throws IOException {
        if (comment != null) {
            this.writer.write(comment);
            if (!comment.endsWith("\n")) {
                this.writer.newLine();
            }
        }
    }
    
    protected void appendSideComment() throws IOException {
        String sideComment = null;
        if (this.commentNode != null) {
            sideComment = this.commentNode.getSideComment();
        }
        if (sideComment == null && this.firstListMapElement != null) {
            sideComment = this.firstListMapElement.getSideComment();
        }
        if (sideComment == null && this.commentNodeFallback != null) {
            sideComment = this.commentNodeFallback.getSideComment();
        }
        this.readValue();
        if (sideComment != null && !sideComment.isEmpty()) {
            if (this.isLiteral) {
                this.appendSideCommentLiteral(sideComment);
            }
            else {
                this.writer.write(sideComment);
            }
        }
    }
    
    protected void appendSideCommentLiteral(final String sideComment) throws IOException {
        final String[] sideCommentParts = StringUtils.splitNewLines(sideComment, 2);
        this.writer.write(sideCommentParts[0]);
        if (sideCommentParts.length > 1 && this.nextLine()) {
            this.writer.newLine();
            this.writer.write(this.currentLine);
            while (this.nextLine() && this.isLiteral) {
                this.writer.newLine();
                this.writer.write(this.currentLine);
            }
            this.writer.newLine();
            this.writer.write(sideCommentParts[1]);
            if (this.stage != ReaderStage.END_OF_FILE) {
                this.writer.newLine();
                this.processLine();
            }
        }
    }
    
    @Override
    protected void readValue() throws IOException {
        if (this.hasChar()) {
            this.stage = ReaderStage.VALUE;
            if (this.isInQuote() && !this.isLiteral) {
                this.skipMultiline();
            }
            else {
                this.skipToEnd();
            }
        }
    }
    
    protected void skipMultiline() throws IOException {
        for (boolean hasChar = this.hasChar() && this.nextChar(); hasChar; hasChar = this.nextChar()) {}
        if (this.isMultiline()) {
            this.readValueMultiline();
        }
    }
    
    @Override
    protected void processMultiline(final boolean inQuoteBlock) throws IOException {
        Writer writer;
        if (this.isExplicit()) {
            if (this.explicitBlock == null) {
                this.explicitBlock = new StringWriter();
            }
            writer = this.explicitBlock;
        }
        else {
            writer = this.writer;
        }
        if (this.isLiteral && this.quoteNotation != ReadingQuoteStyle.LITERAL) {
            writer.write(this.currentLine);
        }
        else {
            writer.write(System.lineSeparator());
            if (inQuoteBlock) {
                writer.write(this.currentLine);
            }
        }
    }
    
    @Override
    public void close() throws IOException {
        this.writer.close();
    }
}
