public record Clothing(double value) implements Taxes {


    @Override
    public double getValue() {
        return value ;
    }

    @Override
    public double getTaxes() {
        return value * 0.025;
    }
}
