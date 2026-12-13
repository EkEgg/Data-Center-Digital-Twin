package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.MatrixExponentiator;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.NonSquareMatrixException;
import org.apache.commons.math3.linear.RealMatrix;
import org.springframework.stereotype.Service;

@Service
public class MatrixExponentiatorImpl implements MatrixExponentiator {

    private final int terms;

    public MatrixExponentiatorImpl(int terms) {
        this.terms = terms;
    }

    @Override
    public double[][] exponentiate(double[][] matrix) {

        RealMatrix a = MatrixUtils.createRealMatrix(matrix);
        if (!a.isSquare()) {
            throw new NonSquareMatrixException(a.getRowDimension(), a.getColumnDimension());
        }

        int s = Math.max(0, Math.getExponent(a.getNorm()) + 2);
        RealMatrix scaled = a.scalarMultiply(Math.pow(2, -s));

        RealMatrix term = MatrixUtils.createRealIdentityMatrix(a.getRowDimension());
        RealMatrix result = term;
        for (int k = 1; k <= TERMS; k++) {
            term = term.multiply(scaled).scalarMultiply(1.0 / k);
            result = result.add(term);
        }

        for (int i = 0; i < s; i++) {
            result = result.multiply(result);
        }
        return result.getData();
    }

}
