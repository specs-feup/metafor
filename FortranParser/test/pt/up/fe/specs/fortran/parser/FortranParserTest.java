package pt.up.fe.specs.fortran.parser;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.FortranAstOptions;
import pt.up.fe.specs.fortran.ast.FortranContext;
import pt.up.fe.specs.lang.SpecsPlatforms;
import pt.up.fe.specs.util.SpecsIo;
import pt.up.fe.specs.util.SpecsStrings;
import pt.up.fe.specs.util.SpecsSystem;
import pt.up.fe.specs.util.utilities.StringLines;

import java.util.function.BiFunction;

import static org.junit.jupiter.api.Assertions.fail;

public class FortranParserTest {

    private static final DataStore DEFAULT_OPTIONS = DataStore.newInstance(FortranAstOptions.STORE_DEFINITION);

    @BeforeAll
    static void setupOnce() {
        SpecsSystem.programStandardInit();
    }

    private static final String BASE_RESOURCE = "fortran/parser/";

    private static void testNative(String resource) {
        testNative(resource, DataStore.newInstance(FortranAstOptions.STORE_DEFINITION));
    }

    private static void testNative(String resource, DataStore fortranOptions) {
        test(resource, (r, c) -> new FortranNativeParser(c)
                .parse(SpecsIo.resourceToStream(r), SpecsIo.getExtension(r)), fortranOptions);
    }

    private static void testJson(String resource) {
        testJson(resource, DataStore.newInstance(FortranAstOptions.STORE_DEFINITION));
    }

    private static void testJson(String resource, DataStore fortranOptions) {
        test(resource, (r, c) -> FortranJsonParser.parse(SpecsIo.read(SpecsIo.resourceToStream(r)), c), fortranOptions);
    }

    private static void test(String resource, BiFunction<String, FortranContext, FortranJsonResult> parser, DataStore fortranOptions) {
        // Read json resource
        var resourceName = BASE_RESOURCE + resource;
        if (!SpecsIo.hasResource(resourceName)) {
            fail("Could not find input resource '" + resourceName + "'");
        }

        // Parse
        var context = new FortranContext(fortranOptions);
        var parseResult = parser.apply(resourceName, context);
        var rootNode = new FortranAstBuilder(parseResult).build();
        //System.out.println(parseResult);
        System.out.println("AST: " + rootNode.toTree());
        System.out.println("CODE:\n" + rootNode.getCode());

        var code = rootNode.getCode();

        // Get expected output resource
        var extension = SpecsIo.getExtension(resource);
        if (extension.equals("json")) {
            extension = context.get(FortranContext.LAST_PARSED_FILE_EXT).orElseGet(() -> "f90");
        }

        var expectedResourceName = BASE_RESOURCE + SpecsIo.removeExtension(resource) + ".expected." + extension;
        if (!SpecsIo.hasResource(expectedResourceName)) {
            fail("Could not find expected output resource '" + expectedResourceName + "'. Generated contents:\n" + code);
        }

        // Compare resource contents with code, normalized
        var expectedNormalized = SpecsStrings.normalizeFileContents(SpecsIo.getResource(expectedResourceName), true);
        var codeNormalized = SpecsStrings.normalizeFileContents(code, true);

        compareCode(expectedNormalized, codeNormalized, code);
    }

    private static void compareCode(String expected, String normalized, String original) {
        var expectedLines = StringLines.getLines(expected);
        var normalizedLines = StringLines.getLines(normalized);
        var numLines = Math.min(expectedLines.size(), normalizedLines.size());

        for (var line = 0; line < numLines; line++) {
            var expectedLine = expectedLines.get(line);
            var normalizedLine = normalizedLines.get(line);

            var col = 0;
            while (col < expectedLine.length() && col < normalizedLine.length()
                    && expectedLine.charAt(col) == normalizedLine.charAt(col)) {
                col++;
            }

            if (col != expectedLine.length() || col != normalizedLine.length()) {
                reportMismatch(line + 1, col + 1, expectedLine, normalizedLine, original);
                return;
            }
        }

        if (expectedLines.size() > numLines) {
            reportMismatch(numLines + 1, 0, expectedLines.get(numLines), "", original);
        } else if (normalizedLines.size() > numLines) {
            reportMismatch(numLines + 1, 0, "", normalizedLines.get(numLines), original);
        }
    }

    private static void reportMismatch(int line, int col, String expected, String got, String code) {
        fail("Encountered a code mismatch on line " + line + " column " + col + ".\nExpected: '" + expected +
                "'\nGot:      '" + got + "'\n\nGenerated code:\n" + code);
    }

    @Test
    void testHelloWorld() {
        testJson("hello.json");
    }

