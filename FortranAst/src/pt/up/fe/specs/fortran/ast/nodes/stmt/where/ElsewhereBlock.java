package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class ElsewhereBlock extends FortranNode {
    public ElsewhereBlock(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public ElsewhereStmt getElsewhereStmt() {
        return getChild(ElsewhereStmt.class, 0);
    }

    public List<WhereBodyConstruct> getConstructs() {
        return getChildrenOf(WhereBodyConstruct.class);
    }

    @Override
    public String getCode() {
        var elsewhereStmtCode = getElsewhereStmt().getCode();
        var constructsCode = getConstructs().stream()
                .map(WhereBodyConstruct::getCode)
                .collect(Collectors.joining(ln()));

        return elsewhereStmtCode + ln() + indent(constructsCode);
    }
}
