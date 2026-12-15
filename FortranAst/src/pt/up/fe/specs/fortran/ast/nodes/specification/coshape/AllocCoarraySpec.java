package pt.up.fe.specs.fortran.ast.nodes.specification.coshape;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.Expr;
import pt.up.fe.specs.fortran.ast.nodes.specification.shape.ExplicitShape;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AllocCoarraySpec extends FortranNode {
    public AllocCoarraySpec(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public List<ExplicitShape> getShapes() {
        return getChildrenOf(ExplicitShape.class);
    }

    public Optional<Expr> getLastLowerBound() {
        return getChildTry(Expr.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var shapesCode = getShapes().stream()
                .map(shape -> shape.getCode() + ", ")
                .collect(Collectors.joining());

        var lastLowerBoundCode = getLastLowerBound()
                .map(bound -> bound.getCode() + ":")
                .orElse("");

        return "[" + shapesCode + lastLowerBoundCode + "*]";
    }
}