    @Test
    void testNativeParser() {
        if (SpecsPlatforms.isLinux()) {
            testNative("hello.f90");
        }

    }

    @Test
    void testDeclarationNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("declaration.f90");
        }
    }


    @Test
    void testDeclaration() {
        testJson("declaration.json");
    }

    @Test
    void testLogicalExpresion() {
        testJson("logical_expression.json");
    }

    @Test
    void testParenExpr() {
        testJson("parenexpr.json");
    }

    @Test
    void testDo() {
        testJson("do.json");
    }

    @Test
    void testBinaryOperator() {
        testJson("binary_operator.json");
    }

    @Test
    void testBinaryOperatorNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("binary_operator.f90");
        }
    }

    @Test
    void testDoConcurrent() {
        testJson("concurrent.json");
    }

    // Conditional statements

    @Test
    void testIfThenNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/if_then.f90");
        }
    }

    @Test
    void testIfThenElseNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/if_then_else.f90");
        }
    }

    @Test
    void testChainedIfNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/chained_if.f90");
        }
    }

    @Test
    void testNamedChainedIfNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/named_chained_if.f90");
        }
    }

    @Test
    void testIfThen() {
        testJson("conditionalstmt/if_then.json");
    }

    @Test
    void testIfThenElse() {
        testJson("conditionalstmt/if_then_else.json");
    }

    @Test
    void testChainedIf() {
        testJson("conditionalstmt/chained_if.json");
    }

    @Test
    void testNamedChainedIf() {
        testJson("conditionalstmt/named_chained_if.json");
    }

    @Test
    void testLogicalIfNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/logical_if.f90");
        }
    }

    @Test
    void testLogicalIf() {
        testJson("conditionalstmt/logical_if.json");
    }

    @Test
    void testArrayAssignment() {
        testJson("arrays/array_declaration.json");
    }

    @Test
    void testArrayAssignmentNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("arrays/array_declaration.f90");
        }
    }

    @Test
    void testArrayImpliedDo() {
        testJson("arrays/array_implied_do.json");
    }

    @Test
    void testArrayImpliedDoNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("arrays/array_implied_do.f90");
        }
    }

    @Test
    void testSelectCaseNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/select_case.f90");
        }
    }

    @Test
    void testSelectCase() {
        testJson("conditionalstmt/select_case.json");
    }

    @Test
    void testSelectCaseListNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/select_case_list.f90");
        }
    }

    @Test
    void testSelectCaseList() {
        testJson("conditionalstmt/select_case_list.json");
    }

    @Test
    void testSelectCaseRangeNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/select_case_range.f90");
        }
    }

    @Test
    void testSelectCaseRange() {
        testJson("conditionalstmt/select_case_range.json");
    }

    @Test
    void testNamedSelectCaseNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("conditionalstmt/named_select_case.f90");
        }
    }

    @Test
    void testNamedSelectCase() {
        testJson("conditionalstmt/named_select_case.json");
    }

    @Test
    void testSubroutine() {
        testJson("subroutine.json");
    }

    @Test
    void testSubroutineNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("subroutine.f90");
        }
    }

    @Test
    void testArrayElementAccess() {
        testJson("arrays/element_access.json");
    }

    @Test
    void testArrayElementAccessNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("arrays/element_access.f90");
        }
    }

    @Test
    void testOmpBasic() {
        testJson("omp/omp_basic.json");
    }

    @Test
    void testOmpBasicNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("omp/omp_basic.f90");
        }
    }

    @Test
    void testOmpDo() {
        testJson("omp/omp_do.json");
    }

    @Test
    void testOmpDoNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("omp/omp_do.f90");
        }
    }

    @Test
    void testOmpClause() {
        testJson("omp/omp_clause.json");
    }

    @Test
    void testOmpClauseNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("omp/omp_clause.f90");
        }
    }

    @Test
    void testOmpReduction() {
        testJson("omp/omp_reduction.json");
    }

    @Test
    void testOmpReductionNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("omp/omp_reduction.f90");
        }
    }

    @Test
    void test3mm() {
        testJson("polybench/3mm.json");
    }

    @Test
    void test3mmNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("polybench/3mm.f90");
        }
    }

    @Test
    void testKindSelector() {
        testJson("decl/kind_selector.json");
    }

    @Test
    void testKindSelectorNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("decl/kind_selector.f90");
        }
    }

    @Test
    void testLegacyKindSelector() {
        testJson("decl/legacy_kind_selector.json");
    }

    @Test
    void testLegacyKindSelectorNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("decl/legacy_kind_selector.f90");
        }
    }

    @Test
    void testDirective() {
        testJson("directive.json");
    }

    @Test
    void testDirectiveNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("directive.f90");
        }
    }

    @Test
    void testParameter() {
        testJson("parameter.json");
    }

    @Test
    void testParameterNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("parameter.f90");
        }
    }

    @Test
    void testNoProgramStmt() {
        testJson("program/no_program_stmt.json");
    }

    @Test
    void testNoProgramStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("program/no_program_stmt.f90");
        }
    }

    @Test
    void testNegate() {
        testJson("expr/negate.json");
    }

    @Test
    void testNegateNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/negate.f90");
        }
    }

    @Test
    void testParenteses() {
        testJson("expr/parentheses.json");
    }

    @Test
    void testParentesesNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/parentheses.f90");
        }
    }

    @Test
    void testUnaryPlus() {
        testJson("expr/unary_plus.json");
    }

    @Test
    void testUnaryPlusNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/unary_plus.f90");
        }
    }

    @Test
    void testNot() {
        testJson("expr/not.json");
    }

    @Test
    void testNotNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/not.f90");
        }
    }

    @Test
    void testGoto() {
        testJson("stmt/goto.json");
    }

    @Test
    void testGotoNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/goto.f90");
        }
    }

    @Test
    void testStop() {
        testJson("stmt/stop.json");
    }

    @Test
    void testStopNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/stop.f90");
        }
    }

    @Test
    void testDataStmt() {
        testJson("stmt/data_stmt.json");
    }

    @Test
    void testDataStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/data_stmt.f90");
        }
    }

    @Test
    void testSubscriptTriplet() {
        testJson("expr/subscript_triplet.json");
    }

    @Test
    void testSubscriptTripletNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/subscript_triplet.f90");
        }
    }

    @Test
    void testCommonStmt() {
        testJson("stmt/common_stmt.json");
    }

    @Test
    void testCommonStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/common_stmt.f90");
        }
    }

    @Test
    void testComment() {
        testJson("comment.json");
    }

    @Test
    void testCommentNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("comment.f90");
        }
    }

    @Test
    void testLegacyDo() {
        testJson("stmt/legacy_do.json");
    }

    @Test
    void testLegacyDoNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/legacy_do.f90");
        }
    }

    @Test
    void testReturn() {
        testJson("stmt/return.json");
    }

    @Test
    void testReturnNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/return.f90");
        }
    }

    @Test
    void testComplexLiteral() {
        testJson("expr/complex_literal.json");
    }

    @Test
    void testComplexLiteralNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/complex_literal.f90");
        }
    }

    @Test
    void testSubstring() {
        testJson("expr/substring.json");
    }

    @Test
    void testSubstringNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/substring.f90");
        }
    }

    @Test
    void testContinuationLine() {
        testJson("continuation_line.json");
    }

    @Test
    void testContinuationLineNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("continuation_line.f");
        }
    }

    @Test
    void testLengthSelector() {
        testJson("type/length_selector.json");
    }

    @Test
    void testLengthSelectorNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("type/length_selector.f90");
        }
    }

    @Test
    void testIoControl() {
        testJson("io/io_control.json");
    }

    @Test
    void testIoControlNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("io/io_control.f90");
        }
    }

    @Test
    void testFunction() {
        testJson("program/function.json");
    }

    @Test
    void testFunctionNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("program/function.f90");
        }
    }

    @Test
    void testModule1() {
        testJson("program/module1.json");
    }

    @Test
    void testModule1Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("program/module1.f90");
        }
    }

    @Test
    void testModule2() {
        testJson("program/module2.json");
    }

    @Test
    void testModule2Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("program/module2.f90");
        }
    }

    @Test
    void testImplicit() {
        testJson("program/implicit.json");
    }

    @Test
    void testImplicitNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("program/implicit.f90");
        }
    }

    @Test
    void testPointerAssign() {
        testJson("stmt/pointer_assign.json");
    }

    @Test
    void testPointerAssignNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/pointer_assign.f90");
        }
    }

    @Test
    void testStructureComponent() {
        testJson("expr/structure_component.json");
    }

    @Test
    void testStructureComponentNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/structure_component.f90");
        }
    }

    @Test
    void testCallWithNamedArgs() {
        testJson("stmt/call_with_named_args.json");
    }

    @Test
    void testCallWithNamedArgsNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/call_with_named_args.f90");
        }
    }

    @Test
    void testIoImpliedDo() {
        testJson("io/io_implied_do.json");
    }

    @Test
    void testIoImpliedDoNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("io/io_implied_do.f90");
        }
    }

    @Test
    void testEntryStmt() {
        testJson("stmt/entry_stmt.json");
    }

    @Test
    void testEntryStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/entry_stmt.f90");
        }
    }

    @Test
    void testStructureConstructor() {
        testJson("expr/structure_constructor.json");
    }

    @Test
    void testStructureConstructorNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("expr/structure_constructor.f90");
        }
    }

    @Test
    void testAllocatableStmt() {
        testJson("stmt/allocatable_stmt.json");
    }

    @Test
    void testAllocatableStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/allocatable_stmt.f90");
        }
    }

    @Test
    void testPointerStmt() {
        testJson("stmt/pointer_stmt.json");
    }

    @Test
    void testPointerStmtNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/pointer_stmt.f90");
        }
    }

    @Test
    void testWhereConstruct() {
        testJson("stmt/where_construct.json");
    }

    @Test
    void testWhereConstructNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/where_construct.f90");
        }
    }

    @Test
    void testForallConstruct() {
        testJson("stmt/forall_construct.json");
    }

    @Test
    void testForallConstructNative() {
        if (SpecsPlatforms.isLinux()) {
            testNative("stmt/forall_construct.f90");
        }
    }

    @Test
    void testFujitsu0000_0000() {
        testJson("fujitsu/0000/0000_0000.json");
    }

    @Test
    void testFujitsu0000_0000Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0000.f90");
        }
    }

