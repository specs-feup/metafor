package pt.up.fe.specs.fortran.ast.nodes.stmt;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranContext;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.decl.LabelDecl;
import pt.up.fe.specs.util.SpecsCheck;
import pt.up.fe.specs.util.SpecsCollections;
import pt.up.fe.specs.util.utilities.PrintOnce;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class Stmt extends FortranNode {
    public static final DataKey<List<String>> LEADING_COMMENTS = KeyFactory.list("leading_comments", String.class);
    public static final DataKey<Optional<String>> TRAILING_COMMENT = KeyFactory.optional("trailing_comment");

    public Stmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    // TODO(Process-ing): Convert this to data property
    public Optional<LabelDecl> getLabel() {
        var labelDecls = getChildrenOf(LabelDecl.class);
        return SpecsCollections.toOptional(labelDecls);
    }

    public List<String> getLeadingComments() {
        return get(LEADING_COMMENTS);
    }

    public Optional<String> getTrailingComment() {
        return get(TRAILING_COMMENT);
    }

    public void insertLeadingComment(String contents) {
        getLeadingComments().add(contents);
    }

    public String getStmtCode() {
        PrintOnce.info("getStmtCode() not implemented for nodes of type " + getClass());
        return "\n/*<.getStmtCode() not implemented for node " + this.getClass() + ">*/";
    }

    @Override
    public final String getCode() {
        var fixedForm = getContext().get(FortranContext.FIXED_FORM);
        var labelPrefix = getLabelPrefix(fixedForm);

        var leadingComments = getLeadingComments();
        SpecsCheck.checkArgument(leadingComments != null, () -> "Leading comment array not initialized in "
                + "node of class \"" + getClass() + "\". Make sure you call the method StmtProcessors::stmt() on the "
                + "processor for this node kind to initialize comments and labels.");

        var commentStarter = getCommentStarter();
        var commentPrefix = leadingComments.stream()
                .map(comment -> commentStarter + comment + ln())
                .collect(Collectors.joining());

        var commentSuffix = !fixedForm
                ? getTrailingComment().map(comment -> "  !" + comment).orElse("")
                : "";

        return commentPrefix + labelPrefix + getStmtCode() + commentSuffix;
    }

    private String getLabelPrefix(boolean fixedForm) {
        var labelOpt = getLabel();

        if (!fixedForm) { // Free form (AKA modern Fortran)
            return labelOpt.map(label -> label.getCode() + " ").orElse("");
        }

        // Otherwise, fixed form (AKA legacy Fortran) -> first 5 columns are for labels, with one final separation
        // column, and only then can statements begin
        var labelText = labelOpt.map(LabelDecl::getCode).orElse("");
        return " ".repeat(5 - labelText.length()) + labelText + " ";
    }
}
