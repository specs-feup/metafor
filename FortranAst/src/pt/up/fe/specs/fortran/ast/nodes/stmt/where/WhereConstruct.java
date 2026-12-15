package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.program.construct.ExecConstruct;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WhereConstruct extends ExecConstruct {
    public static final DataKey<Optional<String>> NAME = KeyFactory.optional("name");

    public WhereConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public Optional<String> getName() {
        return get(NAME);
    }

    public WhereConstructStmt getWhereConstructStmt() {
        return getChild(WhereConstructStmt.class, 0);
    }

    public List<WhereBodyAssignment> getWhereBodyAssignments() {
        return getChildrenOf(WhereBodyAssignment.class);
    }

    public List<MaskedElsewhereBlock> getMaskedElsewhereBlocks() {
        return getChildrenOf(MaskedElsewhereBlock.class);
    }

    public Optional<ElsewhereBlock> getElsewhereBlock() {
        return getChildTry(ElsewhereBlock.class, getNumChildren() - 2);
    }

    public EndWhereStmt getEndWhereStmt() {
        return getChild(EndWhereStmt.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var whereConstructStmtCode = getWhereConstructStmt().getCode();
        var whereBodyAssignmentsCode = getWhereBodyAssignments().stream()
                .map(WhereBodyAssignment::getCode)
                .map(this::indent)
                .collect(Collectors.joining(ln()));
        var maskedElsewhereBlocksCode = getMaskedElsewhereBlocks().stream()
                .map(MaskedElsewhereBlock::getCode)
                .collect(Collectors.joining(ln()));
        var elsewhereBlockCode = getElsewhereBlock().map(ElsewhereBlock::getCode).orElse("");
        var endWhereStmtCode = getEndWhereStmt().getCode();

        return Stream.of(whereConstructStmtCode, whereBodyAssignmentsCode, maskedElsewhereBlocksCode,
                         elsewhereBlockCode, endWhereStmtCode)
                .filter(code -> !code.isBlank())
                .collect(Collectors.joining(ln()));
    }
}
