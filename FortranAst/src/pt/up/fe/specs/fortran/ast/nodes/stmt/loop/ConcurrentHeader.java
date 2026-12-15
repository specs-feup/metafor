package pt.up.fe.specs.fortran.ast.nodes.stmt.loop;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.Expr;
import pt.up.fe.specs.fortran.ast.nodes.loops.ConcurrentRange;
import pt.up.fe.specs.fortran.ast.nodes.type.IntegerType;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// TODO(Process-ing): Make DO CONCURRENT use this node
public class ConcurrentHeader extends FortranNode {
    public ConcurrentHeader(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public Optional<IntegerType> getIntegerType() {
        return getChildTry(IntegerType.class, 0);
    }

    public List<ConcurrentRange> getRanges() {
        return getChildrenOf(ConcurrentRange.class);
    }

    public Optional<Expr> getMaskExpr() {
        return getChildTry(Expr.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var integerTypeCode = getIntegerType()
                .map(integerType -> integerType.getCode() + " :: ")
                .orElse("");

        var rangesCode = getRanges().stream()
                .map(ConcurrentRange::getCode)
                .collect(Collectors.joining(", "));

        var maskExprCode = getMaskExpr()
                .map(maskExpr -> ", " + maskExpr.getCode())
                .orElse("");

        return "(" + integerTypeCode + rangesCode + maskExprCode + ")";
    }
}
