package pt.up.fe.specs.fortran.ast.nodes.stmt.nullifystmt;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.ActionStmt;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class NullifyStmt extends ActionStmt {
    public NullifyStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public List<Pointer> getPointers() {
        return getChildren(Pointer.class);
    }

    @Override
    public String getStmtCode() {
        var pointersCode = getPointers().stream()
                .map(Pointer::getCode)
                .collect(Collectors.joining(", "));

        return keyword(FortranKeyword.NULLIFY) + "(" + pointersCode + ")";
    }
}
