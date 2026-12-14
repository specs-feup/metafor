package pt.up.fe.specs.fortran.ast.nodes.stmt.where;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class MaskedElsewhereBlock extends FortranNode {
    public MaskedElsewhereBlock(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public MaskedElsewhereStmt getMaskedElsewhereStmt() {
        return getChild(MaskedElsewhereStmt.class, 0);
    }

    public List<WhereBodyConstruct> getConstructs() {
        return getChildrenOf(WhereBodyConstruct.class);
    }

    @Override
    public String getCode() {
        var maskedElsewhereStmtCode = getMaskedElsewhereStmt().getCode();
        var constructsCode = getConstructs().stream()
                .map(WhereBodyConstruct::getCode)
                .collect(Collectors.joining(ln()));

        return maskedElsewhereStmtCode + ln() + indent(constructsCode);
    }
}
