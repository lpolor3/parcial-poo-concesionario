package co.edu.udec.poo.luis.polo.domain.model;

public class Financiamiento {
    private String idFinanciamiento;
    private double montoFinanciado;
    private double tasaInteresAnual;
    private int numeroCuotas;

    public Financiamiento(String idFinanciamiento, double montoFinanciado, double tasaInteresAnual, int numeroCuotas) {
        this.idFinanciamiento = idFinanciamiento;
        this.montoFinanciado = montoFinanciado;
        this.tasaInteresAnual = tasaInteresAnual;
        this.numeroCuotas = numeroCuotas;
    }

    public double calcularCuotaMensual() {
        double tasaMensual = (tasaInteresAnual / 100.0) / 12.0;
        if (tasaMensual == 0) return montoFinanciado / numeroCuotas;
        return (montoFinanciado * tasaMensual) / (1 - Math.pow(1 + tasaMensual, -numeroCuotas));
    }

    public String getIdFinanciamiento() { return idFinanciamiento; }
    public double getMontoFinanciado() { return montoFinanciado; }
    public double getTasaInteresAnual() { return tasaInteresAnual; }
    public int getNumeroCuotas() { return numeroCuotas; }

    @Override
    public String toString() {
        return "[Financiamiento " + idFinanciamiento + "] Monto: $" + String.format("%,.2f", montoFinanciado) +
                " | Plazo: " + numeroCuotas + " meses | Tasa: " + tasaInteresAnual + "% | Cuota: $" +
                String.format("%,.2f", calcularCuotaMensual());
    }
}