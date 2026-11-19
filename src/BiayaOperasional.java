/**
 * Subclass biaya operasional dengan nilai biaya langsung.
 */
public class BiayaOperasional extends KomponenBiaya {
    private double nominal;

    public BiayaOperasional(String keterangan, double nominal) {
        super(keterangan);
        setNominal(nominal);
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        if (nominal < 0) {
            throw new IllegalArgumentException("Nominal tidak boleh negatif.");
        }
        this.nominal = nominal;
    }

    @Override
    public double hitungBiaya() {
        return nominal;
    }

    @Override
    public String getJenisBiaya() {
        return "Operasional";
    }
}