//    These tests are commented due to lack of support for 128-bit floating point values on most machines
//    @Test
//    void testFujitsu0000_0001() {
//        testJson("fujitsu/0000/0000_0001.json");
//    }
//
//    @Test
//    void testFujitsu0000_0001Native() {
//        if (SpecsPlatforms.isLinux()) {
//            testNative("fujitsu/0000/0000_0001.f90");
//        }
//    }

    @Test
    void testFujitsu0000_0002() {
        testJson("fujitsu/0000/0000_0002.json");
    }

    @Test
    void testFujitsu0000_0002Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0002.f90");
        }
    }

    @Test
    void testFujitsu0000_0003() {
        testJson("fujitsu/0000/0000_0003.json");
    }

    @Test
    void testFujitsu0000_0003Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0003.f90");
        }
    }

    @Test
    void testFujitsu0000_0004() {
        testJson("fujitsu/0000/0000_0004.json");
    }

    @Test
    void testFujitsu0000_0004Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0004.f90");
        }
    }

    @Test
    void testFujitsu0000_0007() {
        testJson("fujitsu/0000/0000_0007.json");
    }

    @Test
    void testFujitsu0000_0007Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0007.f90");
        }
    }

    @Test
    void testFujitsu0000_0019() {
        testJson("fujitsu/0000/0000_0019.json");
    }

    @Test
    void testFujitsu0000_0019Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0019.f90");
        }
    }

    @Test
    void testFujitsu0000_0023() {
        testJson("fujitsu/0000/0000_0023.json");
    }

    @Test
    void testFujitsu0000_0023Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0023.f90");
        }
    }

    @Test
    void testFujitsu0000_0024() {
        testJson("fujitsu/0000/0000_0024.json");
    }

    @Test
    void testFujitsu0000_0024Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0024.f90");
        }
    }

    @Test
    void testFujitsu0000_0029() {
        testJson("fujitsu/0000/0000_0029.json");
    }

    @Test
    void testFujitsu0000_0029Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0029.f90");
        }
    }

    @Test
    void testFujitsu0000_0030() {
        testJson("fujitsu/0000/0000_0030.json");
    }

    @Test
    void testFujitsu0000_0030Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0030.f90");
        }
    }

    @Test
    void testFujitsu0000_0033() {
        testJson("fujitsu/0000/0000_0033.json");
    }

    @Test
    void testFujitsu0000_0033Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0000/0000_0033.f90");
        }
    }

    @Test
    void testFujitsu0001_0000() {
        testJson("fujitsu/0001/0001_0000.json");
    }

    @Test
    void testFujitsu0001_0000Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0001/0001_0000.f");
        }
    }

    @Test
    void testFujitsu0001_0007() {
        testJson("fujitsu/0001/0001_0007.json");
    }

    @Test
    void testFujitsu0001_0007Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0001/0001_0007.f");
        }
    }

    @Test
    void testFujitsu0001_0011() {
        testJson("fujitsu/0001/0001_0011.json");
    }

    @Test
    void testFujitsu0001_0011Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0001/0001_0011.f");
        }
    }

    @Test
    void testFujitsu0001_0032() {
        testJson("fujitsu/0001/0001_0032.json");
    }

    @Test
    void testFujitsu0001_0032Native() {
        if (SpecsPlatforms.isLinux()) {
            testNative("fujitsu/0001/0001_0032.f");
        }
    }
}
