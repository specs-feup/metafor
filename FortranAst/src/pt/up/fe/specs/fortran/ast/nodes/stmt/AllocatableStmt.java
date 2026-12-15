package pt.up.fe.specs.fortran.ast.nodes.stmt;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranKeyword;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.decl.ObjectDecl;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class AllocatableStmt extends SpecStmt {
    public AllocatableStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public List<ObjectDecl> getAllocatableDecls() {
        return getChildren(ObjectDecl.class);
    }

    @Override
    public String getStmtCode() {
        var declsCode = getAllocatableDecls().stream()
                .map(ObjectDecl::getCode)
                .collect(Collectors.joining(", "));

        return keyword(FortranKeyword.ALLOCATABLE) + " :: " + declsCode;
    }
}
