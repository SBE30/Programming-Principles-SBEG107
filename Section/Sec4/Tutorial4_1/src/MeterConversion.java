public class MeterConversion {
    public static double[] convertLength(double meter){
        double[] lengths = new double[2];
        lengths[0] = meter / 0.3084; // foot
        lengths[1] = meter / 0.0254; // inches
        return lengths;
    }
    
}

