package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.dtos;


public class FileSensorStateParameters {

    private final double minValueForAcceptance = Double.MIN_VALUE;
    private final double maxValueForAcceptance = Double.MAX_VALUE;
    private final double maxDeltaForAcceptance = Double.MAX_VALUE;
    private final int minSamplesForValidation = 1;
    private final boolean keepReadingsNew = true;

    public double getMinValueForAcceptance() {
        return minValueForAcceptance;
    }

    public double getMaxValueForAcceptance() {
        return maxValueForAcceptance;
    }

    public double getMaxDeltaForAcceptance() {
        return maxDeltaForAcceptance;
    }

    public int getMinSamplesForValidation() {
        return minSamplesForValidation;
    }

    public boolean isKeepReadingsNew() {
        return keepReadingsNew;
    }
}
