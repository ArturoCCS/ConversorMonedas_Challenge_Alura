package modelo;

import controlador.Llamado;

public class Conversor {

    public Conversor() {

    }

    public Double getValorMonetario(String paisBase, String clavePais) {
        Llamado.getInstance().actualizarConversionRates(paisBase);
        return Llamado.getInstance().getValorMonetario(clavePais);
    }

}
